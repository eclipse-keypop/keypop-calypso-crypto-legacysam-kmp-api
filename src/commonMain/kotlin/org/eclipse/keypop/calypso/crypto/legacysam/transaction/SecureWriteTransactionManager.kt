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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Secure Write Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SecureWriteTransactionManager)
 *
 * @since 2.0.0
 */
public interface SecureWriteTransactionManager :
    WriteTransactionManager<SecureWriteTransactionManager> {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Plain Write
   * Lock](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_preparePlainWriteLock)
   *
   * @since 2.0.0
   */
  public fun preparePlainWriteLock(
      lockIndex: Byte,
      lockParameters: Byte,
      lockValue: ByteArray
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Transfer
   * Lock](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareTransferLock)
   *
   * @since 2.0.0
   */
  public fun prepareTransferLock(
      lockIndex: Byte,
      lockParameters: Byte
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Transfer Lock
   * Diversified](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareTransferLockDiversified)
   *
   * @since 2.0.0
   */
  public fun prepareTransferLockDiversified(
      lockIndex: Byte,
      lockParameters: Byte
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Transfer System
   * Key](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareTransferSystemKey)
   *
   * @since 2.0.0
   */
  public fun prepareTransferSystemKey(
      systemKeyType: SystemKeyType,
      kvc: Byte,
      systemKeyParameters: ByteArray
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Transfer System
   * Key
   * Diversified](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareTransferSystemKeyDiversified)
   *
   * @since 2.0.0
   */
  public fun prepareTransferSystemKeyDiversified(
      systemKeyType: SystemKeyType,
      kvc: Byte,
      systemKeyParameters: ByteArray
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Transfer Work
   * Key](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareTransferWorkKey)
   *
   * @since 2.0.0
   */
  public fun prepareTransferWorkKey(
      kif: Byte,
      kvc: Byte,
      workKeyParameters: ByteArray,
      targetRecordNumber: Int
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Transfer Work Key
   * Diversified](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareTransferWorkKeyDiversified)
   *
   * @since 2.0.0
   */
  public fun prepareTransferWorkKeyDiversified(
      kif: Byte,
      kvc: Byte,
      workKeyParameters: ByteArray,
      targetRecordNumber: Int
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Transfer Work Key
   * Diversified With Specific
   * Diversifier](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareTransferWorkKeyDiversifiedWithSpecificDiversifier)
   *
   * @since 2.0.0
   */
  public fun prepareTransferWorkKeyDiversifiedWithSpecificDiversifier(
      kif: Byte,
      kvc: Byte,
      workKeyParameters: ByteArray,
      targetRecordNumber: Int,
      diversifier: ByteArray
  ): SecureWriteTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Prepare Write SAM
   * Parameters](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#op_SecureWriteTransactionManager_prepareWriteSamParameters)
   *
   * @since 2.0.0
   */
  public fun prepareWriteSamParameters(parameters: ByteArray): SecureWriteTransactionManager
}
