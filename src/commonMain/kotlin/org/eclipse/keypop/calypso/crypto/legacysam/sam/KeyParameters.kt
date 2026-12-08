/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.calypso.crypto.legacysam.sam

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Key
 * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_KeyParameters)
 *
 * @since 2.0.0
 */
public data class KeyParameters(
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Key Parameters, row
     * `kif`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_KeyParameters)
     *
     * @since 2.0.0
     */
    val kif: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Key Parameters, row
     * `kvc`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_KeyParameters)
     *
     * @since 2.0.0
     */
    val kvc: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Key Parameters, row
     * `algorithm`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_KeyParameters)
     *
     * @since 2.0.0
     */
    val algorithm: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Key Parameters, row
     * `parameterValues`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_KeyParameters)
     *
     * @since 2.0.0
     */
    val parameterValues: Map<Int, Byte>
)
