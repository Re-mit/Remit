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

## GitHub HTTPS 다운로드 페이지

가비아 HTTP 사이트에는 APK 다운로드 링크와 파일을 두지 않습니다. 다운로드 페이지 소스는 `download-site/index.html`이며, GitHub Pages가 이 폴더만 공개하도록 `.github/workflows/download-site.yml`을 준비했습니다. 워크플로는 수동 실행만 가능하며, APK Release가 먼저 공개되어 있어야 배포됩니다.

게시 전 확인할 순서:

1. 서명된 APK `android/app/build/outputs/apk/release/remit-android.apk`의 SHA-256이 `aaa5ad70782c638217ab851a12b6c384772c03a3488abccf2821b4181fb0d657`인지 확인합니다.
2. `Re-mit/Remit` 저장소에 태그 `android-v1.0.0`으로 GitHub Release를 만들고 이 APK를 같은 파일명으로 첨부한 뒤 공개합니다. 다운로드 페이지는 이 태그의 파일을 가리킵니다.
3. 저장소 **Settings → Pages → Build and deployment → Source**를 **GitHub Actions**로 설정합니다.
4. **Actions → Publish APK download page → Run workflow**를 수동 실행합니다. 정상 게시되면 다운로드 페이지 주소는 `https://re-mit.github.io/Remit/`입니다.
5. 휴대전화에서 페이지와 APK 다운로드를 확인합니다. APK 자체는 `http://gc-math.kr/`을 여는 현재 버전이므로, 다운로드가 HTTPS여도 사이트 로그인 통신은 HTTP입니다.

GitHub Release 발행과 Pages 배포는 사용자 검토 후 진행합니다.
