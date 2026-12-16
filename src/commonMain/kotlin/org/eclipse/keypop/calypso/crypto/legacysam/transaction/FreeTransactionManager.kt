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

import org.eclipse.keypop.calypso.crypto.legacysam.GetDataTag
import org.eclipse.keypop.reader.TerminalApiException

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Free Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_FreeTransactionManager)
 *
 * @since 2.0.0
 */
public interface FreeTransactionManager : ReadTransactionManager<FreeTransactionManager> {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Get
   * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_FreeTransactionManager_prepareGetData)
   *
   * @since 2.0.0
   */
  public fun prepareGetData(tag: GetDataTag): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Generate Card
   * Asymmetric Key
   * Pair](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_FreeTransactionManager_prepareGenerateCardAsymmetricKeyPair)
   *
   * @since 2.0.0
   */
  public fun prepareGenerateCardAsymmetricKeyPair(commandId: Int): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Compute Card
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_FreeTransactionManager_prepareComputeCardCertificate)
   *
   * @since 2.0.0
   */
  public fun prepareComputeCardCertificate(
      commandId: Int,
      data: LegacyCardCertificateComputationData
  ): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Plain Write
   * Lock](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_FreeTransactionManager_preparePlainWriteLock)
   *
   * @since 2.0.0
   */
  public fun preparePlainWriteLock(
      lockIndex: Byte,
      lockParameters: Byte,
      lockValue: ByteArray
  ): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Compute
   * Signature](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_FreeTransactionManager_prepareComputeSignature)
   *
   * @since 2.0.0
   */
  public fun prepareComputeSignature(
      commandId: Int,
      data: SignatureComputationData
  ): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Verify
   * Signature](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_FreeTransactionManager_prepareVerifySignature)
   *
   * @throws SamRevokedException
   * @since 2.0.0
   */
  @Throws(TerminalApiException::class)
  public fun prepareVerifySignature(
      commandId: Int,
      data: SignatureVerificationData
  ): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Export Target SAM Context
   * For Async
   * Transaction](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_FreeTransactionManager_exportTargetSamContextForAsyncTransaction)
   *
   * @since 2.0.0
   */
  public fun exportTargetSamContextForAsyncTransaction(): String
}
