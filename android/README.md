# Android APK

홈 화면의 **스터디룸 예약** 아이콘을 누르면 기기의 기본 브라우저에서 `app/src/main/res/values/strings.xml`의 `site_url`을 엽니다. 현재 주소는 `http://gc-math.kr/`입니다. 서버와 로그인 기능은 기존 Laravel 웹사이트를 사용합니다.

## 시험용 APK 빌드

JDK 17, Android SDK Platform 35, Android SDK Build Tools 35.0.0, Gradle 8.9가 필요합니다.

```sh
gradle -p android :app:assembleDebug
```

결과: `android/app/build/outputs/apk/debug/app-debug.apk`

시험용 APK는 디버그 키로 서명됩니다.

## 배포용 APK 빌드

기기에서 계속 업데이트할 수 있도록 개인 서명 키를 안전하게 보관하세요. 키 파일과 암호는 저장소에 커밋하면 안 됩니다. `REMIT_KEYSTORE_FILE`에 키 파일의 절대 경로를, `REMIT_KEYSTORE_PASSWORD`에 비밀번호를 설정한 뒤 다음을 실행합니다. 키 별칭은 `remit`입니다.

```sh
gradle -p android :app:assembleRelease
```

결과: `android/app/build/outputs/apk/release/app-release.apk`

현재 로컬 서명 키는 `certs/remit-android-release.p12`에 있으며, 비밀번호는 같은 컴퓨터의 Windows 사용자 계정으로 암호화된 `certs/remit-android-release.password.dpapi`에 있습니다. 두 파일은 Git에서 제외됩니다. 앱 업데이트에 같은 서명 키가 필요하므로 별도로 안전하게 백업하세요.
