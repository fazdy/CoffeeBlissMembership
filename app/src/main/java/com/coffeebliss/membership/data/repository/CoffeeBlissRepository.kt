package com.coffeebliss.membership.data.repository

import com.coffeebliss.membership.data.local.dao.MemberDao
import com.coffeebliss.membership.data.local.dao.TransactionDao
import com.coffeebliss.membership.data.local.entity.Member
import com.coffeebliss.membership.data.local.entity.Transaction
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CoffeeBlissRepository(
    private val memberDao: MemberDao,
    private val transactionDao: TransactionDao
) {

    val allMembers: Flow<List<Member>> = memberDao.getAllMembers()
    val memberCount: Flow<Int> = memberDao.getMemberCount()

    fun getMemberById(id: Int): Flow<Member?> = memberDao.getMemberById(id)

    fun getTransactionsByMember(memberId: Int): Flow<List<Transaction>> =
        transactionDao.getTransactionsByMember(memberId)

    suspend fun insertMember(member: Member): Long = memberDao.insertMember(member)

    /**
     * Menambah transaksi dan menghitung poin otomatis.
     * Aturan: setiap kelipatan Rp10.000 memperoleh 1 poin.
     */
    suspend fun addTransaction(memberId: Int, amount: Double) {
        val pointEarned = (amount / 10000).toInt()
        val date = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID")).format(Date())

        transactionDao.insertTransaction(
            Transaction(
                memberId = memberId,
                amount = amount,
                pointEarned = pointEarned,
                date = date
            )
        )

        // Perbarui total poin member
        val member = memberDao.getMemberByIdOnce(memberId)
        if (member != null) {
            memberDao.updateMember(member.copy(points = member.points + pointEarned))
        }
    }

    /**
     * Menukar poin dengan reward.
     * Mengembalikan true bila berhasil, false bila poin tidak mencukupi.
     */
    suspend fun redeemReward(memberId: Int, cost: Int): Boolean {
        val member = memberDao.getMemberByIdOnce(memberId)
        return if (member != null && member.points >= cost) {
            memberDao.updateMember(member.copy(points = member.points - cost))
            true
        } else {
            false
        }
    }
}