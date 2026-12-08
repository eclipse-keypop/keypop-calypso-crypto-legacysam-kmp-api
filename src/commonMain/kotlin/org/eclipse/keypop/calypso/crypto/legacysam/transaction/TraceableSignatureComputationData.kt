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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
 * Computation
 * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
 *
 * @since 2.0.0
 */
public data class TraceableSignatureComputationData
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `data`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val data: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `kif`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val kif: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `kvc`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val kvc: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `samTraceabilityMode`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val samTraceabilityMode: SamTraceabilityMode? = null,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `traceabilityOffset`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val traceabilityOffset: Int = 0,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `signatureSize`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val signatureSize: Int = 8,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `keyDiversifier`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val keyDiversifier: ByteArray? = null,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Computation Data, row
     * `isBusyModeEnabled`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureComputationData)
     *
     * @since 2.0.0
     */
    val isBusyModeEnabled: Boolean = true
) : SignatureComputationData {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 2.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is TraceableSignatureComputationData) return false
    return data.contentEquals(other.data) &&
        kif == other.kif &&
        kvc == other.kvc &&
        samTraceabilityMode == other.samTraceabilityMode &&
        traceabilityOffset == other.traceabilityOffset &&
        signatureSize == other.signatureSize &&
        keyDiversifier.contentEquals(other.keyDiversifier) &&
        isBusyModeEnabled == other.isBusyModeEnabled
  }

  /** @since 2.0.0 */
  override fun hashCode(): Int {
    var result = data.contentHashCode()
    result = 31 * result + kif.hashCode()
    result = 31 * result + kvc.hashCode()
    result = 31 * result + (samTraceabilityMode?.hashCode() ?: 0)
    result = 31 * result + traceabilityOffset.hashCode()
    result = 31 * result + signatureSize.hashCode()
    result = 31 * result + (keyDiversifier?.contentHashCode() ?: 0)
    result = 31 * result + isBusyModeEnabled.hashCode()
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 2.0.0
   */
  override fun toString(): String =
      "TraceableSignatureComputationData(" +
          "data=${data.toHexString(HexFormat.UpperCase)}" +
          ", kif=$kif" +
          ", kvc=$kvc" +
          ", samTraceabilityMode=$samTraceabilityMode" +
          ", traceabilityOffset=$traceabilityOffset" +
          ", signatureSize=$signatureSize" +
          ", keyDiversifier=${keyDiversifier?.toHexString(HexFormat.UpperCase)}" +
          ", isBusyModeEnabled=$isBusyModeEnabled)"
}
