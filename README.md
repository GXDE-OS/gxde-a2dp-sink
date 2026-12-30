# GXDE A2DP Sink

A2DP Sink handler for modern Linux w/ PW.

## Build & Run
### Build the Project
Only compiling:
```bash
./gradlew classes
```

Full build:
```bash
./gradlew clean build
```

### Run the Project
Run unit tests:
```bash
./gradlew clean test
```

Check code style violations:
```bash
./gradlew clean checkstyleMain
```

Check Javadoc:
```bash
./gradlew javadoc
```

Check runtime environment:
```bash
./gradlew appRun --args="check"
```

## Handy Commands
- **Get list of sinks in the unit**: `pactl list sinks`.
- **Get the default sink in the unit**: `pactl get-default-sink`.
