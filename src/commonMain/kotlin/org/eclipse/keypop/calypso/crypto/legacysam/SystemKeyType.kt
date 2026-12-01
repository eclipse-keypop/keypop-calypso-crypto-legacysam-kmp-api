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
  /** @since 2.0.0 */
  PERSONALIZATION,
  /** @since 2.0.0 */
  KEY_MANAGEMENT,
  /** @since 2.0.0 */
  RELOADING,
  /** @since 2.0.0 */
  AUTHENTICATION
}
