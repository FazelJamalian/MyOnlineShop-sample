package com.fastjetservice.myonlineshop.data.local.ds

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class DataStoreManager @Inject constructor(@param:ApplicationContext private val context: Context) {
    // ساخت یک نمونه از Preferences DataStore با نام "prefs"
    // این نمونه برای ذخیره و بازیابی داده‌های ساده (key-value) به صورت غیرهمزمان و ایمن استفاده می‌شود.
    private val Context.dataStore by preferencesDataStore("prefs")

    // تعریف یک کلید از نوع boolean برای ذخیره وضعیت لاگین کاربر
    // این کلید برای دسترسی به مقدار ذخیره شده در DataStore استفاده می‌شود.
    private val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")

    suspend fun saveLoginState(isLoggedIn: Boolean) {
        context.dataStore.edit { it[IS_LOGGED_IN] = isLoggedIn }
    }

    fun getLoginState(): Flow<Boolean> = context.dataStore.data.map { it[IS_LOGGED_IN] ?: false }
}
