# Secure File Upload - Spring Boot (Complete Project)

This is a starter Spring Boot project implementing a secure file upload REST API with:
- JWT authentication
- Role-based access (ADMIN)
- File validation (size & basic content-type)
- AES-GCM encryption at rest
- Metadata storage in H2
- Secure download (decryption on download)

## Quickstart

1. Update `src/main/resources/application.yml` secrets (app.aes-secret and app.jwt-secret).
2. Build: `mvn package`
3. Run: `mvn spring-boot:run`
4. Login: POST /auth/login with `{ "username":"admin", "password":"adminpass" }`
5. Upload: POST /files/upload (Bearer token) with form-data `file`.
6. Download: GET /files/download/{id} (Bearer token)

