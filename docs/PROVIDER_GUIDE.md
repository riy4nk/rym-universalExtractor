# Provider development guide

Provider adapters are the plug-ins of this project. Keep each adapter isolated, testable, and honest about its capabilities.

## Before writing an adapter

- Identify the provider's official API or documented integration surface.
- Read its terms, rate limits, authentication requirements, and attribution rules.
- Confirm which metadata and playback operations are permitted.
- Prefer official APIs over reverse-engineered endpoints.
- Do not implement DRM, paywall, authentication, or regional-control circumvention.
- Never commit real account cookies, access tokens, or private API credentials.

## Contract shape

Implement MusicProvider and only the capability interfaces you can support:

- TrackSearchProvider
- TrackDetailsProvider
- AlbumDetailsProvider
- ArtistDetailsProvider
- PlaylistDetailsProvider
- StreamResolver

The ProviderRegistry discovers supported capabilities by checking implemented interfaces. Do not add a capability if the implementation is incomplete.

## Provider identity

Use a stable lowercase id such as youtube-music. Do not change an id after release unless a migration path is provided. A MediaRef contains both providerId and provider-owned id; never pass a provider-owned id to a different provider.

## Error handling

- Preserve cancellation; do not swallow coroutine cancellation exceptions.
- Use timeouts and bounded retries for transient failures.
- Respect Retry-After and provider rate limits.
- Map malformed or missing fields defensively.
- Do not return placeholder tracks when parsing fails.
- Do not log signed playback URLs, authentication headers, cookies, or personal data.

## Testing expectations

Every provider pull request should include:

1. Sanitised response fixtures or mock-server tests.
2. Mapping tests for required and optional fields.
3. Pagination tests where pagination exists.
4. Error tests for rate limits, unavailable content, and malformed responses.
5. A clear source and permission note in the provider documentation.

Do not commit copyrighted full audio, private user data, session cookies, or unredacted API responses.

## Review checklist

- [ ] Source access method and terms documented.
- [ ] Provider id is stable and unique.
- [ ] Only genuinely supported capability interfaces are implemented.
- [ ] Parsing uses fixtures and has tests.
- [ ] Timeouts, pagination, retries, and cancellation are handled.
- [ ] Secrets and sensitive URLs are not logged.
- [ ] Android and iOS behaviour is covered where platform-specific code exists.
