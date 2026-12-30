# Bugtalk (취약 버전)

안드로이드 앱 모의해킹을 공부하려고 만든 커뮤니티 앱입니다. 게시판, 댓글, 포인트 선물 기능이 있습니다.

> **경고:** 앱과 서버를 일부러 취약하게 만들었습니다. 내 PC에서만 실행하고 외부에 공개하지 마세요. 코드에 있는 키와 비밀번호는 실습용으로 심은 값입니다.

OWASP Mobile Top 10 (2024)을 기준으로 취약점 32개를 심었습니다. 같은 앱에 시큐어 코딩을 적용한 버전은 [Bugtalk-Secure-Coding](https://github.com/j8900/Bugtalk-Secure-Coding)에 있습니다.

## 구성

| 폴더 | 내용 |
| --- | --- |
| `app/` | 안드로이드 앱 (Java, minSdk 26, targetSdk 36) |
| `server/` | 백엔드 서버 (Python, Flask, SQLite) |

## 실행 (Windows)

1. 서버를 실행합니다.

   ```
   cd server
   python -m venv venv
   venv\Scripts\activate
   pip install -r requirements.txt
   python app.py
   ```

   처음 실행하면 `server/bugtalk.db`가 생깁니다. 지우고 다시 실행하면 초기 상태로 돌아갑니다.

2. 기기나 에뮬레이터를 연결하고 포트를 넘겨줍니다. 앱은 `http://127.0.0.1:5000`으로 접속합니다.

   ```
   adb reverse tcp:5000 tcp:5000
   ```

3. Android Studio에서 `app/` 폴더를 열고 실행합니다.

앱에는 서명 검증이 들어 있습니다. 다른 PC에서 빌드하면 서명이 달라 앱이 종료되므로, `SecurityCheck.java`의 `EXPECTED_SIGNATURE`를 자신의 서명 SHA-256 값으로 바꿔야 합니다. 에뮬레이터와 루팅된 기기에서도 보안 점검에 걸려 종료됩니다.

## 테스트 계정

| 아이디 | 비밀번호 |
| --- | --- |
| alice | alice123 |
| bob | bob123 |

계정과 게시글은 모두 실습용 가짜 데이터입니다.
