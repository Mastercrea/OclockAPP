# Project Plan

OclockAPP: An Android app that sends a notification every hour on the hour within a specific time range (e.g., 10 AM to 5 PM).

## Project Brief

# Project Brief: OclockAPP

OclockAPP is a productivity and mindfulness tool designed to help users track the passage of time by delivering precise hourly notifications within a user-defined window.

## Features
- **Configurable Time Range**: Set a specific start and end hour (e.g., 10 AM to 5 PM) during which notifications are active.
- **Hourly Alerts**: Automated system-level notifications triggered exactly at the start of every hour.
- **Master Service Toggle**: A prominent switch to enable or disable the notification service instantly.
- **Permission Management**: Integrated handling for Notification and Exact Alarm permissions to ensure reliable delivery.

## High-Level Tech Stack
- **Kotlin**: The primary language for robust and expressive app logic.
- **Jetpack Compose**: Modern toolkit for building a reactive Material Design 3 UI.
- **Jetpack Navigation 3**: A state-driven navigation model for seamless screen transitions.
- **Compose Material Adaptive**: Ensures the layout adjusts intelligently across various screen sizes and orientations.
- **Kotlin Coroutines**: Manages background execution and asynchronous tasks.
- **Android AlarmManager**: Utilized for scheduling precise, recurring hourly triggers within the system.

## Implementation Steps
**Total Duration:** 8m 58s

### Task_1_Setup_Persistence_Notification: Implement DataStore for persisting user settings (start hour, end hour, service status) and create the Notification and Alarm infrastructure using AlarmManager and BroadcastReceiver.
- **Status:** COMPLETED
- **Updates:** Implemented SettingsManager (DataStore), NotificationHelper, AlarmScheduler, AlarmReceiver, and BootReceiver. Updated AndroidManifest.xml and build.gradle.kts. App now has the infrastructure to schedule and handle hourly notifications within the defined time range.
- **Acceptance Criteria:**
  - DataStore correctly persists start/end times and toggle state
  - Notification channel is initialized
  - BroadcastReceiver is registered to handle hourly triggers

### Task_2_Build_M3_UI: Develop the main user interface with Jetpack Compose using Material 3 and Adaptive components. Include time pickers for range selection and a master toggle.
- **Status:** COMPLETED
- **Updates:** Implemented SettingsViewModel, a vibrant Material 3 theme, and the main UI in MainActivity. The UI includes a master toggle, start/end hour selectors, and supports full edge-to-edge display. Integrated the UI with SettingsManager and AlarmScheduler.
- **Acceptance Criteria:**
  - UI follows Material 3 design and color system
  - Adaptive layout scales across different screen sizes
  - Interface includes start/end time pickers and a master switch
- **Duration:** 1m 24s

### Task_3_Integration_Permissions: Link the UI state to the alarm scheduling logic and implement permission handling for POST_NOTIFICATIONS and SCHEDULE_EXACT_ALARM.
- **Status:** COMPLETED
- **Updates:** Integrated runtime permission handling for POST_NOTIFICATIONS and SCHEDULE_EXACT_ALARM. Added a PermissionWarningCard in the UI. Linked the SettingsViewModel to the AlarmScheduler to handle state changes. App is now fully integrated and handles permissions correctly.
- **Acceptance Criteria:**
  - Alarms are correctly scheduled within the user-defined window
  - Permission request flow is implemented and tested
  - UI updates reflect the current state of the alarm service
- **Duration:** 47s

### Task_4_AppIcon_Final_Verification: Create an adaptive app icon, ensure full edge-to-edge display, and perform a final verification run to ensure stability and requirement alignment.
- **Status:** COMPLETED
- **Updates:** Adaptive app icon created with a clock theme. Edge-to-edge display confirmed. Final build is stable and meets all requirements. Critic agent verified functionality and design.
- **Acceptance Criteria:**
  - Adaptive app icon matches app function
  - Edge-to-edge display implemented
  - App builds successfully, passes tests, and doesn't crash
  - Verify application stability and alignment with user requirements
- **Duration:** 6m 47s

