# Contributing

Use the [shared contribution and title guidance](https://github.com/Sottti/.github/blob/develop/CONTRIBUTING.md)
and the matching [shared issue template](https://github.com/Sottti/.github/tree/develop/.github).
The shared templates remain the source for GitHub submissions.

## Workflow

1. Create a focused branch from `develop`.
2. Keep changes small enough to review.
3. Run the checks relevant to the change using JDK 21 and the checked-in Gradle wrapper. Also install
   JDK 17 for compilation, as described in the [setup requirements](README.md#requirements).
4. Describe the resulting behavior, verification and any remaining limitations in the commit message,
   then push straight to `develop`. Never open a pull request.

## Local checks

For broad changes, run these commands separately. The test-exclusion property must not be passed to snapshot verification:

```bash
./gradlew checkModuleDependencyBoundaries
./gradlew detekt lintDebug
./gradlew test :koverXmlReport -PexcludeSnapshotTests=true
./gradlew --no-parallel verifyPaparazziDebug
./gradlew assembleDebug
```

The coverage report aggregates Android and Kotlin modules; no minimum coverage threshold is configured.
See [the README](README.md#getting-started) for SDK, Maps-key and device setup.

## PR and manual verification policy

Android CI runs on every pull request, including drafts and updates, and allows
explicit manual dispatch from `develop`. There is no CI cron schedule and no
push or post-merge run. Superseded runs are cancelled per PR; different PRs do
not cancel one another.

```bash
gh workflow run ci.yml --repo Sottti/RollerCoasters --ref develop
```

[Branch cleanup](.github/workflows/branch-cleanup.yml) is the one scheduled workflow
(owner, 10 December 2026) and runs no CI: on Sunday at 03:30 Europe/Madrid, or by hand
on `develop` as a dry run by default, it calls the
[shared branch cleanup](https://github.com/Sottti/.github/blob/develop/CONTRIBUTING.md#branch-cleanup),
pinned by commit SHA, because cloud sessions cannot delete the branches they push.

This is an owner-approved PR-CI exception for this public repository. It covers
only the pull requests that still exist: Dependabot's, and any the owner explicitly
asks for. A day-to-day change pushed straight to `develop` gets no CI run; it relies
on local checks and an independent review before the push. For pull requests, use
`pull_request`, not privileged `pull_request_target`, comment commands or indirect
caller chains. Inspect the actual `Build` and `JVM Tests` check results. Do not
add required CI status gates or alter unrelated protection. Local verification,
independent review and completed conversation resolution still apply.

Build validates the wrapper, module boundaries, detekt/lint and assembly. JVM
Tests depends on Build and runs JVM/Kover coverage followed by Paparazzi without
`excludeSnapshotTests`. Preserve both jobs, failure behavior and report uploads,
along with the existing JDKs, caches, Maps-key injection and coverage settings.
For PRs without repository secrets, preserve the existing Maps-key injection
and the build configuration's empty-key fallback; do not grant privileged PR access.

Dependabot version updates run monthly on the first day at 03:17 Europe/Madrid,
with automatic rebasing disabled. This dependency-update cadence is separate
from CI. Keep vulnerability alerts, the dependency graph and
existing security rules. Automatic Dependabot security-fix PR generation remains
disabled; request security remediation manually.

Use the owner's existing GitHub Actions failure-email notifications. A failed
job, skipped downstream job and runner/billing admission failure are different
outcomes. Inspect run details and artifacts, fix the cause, then explicitly
dispatch recovery if needed. Do not add automatic retry loops or paid services.
Local and manual results apply to their tested revision and do not replace a
pull request's actual PR checks.

Keep [shared defaults](https://github.com/Sottti/.github/blob/develop/branch-protection/README.md)
aligned with this exception; other repositories retain their approved cadence.
