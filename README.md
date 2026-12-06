
<div align="center">

# PROJECT MATERIAL EXCHANGE

**Reuse, exchange, and give academic project materials a second life.**

A student-focused Android application designed to reduce costs and minimize project waste.

[![Technologies](https://skillicons.dev/icons?i=kotlin,androidstudio,firebase,gradle,git,github)](https://skillicons.dev)

</div>

---

## About the Project

Project Material Exchange is a student-focused Android application that helps university students reuse and exchange materials from academic and graduation projects.

Usable components such as sensors, Arduino or ESP32 boards, cables, motors, electronic parts, 3D-printing filament, and mechanical components often remain after projects are completed.

The application helps students list those materials, browse and search for items, filter listings, and send requests to item owners instead of buying duplicate supplies.

The project promotes sustainability, affordability, and student collaboration by reducing unnecessary purchases and material waste.

## Core Features

- **Student authentication:** Email and password registration, sign-in, Google sign-in, and password reset.
- **Student profiles:** Manage personal account information.
- **Material listings:** Create, browse, and edit reusable project material listings.
- **Home Feed:** Display materials retrieved from Cloud Firestore.
- **Search and filters:** Discover materials by search, category, condition, exchange type, and availability.
- **Material requests:** Send requests to material owners.
- **Exchange management:** Accept, reject, and complete exchange requests.
- **Activity management:** Review personal listings, sent requests, and received requests.
- **In-app notifications:** Receive updates about exchange requests and their status.
- **Local notifications:** Test reminders and scheduled daily reminders.
- **System event handling:** Receive selected Android system events.
- **Profile preferences:** Manage daily reminder settings.
- **Rating interface:** Native Android RatingBar integrated into the Compose interface.
- **Real-time synchronization:** Observe Firebase data changes using Firestore snapshot listeners.

## Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Application development |
| Android Studio | Development environment |
| Jetpack Compose | User interface |
| Navigation Compose | Screen navigation |
| ViewModel and StateFlow | Application state management |
| Kotlin Coroutines | Asynchronous operations |
| Firebase Authentication | User authentication |
| Cloud Firestore | Persistent application data |
| Firebase Cloud Storage | Listing image storage support |
| WorkManager | Background reminder scheduling |
| BroadcastReceiver | Android system event handling |
| JUnit | Unit testing |
| Compose UI Testing | Automated interface testing |
| Gradle | Build and dependency management |
| Git and GitHub | Version control and collaboration |

## System Architecture

The application follows a layered, MVVM-based architecture with separate UI, ViewModel, Domain, and Data responsibilities.

- **UI Layer:** Jetpack Compose screens and navigation.
- **ViewModel Layer:** ExchangeViewModel manages user actions, loading states, errors, and application state.
- **Domain Layer:** Application models, validation rules, repository interface, and RequestMaterialUseCase.
- **Data Layer:** FirebaseExchangeRepository and Firebase data sources manage backend operations.
- **Backend:** Firebase Authentication, Cloud Firestore, and Cloud Storage support.

### Request Material Flow

1. The user selects a material and submits a request through ItemDetailsScreen.
2. AppNavGraph forwards the request to ExchangeViewModel.
3. ExchangeViewModel invokes RequestMaterialUseCase.
4. The use case calls ExchangeRepository.
5. FirebaseExchangeRepository verifies the current user session.
6. FirebaseRequestDataSource validates the request and performs a Firestore transaction.
7. The request and an in-app notification are saved in Firestore.
8. Firestore snapshot listeners receive updated data.
9. StateFlow delivers the updated application state to the UI.

For detailed architecture documentation, see:

- [System Architecture Description](docs/architecture.md)
- [Original Architecture Diagram](docs/architecture.png)

The original diagram represents the earlier planned design. The updated architecture description reflects the current implementation.

## Android Application Structure

```text
app/
└── src/
    ├── main/
    │   ├── java/com/group04/materialexchange/
    │   │   ├── MainActivity.kt
    │   │   ├── data/
    │   │   ├── domain/
    │   │   ├── navigation/
    │   │   ├── platform/
    │   │   ├── ui/
    │   │   │   ├── components/
    │   │   │   ├── screens/
    │   │   │   └── theme/
    │   │   └── viewmodel/
    │   └── AndroidManifest.xml
    ├── test/
    └── androidTest/
```

The application uses a single-activity, Jetpack Compose-based architecture.

## Firebase Integration

### Authentication

Firebase Authentication supports account registration, sign-in, Google sign-in, password reset, and user session management.

### Cloud Firestore

The application uses the following collections:

| Collection | Purpose |
|---|---|
| users | Student profile information |
| listings | Reusable material listings |
| requests | Material exchange requests |
| notifications | In-app exchange notifications |

Firestore snapshot listeners synchronize application data with the interface.

Firestore transactions maintain consistency during request creation, acceptance, rejection, and exchange completion.

### Exchange Lifecycle

| Action | Request Status | Listing Status |
|---|---|---|
| Submit request | Pending | Available |
| Accept request | Accepted | Reserved |
| Reject request | Rejected | Unchanged |
| Complete exchange | Completed | Completed |

## Android System Integration

### Broadcast Receiver

The application includes a BroadcastReceiver for selected system events:

- Airplane mode changes.
- Power connected.
- Power disconnected.
- Battery low.
- Battery okay.

The receiver is registered and unregistered with the application UI lifecycle.

### Notifications and WorkManager

The application includes:

- Notification channel creation.
- Notification permission handling for Android 13 and newer.
- Local notification delivery.
- One-time test reminders.
- Daily periodic reminder scheduling.
- Reminder cancellation.
- Battery-not-low constraint for scheduled work.

Local reminders and Firestore-based in-app notifications are separate mechanisms.

Firebase Cloud Messaging and remote push notifications are not implemented.

### Compose and Android UI Integration

The application uses Jetpack Compose and includes Android UI interoperability through AndroidView for the native RatingBar component.
## Application Screenshots

<table>
  <tr>
    <th>Sign In</th>
    <th>Create Account</th>
    <th>Home Feed</th>
    <th>Item Details</th>
  </tr>
  <tr>
    <td><img src="docs/screenshots/Sign-in.png" width="180"></td>
    <td><img src="docs/screenshots/create-account.png" width="180"></td>
    <td><img src="docs/screenshots/Home-feed.png" width="180"></td>
    <td><img src="docs/screenshots/item-details.png" width="180"></td>
  </tr>
  <tr>
    <th>Create Listing</th>
    <th>My Activity</th>
    <th>Notifications</th>
    <th>Profile</th>
  </tr>
  <tr>
    <td><img src="docs/screenshots/Create-listing.png" width="180"></td>
    <td><img src="docs/screenshots/my-activity.png" width="180"></td>
    <td><img src="docs/screenshots/notifications.png" width="180"></td>
    <td><img src="docs/screenshots/profile.png" width="180"></td>
  </tr>
</table>

## Setup and Run

### Prerequisites

- Android Studio.
- Android SDK 35.
- Java 21-compatible development environment.
- Android device or emulator running Android 8.0 (API 26) or newer.
- Internet connection for Firebase services.
- Access to the required Firebase project configuration.

### 1. Clone the Repository

```bash
git clone https://github.com/reemabuaziz/Mobile-programming-project-group-4.git
cd Mobile-programming-project-group-4
```

### 2. Open the Project

1. Launch Android Studio.
2. Select Open.
3. Choose the cloned project folder.
4. Allow Gradle Sync to finish.
5. Install any required Android SDK components.

### 3. Configure Firebase

The application uses the following Android package name:

```text
com.group04.materialexchange
```

Ensure that the appropriate Firebase configuration file is available at:

```text
app/google-services.json
```

If the configuration file is not included in the repository, obtain the approved configuration from the project team or the authorized Firebase project administrator.

The Firebase project must have:

- Email/password authentication enabled.
- Google authentication configured if Google sign-in is required.
- Cloud Firestore configured.
- Cloud Storage configured for listing image operations.
- Appropriate Firestore and Storage security rules.

Google sign-in may also require registering the appropriate SHA certificate fingerprints and downloading the updated Firebase configuration.

Do not include account passwords, service account credentials, or private keys in the repository.

### 4. Run the Application

1. Start an Android emulator or connect a physical Android device.
2. Select the app run configuration.
3. Click Run in Android Studio.
4. Register or sign in using an eligible account.
5. Browse materials or create a new listing.

The application accepts valid IAU university email addresses and Gmail addresses.

### 5. Build from the Terminal

On macOS or Linux:

```bash
chmod +x gradlew
./gradlew assembleDebug
```

On Windows:

```bash
gradlew.bat assembleDebug
```

## Testing

### Unit Tests

Run the available unit tests:

```bash
./gradlew test
```

### Instrumented UI Tests

Connect an Android device or start an emulator, then run:

```bash
./gradlew connectedAndroidTest
```

Build and test results depend on the installed SDK, development environment, and Firebase configuration.

Final test results and device verification should be confirmed against the final release version.


## Project Progress

| Area | Current Status |
|---|---|
| Android application structure | Implemented |
| Jetpack Compose UI | Implemented |
| Navigation | Implemented |
| Listings and exchange workflows | Implemented |
| ViewModel and StateFlow | Implemented |
| State preservation | Implemented in selected screens |
| Local notifications | Implemented |
| WorkManager reminders | Implemented |
| BroadcastReceiver integration | Implemented; device verification required |
| Native Android RatingBar | Integrated |
| Firebase Authentication | Integrated |
| Cloud Firestore | Integrated |
| Firebase Cloud Storage | Dependency and image storage support included |
| Firestore in-app notifications | Implemented |
| Firebase Cloud Messaging | Not implemented |
| Exact-time alarm scheduling | Not implemented |
| Unit tests | Added; final verification required |
| Automated UI testing | Test dependencies included; final results to be verified |
| Final release | To be verified |

## Known Limitations

- Requests operate at the listing level. Users cannot select a separate requested quantity.
- Remote push notifications through Firebase Cloud Messaging are not implemented.
- Exact-time alarm scheduling is not implemented.
- Final build, device compatibility, and release verification must be completed before submission.

## Lecture Concepts Integration

Lecture concepts are mapped to their corresponding implementation locations in the source code.

- [Lecture Concepts Mapping](docs/lecture-concepts-mapping.md)

The project uses a Compose-first, single-activity architecture. Legacy Fragment-based navigation is not part of the active application architecture.

## Project Documentation

- [All Documentation](docs/)
- [UI Prototype in Figma](https://www.figma.com/design/pYJ3tZiuEZlltdclmaNnrE/Project-Material-Exchange---Milestone-2?node-id=3-20&t=GHMxwafS3Qg6O6Cy-1)
- [Wireframes](docs/wireframes/)
- [Navigation Map](docs/navigation-map.png)
- [UI Style Guide](docs/style-guide.md)
- [Architecture Description](docs/architecture.md)
- [Original Architecture Diagram](docs/architecture.png)
- [AI Use Log](docs/ai-use-log.md)

## Milestone Checklist

### Milestone 1

- Proposal and project documentation.
- Team roles and project planning.

### Milestone 2

- Wireframes and navigation map.
- Architecture documentation.
- UI style guide and prototype.

### Milestone 3

- Android application implementation.
- Core screens and navigation.

### Milestone 4

- Android platform integrations.
- Firebase authentication and database integration.
- Material listing and exchange workflows.

### Milestone 5 and Final Submission

- Complete unit and UI testing.
- Verify the application on different screen sizes.
- Test the complete exchange workflow.
- Update project documentation and AI Use Log.
- Review individual contributions.
- Verify GitHub Project board and pull requests.
- Perform a clean clone and build verification.
- Prepare the final release, demonstration video, and presentation.

## AI Use and Acknowledgment

The team documents meaningful AI assistance and human review in:

[AI Use Log](docs/ai-use-log.md)

AI-assisted implementation and documentation should be reviewed and understood by team members before submission.

## Individual Contribution Summary

### Girl 1 – Application Logic Testing

- Implemented and executed six unit tests for application business rules.
- Tested university email validation.
- Tested listing quantity validation and missing photos.
- Tested own-item requests and unavailable items.
- Tested duplicate requests and retrying rejected requests.
- All six unit tests passed successfully.

**Limitation:** Testing requests for quantities greater than available stock was not applicable because the current application does not allow users to specify a requested quantity.


### UI Testing

- Implemented two automated UI tests using Jetpack Compose Testing.
- Tested opening material listings and displaying the correct item details.
- Tested the search functionality and verified that only matching materials were displayed.
- Reviewed UI buttons, navigation, text readability, and scrolling behavior.
- Tested the application on two different screen sizes using Pixel 8 and Small Phone emulators.
- Both automated UI tests passed successfully on both emulators.
---

**Project Material Exchange – Reuse More. Waste Less.**
