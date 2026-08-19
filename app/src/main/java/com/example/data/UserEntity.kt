package com.example.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "users",
    indices = [Index(value = ["email"], unique = true)]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val email: String,
    val password: String,
    val nin: String = "",
    val bvn: String = "",
    val bankName: String = "",
    val accountNumber: String = "",
    val balance: Double = 200000.0,
    val isFeePaid: Boolean = false,
    val isVerified: Boolean = false,
    val payoutStatus: String = "LOCKED", // "LOCKED", "PENDING_VERIFICATION", "PROCESSING", "DISBURSED"
    val timestamp: Long = System.currentTimeMillis()
)
