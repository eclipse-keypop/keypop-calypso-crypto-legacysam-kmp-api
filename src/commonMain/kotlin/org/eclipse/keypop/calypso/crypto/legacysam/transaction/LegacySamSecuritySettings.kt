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
package org.eclipse.keypop.calypso.crypto.legacysam.transaction

import org.eclipse.keypop.calypso.crypto.legacysam.sam.LegacySam
import org.eclipse.keypop.reader.CardReader

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Security
 * Settings](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamSecuritySettings)
 *
 * @since 2.0.0
 */
public data class LegacySamSecuritySettings(
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Security
     * Settings, row
     * `samReader`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamSecuritySettings)
     *
     * @since 2.0.0
     */
    val samReader: CardReader,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Security
     * Settings, row
     * `controlSam`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamSecuritySettings)
     *
     * @since 2.0.0
     */
    val controlSam: LegacySam
)
