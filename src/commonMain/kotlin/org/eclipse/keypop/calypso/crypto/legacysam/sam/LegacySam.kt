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

import org.eclipse.keypop.calypso.crypto.legacysam.CounterIncrementAccess
import org.eclipse.keypop.calypso.crypto.legacysam.SystemKeyType
import org.eclipse.keypop.reader.selection.spi.SmartCard

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy
 * SAM](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySam)
 *
 * @since 2.0.0
 */
public interface LegacySam : SmartCard {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `productType`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_productType)
   *
   * @since 2.0.0
   */
  public val productType: LegacySamProductType

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `productInfo`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_productInfo)
   *
   * @since 2.0.0
   */
  public val productInfo: String

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `serialNumber`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_serialNumber)
   *
   * @since 2.0.0
   */
  public val serialNumber: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `platform`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_platform)
   *
   * @since 2.0.0
   */
  public val platform: Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `applicationType`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_applicationType)
   *
   * @since 2.0.0
   */
  public val applicationType: Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `applicationSubtype`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_applicationSubtype)
   *
   * @since 2.0.0
   */
  public val applicationSubtype: Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `softwareIssuer`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_softwareIssuer)
   *
   * @since 2.0.0
   */
  public val softwareIssuer: Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `softwareVersion`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_softwareVersion)
   *
   * @since 2.0.0
   */
  public val softwareVersion: Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `softwareRevision`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_softwareRevision)
   *
   * @since 2.0.0
   */
  public val softwareRevision: Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `counters`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_counters)
   *
   * @since 2.0.0
   */
  public val counters: Map<Int, Int>

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `counterCeilings`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_counterCeilings)
   *
   * @since 2.0.0
   */
  public val counterCeilings: Map<Int, Int>

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `counterIncrementAccesses`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_counterIncrementAccesses)
   *
   * @since 2.0.0
   */
  public val counterIncrementAccesses: Map<Int, CounterIncrementAccess>

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `caCertificate`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_caCertificate)
   *
   * @since 2.0.0
   */
  public val caCertificate: ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * `samParameters`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#prop_LegacySam_samParameters)
   *
   * @since 2.0.0
   */
  public val samParameters: ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, System Key
   * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_systemKeyParameters)
   *
   * @since 2.0.0
   */
  public fun systemKeyParameters(systemKeyType: SystemKeyType): KeyParameters?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, System Key Parameters Raw
   * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_systemKeyParametersRawData)
   *
   * @since 2.0.0
   */
  public fun systemKeyParametersRawData(systemKeyType: SystemKeyType): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Work Key Parameters By
   * Record
   * Number](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_workKeyParametersByRecordNumber)
   *
   * @since 2.0.0
   */
  public fun workKeyParametersByRecordNumber(recordNumber: Int): KeyParameters?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Work Key Parameters Raw
   * Data By Record
   * Number](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_workKeyParametersRawDataByRecordNumber)
   *
   * @since 2.0.0
   */
  public fun workKeyParametersRawDataByRecordNumber(recordNumber: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Work Key Parameters By KIF
   * KVC](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_workKeyParametersByKifKvc)
   *
   * @since 2.0.0
   */
  public fun workKeyParametersByKifKvc(kif: Byte, kvc: Byte): KeyParameters?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Work Key Parameters Raw
   * Data By KIF
   * KVC](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_workKeyParametersRawDataByKifKvc)
   *
   * @since 2.0.0
   */
  public fun workKeyParametersRawDataByKifKvc(kif: Byte, kvc: Byte): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Key
   * Pair](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_keyPair)
   *
   * @since 2.0.0
   */
  public fun keyPair(commandId: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Computed Card
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_computedCardCertificate)
   *
   * @since 2.0.0
   */
  public fun computedCardCertificate(commandId: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0,
   * Signature](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_signature)
   *
   * @since 2.0.0
   */
  public fun signature(commandId: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Signed
   * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_signedData)
   *
   * @since 2.0.0
   */
  public fun signedData(commandId: Int): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Is Signature
   * Valid](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_isSignatureValid)
   *
   * @since 2.0.0
   */
  public fun isSignatureValid(commandId: Int): Boolean?
}
