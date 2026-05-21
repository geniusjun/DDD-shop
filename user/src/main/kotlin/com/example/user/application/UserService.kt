package com.example.user.application

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import com.example.user.domain.PasswordEncoder
import com.example.user.domain.User
import com.example.user.domain.UserRepository
import org.springframework.stereotype.Service

// UserService는 User 도메인만 책임진다
// OrderService를 주입받지 않는다 → 순환 참조 원천 차단
// 도메인 간 오케스트레이션이 필요한 '회원 탈퇴'는 api 모듈의 UserApplicationService가 처리한다
// CQS 패턴을 적용한다면 **Service 형태가 아니라 **Updater / **Fetcher 처럼 나뉘어 질 수 있다.
@Service
class UserService (
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
) {
    fun register(email: String, rawPassword: String, name: String, phone: String?): User {
        if (userRepository.existsByEmail(email)) throw BusinessException(ErrorCode.EMAIL_ALREADY_EXISTS)
        val user = User.create(email, passwordEncoder.encode(rawPassword), name, phone)
        return userRepository.save(user)
    }

    fun login(email: String, rawPassword: String): User {
        val user = userRepository.findByEmail(email) ?: throw BusinessException(ErrorCode.INVALID_PASSWORD)
        if (!passwordEncoder.matches(rawPassword, user.encodedPassword)) throw BusinessException(ErrorCode.INVALID_PASSWORD)
        user.validateUsable()
        return user
    }

    fun getUser(userId: Long): User =
        userRepository.findById(userId) ?: throw BusinessException(ErrorCode.USER_NOT_FOUND)

    fun listUsers(): List<User> = userRepository.findAll()

    fun withdraw(userId: Long) {
        val user = getUser(userId)
        userRepository.save(user.withdraw())
    }

    fun usePoint(userId: Long, amount: Int): User {
        val user = getUser(userId)
        return userRepository.save(user.usePoint(amount))
    }

    fun earnPoint(userId: Long, amount: Int): User {
        val user = getUser(userId)
        return userRepository.save(user.earnPoint(amount))
    }
}
