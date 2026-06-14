package com.coffeebliss.membership.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.coffeebliss.membership.data.local.entity.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Insert
    suspend fun insertTransaction(transaction: Transaction)

    @Query("SELECT * FROM transactions WHERE memberId = :memberId ORDER BY id DESC")
    fun getTransactionsByMember(memberId: Int): Flow<List<Transaction>>
}