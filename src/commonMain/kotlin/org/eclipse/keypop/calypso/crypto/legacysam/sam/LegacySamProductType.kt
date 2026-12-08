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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Product
 * Type](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamProductType)
 *
 * @since 2.0.0
 */
public enum class LegacySamProductType {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Product Type,
   * row
   * `SAM_C1`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamProductType)
   *
   * @since 2.0.0
   */
  SAM_C1,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Product Type,
   * row
   * `HSM_C1`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamProductType)
   *
   * @since 2.0.0
   */
  HSM_C1,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Product Type,
   * row
   * `SAM_S1E1`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamProductType)
   *
   * @since 2.0.0
   */
  SAM_S1E1,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Product Type,
   * row
   * `SAM_S1DX`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamProductType)
   *
   * @since 2.0.0
   */
  SAM_S1DX,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Product Type,
   * row
   * `UNKNOWN`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamProductType)
   *
   * @since 2.0.0
   */
  UNKNOWN
}
