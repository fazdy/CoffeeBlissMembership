package com.coffeebliss.membership.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coffeebliss.membership.data.local.entity.Member
import com.coffeebliss.membership.data.repository.CoffeeBlissRepository
import kotlinx.coroutines.launch

class AddMemberViewModel(
    private val repository: CoffeeBlissRepository
) : ViewModel() {

    fun saveMember(
        name: String,
        email: String,
        phone: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            repository.insertMember(
                Member(name = name, email = email, phone = phone, points = 0)
            )
            onSuccess()
        }
    }
}