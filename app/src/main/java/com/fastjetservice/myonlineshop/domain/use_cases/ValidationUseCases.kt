package com.fastjetservice.myonlineshop.domain.use_cases

import android.util.Patterns
import javax.inject.Inject

/**
 * یک مدل داده برای نگهداری نتیجه یک عملیات اعتبارسنجی.
 */
data class ValidationResult(
    val isSuccessful: Boolean,
    val errorMessage: String? = null
)

/**
 * این Use Case وظیفه اعتبارسنجی فرمت ایمیل را بر عهده دارد.
 */
class ValidateEmailUseCase @Inject constructor() {
    operator fun invoke(email: String): ValidationResult {
        if (email.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = "ایمیل نمی‌تواند خالی باشد"
            )
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = "فرمت ایمیل نامعتبر است"
            )
        }
        return ValidationResult(isSuccessful = true)
    }
}

/**
 * این Use Case وظیفه اعتبارسنجی شماره تلفن همراه ایران را بر عهده دارد.
 */
/*class ValidatePhoneNumberUseCase @Inject constructor() {
    operator fun invoke(phoneNumber: String): ValidationResult {
        // الگوی ساده برای شماره موبایل ایران: شروع با 09 و مجموعاً 11 رقم
        val pattern = Regex("^09[0-9]{9}$")

        if (phoneNumber.isBlank()) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = "شماره تلفن نمی‌تواند خالی باشد"
            )
        }

        if (!pattern.matches(phoneNumber)) {
            return ValidationResult(
                isSuccessful = false,
                errorMessage = "فرمت شماره موبایل ایران نامعتبر است"
            )
        }

        return ValidationResult(isSuccessful = true)
    }
}*/

/**
 * این Use Case بررسی می‌کند که آیا ورودی، یا یک ایمیل معتبر است
 */
class ValidateEmailOrPhoneNumberUseCase @Inject constructor(
    private val validateEmailUseCase: ValidateEmailUseCase,
//    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase
) {
    operator fun invoke(input: String): ValidationResult {
        if (input.isBlank()) {
            return ValidationResult(isSuccessful = false, errorMessage = "ورودی نمی‌تواند خالی باشد")
        }

        val isEmail = validateEmailUseCase(input).isSuccessful
       // val isPhone = validatePhoneNumberUseCase(input).isSuccessful

        return if (isEmail /*|| isPhone*/) {
            ValidationResult(isSuccessful = true)
        } else {
            ValidationResult(isSuccessful = false, errorMessage = "لطفا ایمیل معتبر وارد کنید")
        }
    }
}
