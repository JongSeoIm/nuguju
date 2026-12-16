# NUGUJU

> 시니어 사용자가 주문 과정을 쉽게 파악할 수 있도록 화면과 선택 흐름을 단순화한 Android 키오스크 프로토타입

<p align="center">
  <img src="https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/XML-005FAD?style=flat-square" alt="Android XML">
  <img src="https://img.shields.io/badge/Java_17-007396?style=flat-square&logo=openjdk&logoColor=white" alt="Java 17">
  <a href="https://github.com/JongSeoIm/nuguju/actions/workflows/android-ci.yml"><img src="https://github.com/JongSeoIm/nuguju/actions/workflows/android-ci.yml/badge.svg" alt="Android CI"></a>
</p>

- 진행 기간: 2024.05–2024.07
- 참여 인원: 6명

## 문제와 목적

이 프로젝트는 충남대학교가 총괄대학으로 참여한 대전·세종·충남 지역혁신플랫폼의 **2024 DSC 공유대학 지역리빙랩 지원사업**에서 건양대학교 팀 프로젝트로 수행했습니다.

키오스크는 한 화면에 많은 메뉴와 옵션을 제시하기 때문에 디지털 기기에 익숙하지 않은 사용자가 주문 순서를 파악하기 어렵습니다. NUGUJU는 큰 선택 영역과 단계별 화면을 이용해 다음 주문 흐름을 명확하게 전달하는 것을 목표로 했습니다.

1. 메뉴를 종류별로 탐색합니다.
2. 온도와 농도 또는 샷 옵션을 선택합니다.
3. 장바구니에서 수량과 결제 금액을 확인합니다.
4. 매장 이용 또는 포장을 선택합니다.
5. 카드 결제 과정을 거쳐 주문을 완료합니다.

## 시스템 구조

화면 코드는 `ui`, 메뉴 원본 데이터는 `data`, 주문 규칙과 장바구니 상태는 `domain`으로 분리했습니다. `MainActivity`가 주문 세션 하나의 장바구니를 소유하며, 메뉴 화면과 결제 DialogFragment는 `OrderHost` 인터페이스를 통해서만 상태를 변경합니다. 화면을 닫거나 앱을 종료하면 장바구니도 초기화됩니다.

구체적인 단계별 상태 변경과 구조 선택의 근거는 [주문 흐름과 설계 판단](docs/architecture.md)에 정리했습니다.

<table align="center">
  <thead>
    <tr><th>구성 요소</th><th>역할</th><th>코드</th></tr>
  </thead>
  <tbody>
    <tr><td>시작 화면</td><td>스플래시와 시작 화면 진입</td><td><a href="app/src/main/java/com/nuguju/kiosk/ui/home/SplashActivity.kt"><code>SplashActivity.kt</code></a>, <a href="app/src/main/java/com/nuguju/kiosk/ui/home/HomeActivity.kt"><code>HomeActivity.kt</code></a></td></tr>
    <tr><td>주문 화면</td><td>카테고리 전환과 장바구니 표시</td><td><a href="app/src/main/java/com/nuguju/kiosk/ui/order/MainActivity.kt"><code>MainActivity.kt</code></a></td></tr>
    <tr><td>메뉴 탐색</td><td>카테고리별 메뉴 카드</td><td><a href="app/src/main/java/com/nuguju/kiosk/ui/menu/MenuPageFragment.kt"><code>MenuPageFragment.kt</code></a></td></tr>
    <tr><td>메뉴 데이터</td><td>메뉴명, 가격, 카테고리</td><td><a href="app/src/main/java/com/nuguju/kiosk/data/MenuCatalog.kt"><code>MenuCatalog.kt</code></a></td></tr>
    <tr><td>장바구니·금액</td><td>장바구니 상태와 금액 계산</td><td><a href="app/src/main/java/com/nuguju/kiosk/domain/OrderCart.kt"><code>OrderCart.kt</code></a>, <a href="app/src/main/java/com/nuguju/kiosk/domain/OrderPricing.kt"><code>OrderPricing.kt</code></a></td></tr>
    <tr><td>주문·결제</td><td>옵션, 주문 확인, 결제 UI</td><td><a href="app/src/main/java/com/nuguju/kiosk/ui/checkout/MenuOptionDialogFragment.kt"><code>MenuOptionDialogFragment.kt</code></a>, <a href="app/src/main/java/com/nuguju/kiosk/ui/checkout/CardPaymentDialogFragment.kt"><code>CardPaymentDialogFragment.kt</code></a></td></tr>
  </tbody>
</table>

## UI 프로토타입

아래 화면은 프로젝트 당시 PowerPoint로 제작한 클릭형 UI 프로토타입입니다. 저장소의 실행 코드에서는 출처를 확인할 수 없는 메뉴·결제 이미지를 제거하고 자체 제작한 임시 벡터 리소스로 교체했습니다.

<table align="center">
  <thead>
    <tr><th>시작 화면</th><th>메뉴 탐색</th><th>옵션 선택</th></tr>
  </thead>
  <tbody>
    <tr><td align="center"><img src="docs/ui/start.png" alt="시작 화면"></td><td align="center"><img src="docs/ui/menu.png" alt="메뉴 탐색 화면"></td><td align="center"><img src="docs/ui/option.png" alt="옵션 선택 화면"></td></tr>
  </tbody>
</table>

<table align="center">
  <thead>
    <tr><th>장바구니</th><th>결제 방식</th><th>주문 완료</th></tr>
  </thead>
  <tbody>
    <tr><td align="center"><img src="docs/ui/cart.png" alt="장바구니 화면"></td><td align="center"><img src="docs/ui/payment.png" alt="결제 방식 선택 화면"></td><td align="center"><img src="docs/ui/complete.png" alt="주문 완료 화면"></td></tr>
  </tbody>
</table>

프로토타입 화면에 보이는 상품·결제 이미지는 당시 UI 맥락을 설명하기 위한 화면 캡처에만 포함했으며, 원본 이미지 파일과 PowerPoint는 공개 저장소에 포함하지 않습니다.

## 핵심 기능과 확인 가능한 결과

### 단계별 주문 흐름

메뉴 탐색, 옵션 선택, 장바구니, 이용 장소, 카드 결제와 주문 완료 화면을 분리했습니다. 각 단계에서는 현재 필요한 선택지만 표시하고, 필수 옵션을 선택해야 다음 단계로 이동할 수 있습니다.

### 시니어 사용자를 고려한 화면

주요 선택 영역을 크게 배치하고 메뉴 이름과 가격을 함께 표시했습니다. 포트폴리오 정리 과정에서는 이미지 버튼에 접근성 설명을 추가하고, 조작 버튼의 터치 영역을 최소 48dp로 맞췄습니다. 화면 문구는 `strings.xml`에서 관리합니다.

### 장바구니 계산

메뉴 가격과 옵션 가격에 수량을 반영해 전체 결제 금액을 계산합니다. 합계 계산은 Android UI와 분리했으며 기본 가격, 옵션 가격, 수량 합산과 빈 장바구니 조건을 단위 테스트로 확인할 수 있게 구성했습니다.

## 내가 담당한 역할

- PowerPoint로 31개 화면의 클릭형 키오스크 UI 프로토타입 설계
- 초기 화면부터 메뉴, 옵션, 장바구니, 결제와 주문 완료까지의 화면 흐름 구성
- Android XML을 이용한 키오스크 화면 구현
- Kotlin을 이용한 화면 전환, 옵션 선택과 장바구니 동작 구현
- NUGUJU 로고와 메뉴·결제 화면 리소스 적용
- 화면 이동 시 선택 상태 유지, 시간 초과·결제 후 처음 화면 복귀 처리
- 시니어 대상 키오스크 교육을 진행하고 사용 전후 설문·종이 화면 투표로 화면 기준 확정

## 포트폴리오 정리 범위

프로젝트 종료 당시 자료는 비공개 아카이브에 보존했습니다. 공개용 구현은 당시 UI와 주문 요구사항을 기준으로 Kotlin 코드를 새 구조로 다시 작성했습니다.

- 패키지와 식별자를 NUGUJU 기준으로 변경
- `data`, `domain`, `ui` 패키지로 역할 분리
- 카테고리 화면의 공통 동작과 메뉴 원본 데이터 통합
- 장바구니 상태 변경과 금액 계산을 Android UI에서 분리
- 문자열 리소스와 이미지 버튼 접근성 속성 정리
- 금액 계산과 장바구니 상태 단위 테스트 추가
- 출처가 불명확한 이미지 파일을 자체 제작한 임시 벡터 리소스로 교체
- Java 17 빌드 환경 명시

## 실행 방법

### 요구 환경

- JDK 17
- Android SDK Platform 33
- Android 기기 또는 에뮬레이터: API 29 이상

Windows에서는 다음 명령으로 단위 테스트를 실행합니다.

```powershell
.\gradlew.bat test
```

디버그 APK를 생성하려면 다음 명령을 실행합니다.

```powershell
.\gradlew.bat assembleDebug
```

### 검증 결과

- JDK 17과 Android SDK Platform 33에서 `testDebugUnitTest`, `assembleDebug`, `lintDebug` 실행 완료
- 금액 계산과 장바구니 상태 단위 테스트 13개 통과
- Android Lint 오류 0건, 비차단 경고 38건
- Android 기기·에뮬레이터 화면 실행은 검증 범위에서 제외

## 제한 사항

- 카드 결제 화면은 실제 결제 단말기나 결제 API와 연결되지 않은 UI 시뮬레이션입니다.
- 장바구니는 앱 실행 중 메모리에만 저장되며 앱을 종료하면 유지되지 않습니다.
- 사용자 조사 자료에는 개인정보가 포함되어 있어 저장소에 공개하지 않습니다.
- 사업계획서의 목표 수치는 구현 결과나 사용성 향상 수치로 사용하지 않았습니다.
- NUGUJU 로고는 직접 제작했습니다. 실행 코드의 메뉴·결제 이미지는 공개용 임시 벡터 리소스로 교체했습니다.
- README의 UI 이미지는 당시 PowerPoint 프로토타입을 캡처한 자료이며, 화면에 포함된 상품·결제 이미지의 원본 파일은 저장소에서 제공하지 않습니다.
- 공개 저장소는 비공개 아카이브의 과거 Git 이력을 복사하지 않고, 재작성한 코드부터 새 이력으로 구성합니다.

## 참고 및 출처

- 사업 안내: [2024 DSC공유대학 리빙랩 지원사업 안내](https://plus.cnu.ac.kr/_prog/_board/?GotoPage=21&code=sub07_0701&menu_dvs_cd=&mode=V&no=2501030&ntt_tag=&site_dvs=&site_dvs_cd=kr&skey=&sval=)

---

© 2024 NUGUJU 프로젝트 참여자. All rights reserved. 자세한 내용은 [LICENSE](LICENSE)를 참고하세요.
