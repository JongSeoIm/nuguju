# 주문 흐름과 설계 판단

이 문서는 NUGUJU 공개용 구현의 주문 흐름, 코드 역할과 주요 설계 판단을 실제 코드 기준으로 설명합니다.

## 주문 흐름

| 단계 | 화면 동작 | 상태 변경 또는 검증 |
| --- | --- | --- |
| 1. 메뉴 탐색 | 커피·음료·차·디저트 탭에서 메뉴 선택 | `MenuCatalog`의 메뉴 ID로 상품 조회 |
| 2. 옵션 선택 | 음료는 온도와 농도·샷 옵션 선택, 디저트는 옵션 단계 생략 | 필수 옵션이 없으면 장바구니 추가 차단 |
| 3. 장바구니 | 수량 증가·감소, 항목 삭제, 전체 삭제 | `OrderCart`가 항목별 수량과 옵션 상태 변경 |
| 4. 주문 확인 | 총 수량과 결제 금액 확인 | `OrderPricing`으로 합계 재계산 |
| 5. 이용 장소 | 매장 또는 포장 선택 | 선택하지 않으면 결제 단계 진입 차단 |
| 6. 결제·완료 | 카드 승인 요청 후 완료 화면 표시 | 장바구니 초기화 후 완료 화면 자동 종료 |

메뉴 선택은 [`MenuPageFragment`](../app/src/main/java/com/nuguju/kiosk/ui/menu/MenuPageFragment.kt)에서 시작하고, 옵션·주문 확인·이용 장소·결제 화면은 `DialogFragment`를 순서대로 열어 연결합니다.

## 패키지별 역할

| 패키지 | 책임 | 주요 코드 |
| --- | --- | --- |
| `data` | 메뉴 ID, 이름, 가격, 카테고리와 이미지 리소스의 단일 원본 제공 | [`MenuCatalog.kt`](../app/src/main/java/com/nuguju/kiosk/data/MenuCatalog.kt) |
| `domain` | Android 화면에 의존하지 않는 주문 항목, 옵션, 장바구니 상태와 금액 계산 | [`OrderCart.kt`](../app/src/main/java/com/nuguju/kiosk/domain/OrderCart.kt), [`OrderPricing.kt`](../app/src/main/java/com/nuguju/kiosk/domain/OrderPricing.kt) |
| `ui/menu` | 카테고리별 메뉴 카드와 공통 선택 동작 연결 | [`MenuPageFragment.kt`](../app/src/main/java/com/nuguju/kiosk/ui/menu/MenuPageFragment.kt) |
| `ui/order` | 주문 세션의 장바구니 소유, 목록 표시와 사용자 동작 처리 | [`MainActivity.kt`](../app/src/main/java/com/nuguju/kiosk/ui/order/MainActivity.kt) |
| `ui/checkout` | 옵션, 주문 확인, 이용 장소, 결제와 완료 화면의 단계별 표시 | [`MenuOptionDialogFragment.kt`](../app/src/main/java/com/nuguju/kiosk/ui/checkout/MenuOptionDialogFragment.kt) |

## 상태 관리

`MainActivity`는 주문 세션 하나에 해당하는 `OrderCart` 인스턴스를 소유합니다. 메뉴 화면과 결제 화면은 Activity의 장바구니 구현을 직접 알지 않고 [`OrderHost`](../app/src/main/java/com/nuguju/kiosk/ui/OrderHost.kt)를 통해 조회와 변경을 요청합니다.

`OrderCart.snapshot()`은 내부 목록의 복사본을 반환합니다. 화면 어댑터가 전달받은 목록 자체를 변경하지 못하게 하고, 수량 변경과 삭제가 항상 `OrderCart`를 거치도록 하기 위한 선택입니다. 각 메뉴 선택은 별도 `CartLine`으로 저장되므로 같은 메뉴라도 옵션이 다르면 독립적으로 수량을 조절할 수 있습니다.

장바구니는 메모리에만 존재합니다. 별도 저장소나 서버 동기화를 두지 않아 구현이 단순하지만, 화면을 닫거나 앱 프로세스가 종료되면 주문 상태가 사라집니다. 실제 서비스로 확장한다면 `ViewModel`과 영속 저장소를 통해 화면 재생성과 프로세스 종료에 대응해야 합니다.

## 메뉴와 옵션 모델링

메뉴 정보는 `MenuCatalog` 한 곳에서 관리하고 화면에서는 메뉴 ID만 사용합니다. 카테고리 화면마다 상품 객체와 가격을 중복 생성하지 않아 표시 정보와 주문 계산이 서로 달라질 가능성을 줄였습니다.

`OptionMode.BEVERAGE` 메뉴는 온도와 농도·샷 선택이 모두 필요합니다. `OptionMode.NONE`인 디저트는 옵션 영역을 숨기고 바로 장바구니에 추가할 수 있습니다. 옵션 추가 금액은 `StrengthOption`에 두고, [`OrderPricing`](../app/src/main/java/com/nuguju/kiosk/domain/OrderPricing.kt)이 기본 가격과 옵션 가격에 수량을 적용합니다.

## UI와 도메인의 경계

Android View 탐색, 클릭 처리와 화면 전환은 `ui` 패키지에 남기고, 수량과 합계 규칙은 `domain` 패키지로 분리했습니다. 이 경계 덕분에 장바구니와 금액 계산은 Android 기기 없이 JVM 단위 테스트로 검증할 수 있습니다.

현재 구조는 프로토타입 규모를 고려해 별도 의존성 주입 프레임워크나 데이터베이스를 사용하지 않습니다. 대신 `OrderHost` 인터페이스를 작은 경계로 두어 Fragment와 Activity의 결합을 제한했습니다. 화면과 상태가 더 복잡해지면 `ViewModel`, 단방향 상태 흐름과 저장소 계층을 도입하는 편이 적합합니다.

## 결제 범위

카드 결제 화면은 실제 카드 단말기나 결제 API를 호출하지 않습니다. 승인 버튼을 누르면 주문 완료 흐름을 보여주고 장바구니를 비우는 UI 시뮬레이션입니다. 따라서 결제 승인, 오류 처리, 취소와 영수증 발행은 구현 범위에 포함되지 않습니다.

## 공개용 재구성 기준

프로젝트 당시 자료는 비공개 아카이브에 유지하고, 공개 저장소는 다음 기준으로 다시 구성했습니다.

- 당시 UI 프로토타입과 주문 요구사항은 유지
- 참고 프로젝트 식별자와 기존 구조에 의존하지 않도록 Kotlin 코드 재작성
- 출처가 불명확한 메뉴·결제 원본 이미지는 공개 코드에서 제외
- 메뉴·결제 이미지는 자체 제작한 임시 벡터 리소스로 대체
- 장바구니 규칙을 화면 코드에서 분리하고 경계 조건 단위 테스트 추가
- 공개 저장소는 재작성된 코드부터 시작하는 별도 Git 이력 사용

자동 검증은 [Android CI](../.github/workflows/android-ci.yml)에서 JDK 17로 단위 테스트, Android Lint와 디버그 APK 빌드를 실행합니다.
