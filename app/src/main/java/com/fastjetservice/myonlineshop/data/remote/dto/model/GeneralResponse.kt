package com.fastjetservice.myonlineshop.data.remote.dto.model

import com.google.gson.annotations.SerializedName

/**
 * یک مدل پاسخ عمومی که می‌تواند برای عملیات‌هایی که فقط به یک پیام وضعیت نیاز دارند، استفاده شود.
 * (مثلاً پاسخ به درخواست ارسال OTP)
 */
data class GeneralResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String
)