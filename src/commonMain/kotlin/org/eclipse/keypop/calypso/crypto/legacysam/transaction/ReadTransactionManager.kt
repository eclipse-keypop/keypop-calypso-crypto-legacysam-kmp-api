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

import org.eclipse.keypop.calypso.crypto.legacysam.SystemKeyType

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Read Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_ReadTransactionManager)
 *
 * @since 2.0.0
 */
public interface ReadTransactionManager<T : ReadTransactionManager<T>> : TransactionManager {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read SAM
   * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_ReadTransactionManager_prepareReadSamParameters)
   *
   * @since 2.0.0
   */
  public fun prepareReadSamParameters(): T

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read System Key
   * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_ReadTransactionManager_prepareReadSystemKeyParameters)
   *
   * @since 2.0.0
   */
  public fun prepareReadSystemKeyParameters(systemKeyType: SystemKeyType): T

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read Work Key
   * Parameters By Record
   * Number](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_ReadTransactionManager_prepareReadWorkKeyParametersByRecordNumber)
   *
   * @since 2.0.0
   */
  public fun prepareReadWorkKeyParametersByRecordNumber(recordNumber: Int): T

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read Work Key
   * Parameters By KIF
   * KVC](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_ReadTransactionManager_prepareReadWorkKeyParametersByKifKvc)
   *
   * @since 2.0.0
   */
  public fun prepareReadWorkKeyParametersByKifKvc(kif: Byte, kvc: Byte): T

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read Counter
   * Status](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_ReadTransactionManager_prepareReadCounterStatus)
   *
   * @since 2.0.0
   */
  public fun prepareReadCounterStatus(counterNumber: Int): T

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Read All Counters
   * Status](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_ReadTransactionManager_prepareReadAllCountersStatus)
   *
   * @since 2.0.0
   */
  public fun prepareReadAllCountersStatus(): T
}
