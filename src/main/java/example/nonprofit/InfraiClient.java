package example.nonprofit;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class InfraiClient {
    private final InfraiConfig config;
    private final HttpClient http;

    public InfraiClient(InfraiConfig config) {
        this.config = config;
        this.http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(20)).build();
    }

    public String createBucket() throws IOException, InterruptedException {
        return send("POST", "/storage/bucket/create", "{\"name\":\"" + json(config.bucket()) + "\"}");
    }

    public String deleteBucket() throws IOException, InterruptedException {
        return send("DELETE", "/storage/bucket/delete/" + encode(config.bucket()), null);
    }

    public String deleteObject(String key) throws IOException, InterruptedException {
        return send("DELETE", "/storage/object/delete/" + encode(config.bucket()) + "/" + encode(key), null);
    }

    public String sign(String pdf, String certPem, String keyPem) throws IOException, InterruptedException {
        String body = "{\"pdf\":\"" + json(pdf) + "\",\"cert_pem\":\"" + json(certPem)
                + "\",\"key_pem\":\"" + json(keyPem) + "\",\"reason\":\"Nonprofit contract approval\",\"store\":true}";
        return send("POST", "/pdf/sign", body);
    }

    public String presignGet(String key, int expiresSeconds) throws IOException, InterruptedException {
        String body = "{\"op\":\"get\",\"expires_seconds\":" + expiresSeconds
                + ",\"response_disposition\":\"attachment\"}";
        return send("POST", "/storage/object/presign/" + encode(config.bucket()) + "/" + encode(key), body);
    }

    private String send(String method, String path, String body) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(config.baseUrl() + path))
                .timeout(Duration.ofSeconds(45)).header("Authorization", "Bearer " + config.apiKey())
                .header("Content-Type", "application/json")
                .method(method, body == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(body)).build();
        for (int attempt = 0; attempt < 4; attempt++) {
            HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
            String envelope = response.body();
            if (!envelope.contains("\"ok\":true")) throw new IllegalStateException("Infrai request rejected: " + envelope);
            if (response.statusCode() != 429) return envelope;
            long delay = retryAfter(response, attempt);
            Thread.sleep(delay);
        }
        throw new IOException("Retry budget exhausted");
    }

    private long retryAfter(HttpResponse<String> response, int attempt) {
        return response.headers().firstValue("Retry-After").map(Long::parseLong).orElse(1L << attempt) * 1000L;
    }

    private static String json(String value) { return value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n"); }
    private static String encode(String value) { return java.net.URLEncoder.encode(value, java.nio.charset.StandardCharsets.UTF_8).replace("+", "%20"); }
}
