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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
 * Computation
 * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
 *
 * @since 2.0.0
 */
public data class LegacyCardCertificateComputationData(
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `cardPublicKey`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val cardPublicKey: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `startYear`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val startYear: Int,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `startMonth`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val startMonth: Int,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `startDay`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val startDay: Int,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `endYear`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val endYear: Int,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `endMonth`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val endMonth: Int,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `endDay`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val endDay: Int,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `cardAid`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val cardAid: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `cardSerialNumber`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val cardSerialNumber: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy Card Certificate
     * Computation Data, row
     * `cardStartupInfo`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacyCardCertificateComputationData)
     *
     * @since 2.0.0
     */
    val cardStartupInfo: ByteArray
) {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 2.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is LegacyCardCertificateComputationData) return false
    return cardPublicKey.contentEquals(other.cardPublicKey) &&
        startYear == other.startYear &&
        startMonth == other.startMonth &&
        startDay == other.startDay &&
        endYear == other.endYear &&
        endMonth == other.endMonth &&
        endDay == other.endDay &&
        cardAid.contentEquals(other.cardAid) &&
        cardSerialNumber.contentEquals(other.cardSerialNumber) &&
        cardStartupInfo.contentEquals(other.cardStartupInfo)
  }

  /** @since 2.0.0 */
  override fun hashCode(): Int {
    var result = cardPublicKey.contentHashCode()
    result = 31 * result + startYear.hashCode()
    result = 31 * result + startMonth.hashCode()
    result = 31 * result + startDay.hashCode()
    result = 31 * result + endYear.hashCode()
    result = 31 * result + endMonth.hashCode()
    result = 31 * result + endDay.hashCode()
    result = 31 * result + cardAid.contentHashCode()
    result = 31 * result + cardSerialNumber.contentHashCode()
    result = 31 * result + cardStartupInfo.contentHashCode()
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 2.0.0
   */
  override fun toString(): String =
      "LegacyCardCertificateComputationData(" +
          "cardPublicKey=${cardPublicKey.toHexString(HexFormat.UpperCase)}" +
          ", startYear=$startYear" +
          ", startMonth=$startMonth" +
          ", startDay=$startDay" +
          ", endYear=$endYear" +
          ", endMonth=$endMonth" +
          ", endDay=$endDay" +
          ", cardAid=${cardAid.toHexString(HexFormat.UpperCase)}" +
          ", cardSerialNumber=${cardSerialNumber.toHexString(HexFormat.UpperCase)}" +
          ", cardStartupInfo=${cardStartupInfo.toHexString(HexFormat.UpperCase)})"
}
