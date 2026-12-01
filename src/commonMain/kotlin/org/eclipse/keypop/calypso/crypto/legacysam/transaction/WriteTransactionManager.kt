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

import org.eclipse.keypop.calypso.crypto.legacysam.CounterIncrementAccess

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Write Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_WriteTransactionManager)
 *
 * @since 2.0.0
 */
public interface WriteTransactionManager<T : WriteTransactionManager<T>> : TransactionManager {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Write Counter
   * Ceiling](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_WriteTransactionManager_prepareWriteCounterCeiling)
   *
   * @since 2.0.0
   */
  public fun prepareWriteCounterCeiling(counterNumber: Int, ceilingValue: Int): T

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Write Counter
   * Configuration](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_WriteTransactionManager_prepareWriteCounterConfiguration)
   *
   * @since 2.0.0
   */
  public fun prepareWriteCounterConfiguration(
      counterNumber: Int,
      ceilingValue: Int,
      counterIncrementAccess: CounterIncrementAccess
  ): T
}
