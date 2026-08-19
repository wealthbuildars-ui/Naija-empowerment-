package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    fun getUserByIdFlow(id: Int): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Int): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity): Long

    @Query("UPDATE users SET balance = :balance, payoutStatus = :status, isFeePaid = :isFeePaid, isVerified = :isVerified WHERE id = :id")
    suspend fun updatePayoutStatus(id: Int, balance: Double, status: String, isFeePaid: Boolean, isVerified: Boolean)

    @Query("SELECT * FROM users WHERE email != 'naijamining@gmail.com' ORDER BY timestamp DESC")
    fun getAllUsersFlow(): Flow<List<UserEntity>>

    @Query("UPDATE users SET payoutStatus = :status WHERE id = :id")
    suspend fun updateOnlyPayoutStatus(id: Int, status: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotification(notification: NotificationEntity): Long

    @Query("SELECT * FROM notifications WHERE userId = :userId ORDER BY timestamp DESC")
    fun getNotificationsForUser(userId: Int): Flow<List<NotificationEntity>>

    @Query("UPDATE notifications SET isRead = 1 WHERE userId = :userId")
    suspend fun markAllNotificationsAsRead(userId: Int)
}
