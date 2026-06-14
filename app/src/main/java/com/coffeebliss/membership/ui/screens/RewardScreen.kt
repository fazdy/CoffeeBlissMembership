package com.coffeebliss.membership.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.coffeebliss.membership.CoffeeBlissApp
import com.coffeebliss.membership.ui.theme.CoffeeGreen
import com.coffeebliss.membership.ui.viewmodel.MemberDetailViewModel
import com.coffeebliss.membership.ui.viewmodel.MemberDetailViewModelFactory
import kotlinx.coroutines.launch

data class RewardItem(val name: String, val cost: Int)

private val rewardList = listOf(
    RewardItem("Espresso", 50),
    RewardItem("Cappuccino", 100),
    RewardItem("Latte Gratis", 150)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RewardScreen(navController: NavController, memberId: Int) {
    val context = LocalContext.current
    val app = context.applicationContext as CoffeeBlissApp
    val viewModel: MemberDetailViewModel =
        viewModel(factory = MemberDetailViewModelFactory(app.repository, memberId))

    val member by viewModel.member.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Redeem Reward") },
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
            Text(
                "Poin Anda: ${member?.points ?: 0}",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = CoffeeGreen
            )
            Spacer(Modifier.height(16.dp))

            rewardList.forEach { reward ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(reward.name, fontWeight = FontWeight.Bold)
                            Text("${reward.cost} Poin", fontSize = 12.sp)
                        }
                        Button(
                            onClick = {
                                viewModel.redeem(reward.cost) { success ->
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            if (success)
                                                "Berhasil menukar ${reward.name}!"
                                            else
                                                "Poin tidak mencukupi."
                                        )
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = CoffeeGreen)
                        ) { Text("Redeem") }
                    }
                }
            }
        }
    }
}