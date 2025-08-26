package com.example.spendwise_expensetrackerapp.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.spendwise_expensetrackerapp.entity.TransactionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    // get all transaction
    @Query("Select * from TransactionEntity")
    fun getAllTransactions(): Flow<List<TransactionEntity>>

    // insert
    @Insert
    suspend fun insertTransaction(transaction: TransactionEntity)

    @Query("SELECT SUM(CASE WHEN type = 'CREDIT' THEN amount ELSE -amount END) FROM TransactionEntity")
    suspend fun getTotalBalance(): Double?


    @Query("SELECT date FROM TransactionEntity ORDER BY id DESC LIMIT 1")
    suspend fun getLastUpdatedDate(): String?

}
