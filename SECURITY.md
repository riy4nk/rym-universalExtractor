# Security policy

## Reporting a vulnerability

Please do not publish exploitable security details in a public issue.

Use GitHub's private vulnerability reporting or Security Advisories for this repository when available. Include the affected version or commit, impact, reproduction steps, and a suggested mitigation where possible.

Do not include real access tokens, cookies, passwords, signed playback URLs, or personal data in reports.

## Security expectations

- Never disable TLS certificate validation.
- Do not log credentials, cookies, or temporary signed URLs.
- Treat provider responses as untrusted input.
- Use bounded timeouts and retries.
- Do not store credentials in source control.
