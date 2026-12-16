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

import kotlin.jvm.JvmOverloads
import org.eclipse.keypop.reader.TerminalApiException

/**
 * [Normative definition -- Terminal Calypso Crypto Legacy SAM API 2.0, Inconsistent
 * Data](https://docs.terminal-api.calypsonet.org/calypso-crypto-legacysam/latest-2.0/#type_InconsistentData)
 *
 * @since 2.0.0
 */
public open class InconsistentDataException
@JvmOverloads
constructor(message: String, cause: Throwable? = null) : TerminalApiException(message, cause)
