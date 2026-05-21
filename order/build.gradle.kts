// order는 user, product, coupon 모듈의 '인터페이스'에만 의존한다
// → order 모듈 build.gradle에 명시된 것만 참조 가능 (The Wall)
// → user, product, coupon의 JPA Entity나 내부 구현은 여기서 볼 수 없다
dependencies {
    implementation(project(":common"))
    implementation(project(":user"))    // UserRepository 인터페이스만 사용
    implementation(project(":product")) // ProductRepository 인터페이스만 사용
    implementation(project(":coupon"))  // CouponRepository 인터페이스만 사용
    implementation("org.springframework:spring-context")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
