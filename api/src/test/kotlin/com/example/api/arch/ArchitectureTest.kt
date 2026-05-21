package com.example.api.arch

import com.tngtech.archunit.junit.AnalyzeClasses
import com.tngtech.archunit.junit.ArchTest
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses

// api 모듈의 테스트 클래스패스에는 모든 모듈의 컴파일 결과가 올라온다.
// ArchUnit은 그 클래스들을 바이트코드 수준에서 분석해 의존 관계를 검사한다.
@AnalyzeClasses(packages = ["com.example"])
class ArchitectureTest {

    companion object {

        // ──────────────────────────────────────────────────────────────────
        // Rule 1. api → Repository 직접 참조 금지
        //
        // Controller는 ApplicationService / DomainService를 통해야 한다.
        // UserRepository를 직접 주입받으면 Service의 비즈니스 로직이 우회된다.
        // ──────────────────────────────────────────────────────────────────
        @JvmField
        @ArchTest
        val `api must not directly access repositories` =
            noClasses().that().resideInAPackage("com.example.api..")
                .should().dependOnClassesThat().haveSimpleNameEndingWith("Repository")
                .because(
                    "api 레이어는 *Repository를 직접 주입받지 않고 " +
                    "*Service 또는 *ApplicationService를 통해야 합니다"
                )

        // ──────────────────────────────────────────────────────────────────
        // Rule 2. application → Repository 직접 참조 금지
        //
        // ApplicationService는 DomainService를 조율하는 역할만 한다.
        // Repository를 직접 쓰면 도메인 로직이 application 레이어로 새어 나온다.
        // ──────────────────────────────────────────────────────────────────
        @JvmField
        @ArchTest
        val `application must not directly access repositories` =
            noClasses().that().resideInAPackage("com.example.application..")
                .should().dependOnClassesThat().haveSimpleNameEndingWith("Repository")
                .because(
                    "application 레이어는 *Repository를 직접 주입받지 않고 " +
                    "Domain *Service를 통해야 합니다"
                )

        // ──────────────────────────────────────────────────────────────────
        // Rule 3. 도메인 모듈 → 상위 레이어 참조 금지 (역방향 의존 방지)
        //
        // user / product / coupon / order 도메인은 application·api·infra를
        // 알아서는 안 된다. 도메인이 인프라에 의존하면 DIP가 깨진다.
        // ──────────────────────────────────────────────────────────────────
        @JvmField
        @ArchTest
        val `domain must not depend on upper layers` =
            noClasses().that().resideInAnyPackage(
                "com.example.user..",
                "com.example.product..",
                "com.example.coupon..",
                "com.example.order..",
            ).should().dependOnClassesThat().resideInAnyPackage(
                "com.example.api..",
                "com.example.application..",
                "com.example.infra..",
            ).because("도메인 모듈은 api·application·infra를 알아서는 안 됩니다")
    }
}
