# BloodDonation App (CS02310 - Mobile Application Development)

An Android blood donation management application that connects blood donors with recipients, supporting full CRUD operations, user authentication, and real-time updates.

## Team Members
| Name | SAP ID |
|------|--------|
| Aftab Ali | 70145317 |
| Moazzam Wasim | 70144937|

## Main Features
- Animated Splash Screen with custom app icon
- User Registration, Login, and Logout (Firebase Authentication)
- Home screen with Bottom Navigation and multiple Fragments
- Add, View, Edit, and Delete Donor Records (Full CRUD with AlertDialog confirmation)
- Search/filter donors and save user preferences via SharedPreferences

## Lab Coverage (Lab 1 – Lab 12)
- **Lab 1 & 2 (Java OOP):** Model classes (`Donor.java`), ArrayList, try-catch handling
- **Lab 3 (UI & Basics):** XML layouts, `findViewById`, `setOnClickListener`, Toast messages
- **Lab 4 (Images, Intents & Lifecycle):** `ImageView`, Intent navigation, wave background (`wave_bg.xml`), `onResume()`
- **Lab 5 (Splash, Icon & Auth UI):** `SplashActivity`, custom `ic_launcher`, `AuthActivity` with validation
- **Lab 6 (Bottom Nav & Fragments):** `BottomNavigationView` with `HomeFragment`, `DonorsFragment`, `RequestsFragment`, `ProfileFragment`
- **Lab 7 (RecyclerView & ScrollView):** `DonorAdapter` with `CardView` items and `ScrollView` on forms
- **Lab 8 (Intent Data & SharedPreferences):** Passing donor details via Intents, saving session/settings
- **Lab 9 (Firebase Realtime DB):** Connected via `google-services.json`, `FirebaseHelper.java`
- **Lab 10 (Firebase Firestore):** Saving/reading data with real-time updates
- **Lab 11 (Firebase Authentication):** Email/password auth, auth-state check, logout
- **Lab 12 (Firestore CRUD):** Full CRUD with confirmation `AlertDialog` and filtering

## Tools & Technologies
- **IDE:** Android Studio
- **Language:** Java
- **Database & Auth:** Firebase Firestore, Firebase Realtime Database, Firebase Auth, SQLite (`DatabaseHelper`)
- **Version Control:** Git & GitHub

## How to Run
1. Clone this repository: `git clone https://github.com/70145317-aftab/CS02310-BloodDonation-7W.git`
2. Open the project in Android Studio.
3. Let Gradle sync complete.
4. Connect an emulator or physical Android device and click **Run**.
