apply(plugin = "kotlin-spring")

dependencies {
    // implementation: infra-persistence 타입이 api/application 컴파일 클래스패스에 노출되지 않음
    implementation(project(":infra-persistence"))

    implementation(project(":user"))   // PasswordEncoder 인터페이스
    implementation(project(":order"))  // NotificationPort 인터페이스

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-mail")
    implementation("org.springframework.security:spring-security-crypto")
}
