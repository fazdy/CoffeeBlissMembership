package com.coffeebliss.membership.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coffeebliss.membership.data.local.entity.Member
import com.coffeebliss.membership.data.local.entity.Transaction
import com.coffeebliss.membership.data.repository.CoffeeBlissRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MemberDetailViewModel(
    private val repository: CoffeeBlissRepository,
    private val memberId: Int
) : ViewModel() {

    val member: StateFlow<Member?> = repository.getMemberById(memberId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    val transactions: StateFlow<List<Transaction>> =
        repository.getTransactionsByMember(memberId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun addTransaction(amount: Double) {
        viewModelScope.launch {
            repository.addTransaction(memberId, amount)
        }
    }

    fun redeem(cost: Int, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val success = repository.redeemReward(memberId, cost)
            onResult(success)
        }
    }
}