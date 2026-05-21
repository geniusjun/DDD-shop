apply(plugin = "org.springframework.boot")
apply(plugin = "kotlin-spring")

// api: HTTP 어댑터 — Controller, DTO, Auth, Security
// 오케스트레이션은 application 모듈에 위임하고, DI 조립만 담당한다
dependencies {
    implementation(project(":common"))
    implementation(project(":user"))    // Controller/DTO에서 User 타입 직접 참조
    implementation(project(":product")) // Controller/DTO에서 Product 타입 직접 참조
    implementation(project(":coupon"))
    implementation(project(":order"))   // Controller/DTO에서 Order 타입 직접 참조
    implementation(project(":application")) // 오케스트레이션 서비스
    implementation(project(":infra"))   // DI 조립 (구현체 바인딩)

    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-security")

    // JWT 파싱/생성
    implementation("io.jsonwebtoken:jjwt-api:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.12.6")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.12.6")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("com.tngtech.archunit:archunit-junit5:1.3.0")
}
