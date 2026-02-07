# Safety App - Mobile Computing Final Project

## Overview
A personal safety Android application developed in Java that provides emergency contact features and a discreet fake call system to help users exit potentially dangerous situations. Built as a final project for Mobile Computing (2023).

## Technical Skills Demonstrated

### Android Development
- **Activity Management**: Multiple activity navigation with Intent passing
- **UI/UX Design**: Custom layouts with XML, dynamic view visibility control
- **Lifecycle Management**: Proper handling of activity lifecycle methods (`onCreate()`, `onStop()`)

### Data Persistence
- **File I/O Operations**: Reading/writing to private app storage using `FileInputStream` and `FileOutputStream`
- **Data Structures**: ArrayList management for contacts and phone numbers
- **Serialization**: Converting objects to byte arrays for file storage

### Multimedia Integration
- **MediaPlayer API**: Audio playback for realistic phone ringing effect
- **Resource Management**: Proper release of media resources to prevent memory leaks

### Telephony Features
- **SMS Integration**: Automated emergency text messaging using `SmsManager`
- **Phone Dialer**: Intent-based calling with `ACTION_DIAL` and `ACTION_CALL`
- **Permission Handling**: Runtime permissions for SMS and phone features

### User Interface Components
- **ListView with Custom Adapters**: Dynamic contact list display
- **EditText Input Handling**: Form validation and data entry
- **LinearLayout Management**: Dynamic layout visibility toggling
- **Toast Notifications**: User feedback for various actions

### Security & Safety Features
- **PIN Authentication**: Countdown timer with PIN verification system
- **Emergency Response**: Automated calling and texting on failed authentication
- **Fake Call Simulation**: Discreet exit strategy implementation

### Error Handling
- **Exception Management**: Try-catch blocks for file operations and telephony features
- **Graceful Degradation**: Fallback from `ACTION_CALL` to `ACTION_DIAL` if permissions denied
- **User Feedback**: Comprehensive error messaging via Toast notifications

### Code Organization
- **MVC Pattern**: Separation of data models (`myList`), views (XML layouts), and controllers (Activities)
- **Modular Design**: Separate activities for different app functions
- **Helper Methods**: Extracted file I/O and telephony logic into reusable methods

## Key Features
- **Emergency Contact Management**: Add, store, and manage emergency contacts
- **Fake Incoming Call**: Simulate incoming calls to discreetly exit situations
- **Emergency Response System**: Countdown timer triggers automatic emergency calling/texting if incorrect PIN entered
- **One-Touch Emergency Dial**: Quick access to 911 and local emergency numbers

## Technologies Used
- **Language**: Java
- **IDE**: Android Studio
- **APIs**: Android SDK (Telephony, MediaPlayer, Intent, File I/O)
- **Platform**: Android Mobile

## Running the Project
1. Clone repository and open in Android Studio
2. Ensure Android SDK is installed (minimum SDK version required)
3. Grant necessary permissions (SMS, Phone, Storage) when prompted
4. Build and run on Android emulator or physical device

## (Some) of the Project Structure
```
MainActivity.java - Main contact management and emergency calling
IncomingCall.java - Fake call simulation with emergency response
FakePhoneCall.java - Simulated phone call interface
settingsActivity.java - App configuration
```

---

*Developed as demonstration of Android development proficiency, file I/O, telephony integration, and user-centered safety design.*
