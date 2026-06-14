package com.coffeebliss.membership

import android.app.Application
import com.coffeebliss.membership.data.local.AppDatabase
import com.coffeebliss.membership.data.repository.CoffeeBlissRepository

class CoffeeBlissApp : Application() {

    private val database by lazy { AppDatabase.getDatabase(this) }

    val repository by lazy {
        CoffeeBlissRepository(
            memberDao = database.memberDao(),
            transactionDao = database.transactionDao()
        )
    }
}