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

import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * The values of the enumeration, and their order, are part of the contract: a consumer may switch
 * on them, and the specification lists them in this order.
 */
internal class SystemKeyTypeTest {

  @Test
  fun declaresTheValuesOfTheSpecification() {
    assertEquals(
        listOf("PERSONALIZATION", "KEY_MANAGEMENT", "RELOADING", "AUTHENTICATION"),
        SystemKeyType.entries.map { it.name })
  }
}
