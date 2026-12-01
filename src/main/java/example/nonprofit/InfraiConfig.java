package example.nonprofit;

public record InfraiConfig(String apiKey, String baseUrl, String bucket) {
    public static InfraiConfig fromEnvironment() {
        String key = required("INFRAI_API_KEY");
        String bucket = required("INFRAI_BUCKET");
        return new InfraiConfig(key, "https://api.infrai.cc/v1", bucket);
    }

    private static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set " + name + " before running the example");
        }
        return value;
    }
}
