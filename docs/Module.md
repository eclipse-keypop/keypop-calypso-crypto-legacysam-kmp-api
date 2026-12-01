# Module Keypop Calypso Crypto Legacy SAM KMP API

Kotlin Multiplatform transcription of the **Terminal Calypso Crypto Legacy SAM API** specification proposed by
the [Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/)
open-source project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API operates a legacy SAM -- SAM-C1, HSM-C1, SAM-S1E1, SAM-S1DX -- and supplies the symmetric-key
cryptography of a Calypso card transaction: reading and writing its keys, counters, parameters and locks,
computing and verifying signatures, and producing card certificates. It declares no behaviour and carries no
platform-specific code -- everything lives in the common source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#sec_class_diagram)
gives the overall picture; the signatures below give the Kotlin one.

## Reading this documentation

Each type and each operation carries a link to its **normative definition** in the specification, and nothing
more. The descriptions are deliberately not duplicated here: the specification is the reference, and a copy
would age silently as the specification is corrected.

Those links target the `latest-2.0` alias of the published specification, which always resolves to the latest
patch of that minor version: this library and the specification share their major and minor version, each
advancing its own patch level.

- [Specification of the Terminal Calypso Crypto Legacy SAM API](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

Four packages, following the logical namespaces of the specification: `calypso.crypto.legacysam` holds the
factory, the constants and the tags, `calypso.crypto.legacysam.sam` what a selected SAM exposes and its
selection extension, `calypso.crypto.legacysam.spi` the three services the application supplies, and
`calypso.crypto.legacysam.transaction` the transaction managers, the signature criteria and the errors.

The transaction managers form a hierarchy whose fluent operations return the receiver's own type. The
specification writes that `Self`; Kotlin expresses it, as Java does, with a recursive type parameter on the two
interfaces that are extended -- `ReadTransactionManager<T>` and `WriteTransactionManager<T>` -- which the
leaves close on themselves. `TransactionManager`, which the specification states is not generic, carries none.

The signature criteria come in two forms each, and the specification permits no others: `SignatureComputationData`
and `SignatureVerificationData` are therefore `sealed`, so a consumer can match on them exhaustively.

Interfaces of two other APIs are extended here, which this module carries to its consumers as `api`
dependencies: the Terminal Reader API (`SmartCard`, `BasicCardSelectionExtension`, `CardTransactionManager`) and
the Terminal Calypso Card API (`CardTransactionCryptoExtension`).

## Platforms

Published for the **JVM** -- which also serves Android, the artifact being a Java 8 jar -- and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
