# DDD-shop

DDD(Domain-Driven Design) 기반 멀티모듈 쇼핑몰 프로젝트입니다.
Kotlin + Spring Boot 3.4 + Gradle Kotlin DSL로 구성되어 있으며, 모니터링(Grafana, Prometheus) 구축 실습을 진행합니다.

---

## 기술 스택

- **Language:** Kotlin
- **Framework:** Spring Boot 3.4.1
- **Build:** Gradle Kotlin DSL
- **DB:** H2 In-Memory
- **Auth:** JWT (HS256)
- **Architecture:** Multi-module DDD

---

## 모듈 구조

```
              common
                ↑
       user   product   coupon
         ↑       ↑        ↑
              order
                ↑
               infra
                ↑
                api
```

| 모듈 | 역할 |
|---|---|
| `common` | 공통 예외, 에러 코드 |
| `user` | 회원 가입, 로그인, 프로필 관리 |
| `product` | 상품 등록, 조회 |
| `coupon` | 쿠폰 발급 및 관리 |
| `order` | 주문, 주문 취소 (user, product, coupon에 의존) |
| `infra` | 이메일, 암호화 등 인프라 구현체 |
| `infra-persistence` | JPA 엔티티, 리포지토리 구현 |
| `application` | 도메인 서비스 오케스트레이션 |
| `api` | Spring Boot 실행 진입점, REST Controller |

---

## API 엔드포인트

### User
| Method | Path | 설명 |
|---|---|---|
| POST | `/api/users/register` | 회원가입 |
| POST | `/api/users/login` | 로그인 (JWT 발급) |
| GET | `/api/users` | 전체 사용자 조회 |
| GET | `/api/users/me` | 내 프로필 조회 |
| DELETE | `/api/users/me` | 회원 탈퇴 |

### Product
| Method | Path | 설명 |
|---|---|---|
| POST | `/api/products` | 상품 등록 |
| GET | `/api/products` | 상품 목록 조회 (카테고리 필터) |
| GET | `/api/products/{id}` | 상품 상세 조회 |

### Order
| Method | Path | 설명 |
|---|---|---|
| POST | `/api/orders` | 주문하기 |
| GET | `/api/orders/me` | 내 주문 목록 |
| DELETE | `/api/orders/{orderId}` | 주문 취소 |

---

## 실행 방법

```bash
# JDK 21 필요
./gradlew :api:bootRun
```

H2 인메모리 DB를 사용하므로 별도 DB 설치가 필요 없습니다.

---

## 모니터링 (예정)

Grafana + Prometheus + Loki를 활용한 로그 모니터링 및 메트릭 수집을 구축할 예정입니다.
