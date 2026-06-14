package com.coffeebliss.membership.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.coffeebliss.membership.data.repository.CoffeeBlissRepository

class HomeViewModelFactory(
    private val repository: CoffeeBlissRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HomeViewModel(repository) as T
    }
}

class AddMemberViewModelFactory(
    private val repository: CoffeeBlissRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AddMemberViewModel(repository) as T
    }
}

class MemberDetailViewModelFactory(
    private val repository: CoffeeBlissRepository,
    private val memberId: Int
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MemberDetailViewModel(repository, memberId) as T
    }
}