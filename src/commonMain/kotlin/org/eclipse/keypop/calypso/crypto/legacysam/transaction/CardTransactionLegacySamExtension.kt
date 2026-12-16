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

import org.eclipse.keypop.calypso.card.transaction.spi.CardTransactionCryptoExtension
import org.eclipse.keypop.reader.TerminalApiException

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Card Transaction Legacy SAM
 * Extension](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_CardTransactionLegacySamExtension)
 *
 * @since 2.0.0
 */
public interface CardTransactionLegacySamExtension : CardTransactionCryptoExtension {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Compute
   * Signature](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_CardTransactionLegacySamExtension_prepareComputeSignature)
   *
   * @since 2.0.0
   */
  public fun prepareComputeSignature(
      commandId: Int,
      data: SignatureComputationData
  ): CardTransactionLegacySamExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Verify
   * Signature](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_CardTransactionLegacySamExtension_prepareVerifySignature)
   *
   * @throws SamRevokedException
   * @since 2.0.0
   */
  @Throws(TerminalApiException::class)
  public fun prepareVerifySignature(
      commandId: Int,
      data: SignatureVerificationData
  ): CardTransactionLegacySamExtension
}
