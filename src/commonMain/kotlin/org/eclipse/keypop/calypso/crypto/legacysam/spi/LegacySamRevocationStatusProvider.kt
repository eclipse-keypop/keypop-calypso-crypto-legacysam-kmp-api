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
package org.eclipse.keypop.calypso.crypto.legacysam.spi

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Revocation Status
 * Provider](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamRevocationStatusProvider)
 *
 * @since 2.0.0
 */
public interface LegacySamRevocationStatusProvider {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Is SAM
   * Revoked](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamRevocationStatusProvider_isSamRevoked)
   *
   * @since 2.0.0
   */
  public fun isSamRevoked(serialNumber: ByteArray, counterValue: Int): Boolean
}
