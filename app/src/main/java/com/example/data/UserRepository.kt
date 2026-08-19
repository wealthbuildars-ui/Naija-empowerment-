package com.example.data

import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {
    suspend fun getUserByEmail(email: String): UserEntity? {
        return userDao.getUserByEmail(email)
    }

    fun getUserByIdFlow(id: Int): Flow<UserEntity?> {
        return userDao.getUserByIdFlow(id)
    }

    suspend fun getUserById(id: Int): UserEntity? {
        return userDao.getUserById(id)
    }

    suspend fun insertUser(user: UserEntity): Long {
        return userDao.insertUser(user)
    }

    suspend fun updatePayoutStatus(id: Int, balance: Double, status: String, isFeePaid: Boolean, isVerified: Boolean) {
        userDao.updatePayoutStatus(id, balance, status, isFeePaid, isVerified)
    }

    fun getAllUsersFlow(): Flow<List<UserEntity>> {
        return userDao.getAllUsersFlow()
    }

    suspend fun updateOnlyPayoutStatus(id: Int, status: String) {
        userDao.updateOnlyPayoutStatus(id, status)
    }

    suspend fun insertNotification(notification: NotificationEntity): Long {
        return userDao.insertNotification(notification)
    }

    fun getNotificationsForUser(userId: Int): Flow<List<NotificationEntity>> {
        return userDao.getNotificationsForUser(userId)
    }

    suspend fun markAllNotificationsAsRead(userId: Int) {
        userDao.markAllNotificationsAsRead(userId)
    }
}
