package com.coffeebliss.membership.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.coffeebliss.membership.data.local.entity.Member
import kotlinx.coroutines.flow.Flow

@Dao
interface MemberDao {

    @Insert
    suspend fun insertMember(member: Member): Long

    @Update
    suspend fun updateMember(member: Member)

    @Query("SELECT * FROM members ORDER BY id DESC")
    fun getAllMembers(): Flow<List<Member>>

    @Query("SELECT * FROM members WHERE id = :memberId")
    fun getMemberById(memberId: Int): Flow<Member?>

    // Versi sekali ambil (one-shot) untuk keperluan update poin di repository
    @Query("SELECT * FROM members WHERE id = :memberId")
    suspend fun getMemberByIdOnce(memberId: Int): Member?

    @Query("SELECT COUNT(*) FROM members")
    fun getMemberCount(): Flow<Int>
}