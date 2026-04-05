# CLAUDE.md -- JR Mutual Aid (Android)

> Mutual aid operations app. Architecturally separate from JR Campaign.
> Database: mutual_aid.db (SEPARATE from campaign's joyous_rebellion.db)
> Encryption key alias: "ma-database-encryption-key" (SEPARATE from campaign)

## Build & Test
./gradlew build
./gradlew test

## Compliance Firewall
This app's data NEVER crosses to the campaign app at the individual level.
Only DemandSignal (aggregate counts) can bridge. See docs/compliance/CLAUDE.md.
