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
import org.eclipse.keypop.calypso.crypto.legacysam.spi.LegacySamRevocationStatusProvider

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
 * Verification
 * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
 *
 * @since 2.0.0
 */
public data class TraceableSignatureVerificationData
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `data`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val data: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `signature`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val signature: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `kif`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val kif: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `kvc`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val kvc: Byte,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `samTraceabilityMode`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val samTraceabilityMode: SamTraceabilityMode? = null,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `traceabilityOffset`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val traceabilityOffset: Int = 0,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `keyDiversifier`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val keyDiversifier: ByteArray? = null,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `samRevocationStatusProvider`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val samRevocationStatusProvider: LegacySamRevocationStatusProvider? = null,
    /**
     * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Traceable Signature
     * Verification Data, row
     * `isBusyModeEnabled`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_TraceableSignatureVerificationData)
     *
     * @since 2.0.0
     */
    val isBusyModeEnabled: Boolean = true
) : SignatureVerificationData {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 2.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is TraceableSignatureVerificationData) return false
    return data.contentEquals(other.data) &&
        signature.contentEquals(other.signature) &&
        kif == other.kif &&
        kvc == other.kvc &&
        samTraceabilityMode == other.samTraceabilityMode &&
        traceabilityOffset == other.traceabilityOffset &&
        keyDiversifier.contentEquals(other.keyDiversifier) &&
        samRevocationStatusProvider == other.samRevocationStatusProvider &&
        isBusyModeEnabled == other.isBusyModeEnabled
  }

  /** @since 2.0.0 */
  override fun hashCode(): Int {
    var result = data.contentHashCode()
    result = 31 * result + signature.contentHashCode()
    result = 31 * result + kif.hashCode()
    result = 31 * result + kvc.hashCode()
    result = 31 * result + (samTraceabilityMode?.hashCode() ?: 0)
    result = 31 * result + traceabilityOffset.hashCode()
    result = 31 * result + (keyDiversifier?.contentHashCode() ?: 0)
    result = 31 * result + (samRevocationStatusProvider?.hashCode() ?: 0)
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
      "TraceableSignatureVerificationData(" +
          "data=${data.toHexString(HexFormat.UpperCase)}" +
          ", signature=${signature.toHexString(HexFormat.UpperCase)}" +
          ", kif=$kif" +
          ", kvc=$kvc" +
          ", samTraceabilityMode=$samTraceabilityMode" +
          ", traceabilityOffset=$traceabilityOffset" +
          ", keyDiversifier=${keyDiversifier?.toHexString(HexFormat.UpperCase)}" +
          ", samRevocationStatusProvider=$samRevocationStatusProvider" +
          ", isBusyModeEnabled=$isBusyModeEnabled)"
}
