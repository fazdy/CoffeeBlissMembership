package com.coffeebliss.membership.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.coffeebliss.membership.CoffeeBlissApp
import com.coffeebliss.membership.ui.theme.CoffeeGreen
import com.coffeebliss.membership.ui.viewmodel.MemberDetailViewModel
import com.coffeebliss.membership.ui.viewmodel.MemberDetailViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreen(navController: NavController, memberId: Int) {
    val context = LocalContext.current
    val app = context.applicationContext as CoffeeBlissApp
    val viewModel: MemberDetailViewModel =
        viewModel(factory = MemberDetailViewModelFactory(app.repository, memberId))

    val transactions by viewModel.transactions.collectAsStateWithLifecycle()

    var amountText by remember { mutableStateOf("") }
    val amount = amountText.toDoubleOrNull() ?: 0.0
    val previewPoint = (amount / 10000).toInt()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Transaksi") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CoffeeGreen,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = amountText,
                onValueChange = { input -> amountText = input.filter { it.isDigit() } },
                label = { Text("Nominal Pembelian (Rp)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Poin Didapat: $previewPoint",
                fontWeight = FontWeight.Bold,
                color = CoffeeGreen
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    if (amount > 0) {
                        viewModel.addTransaction(amount)
                        amountText = ""
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = CoffeeGreen)
            ) { Text("Simpan Transaksi", fontWeight = FontWeight.Bold) }

            Spacer(Modifier.height(24.dp))
            Text("Riwayat Transaksi", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(8.dp))

            if (transactions.isEmpty()) {
                Text("Belum ada transaksi.")
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(transactions) { trx ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        "Rp ${"%,.0f".format(trx.amount)}",
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(trx.date, fontSize = 12.sp)
                                }
                                Text(
                                    "+${trx.pointEarned} Poin",
                                    color = CoffeeGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}