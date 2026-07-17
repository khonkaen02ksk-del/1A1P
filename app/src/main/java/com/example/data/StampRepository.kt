package com.example.data

import kotlinx.coroutines.flow.Flow

class StampRepository(private val stampDao: StampDao) {
    val allStamps: Flow<List<Stamp>> = stampDao.getAllStamps()

    suspend fun insert(stamp: Stamp) {
        stampDao.insertStamp(stamp)
    }

    suspend fun clear() {
        stampDao.clearAllStamps()
    }

    suspend fun delete(qrcode: String) {
        stampDao.deleteStamp(qrcode)
    }
}
