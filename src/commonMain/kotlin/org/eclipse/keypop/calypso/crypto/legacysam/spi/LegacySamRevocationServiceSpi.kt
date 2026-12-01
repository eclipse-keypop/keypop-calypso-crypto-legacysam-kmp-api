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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Revocation
 * Service
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamRevocationServiceSpi)
 *
 * @since 2.0.0
 */
public interface LegacySamRevocationServiceSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Is SAM
   * Revoked](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamRevocationServiceSpi_isSamRevoked)
   *
   * @since 2.0.0
   */
  public fun isSamRevoked(serialNumber: ByteArray, counterValue: Int): Boolean
}
