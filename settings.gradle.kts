rootProject.name = "good-example"

// 모듈 목록 = 이 프로젝트의 의존성 지도
// 여기 없는 모듈은 서로 참조 자체가 불가능하다 (The Wall)
include(
    "common",                  // 공통 예외/코드 — 최소한으로 유지
    "user",                    // User 도메인
    "product",                 // Product 도메인
    "coupon",                  // Coupon 도메인
    "order",                   // Order 도메인 (user, product, coupon에 의존)
    "application",             // 도메인 서비스 오케스트레이션 — 진입점(api, batch 등)이 공유
    "infra",                   // 이메일/암호화 구현체
    "infra-persistence",       // JPA 엔티티·레포지토리 — api/application 컴파일 클래스패스에서 차단
    "api"                      // Spring Boot 실행 진입점
)
