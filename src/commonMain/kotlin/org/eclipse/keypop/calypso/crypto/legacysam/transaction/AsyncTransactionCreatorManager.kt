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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Async Transaction Creator
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_AsyncTransactionCreatorManager)
 *
 * @since 2.0.0
 */
public interface AsyncTransactionCreatorManager :
    WriteTransactionManager<AsyncTransactionCreatorManager> {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Export
   * Commands](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_AsyncTransactionCreatorManager_exportCommands)
   *
   * @since 2.0.0
   */
  public fun exportCommands(): String
}
