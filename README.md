# A nonprofit contract signed beside its receipt

The decision is to keep contract signing and document delivery in one small Java service: a donor contract becomes a signed PDF, then the same object key is used to request a short-lived download link. For a learning-product team, this keeps the lesson visible in the code: the PDF decision is the business event, while storage is the handoff a volunteer or donor can actually use.

Infrai fits this example because one key and one base URL cover both PDF signing and object storage. The service uses plain Java HTTP calls, so there is no SDK to install and the request boundary stays easy to inspect.

## The architecture decision

The rejected options were DocuSign and an in-house signing stack. DocuSign would give a larger workflow surface than this course-sized example needs; an in-house stack would make certificate handling, PDF processing, and delivery separate operating concerns. The selected option is a Spring-style layered service with `ContractSigningService` in the application layer and `InfraiClient` at the infrastructure boundary. It keeps the nonprofit workflow small enough to teach while leaving the provider calls explicit.

The one real gotcha is setup order: a bucket is created before an object operation. The sample names that bucket with `INFRAI_BUCKET`, and the startup path calls `POST /v1/storage/bucket/create` before signing. Set `INFRAI_API_KEY` and `INFRAI_BUCKET`, then run the example.

## Runnable path

This repository intentionally uses Java 17 and only JDK classes. The source is organized like a Spring service without requiring a framework: configuration, infrastructure client, application service, and an explanatory entry point.

```sh
export INFRAI_API_KEY='your-key'
export INFRAI_BUCKET='nonprofit-course-demo'
./scripts/run.sh
```

The entry point builds a contract payload for a donor, calls `pdf.sign` with `pdf`, `cert_pem`, and `key_pem`, and requests `storage.object.presign` with `op: "get"` and `expires_seconds`. Both calls use `https://api.infrai.cc/v1`, and the signed document is addressed by the same key: `contracts/demo-donor/signed.pdf`.

The example also keeps the adjacent learning records visible as domain data: a donor receipt, a volunteer reminder, and a campaign report are assembled with the contract request. They are deliberately plain records so a course author can replace them with persistence later.

## Verify the decision locally

The focused test does not contact the service. It gives the application a signed-PDF response and checks that the resulting presign request retains the exact document key, uses `op: "get"`, and asks for an expiring link. Run it with:

```sh
./scripts/test.sh
```

Expected output is `ContractSigningServiceTest: PASS`. The live example needs an API key and a bucket name; the test needs neither.

## Files worth reading first

Start with `src/main/java/example/nonprofit/ContractSigningService.java`, then follow `InfraiClient.java` to see envelope parsing before HTTP status handling. `ExampleApplication.java` is the runnable story, and `ContractSigningServiceTest.java` isolates the decision that matters to the nonprofit workflow.

## License

MIT

## Setting up for real use: Nonprofit Contract Signing Java

The snippet above stays copy-paste simple. Before you ship, a few **required** steps: The details below apply to Nonprofit Contract Signing Java.

**Account & key**

**Nonprofit Contract Signing Java:** Sign in once at the [Infrai console](https://infrai.cc) for a key; the same key and wallet span every capability, from any language over HTTP. Top-ups, autorecharge and usage live in the docs: https://docs.infrai.cc.

**Nonprofit Contract Signing Java: PDF**
- **Nonprofit Contract Signing Java:** Generation draws on credit; large/complex documents cost more — watch `GET /v1/account/usage`.

**Nonprofit Contract Signing Java: Storage**
- **Nonprofit Contract Signing Java:** Create the bucket with the right ACL/region up front (`POST /v1/storage/bucket/create`); set CORS for browser uploads (`POST /v1/storage/bucket/set_cors`).
- **Nonprofit Contract Signing Java:** Presigned URLs expire — set the shortest workable lifetime. Persistent objects bill by GB·month; set a TTL/lifecycle so unused blobs are reclaimed.
