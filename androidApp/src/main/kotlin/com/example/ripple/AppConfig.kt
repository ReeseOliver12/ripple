package com.example.ripple

import com.example.ripple.model.PeerId

/** Values that other teams still have to give us. See NOTES.md. */
data class AppConfig(
    /** The web client ID from the Google Cloud console. Blank turns Google sign-in off. */
    val googleServerClientId: String = "",
    /** Where androidApp/backend runs, starting with https://. Blank turns enrollment off. */
    val backendUrl: String = "",
    /** The AI PC's PeerID. Null hides the AI chat's send button. */
    val aiPeerId: PeerId? = null,
)
