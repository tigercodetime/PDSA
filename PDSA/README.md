# PDSA Travel Demo

Project includes:
- `backend`: Spring Boot API (`GET /api/places/getAllPlace`)
- `flutter_app`: Flutter client app

## Run backend
```bash
cd backend
mvn spring-boot:run
```

## Run Flutter app (web)
```bash
cd flutter_app
flutter pub get
flutter run -d chrome
```

## Notes
- Backend runs at `http://localhost:8080`
- Flutter repo is trimmed for web demo (`chrome`) to keep submission small
- Flutter service auto-selects host:
  - Android emulator: `10.0.2.2`
  - Web: `localhost`
