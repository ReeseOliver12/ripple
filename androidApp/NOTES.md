# Android data and logic: notes

## Not built, not tested

The app was written on a computer without Java or the Android SDK. **It has never been compiled, and no Kotlin test has been run.** Expect some compile errors on the first build.

Run this first:

```
./gradlew :androidApp:assembleDebug :androidApp:testDebugUnitTest
./gradlew :androidApp:assembleRelease
```

The login server in `backend/` is separate. Its 12 tests were run and pass on Node 24, but only with made-up Google tokens. It has not been tried with a real Google account, a real phone or a real host.

What was checked in the app without a build:
- Every SQL statement in the `.sq` files was accepted by SQLite 3 (through Python, not SQLDelight).
- The version 1 schema plus `1.sqm` gives the same tables as a new install.
- A script compared `com.example.ripple` imports, query argument counts and Koin argument counts with the code.

What needs a real phone, because no unit test covers it:
- SQLCipher, the Keystore key and DataStore
- Permission dialogs on Android 11, 12, 13 and 17
- Notifications with the app closed, and tapping one
- Google sign-in with the login server, which needs the SHA-1 in Google Cloud, a hosted server and the real identity service
- The debug screen

If SQLDelight or the Kotlin serialization plugin fails to load, first try adding both to the root `build.gradle.kts` with `apply false`. They are applied only in `androidApp/build.gradle.kts`, because the root file was off limits.

## Values to add later

| Value | Where |
|---|---|
| Google **web** client ID | Done, in `AppConfig.kt`. Start the server with the same ID in `GOOGLE_CLIENT_ID` |
| Google **Android** client ID | Created in Google Cloud with the SHA-1. Nothing to paste in the code. See below |
| Login server address, `https://...` | `AppConfig(backendUrl = "...")` in `src/release/.../di/ServiceModule.kt` |
| Server signing key | Made with `npm run keygen`. See `backend/README.md` |
| Server public key | Printed by `npm run keygen`. The Security and Desktop teams pin it |
| AI PC's PeerID, 32 hex characters | `AppConfig(aiPeerId = PeerId("..."))` in the same file |
| Real Mesh and Identity adapters | Replace the two `Unavailable...` classes in the same file |
| Real screens | Replace `RippleRoot()` in `src/release/.../RippleRoot.kt` and `src/debug/.../RippleRoot.kt` |

## Testing real Google sign-in

1. Run `./gradlew :androidApp:signingReport` and copy the SHA-1 under `Variant: debug`.
2. In the same Google Cloud project as the web client ID, create an **Android** OAuth client with package name `com.example.ripple` and that SHA-1.
3. If the consent screen is in testing mode, add your Google account as a test user.
4. Set `USE_REAL_GOOGLE_SIGN_IN` to `true` in `src/debug/.../di/ServiceModule.kt` and run on a phone or emulator with Google Play and a Google account.
5. If it fails, search Logcat for `RippleSignIn`.

Each computer has its own debug SHA-1, so each one needs its own Android client. The release signing key needs one too. The certificate stays simulated in debug.

Until the real Identity adapter exists, a release build stops at sign-in and shows "unavailable", even with the server running. The keys and proofs that the server checks come from the Security team's code.

## Trying it in debug

The debug build opens a plain test screen. No backend or client ID is needed. Everything outside the phone is simulated.

1. Tap sign in, choose a name and allow the permissions. Mesh starts only when all but notifications are allowed.
2. **Nearby** shows Alice (direct), Bob (2 hops) and Dave (out of range). After 5 seconds Carol sends a message request.
3. Anyone in range answers your messages and sends a read receipt. The AI answers too.
4. Messages to Dave stay pending, then become `EXPIRED` after 10 minutes.

The fake identity does not encrypt anything. Use made-up data only.

## For the screens (Person 2)

- Each screen has a `UiState`, an action type and a `ViewModel` in `ui/<feature>/`. Send actions to `onAction`.
- `di/ViewModelModule.kt` lists which ViewModels need an ID, and in which order.
- Chat and AI screens must send `ScreenShown` on resume and `ScreenHidden` on pause. Read receipts and notifications depend on it.
- Send `PermissionsAction.Refresh` after each permission dialog.
- `HomeUiState.openConversationId` is set when a notification is tapped.
- `BatteryOptimization` has the check and the settings link for the battery exemption.
- The camera screen sends each scanned text as `ScannerAction.CodeScanned`. Draw `ProfileUiState.qrText` as the QR code.

## Library versions

Looked up on Maven Central and Google Maven, for Kotlin 2.5.0, AGP 9.3.3, compileSdk 37.1 and minSdk 24.

| Library | Version | Checked |
|---|---|---|
| SQLDelight | 2.4.1 | Supports AGP's built-in Kotlin since 2.3.2. Built by its authors with AGP 9.4.1 and Kotlin 2.3.10 |
| SQLCipher | 4.22.0 | Needs compileSdk 36, minSdk 23 |
| Koin | 4.2.2 | Built with Kotlin 2.3.20 |
| kotlinx.serialization | 1.13.0 | Built with Kotlin 2.4.10 |
| DataStore | 1.3.0 | Needs minSdk 24 |
| Credential Manager | 1.6.0 | Needs compileSdk 35 |
| googleid | 1.2.1 | Needs minSdk 24 |
| core-ktx | 1.19.1 | Needs AGP 9.1 and compileSdk 37 |
| androidx.sqlite | 2.7.1 | The version SQLDelight uses |

None of these authors state support for Kotlin 2.5.0 by name. They were built with older Kotlin versions, which newer compilers can normally read.

## Choices where the spec was unclear

**Sending**
- Payloads are JSON with a version field `v`. Unknown versions are rejected.
- A handshake is tried up to 3 times, 15 seconds apart, while the peer is in range. After that it waits for the peer to return.
- After `QueueFull` we try again in 30 seconds.
- If Mesh never reports a result within 15 minutes, a sent message becomes `UNCONFIRMED` and an unsent one `EXPIRED`.
- The 24 hours count from sending, or from the last manual retry.
- Group updates and leave requests have no 24-hour limit, so a member who was away still gets them.
- `CANCELLED` from Mesh for a message we did not delete is treated as `EXPIRED`.
- Read receipts and names are saved and resent like messages, but dropped after 24 hours.

**Receiving**
- Deleted messages keep an empty row, so a resend cannot bring them back.
- `READ` for a message that was not sent to that person is accepted but changes nothing.
- A `sortKey` more than 1,000,000 above the newest one is lowered.
- `received_envelope` rows are deleted after 7 days.

**Contacts**
- `contact` has a third request state, `NONE`, for people we have seen but who are not contacts.
- `contact` keeps the person's own name and the user's nickname separately. The nickname is shown first.
- Writing to someone accepts them. Reading a request sends no read receipt.
- The QR code holds `ripple:` and the PeerID. A bare PeerID also works.

**Groups**
- A group has at most 50 members. Names have at most 50 characters.
- A member who leaves while the admin is changing sends the request to the new admin too.
- If the admin leaves and a member has not received that update, the member refuses the new admin's updates until it arrives.
- Messages still waiting for a removed member are dropped.

**Login server**
- It is in `androidApp/backend/` because no team in the root `AGENTS.md` owns it. It can move to its own folder later.
- The certificate field sizes and the proof layout are our choice. The Security team must agree. See `backend/README.md`.
- The user ID in a certificate is random, so other people never see the Google account ID.

**Wipe**
- The database rows are deleted and overwritten with zeros, but the empty encrypted file and its key stay. Deleting the open file would break screens that are still using it.

**Other**
- `profile` and `contact` got new columns in schema version 2, so there is a real migration to test.
- Mesh starts only while the app is open, because Android limits starting a foreground service from the background.
- The mesh team must declare its own service and any extra radio permissions in its manifest.
