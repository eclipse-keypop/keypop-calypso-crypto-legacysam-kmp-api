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

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * The default values are normative: the specification states them in the Default column of the
 * type, and a caller that omits them relies on them. The equality is declared by hand because of
 * the two [ByteArray] members.
 */
internal class TraceableSignatureComputationDataTest {

  private fun data(payload: ByteArray) =
      TraceableSignatureComputationData(data = payload, kif = 1, kvc = 2)

  @Test
  fun appliesTheDefaultsOfTheSpecification() {
    val subject = data(byteArrayOf(1, 2))
    assertEquals(8, subject.signatureSize)
    assertNull(subject.keyDiversifier)
    assertNull(subject.samTraceabilityMode)
    assertEquals(0, subject.traceabilityOffset)
    assertTrue(subject.isBusyModeEnabled)
  }

  @Test
  fun comparesTheContentOfTheData() {
    assertEquals(data(byteArrayOf(1, 2)), data(byteArrayOf(1, 2)))
    assertEquals(data(byteArrayOf(1, 2)).hashCode(), data(byteArrayOf(1, 2)).hashCode())
    assertNotEquals(data(byteArrayOf(1, 2)), data(byteArrayOf(1, 3)))
  }

  @Test
  fun printsTheDataInHexadecimal() {
    assertTrue(data(byteArrayOf(0x0A, 0x0B)).toString().contains("data=0A0B"))
  }
}
