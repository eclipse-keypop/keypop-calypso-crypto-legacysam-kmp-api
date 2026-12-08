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

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, SAM Traceability
 * Mode](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SamTraceabilityMode)
 *
 * @since 2.0.0
 */
public enum class SamTraceabilityMode {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, SAM Traceability Mode, row
   * `FULL_SERIAL_NUMBER`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SamTraceabilityMode)
   *
   * @since 2.0.0
   */
  FULL_SERIAL_NUMBER,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, SAM Traceability Mode, row
   * `TRUNCATED_SERIAL_NUMBER`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SamTraceabilityMode)
   *
   * @since 2.0.0
   */
  TRUNCATED_SERIAL_NUMBER
}
