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

import kotlin.jvm.JvmOverloads

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature Verification
 * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureVerificationData)
 *
 * @since 2.0.0
 */
public data class BasicSignatureVerificationData
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Verification Data, row
     * `data`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val data: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Verification Data, row
     * `signature`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val signature: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Verification Data, row
     * `kif`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val kif: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Verification Data, row
     * `kvc`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val kvc: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Verification Data, row
     * `keyDiversifier`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val keyDiversifier: ByteArray? = null
) : SignatureVerificationData {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 2.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is BasicSignatureVerificationData) return false
    return data.contentEquals(other.data) &&
        signature.contentEquals(other.signature) &&
        kif == other.kif &&
        kvc == other.kvc &&
        keyDiversifier.contentEquals(other.keyDiversifier)
  }

  /** @since 2.0.0 */
  override fun hashCode(): Int {
    var result = data.contentHashCode()
    result = 31 * result + signature.contentHashCode()
    result = 31 * result + kif.hashCode()
    result = 31 * result + kvc.hashCode()
    result = 31 * result + (keyDiversifier?.contentHashCode() ?: 0)
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 2.0.0
   */
  override fun toString(): String =
      "BasicSignatureVerificationData(" +
          "data=${data.toHexString(HexFormat.UpperCase)}" +
          ", signature=${signature.toHexString(HexFormat.UpperCase)}" +
          ", kif=$kif" +
          ", kvc=$kvc" +
          ", keyDiversifier=${keyDiversifier?.toHexString(HexFormat.UpperCase)})"
}
