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
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Product
   * Type](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getProductType)
   *
   * @since 2.0.0
   */
  public fun getProductType(): LegacySamProductType

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Product
   * Info](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getProductInfo)
   *
   * @since 2.0.0
   */
  public fun getProductInfo(): String

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Serial
   * Number](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getSerialNumber)
   *
   * @since 2.0.0
   */
  public fun getSerialNumber(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get
   * Platform](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getPlatform)
   *
   * @since 2.0.0
   */
  public fun getPlatform(): Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Application
   * Type](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getApplicationType)
   *
   * @since 2.0.0
   */
  public fun getApplicationType(): Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Application
   * Subtype](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getApplicationSubtype)
   *
   * @since 2.0.0
   */
  public fun getApplicationSubtype(): Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Software
   * Issuer](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getSoftwareIssuer)
   *
   * @since 2.0.0
   */
  public fun getSoftwareIssuer(): Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Software
   * Version](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getSoftwareVersion)
   *
   * @since 2.0.0
   */
  public fun getSoftwareVersion(): Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Software
   * Revision](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getSoftwareRevision)
   *
   * @since 2.0.0
   */
  public fun getSoftwareRevision(): Byte

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get
   * Counters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getCounters)
   *
   * @since 2.0.0
   */
  public fun getCounters(): Map<Int, Int>

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Counter
   * Ceilings](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getCounterCeilings)
   *
   * @since 2.0.0
   */
  public fun getCounterCeilings(): Map<Int, Int>

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get Counter Increment
   * Accesses](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getCounterIncrementAccesses)
   *
   * @since 2.0.0
   */
  public fun getCounterIncrementAccesses(): Map<Int, CounterIncrementAccess>

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get CA
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getCaCertificate)
   *
   * @since 2.0.0
   */
  public fun getCaCertificate(): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Get SAM
   * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySam_getSamParameters)
   *
   * @since 2.0.0
   */
  public fun getSamParameters(): ByteArray?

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
