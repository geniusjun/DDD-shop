// [마무리] common 모듈은 최대한 가볍게
// 모든 모듈이 의존하므로 여기서 변경이 생기면 전체 모듈이 재빌드됨
// → 애매한 공통 코드는 각 도메인에 중복을 허용하는 게 낫다
dependencies {
    implementation("org.springframework:spring-web") // HttpStatus 사용
}
