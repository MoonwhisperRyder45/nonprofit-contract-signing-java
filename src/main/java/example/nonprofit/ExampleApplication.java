package example.nonprofit;

public final class ExampleApplication {
    public static void main(String[] args) throws Exception {
        InfraiConfig config = InfraiConfig.fromEnvironment();
        ContractSigningService service = new ContractSigningService(new InfraiClient(config));
        String receipt = "Receipt for donor Maya Chen, campaign Learning Library";
        String reminder = "Volunteer reminder: review the signed contract before Friday";
        String report = "Campaign report: 1 contract prepared for the learning library";
        String pdf = "JVBERi0xLjEKMSAwIG9iago8PC9UeXBlL0NhdGFsb2cvUGFnZXMgMiAwIFI+PgplbmRvYmoKMiAwIG9iago8PC9UeXBlL1BhZ2VzL0tpZHMgWzMgMCBSXS9Db3VudCAxPj4KZW5kb2JqCjMgMCBvYmoKPDwvVHlwZS9QYWdlL1BhcmVudCAyIDAgUi9NZWRpYUJveFswIDAgMjAwIDIwMF0+PgplbmRvYmoKdHJhaWxlcgo8PC9Sb290IDEgMCBSPj4KJSVFT0YK";
        String certPem = """
                -----BEGIN CERTIFICATE-----
                MIIDEzCCAfugAwIBAgIUAqKeyH8/eOMZ+GmeqsEhFc1lAzEwDQYJKoZIhvcNAQEL
                BQAwGTEXMBUGA1UEAwwObm9ucHJvZml0LWRlbW8wHhcNMjYxMDMxMjIzMTM2WhcN
                MjcxMDMxMjIzMTM2WjAZMRcwFQYDVQQDDA5ub25wcm9maXQtZGVtbzCCASIwDQYJ
                KoZIhvcNAQEBBQADggEPADCCAQoCggEBAMRHf2UlZ5pacpHbNWqMtkklN6GT/vbW
                bPNZnUKgMncX9npfzGLpW26DQT9Vw7xihXmdjZuI2+kZXGMS2lwqQAIhQK7DKz2o
                DXQglnBKAH1Psb/nJuoc1SEHYLfCvUx3Anq1FcrQPI+2dUQkY6q03tFG9L+JBON+
                x/PK+nwI52I4WPCXn2a1MOu+nFcu/COwsIYABRRXRBuIBzjAP1kB1csBoEBMpi9f
                taGWEimaP8qploXnMo0kqgNs3roYJHS97zRJlmgYYdV6I0PNWCRHOCIzuFjl4SbL
                JmD1LpRU31zZMMSSBA6eNRmsFA8QwAsg/s4yeQ+7Dgc6bh6MBcX1eEkCAwEAAaNT
                MFEwHQYDVR0OBBYEFFsUtOO7NJyHWygKyHRH5Dl3mz9KMB8GA1UdIwQYMBaAFFsU
                tOO7NJyHWygKyHRH5Dl3mz9KMA8GA1UdEwEB/wQFMAMBAf8wDQYJKoZIhvcNAQEL
                BQADggEBACeuudcZE9WiH5/EJnK+/xmlFYHwTP4soQEi0bmRh3QJVWoG2RTcmBcB
                YROmhVZstc4Kg3T2VL7bdKXyD1Sp3wJsrptRrmJfSbLY9BjzEnuFC+Ve9lRXxGRG
                yAwR5VdHRmcy6QEtXg0lxEhYJ2hGQGtR5Kp9KuCxOobOPeQvPcwZsrQkM5UXQ7a7
                ChgPIJuW9p7QFA3OQKLk43SyWiwEvKAeHXm3LG42MmnRIDVZNO+XSCxag5XHBnNP
                Y7dWwlr8q5F7s8MBCKFouqktRFmZOF1o/uomKDTz6eXmwyKrBGKstQ5SxAUO6aq9
                DnqFp3jWJxs4YJnv4KMBmyNytG4V+Y4=
                -----END CERTIFICATE-----
                """;
        String keyPem = """
                -----BEGIN PRIVATE KEY-----
                MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQDER39lJWeaWnKR
                2zVqjLZJJTehk/721mzzWZ1CoDJ3F/Z6X8xi6Vtug0E/VcO8YoV5nY2biNvpGVxj
                EtpcKkACIUCuwys9qA10IJZwSgB9T7G/5ybqHNUhB2C3wr1MdwJ6tRXK0DyPtnVE
                JGOqtN7RRvS/iQTjfsfzyvp8COdiOFjwl59mtTDrvpxXLvwjsLCGAAUUV0QbiAc4
                wD9ZAdXLAaBATKYvX7WhlhIpmj/KqZaF5zKNJKoDbN66GCR0ve80SZZoGGHVeiND
                zVgkRzgiM7hY5eEmyyZg9S6UVN9c2TDEkgQOnjUZrBQPEMALIP7OMnkPuw4HOm4e
                jAXF9XhJAgMBAAECggEABCLh6qVV5au7x9qX1Cm9yqn73ji9R1bf9Ls3Tu42JLUu
                0XKKNFhov+9d/+IZuJ3WjxL0pxSEgTOdXeIfE2ZO3ddKYr8ZVBiMm11MxkuCRKHE
                uWpQiIpN1ynDDkROkxlb8O7hfsS8zfuBRPZuWkHVreaB+wpTEyHlaqa6Thmtme/U
                BWI9Zjj1WxbJeoCyeXh7fvO1/g1iWHtfyEC1+O62WZq25wlq5kpbCoTT6Y/xhg0v
                g+qHCq9lcN8emYQNpRwmMPmwUuga0tBsCI/u4u0a88CluEueBD8mo3ZOiPEL/zUA
                ICLIOe2mFDIDl/3Gy07gSKn7lwHlR3eXoWxwcpJYfQKBgQD/bpLckaRwDLzO+wQt
                p5RJ9WbxuSTQiX+/PqOd0YWGpf68w4Xz94uFRSLWy3vWUQC/029R6eqCKlvjKie9
                CdxivXYJK7BC5bdRh+4aE5xDw1wAIMb2RRUAMEtdiXjzCD4VEZO0e4tMah6qRr2x
                mPyOSwJn+UaLDY9xknFbPGqpTQKBgQDEtz8NG4d+dNxoi/kyFew+YmeQPcNMtzP2
                TTeLPms4Df/AbEQW+E+EPsE4XEbGKDNacIiJdnVXBOicKyazWsrwxKOEuPez39Ib
                5Z2Sdi+Onif4jORkvGRRW8EwKgfxScc1gECWd539nTsPG9aoHEnNweYTaBQpv8Ax
                O8Car9Os7QKBgDakrP5KmebukqWkxWwO4YZA3VjwxpNmFtIO0Gm+nNYFRM2U9l8O
                oeZMt/tDZKaghYyD6tiXNffKoAWkywOBzIfDCDFGC1sEUYc7kRA7Cb7lWBUe7fFZ
                LfjwW+8SrbEwHjfbnsGJfG9IdG7w2zvXApBeM5GSnii5Keqd7WobLqYxAoGAUbHM
                ZJQnPBQqKNzgm7VRDENvwQ51WhnHYaWFyLUecAQYT4Bm8qci1sf9FHv2BHtTgF61
                xWjFqGLoe1rMUrYFC+KOCiOK80+jgWRlgRrF+1OhQ+63N0Kp4sPZQjhiXgmGyqg9
                qn94xIeUrFyiU+STnfjFpQ+XOBNjLM8k2Njmbq0CgYBLnjkjcYcaLZ3ArsoBLaAw
                xD6jyYs6wdwfeLxFyffLrXdmY5VrMpuI0OJ3dJBHYsuI5Hndp0QJJPQ5+wODXZVX
                DqtENyoD+OchN4Gj64T2v/F/dRfwdeolYNWG6xj4J9kiP9tQAGI+6EdPN3a7gIhS
                piVxYMr9sMr8HJBRtVUMxQ==
                -----END PRIVATE KEY-----
                """;
        String link = service.signAndShare("contracts/demo-donor/signed.pdf", pdf, certPem, keyPem);
        System.out.println(receipt);
        System.out.println(reminder);
        System.out.println(report);
        System.out.println("Signed document link response: " + link);
    }
}
