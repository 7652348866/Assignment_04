# Student Counter Application

MAD Assignment 04 - Firebase Cloud Firestore Student Counter Application

Student: Taha Akbar
SAP ID: 70150268
Section: 7(W)
Course: Mobile Application Development (CS02310)

## Objective
This Android application saves student records in Firebase Cloud Firestore.
Every student gets a sequential document ID like Student-01, Student-02 and
Student-03. Saved records can also be viewed inside the app.

## Features
- Student name and section input with validation
- Save student record in the Firestore `students` collection
- Sequential document IDs: Student-01, Student-02, Student-03, ...
- Counter stored in Firestore (`counters/studentCounter`), so the sequence
  continues after closing and reopening the app
- Counter increases only after a successful write (Firestore transaction)
- View all saved students in a RecyclerView list
- Empty list and read failure messages

## Tools / Technologies
- Android Studio
- Java and XML
- Firebase Cloud Firestore

## Setup Steps
1. Clone or download this repository and open it in Android Studio.
2. Create a Firebase project and enable Cloud Firestore.
3. Add an Android app in Firebase with package name `com.example.studentcounter`.
4. Download `google-services.json` from Firebase and place it in the `app/` folder
   of this project. This file is not uploaded to GitHub for security.
5. For development only, Firestore test-mode rules may be used. Test mode is
   not suitable for a production application.
6. Sync Gradle, run the app, save students and open View Students to see records.

## Screenshots
Add running app screenshots here after testing:

- Input screen: `screenshots/input_screen.png`
- Student records screen: `screenshots/records_screen.png`
- Firebase Console students collection: `screenshots/firestore_console.png`
