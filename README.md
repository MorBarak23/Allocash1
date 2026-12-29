# Allocash - Family Budget App for Android

Allocash is an Android app for managing personal and family budgets. Family members share the same budgets, and the dashboard updates in real time when one of them adds an expense.

Written in Kotlin with Firebase as the backend.

---

## Features

### Dashboard

- **Monthly overview:** Balance, total income, total expenses and savings rate for the current month.
- **Savings goal:** Set a monthly goal and see whether you are on track.
- **Hidden balance:** One tap hides the balance amount.

### Budgets and Transactions

- **Budgets by category:** Create a monthly budget for each expense and follow its progress.
- **Weekly breakdown:** Each monthly budget is divided into weeks according to the number of days in each one, so it is easy to see which week went over.
- **Recent actions:** Transactions from the last 7 days.
- **History:** Transactions by month, for the current year and the four before it.
- **Monthly reset:** Totals start from zero the first time the dashboard is opened in a new month. The budgets themselves are kept.

### Family Sharing

- **Invitations:** Invite a registered user by email address. The invitation appears inside the app, and they choose whether to accept.
- **Shared data:** Everyone in the family sees the same budgets and transactions.
- **Shared settings:** The currency and savings goal are copied to a new member when they join.

### Account and Security

- **Sign-in:** Email and password, with email verification and password reset.
- **Smart login:** Optional unlock with fingerprint, face or device PIN. If it is cancelled, the password is required.
- **Dark mode**

---

## Screenshots

| Dashboard | Savings goal and income | Weekly breakdown |
| :---: | :---: | :---: |
| <img src="Screenshots/img_home_page1.png" width="240" alt="Dashboard with monthly balance"> | <img src="Screenshots/img_home_page2.png" width="240" alt="Savings goal and income list"> | <img src="Screenshots/img_home_page3.png" width="240" alt="Budget divided into weeks"> |

| Recent actions | History | Login |
| :---: | :---: | :---: |
| <img src="Screenshots/img_recent_actions.png" width="240" alt="Transactions from the last 7 days"> | <img src="Screenshots/img_history.png" width="240" alt="Transactions by month"> | <img src="Screenshots/img_enter_page.png" width="240" alt="Login screen"> |

| User menu | Profile | Family account |
| :---: | :---: | :---: |
| <img src="Screenshots/img_user.png" width="240" alt="User menu"> | <img src="Screenshots/img_my_profile.png" width="240" alt="Profile details"> | <img src="Screenshots/img_accounts.png" width="240" alt="Family members"> |

| Settings | Dark mode dashboard | Dark mode budgets |
| :---: | :---: | :---: |
| <img src="Screenshots/img_settings.png" width="240" alt="Settings"> | <img src="Screenshots/img_dark_mode1.png" width="240" alt="Dashboard in dark mode"> | <img src="Screenshots/img_dark_mode2.png" width="240" alt="Budgets in dark mode"> |

---

## Tech Stack

- **Language:** Kotlin
- **UI:** Android Views (XML), Material Design 3
- **Backend:** Firebase Authentication, Cloud Firestore
- **Security:** AndroidX Biometric
- **Testing:** JUnit
- **Android version:** 9 (API 28) or later

---

## Getting Started

**Requirements:** Android Studio and a Firebase project.

1. Clone the repository and open it in Android Studio.
2. In the Firebase Console, add an Android app with the package name `com.mor.allocash1`.
3. Replace `app/google-services.json` with the file from your own Firebase project.
4. Enable **Email/Password** sign-in under Authentication.
5. Create a **Firestore** database and set security rules so that only signed-in family members can access their data.
6. Run the app. The history and recent actions screens need Firestore indexes on `transactions` (`familyId` and `timestamp`). If one is missing, Firestore prints a link in Logcat that creates it.

### Running the tests

The unit tests cover the budget and weekly breakdown calculations.

```bash
./gradlew test
```

---

## Author

**Mor Barak**, Computer Science student at Afeka College of Engineering

[Website](https://morbarak23.github.io) | [GitHub](https://github.com/MorBarak23)
