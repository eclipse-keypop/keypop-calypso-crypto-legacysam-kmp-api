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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Dynamic Unlock
 * Data Provider
 * SPI](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamDynamicUnlockDataProviderSpi)
 *
 * @since 2.0.0
 */
public interface LegacySamDynamicUnlockDataProviderSpi {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Unlock
   * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamDynamicUnlockDataProviderSpi_getUnlockData)
   *
   * @since 2.0.0
   */
  public fun getUnlockData(samSerialNumber: ByteArray, samChallenge: ByteArray): ByteArray
}
