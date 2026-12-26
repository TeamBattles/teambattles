# Status & Health Monitoring - Operator Runbook

## Endpoints (deployed with the app)
- `GET /api/health` - liveness (static, always 200 if the Worker serves).
- `GET /api/health/deep` - per-component readiness JSON (200, or 503 only when a
  CRITICAL component - app/api_v1/auth/convex - is down). CORS `*`. Soft
  components (payments, stream_index, deadlock) only ever degrade the
  rollup; `payments` is Xsolla's status page. Polar, Riot and HenrikDev have no status
  a program can read without a key, so subscribe Better Stack to their pages instead; `stream_index` carries the stream index recorder's own levels from its
  keyless `/healthz` (`detail: { twitch, kick? }`, no reasons). `deadlock` reads
  deadlock-api.com's keyless `/v1/info/health` (the third-party API behind the
  Deadlock overlay widgets): ok when every service it lists is up, degraded when
  one is down, it answers 429 or its body has an unknown shape, and down when it
  is unreachable or answers any other non-2xx. Each non-ok probe logs its cause.
  It is not a row on the public status page. The probe runs in Convex, so `ok` does
  not mean the Worker can reach the API (see `infra/cloudflare/README.md`).
- `GET /metrics` - Prometheus exposition; requires `Authorization: Bearer
  $METRICS_AUTH_TOKEN`.
- `https://<deployment>.convex.site/health` - Worker-independent DB signal.

## Secrets to set before/at deploy
- Worker: `METRICS_AUTH_TOKEN` (Bearer for `/metrics`). Set via the deploy
  pipeline's secret store (same mechanism as other Worker secrets).
- Worker: `HENRIK_API_KEY` (Valorant) and `RIOT_API_KEY` (League of Legends), for the
  no-account overlay's rank lookups. Those are public, so set the keys only once a version
  with the `RIOT_RANK_RATE_LIMIT` binding (`wrangler.jsonc`) is live: it keeps one visitor
  from using up both quotas. The keys are separate copies of the Convex variables of the
  same names, which sync the ranks saved overlays show. Without one, that game's
  no-account overlay says its stats are unavailable. `infra/cloudflare/README.md` lists
  what the logs say.
- Convex: no secrets, but the probe needs `STREAM_INDEX_URL`
  (`https://indexer.teambattles.gg`) set on each Convex deployment with
  `npx convex env set`. It is a separate copy of the Worker's variable of the same
  name; unset, `stream_index` reads down and the cron logs say why. If the recorder's
  hostname is ever put behind Cloudflare Access, `/healthz` needs a Bypass policy:
  this probe sends no Access service token, and neither do the Better Stack monitors.
- Better Stack: only the Uptime API token used to apply the Terraform. The public
  API v1 monitor matches the `api_v1:ok` keyword on `/api/health/deep`, so it needs
  NO TeamBattles API key (nothing to recreate on a DB reset). See
  `infra/betterstack/README.md`.
- `CONVEX_SITE_URL` naming-collision caveat: the Better Stack Terraform's
  `convex_site_url` is the Convex `.convex.site` **deployment** host (for the
  `<deployment>.convex.site/health` monitor), NOT the Worker-side `CONVEX_SITE_URL`
  app URL env var (OAuth callbacks). Same name, different things - see
  `infra/betterstack/README.md`.

## Convex
- Run `npx convex codegen` after merging (the new table/functions/route changed
  `_generated`). Heed the shared-dev-deployment contention: deploy from this
  worktree intentionally.
- The `probe service health` cron writes the `statusSnapshots` singleton every
  five minutes.

## Better Stack
- See `infra/betterstack/README.md`. Apply Terraform AFTER deploy; import monitor
  `4569363` first.

## Grafana (future, optional)
- Point a Prometheus/Grafana Alloy/Synthetic-Monitoring scrape at `/metrics` with
  the bearer token. No work required now; the endpoint already serves it.
