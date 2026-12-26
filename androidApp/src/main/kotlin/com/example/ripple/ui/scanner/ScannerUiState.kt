package com.example.ripple.ui.scanner

import com.example.ripple.model.PeerId

enum class ScanResult { VERIFIED, CONTACT_ADDED, MISMATCH, OWN_CODE, NOT_A_RIPPLE_CODE }

/** The camera screen passes each scanned text in and shows the result. */
data class ScannerUiState(
    /** The person being verified, or null to add whoever is scanned. */
    val expectedPeerId: PeerId? = null,
    val expectedName: String = "",
    val result: ScanResult? = null,
    val scannedPeerId: PeerId? = null,
)

sealed interface ScannerAction {
    data class CodeScanned(val text: String) : ScannerAction
    data object ScanAgain : ScannerAction
}
