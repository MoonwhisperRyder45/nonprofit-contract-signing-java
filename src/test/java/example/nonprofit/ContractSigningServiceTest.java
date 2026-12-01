package example.nonprofit;

import java.io.IOException;

public final class ContractSigningServiceTest {
    public static void main(String[] args) throws Exception {
        RecordingClient client = new RecordingClient();
        String result = new ContractSigningService(client).signAndShare("contracts/a/signed.pdf", "pdf", "cert", "key");
        require("signed-response".equals(result), "returns the link response");
        require("contracts/a/signed.pdf".equals(client.key), "uses the key returned by pdf.sign");
        require(client.expires == 900, "requests a 15 minute link");
        require(client.objectDeleted, "deletes the stored object");
        require(client.deleted, "deletes the test bucket");
        System.out.println("ContractSigningServiceTest: PASS");
    }

    private static void require(boolean value, String message) { if (!value) throw new AssertionError(message); }

    private static final class RecordingClient extends InfraiClient {
        private String key;
        private int expires;
        private boolean deleted;
        private boolean objectDeleted;
        RecordingClient() { super(new InfraiConfig("test", "https://example.test/v1", "bucket")); }
        @Override public String createBucket() { return "bucket-created"; }
        @Override public String sign(String pdf, String cert, String keyPem) { return "{\"ok\":true,\"data\":{\"object_key\":\"contracts/a/signed.pdf\"}}"; }
        @Override public String presignGet(String key, int expires) { this.key = key; this.expires = expires; return "signed-response"; }
        @Override public String deleteObject(String key) { objectDeleted = true; return "object-deleted"; }
        @Override public String deleteBucket() { deleted = true; return "bucket-deleted"; }
    }
}
