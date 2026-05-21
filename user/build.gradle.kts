// user 도메인: Spring Data JPA, Hibernate 의존성 없음
// → 도메인 로직이 인프라 기술에 오염되지 않는다 (DIP)
// → infra 없이도 단독으로 테스트 가능
dependencies {
    implementation(project(":common"))
    implementation("org.springframework:spring-context") // @Service 사용

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
