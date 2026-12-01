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

/**
 * [SignatureComputationData] and [SignatureVerificationData] are sealed: the specification declares
 * exactly two permitted implementations of each. These two `when` expressions carry no `else`
 * branch, so they compile only while that remains true -- a third implementation would break this
 * file, which is the point.
 */
internal class SealedSignatureDataTest {

  private fun describe(data: SignatureComputationData): String =
      when (data) {
        is BasicSignatureComputationData -> "basic"
        is TraceableSignatureComputationData -> "traceable"
      }

  private fun describe(data: SignatureVerificationData): String =
      when (data) {
        is BasicSignatureVerificationData -> "basic"
        is TraceableSignatureVerificationData -> "traceable"
      }

  @Test
  fun computationDataPermitsTheTwoFormsOfTheSpecification() {
    assertEquals(
        "basic", describe(BasicSignatureComputationData(data = byteArrayOf(1), kif = 1, kvc = 2)))
    assertEquals(
        "traceable",
        describe(TraceableSignatureComputationData(data = byteArrayOf(1), kif = 1, kvc = 2)))
  }

  @Test
  fun verificationDataPermitsTheTwoFormsOfTheSpecification() {
    assertEquals(
        "basic",
        describe(
            BasicSignatureVerificationData(
                data = byteArrayOf(1), signature = byteArrayOf(2), kif = 1, kvc = 2)))
    assertEquals(
        "traceable",
        describe(
            TraceableSignatureVerificationData(
                data = byteArrayOf(1), signature = byteArrayOf(2), kif = 1, kvc = 2)))
  }
}
