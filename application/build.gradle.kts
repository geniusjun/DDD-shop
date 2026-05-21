plugins {
    kotlin("plugin.spring")
}
// application: 도메인 서비스를 조합하는 오케스트레이션 레이어
// HTTP, JPA 등 기술 의존성 없이 순수 비즈니스 흐름만 담는다
// → 여러 진입점(api, batch, cli)이 이 모듈을 공유할 수 있다
dependencies {
    implementation(project(":common"))
    implementation(project(":user"))
    implementation(project(":product"))
    implementation(project(":coupon"))
    implementation(project(":order"))
    implementation("org.springframework:spring-context") // @Service
    implementation(kotlin("stdlib"))
}
repositories {
    mavenCentral()
}