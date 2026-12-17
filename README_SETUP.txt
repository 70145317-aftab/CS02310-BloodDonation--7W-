BLOOD DONATION MAD PROJECT - 5 ACTIVITIES
Team:
1. Aftab Ali - 70145317
2. Moazzam Wasim - 70144937

IMPORTANT FIREBASE SETUP:
This project contains Firebase Authentication, Firestore profile storage and Realtime Database activity-log integration.
A Firebase project belongs to your team. You must create it in Firebase Console and download YOUR OWN google-services.json.
Place google-services.json inside the app/ folder (same level as app/build.gradle). The Google Services Gradle plugin is applied automatically when that file exists.
In Firebase Console:
1. Add Android app package: com.example.blooddonation
2. Download google-services.json into app/
3. Enable Authentication > Email/Password
4. Create Firestore Database
5. Create Realtime Database
6. For class demo, configure suitable Firebase security rules; do not leave production databases public.
Then Sync Gradle and run.

LOCAL FEATURES WORK WITHOUT FIREBASE:
Donor Create/Read/Update/Delete uses SQLite.
Blood requests are stored in SQLite.
Firebase Login/Signup and cloud profile/log operations require the team's Firebase config.

5 Activities:
SplashActivity, AuthActivity, MainActivity, DonorFormActivity, DonorDetailsActivity.
Fragments:
HomeFragment, DonorsFragment, RequestsFragment, ProfileFragment.
Core concepts: OOP model, constructors, getters, SQLite CRUD, RecyclerView adapter/ViewHolder, fragments, BottomNavigationView, Intent extras, SharedPreferences, Toast, AlertDialog, validation, Firebase Auth/Firestore/Realtime Database, lifecycle onResume.

NOTE:
The app scaffold is prepared to match the project brief, but Firebase cannot be activated until you add your own google-services.json and enable the listed Firebase products. Use your own team work and understand each class for viva.
