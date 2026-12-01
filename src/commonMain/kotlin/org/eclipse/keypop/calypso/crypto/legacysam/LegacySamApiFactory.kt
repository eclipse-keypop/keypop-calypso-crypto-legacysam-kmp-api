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
package org.eclipse.keypop.calypso.crypto.legacysam

import org.eclipse.keypop.calypso.card.transaction.spi.SymmetricCryptoCardTransactionManagerFactory
import org.eclipse.keypop.calypso.crypto.legacysam.sam.LegacySam
import org.eclipse.keypop.calypso.crypto.legacysam.sam.LegacySamSelectionExtension
import org.eclipse.keypop.calypso.crypto.legacysam.transaction.AsyncTransactionCreatorManager
import org.eclipse.keypop.calypso.crypto.legacysam.transaction.AsyncTransactionExecutorManager
import org.eclipse.keypop.calypso.crypto.legacysam.transaction.FreeTransactionManager
import org.eclipse.keypop.calypso.crypto.legacysam.transaction.LegacySamSecuritySettings
import org.eclipse.keypop.calypso.crypto.legacysam.transaction.SecureWriteTransactionManager
import org.eclipse.keypop.reader.CardReader

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Legacy SAM API
 * Factory](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_LegacySamApiFactory)
 *
 * @since 2.0.0
 */
public interface LegacySamApiFactory {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Create Async Transaction
   * Creator
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamApiFactory_createAsyncTransactionCreatorManager)
   *
   * @since 2.0.0
   */
  public fun createAsyncTransactionCreatorManager(
      targetSamContext: String,
      securitySettings: LegacySamSecuritySettings
  ): AsyncTransactionCreatorManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Create Async Transaction
   * Executor
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamApiFactory_createAsyncTransactionExecutorManager)
   *
   * @since 2.0.0
   */
  public fun createAsyncTransactionExecutorManager(
      samReader: CardReader,
      sam: LegacySam,
      samCommands: String
  ): AsyncTransactionExecutorManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Create Free Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamApiFactory_createFreeTransactionManager)
   *
   * @since 2.0.0
   */
  public fun createFreeTransactionManager(
      samReader: CardReader,
      sam: LegacySam
  ): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Create Legacy SAM
   * Selection
   * Extension](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamApiFactory_createLegacySamSelectionExtension)
   *
   * @since 2.0.0
   */
  public fun createLegacySamSelectionExtension(): LegacySamSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Create Secure Write
   * Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamApiFactory_createSecureWriteTransactionManager)
   *
   * @since 2.0.0
   */
  public fun createSecureWriteTransactionManager(
      samReader: CardReader,
      sam: LegacySam,
      securitySettings: LegacySamSecuritySettings
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Create Symmetric Crypto
   * Card Transaction Manager
   * Factory](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_LegacySamApiFactory_createSymmetricCryptoCardTransactionManagerFactory)
   *
   * @since 2.0.0
   */
  public fun createSymmetricCryptoCardTransactionManagerFactory(
      samReader: CardReader,
      sam: LegacySam
  ): SymmetricCryptoCardTransactionManagerFactory
}
