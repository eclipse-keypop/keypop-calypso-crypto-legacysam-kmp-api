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
    /** @since 2.0.0 */
    val cardPublicKey: ByteArray,
    /** @since 2.0.0 */
    val startYear: Int,
    /** @since 2.0.0 */
    val startMonth: Int,
    /** @since 2.0.0 */
    val startDay: Int,
    /** @since 2.0.0 */
    val endYear: Int,
    /** @since 2.0.0 */
    val endMonth: Int,
    /** @since 2.0.0 */
    val endDay: Int,
    /** @since 2.0.0 */
    val cardAid: ByteArray,
    /** @since 2.0.0 */
    val cardSerialNumber: ByteArray,
    /** @since 2.0.0 */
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
