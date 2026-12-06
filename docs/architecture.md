# System Architecture — Project Material Exchange

## 1. Overview

Project Material Exchange is an Android application that enables university students to publish, browse, and request reusable academic project materials.

The application uses a layered, MVVM-based architecture with Jetpack Compose, Kotlin Coroutines, StateFlow, and Firebase backend services.

## 2. Architecture Layers

### UI Layer

The UI layer displays application data, handles user interactions, and provides navigation between screens.

Main components:

- MainActivity
- AppNavGraph
- HomeFeedScreen
- ItemDetailsScreen
- CreateListingScreen
- EditListingScreen
- MyActivityScreen
- SignInScreen
- CreateAccountScreen
- NotificationsScreen
- ProfileScreen

AppNavGraph connects the screens and collects application state using collectAsStateWithLifecycle.

### ViewModel Layer

ExchangeViewModel manages application state and coordinates user actions with the repository.

Its responsibilities include:

- Managing authentication and profile actions.
- Publishing and editing material listings.
- Sending and responding to exchange requests.
- Completing exchanges.
- Exposing application data through StateFlow.
- Managing loading states, errors, and retry actions.
- Executing asynchronous operations using Kotlin Coroutines.

### Domain Layer

The Domain.kt file defines the application models, business rules, repository interface, and request use case.

Main components:

- Student
- MaterialItem
- MaterialRequest
- ExchangeNotice
- ExchangeData
- ListingDraft
- ExchangeRules
- ExchangeRepository
- RequestMaterialUseCase

ExchangeRules provides validation for email addresses, listing information, quantities, and request eligibility.

ExchangeRepository defines the operations required by the application without exposing Firebase-specific implementation details.

### Data Layer

The Data layer manages communication with Firebase and provides application data to the ViewModel.

Main components:

- FirebaseExchangeRepository
- FirebaseListingDataSource
- FirebaseRequestDataSource
- ListingPhotoStorage
- LocalExchangeRepository

FirebaseExchangeRepository is the active repository used by ExchangeViewModel.

FirebaseListingDataSource manages material listing operations and observation.

FirebaseRequestDataSource manages exchange requests, request responses, completion, and in-app notifications.

LocalExchangeRepository is also included in the source code but is not the active repository used by ExchangeViewModel.

## 3. Firebase Backend

The application integrates Firebase services for authentication and persistent application data.

### Firebase Authentication

- Email and password registration.
- Email and password sign-in.
- Google sign-in.
- Password reset.
- User session management.

### Cloud Firestore

The application uses the following collections:

| Collection | Purpose |
|---|---|
| users | Student profiles |
| listings | Material listings |
| requests | Material exchange requests |
| notifications | In-app exchange notifications |

Firestore snapshot listeners synchronize application data with the user interface.

Firestore transactions are used to maintain consistency during request creation, acceptance, rejection, and exchange completion.

## 4. Request Material Data Flow

1. The user selects a material in ItemDetailsScreen.
2. The request callback in AppNavGraph calls ExchangeViewModel.request().
3. ExchangeViewModel invokes RequestMaterialUseCase.
4. RequestMaterialUseCase calls ExchangeRepository.requestMaterial().
5. FirebaseExchangeRepository verifies the current user session.
6. FirebaseRequestDataSource validates the request and executes a Firestore transaction.
7. The transaction saves the request with PENDING status and creates an in-app notification for the material owner.
8. Firestore snapshot listeners observe changes to requests and notifications.
9. FirebaseExchangeRepository updates ExchangeData through StateFlow.
10. AppNavGraph collects the updated state, allowing the relevant screens to display the latest information.

## 5. Architecture Flow

```text
Jetpack Compose UI
        |
        v
AppNavGraph / UI Callbacks
        |
        v
ExchangeViewModel
        |
        v
RequestMaterialUseCase
        |
        v
ExchangeRepository
        |
        v
FirebaseExchangeRepository
        |
        v
Firebase Data Sources
        |
        v
Firebase Backend
```

Updated data flows back to the UI through repository StateFlow and Firestore snapshot listeners.

## 6. Request and Listing Lifecycle

| Action | Request Status | Listing Status |
|---|---|---|
| Send request | Pending | Available |
| Accept request | Accepted | Reserved |
| Reject request | Rejected | Unchanged |
| Complete exchange | Completed | Completed |

The application prevents users from requesting their own materials and validates material availability.

Existing pending or accepted requests are not duplicated. Previously rejected or cancelled requests may be submitted again when the material remains available.

The current request workflow operates at the listing level and does not support selecting a separate requested quantity.

## 7. Android Platform Integration

The application also includes:

- Local notifications.
- WorkManager reminder scheduling.
- Android BroadcastReceiver integration.
- Native Android RatingBar integration.
- Lifecycle-aware state collection.

Local Android reminders and Firestore-based in-app notifications are separate mechanisms. Firebase Cloud Messaging is not implemented.

## 8. Architecture Principles

- Separation of UI, domain, and data responsibilities.
- Centralized state management using StateFlow.
- Asynchronous operations using Kotlin Coroutines.
- Repository-based access to application data.
- Real-time synchronization using Firestore listeners.
- Transaction-based exchange operations.
- Loading, error, and retry handling.

This document describes the current application implementation rather than the original planned architecture.
