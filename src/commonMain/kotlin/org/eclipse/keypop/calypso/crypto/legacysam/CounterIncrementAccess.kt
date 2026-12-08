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
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Counter Increment
 * Access](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_CounterIncrementAccess)
 *
 * @since 2.0.0
 */
public enum class CounterIncrementAccess {
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Counter Increment Access,
   * row
   * `FREE_COUNTING_ENABLED`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_CounterIncrementAccess)
   *
   * @since 2.0.0
   */
  FREE_COUNTING_ENABLED,
  /**
   * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Counter Increment Access,
   * row
   * `FREE_COUNTING_DISABLED`](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_CounterIncrementAccess)
   *
   * @since 2.0.0
   */
  FREE_COUNTING_DISABLED
}
