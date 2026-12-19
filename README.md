# NutriSense AI – Your Intelligent Nutrition Companion

**Assignment No. 3: Understanding and Applying UX/UI in AI-Based Android Apps**

NutriSense AI is a feature-rich, native Android application designed to help users maintain healthier eating habits through intelligent meal recommendations, food journaling, voice-assisted AI interaction, and a personalized wellness dashboard.

---

## 🚀 Key Features

1. **Welcome & Onboarding**: Engaging welcome experience introducing app benefits.
2. **Personalization Setup**: Configures dietary preferences, food categories, activity level, wellness goals, and dislikes (stored locally via `SharedPreferences`).
3. **Main Nutrition Dashboard**: Personalized greeting, daily calorie progress, water intake tracker (`+ Add Glass`), daily wellness tip, and quick suggestion shortcut.
4. **Smart Meal Recommendations**: Curated dishes featuring both international and Pakistani favorites (roti, daal, rice, chicken karahi, chana chaat) with nutritional info, prep time, ingredients, and AI reasoning. Supports like/dismiss preference adaptation.
5. **Food Journal**: RecyclerView-based meal log with FloatingActionButton, category selection, calorie tracking, search, and delete capabilities.
6. **Intelligent Nutrition Assistant**: Conversational chat interface with suggested questions, local intelligent recommendation engine, and Android speech recognition (`RecognizerIntent`) voice input.
7. **Weekly Wellness Overview**: Weekly goal adherence summary, average daily nutrition trends, and hydration history.
8. **Profile & Settings**: View profile details, dark theme toggle (`SwitchMaterial`), and preference reset functionality.
9. **Navigation Drawer**: Professional Material navigation drawer coupled with a `MaterialToolbar`.

---

## 🎨 Color Palette & Design
- Primary Green: `#059669`
- Secondary Green: `#34D399`
- Cream Background: `#F8FAF5`
- Accent Orange: `#F59E0B`
- Main Text: `#17352B`
- Dark Background: `#101C18`
- Dark Surface: `#1B2D25`

---

## 🛠️ Technical Stack
* **Language:** Native Java (`.java`)
* **UI Framework:** XML Layouts & Material Design 3 Components (`com.google.android.material`)
* **Architecture:** Activities, Fragments, RecyclerView, Custom Adapters
* **Persistence:** SharedPreferences
* **Intelligent Features:** Local rule-based recommendation & conversational assistant engine, Android Speech Recognition API

---

## 📦 Build & Execution Instructions

1. Open **Android Studio** (Koala / Jellyfish / 2026 or later).
2. Select **File > Open** and choose the `UIAnnas` project root directory.
3. Allow Gradle to sync dependencies.
4. Connect an Android emulator or physical device (API 24+).
5. Click the **Run** (`▶`) button in Android Studio to build and deploy `app:assembleDebug`.
