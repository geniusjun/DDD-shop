apply(plugin = "kotlin-spring")
apply(plugin = "kotlin-jpa")

dependencies {
    implementation(project(":user"))
    implementation(project(":product"))
    implementation(project(":coupon"))
    implementation(project(":order"))

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("com.h2database:h2")
}
