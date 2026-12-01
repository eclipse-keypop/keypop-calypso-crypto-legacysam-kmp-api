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

/**
 * The validity window is carried by six [Int] members rather than a date type: no common Kotlin
 * date exists, and the specification states the three components of each bound separately so that
 * every binding can express them without a date library.
 */
internal class LegacyCardCertificateComputationDataTest {

  private fun data(aid: ByteArray) =
      LegacyCardCertificateComputationData(
          cardPublicKey = ByteArray(64) { it.toByte() },
          startYear = 2026,
          startMonth = 1,
          startDay = 1,
          endYear = 2031,
          endMonth = 12,
          endDay = 31,
          cardAid = aid,
          cardSerialNumber = byteArrayOf(1, 2, 3, 4),
          cardStartupInfo = byteArrayOf(5, 6, 7))

  @Test
  fun carriesEachBoundAsThreeIntegers() {
    val subject = data(byteArrayOf(0x0A))
    assertEquals(
        listOf(2026, 1, 1), listOf(subject.startYear, subject.startMonth, subject.startDay))
    assertEquals(listOf(2031, 12, 31), listOf(subject.endYear, subject.endMonth, subject.endDay))
  }

  @Test
  fun comparesTheContentOfEveryArray() {
    assertEquals(data(byteArrayOf(1, 2)), data(byteArrayOf(1, 2)))
    assertEquals(data(byteArrayOf(1, 2)).hashCode(), data(byteArrayOf(1, 2)).hashCode())
    assertNotEquals(data(byteArrayOf(1, 2)), data(byteArrayOf(1, 3)))
  }
}
