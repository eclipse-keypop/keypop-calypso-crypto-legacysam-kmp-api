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

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, System Key
 * Type](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SystemKeyType)
 *
 * @since 2.0.0
 */
public enum class SystemKeyType {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, System Key Type, row
   * `PERSONALIZATION`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SystemKeyType)
   *
   * @since 2.0.0
   */
  PERSONALIZATION,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, System Key Type, row
   * `KEY_MANAGEMENT`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SystemKeyType)
   *
   * @since 2.0.0
   */
  KEY_MANAGEMENT,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, System Key Type, row
   * `RELOADING`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SystemKeyType)
   *
   * @since 2.0.0
   */
  RELOADING,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, System Key Type, row
   * `AUTHENTICATION`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_SystemKeyType)
   *
   * @since 2.0.0
   */
  AUTHENTICATION
}
