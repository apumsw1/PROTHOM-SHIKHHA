# প্রথম শিক্ষা — PROTHOM SHIKKHA

**Tagline:** শিখি • খেলি • জানি

An offline-first, ad-free, child-safe interactive Android educational book application for children aged **2–8 years**, built natively in **Kotlin + Jetpack Compose + Material 3**.

## Key Implemented Features

1. **Brand Identity & Adaptive Launcher Icon**
   - Custom open rainbow book illustration featuring Bengali letters `ক, খ, গ` (`res/drawable/img_app_logo.jpg`), adaptive icon (`res/mipmap-anydpi-v26/`), and density PNGs.
2. **Splash & Welcome Flow**
   - Animated Splash (`ক, খ, গ` floating gently, zero auto-audio) transitioning to Welcome with Language (`বাংলা`, `English`, `বাংলা + English`) and Age Group (`2–3`, `4–5`, `6–8`) selection.
3. **14-Section Home Dashboard & Digital Book Library**
   - Offline illustrated book catalog with chapter navigation, bookmarks, continue-reading progress, and download status.
4. **3D Page-Turning Book Reader & Two-Mode Voice System**
   - **Mode A (Individual Touch-to-Speak):** Tapping any letter, word, sentence, or poem line speaks only that item.
   - **Mode B (Full-Page Narration):** Dedicated bottom-corner narration button reads all readable `LearningElement`s on the current page in `readingOrder`, skipping decorative metadata, with Play, Pause, Resume, Replay, and Stop controls.
   - **Bounded LRU Preloader:** `PagePreloadManager` prepares current and next page audio/content without loading entire books into RAM.
5. **Complete Educational Modules**
   - **Bengali Alphabet:** 11 vowels, 35 consonants, 4 additional signs (`ৎ, ং, ঃ, ঁ`), 10 vowel signs, and 12 phonetic combos/conjuncts.
   - **English Alphabet:** Complete A–Z with cultural examples, English audio, and Bengali explanations.
   - **Numbers 1–100 & Basic Math:** Complete `১–১০০` / `1–100` with visual object counting + age-adaptive addition, subtraction, comparison, and sequences.
   - **Colors, Shapes & World Explorer:** Colors, shapes, fruits, flowers, vegetables, animals, birds, insects, vehicles, household objects, body parts, and nature/weather.
   - **Cultural Stories & Poems:** Child-friendly adaptations from Ramayana, Mahabharata, Bhagavad Gita, Vedas & Upanishads, Puranas, Moral Stories, and Bengali/English poems with line-by-line audio.
   - **12 Playable Offline Games + Age-Adaptive Quiz Engine + Animated Video Theater.**
6. **Parent Mode & Offline Download Manager**
   - PIN-protected (`1234` default) settings for age, language, voice rate/profile, animation toggle, screen-time reminder, offline content pack downloads (pause/resume/cancel/verify/delete), progress reset, and privacy summary.

## Build & Test Instructions

- Build debug APK: `gradle assembleDebug`
- Run unit & Robolectric tests: `gradle :app:testDebugUnitTest`

## Architecture

- **UI:** Jetpack Compose + Material 3 (`com.example.ui.*`)
- **State:** `AppViewModel` (`AndroidViewModel` + `StateFlow`)
- **Persistence:** Room Database (`AppDatabase` with 7 entities + KSP)
- **Voice & Preload:** `VoiceEngine` (Android `TextToSpeech` + `AudioFocusRequest`) & `PagePreloadManager`
- **Offline Packs:** `ContentDownloadManager` with atomic `.part` -> `.pak` commit and SHA-256 verification.