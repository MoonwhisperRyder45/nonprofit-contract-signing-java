package example.nonprofit;

import java.io.IOException;

public final class ContractSigningService {
    private final InfraiClient client;

    public ContractSigningService(InfraiClient client) { this.client = client; }

    public String signAndShare(String documentKey, String pdf, String certPem, String keyPem)
            throws IOException, InterruptedException {
        client.createBucket();
        Throwable failure = null;
        String signedKey = null;
        try {
            String signResponse = client.sign(pdf, certPem, keyPem);
            signedKey = extractStoredKey(signResponse);
            return client.presignGet(signedKey, 900);
        } catch (IOException | InterruptedException | RuntimeException e) {
            failure = e;
            throw e;
        } finally {
            try {
                if (signedKey != null) client.deleteObject(signedKey);
            } catch (IOException | InterruptedException | RuntimeException cleanupFailure) {
                if (failure != null) failure.addSuppressed(cleanupFailure);
                else throw cleanupFailure;
            } finally {
                try {
                    client.deleteBucket();
                } catch (IOException | InterruptedException | RuntimeException cleanupFailure) {
                    if (failure != null) failure.addSuppressed(cleanupFailure);
                    else throw cleanupFailure;
                }
            }
        }
    }

    private static String extractStoredKey(String response) {
        java.util.regex.Matcher matcher = java.util.regex.Pattern
                .compile("\\\"(?:object_key|key)\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"")
                .matcher(response);
        if (!matcher.find()) throw new IllegalStateException("pdf.sign response did not include a stored object key");
        return matcher.group(1);
    }
}
