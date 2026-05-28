# FordaQuiz - Android Mobile Quiz App

A mobile quiz application for students to review lessons and test their knowledge.
Developed in Android Studio with Java + SQLite.

---

## Features Implemented

| Feature | Status |
|---|---|
| User Registration & Login | ✅ |
| Multiple Choice Quizzes | ✅ |
| Randomized Questions (ORDER BY RANDOM()) | ✅ |
| Countdown Timer per Question | ✅ |
| Instant Feedback (correct/incorrect) | ✅ |
| Instant Score Display | ✅ |
| Quiz History / Performance Tracking | ✅ |
| Offline Mode (SQLite only, no internet) | ✅ |
| Subject-based Quiz Browsing | ✅ |
| Session Management (Stay Logged In) | ✅ |

---

## Project Structure

```
FordaQuiz/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/fordaquiz/app/
│       │   ├── activities/
│       │   │   ├── SplashActivity.java       ← Launch screen
│       │   │   ├── LoginActivity.java        ← Login form
│       │   │   ├── RegisterActivity.java     ← Register form
│       │   │   ├── MainActivity.java         ← Home dashboard
│       │   │   ├── QuizListActivity.java     ← Browse quizzes
│       │   │   ├── QuizActivity.java         ← Active quiz (timer + feedback)
│       │   │   ├── ResultActivity.java       ← Score screen
│       │   │   └── HistoryActivity.java      ← Past results
│       │   ├── adapters/
│       │   │   ├── SubjectAdapter.java
│       │   │   ├── QuizListAdapter.java
│       │   │   └── HistoryAdapter.java
│       │   ├── database/
│       │   │   ├── DatabaseHelper.java       ← SQLite (tables + seed data)
│       │   │   └── SessionManager.java       ← SharedPreferences login session
│       │   └── models/
│       │       ├── User.java
│       │       ├── Quiz.java
│       │       ├── Question.java
│       │       └── QuizResult.java
│       └── res/
│           ├── layout/          ← All XML layouts
│           ├── values/          ← colors, strings, themes, dimens
│           └── menu/            ← navigation menus
├── build.gradle
├── settings.gradle
└── gradle.properties
```

---

## How to Open in Android Studio

### Method 1: Open Existing Project (Recommended)
1. Open **Android Studio**
2. Click **"Open"** (or File → Open)
3. Navigate to the `FordaQuiz` folder
4. Click **OK**
5. Wait for Gradle sync to complete (~1-2 minutes)
6. Click **Run ▶** or press `Shift+F10`

### Method 2: Import Project
1. File → **New → Import Project**
2. Select the `FordaQuiz` folder
3. Choose "Import project (Gradle, Eclipse ADT, etc.)"

---

## Requirements

- Android Studio **Flamingo** or newer (2022.2+)
- JDK 8 or newer
- Android SDK API 24+ (Android 7.0)
- Target: API 34 (Android 14)
- No internet connection needed (100% offline with SQLite)

---

## Default Sample Data (Pre-loaded)

The app seeds 4 quizzes automatically on first launch:

| Quiz | Subject | Questions |
|---|---|---|
| Basic Mathematics | Math | 10 |
| Philippine History | History | 10 |
| General Science | Science | 10 |
| English Grammar | English | 10 |

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| UI | Android Views + Material Components |
| Database | SQLite (via SQLiteOpenHelper) |
| Session | SharedPreferences |
| Architecture | Activity-based MVC |

---

## Database Schema

**users** — id, full_name, email, password  
**quizzes** — id, title, subject, description, time_limit  
**questions** — id, quiz_id, question_text, type, option_a/b/c/d, correct_answer  
**results** — id, user_id, quiz_id, score, total, date, duration  

---

## Troubleshooting

**Gradle sync fails?**
- File → Invalidate Caches → Restart
- Check internet connection for dependency download

**"Cannot resolve symbol" errors?**
- Build → Clean Project, then Build → Rebuild Project

**App crashes on launch?**
- Check that `compileSdk 34` and `minSdk 24` are set in app/build.gradle
- Make sure all dependencies are downloaded
