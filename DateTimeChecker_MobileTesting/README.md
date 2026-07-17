# DateTimeChecker_MobileTesting

Mobile testing topic for the SWT301 DateTimeChecker series.
Same core logic (`DateTimeChecker`) as the other topics, wrapped in a small
Android app and tested through the UI with **Espresso**.

## Structure

```
app/
  src/main/java/com/fpt/swt301/mobile/
    DateTimeChecker.java        # core SUT (leap year / days in month / valid date)
    MainActivity.java           # thin UI wrapper (day/month/year -> Check -> VALID/INVALID)
  src/main/res/layout/activity_main.xml
  src/test/java/...             # local JUnit 5 unit tests (JVM, no device)
  src/androidTest/java/...      # Espresso instrumented UI tests (device/emulator)
```

## Requirements
- Android Studio (bundles Android SDK 34 + Gradle 8.7)
- An emulator (AVD) or a physical device for the Espresso tests

## Run

Local unit tests (fast, no device):
```
./gradlew test
```

Espresso UI tests (needs a running emulator or device):
```
./gradlew connectedAndroidTest
```

Or open in Android Studio and click Run / the green Play icon next to the test class.

See `Demo_Presentation_Script.md` for the full demo walkthrough (VN).
