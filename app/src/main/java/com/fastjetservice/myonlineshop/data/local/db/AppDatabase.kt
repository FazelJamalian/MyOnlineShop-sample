package com.fastjetservice.myonlineshop.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.fastjetservice.myonlineshop.data.local.db.dao.CartDao
import com.fastjetservice.myonlineshop.data.local.db.dao.ProductDao
import com.fastjetservice.myonlineshop.data.local.db.dao.UserDao
import com.fastjetservice.myonlineshop.data.local.db.entity.CartEntity
import com.fastjetservice.myonlineshop.data.local.db.entity.ProductEntity
import com.fastjetservice.myonlineshop.data.local.db.entity.UserEntity

/**
 * پایگاه داده Room برای برنامه.
 *
 * این پایگاه داده اطلاعات مربوط به محصولات، کاربران و سبدهای خرید را ذخیره می‌کند. این به عنوان
 * منبع اصلی داده‌های محلی برای برنامه عمل می‌کند. پایگاه داده به صورت singleton پیاده‌سازی شده تا اطمینان حاصل شود
 * که تنها یک نمونه در طول چرخه حیات برنامه استفاده می‌شود.
 *
 * پایگاه داده شامل موجودیت‌های (entities) زیر است:
 * - [ProductEntity]: نمایانگر محصول در فروشگاه است.
 * - [UserEntity]: نمایانگر یک کاربر برنامه است.
 * - [CartEntity]: نمایانگر یک آیتم در سبد خرید کاربر است.
 *
 * پایگاه داده DAO های (Data Access Objects) زیر را برای تعامل با داده‌ها فراهم می‌کند:
 * - [ProductDao]: برای کوئری و مدیریت داده‌های محصول.
 * - [UserDao]: برای کوئری و مدیریت داده‌های کاربر.
 * - [CartDao]: برای کوئری و مدیریت داده‌های سبد خرید.
 */
@Database(
    entities = [ProductEntity::class, UserEntity::class, CartEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun userDao(): UserDao
    abstract fun CartDao(): CartDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}