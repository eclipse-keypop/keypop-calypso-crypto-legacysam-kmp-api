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

import org.eclipse.keypop.calypso.crypto.legacysam.GetDataTag
import org.eclipse.keypop.calypso.crypto.legacysam.SystemKeyType
import org.eclipse.keypop.calypso.crypto.legacysam.spi.LegacySamDynamicUnlockDataProviderSpi
import org.eclipse.keypop.calypso.crypto.legacysam.spi.LegacySamStaticUnlockDataProviderSpi
import org.eclipse.keypop.reader.CardReader
import org.eclipse.keypop.reader.selection.spi.BasicCardSelectionExtension

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM Selection
 * Extension](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamSelectionExtension)
 *
 * @since 2.0.0
 */
public interface LegacySamSelectionExtension : BasicCardSelectionExtension {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Set Unlock
   * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_setUnlockData)
   *
   * @since 2.0.0
   */
  public fun setUnlockData(unlockData: String): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Set Unlock Data For
   * Product
   * Type](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_setUnlockDataForProductType)
   *
   * @since 2.0.0
   */
  public fun setUnlockDataForProductType(
      unlockData: String,
      productType: LegacySamProductType
  ): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Set Static Unlock Data
   * Provider](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_setStaticUnlockDataProvider)
   *
   * @since 2.0.0
   */
  public fun setStaticUnlockDataProvider(
      staticUnlockDataProvider: LegacySamStaticUnlockDataProviderSpi,
      targetSamReader: CardReader
  ): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Set Static Unlock Data
   * Provider With Deferred
   * Reader](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_setStaticUnlockDataProviderWithDeferredReader)
   *
   * @since 2.0.0
   */
  public fun setStaticUnlockDataProviderWithDeferredReader(
      staticUnlockDataProvider: LegacySamStaticUnlockDataProviderSpi
  ): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Set Dynamic Unlock Data
   * Provider](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_setDynamicUnlockDataProvider)
   *
   * @since 2.0.0
   */
  public fun setDynamicUnlockDataProvider(
      dynamicUnlockDataProvider: LegacySamDynamicUnlockDataProviderSpi,
      targetSamReader: CardReader
  ): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Set Dynamic Unlock Data
   * Provider With Deferred
   * Reader](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_setDynamicUnlockDataProviderWithDeferredReader)
   *
   * @since 2.0.0
   */
  public fun setDynamicUnlockDataProviderWithDeferredReader(
      dynamicUnlockDataProvider: LegacySamDynamicUnlockDataProviderSpi
  ): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read SAM
   * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_prepareReadSamParameters)
   *
   * @since 2.0.0
   */
  public fun prepareReadSamParameters(): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read System Key
   * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_prepareReadSystemKeyParameters)
   *
   * @since 2.0.0
   */
  public fun prepareReadSystemKeyParameters(
      systemKeyType: SystemKeyType
  ): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read Work Key
   * Parameters By Record
   * Number](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_prepareReadWorkKeyParametersByRecordNumber)
   *
   * @since 2.0.0
   */
  public fun prepareReadWorkKeyParametersByRecordNumber(
      recordNumber: Int
  ): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read Work Key
   * Parameters By KIF
   * KVC](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_prepareReadWorkKeyParametersByKifKvc)
   *
   * @since 2.0.0
   */
  public fun prepareReadWorkKeyParametersByKifKvc(kif: Byte, kvc: Byte): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read Counter
   * Status](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_prepareReadCounterStatus)
   *
   * @since 2.0.0
   */
  public fun prepareReadCounterStatus(counterNumber: Int): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read All Counters
   * Status](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_prepareReadAllCountersStatus)
   *
   * @since 2.0.0
   */
  public fun prepareReadAllCountersStatus(): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Get
   * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamSelectionExtension_prepareGetData)
   *
   * @since 2.0.0
   */
  public fun prepareGetData(tag: GetDataTag): LegacySamSelectionExtension
}
