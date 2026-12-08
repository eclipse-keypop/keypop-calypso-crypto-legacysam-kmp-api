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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature Computation
 * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureComputationData)
 *
 * @since 2.0.0
 */
public data class BasicSignatureComputationData
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Computation Data, row
     * `data`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureComputationData)
     *
     * @since 2.0.0
     */
    val data: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Computation Data, row
     * `kif`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureComputationData)
     *
     * @since 2.0.0
     */
    val kif: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Computation Data, row
     * `kvc`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureComputationData)
     *
     * @since 2.0.0
     */
    val kvc: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Computation Data, row
     * `signatureSize`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureComputationData)
     *
     * @since 2.0.0
     */
    val signatureSize: Int = 8,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Basic Signature
     * Computation Data, row
     * `keyDiversifier`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_BasicSignatureComputationData)
     *
     * @since 2.0.0
     */
    val keyDiversifier: ByteArray? = null
) : SignatureComputationData {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 2.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is BasicSignatureComputationData) return false
    return data.contentEquals(other.data) &&
        kif == other.kif &&
        kvc == other.kvc &&
        signatureSize == other.signatureSize &&
        keyDiversifier.contentEquals(other.keyDiversifier)
  }

  /** @since 2.0.0 */
  override fun hashCode(): Int {
    var result = data.contentHashCode()
    result = 31 * result + kif.hashCode()
    result = 31 * result + kvc.hashCode()
    result = 31 * result + signatureSize.hashCode()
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
      "BasicSignatureComputationData(" +
          "data=${data.toHexString(HexFormat.UpperCase)}" +
          ", kif=$kif" +
          ", kvc=$kvc" +
          ", signatureSize=$signatureSize" +
          ", keyDiversifier=${keyDiversifier?.toHexString(HexFormat.UpperCase)})"
}
