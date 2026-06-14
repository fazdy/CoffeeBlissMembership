package com.coffeebliss.membership.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.coffeebliss.membership.CoffeeBlissApp
import com.coffeebliss.membership.ui.components.formatMemberId
import com.coffeebliss.membership.ui.components.generateQrCode
import com.coffeebliss.membership.ui.components.memberStatus
import com.coffeebliss.membership.ui.navigation.Screen
import com.coffeebliss.membership.ui.theme.Cream
import com.coffeebliss.membership.ui.theme.CoffeeGreen
import com.coffeebliss.membership.ui.viewmodel.MemberDetailViewModel
import com.coffeebliss.membership.ui.viewmodel.MemberDetailViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemberCardScreen(navController: NavController, memberId: Int) {
    val context = LocalContext.current
    val app = context.applicationContext as CoffeeBlissApp
    val viewModel: MemberDetailViewModel =
        viewModel(factory = MemberDetailViewModelFactory(app.repository, memberId))

    val member by viewModel.member.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kartu Member") },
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
        member?.let { m ->
            val qrContent = "${formatMemberId(m.id)}|${m.name}"
            val qrBitmap = remember(qrContent) { generateQrCode(qrContent, 400) }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Kartu Digital
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CoffeeGreen)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "COFFEE BLISS",
                            color = Cream,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text("MEMBER CARD", color = Cream, fontSize = 12.sp)
                        Spacer(Modifier.height(16.dp))

                        Box(
                            modifier = Modifier
                                .size(180.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Cream),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                bitmap = qrBitmap.asImageBitmap(),
                                contentDescription = "QR Code Member",
                                modifier = Modifier.size(160.dp)
                            )
                        }

                        Spacer(Modifier.height(16.dp))
                        Text(
                            m.name.uppercase(),
                            color = Cream,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text("ID: ${formatMemberId(m.id)}", color = Cream, fontSize = 13.sp)
                        Text("Status: ${memberStatus(m.points)}", color = Cream, fontSize = 13.sp)
                        Spacer(Modifier.height(12.dp))
                        Text("POINTS", color = Cream, fontSize = 12.sp)
                        Text(
                            "${m.points}",
                            color = Cream,
                            fontWeight = FontWeight.Bold,
                            fontSize = 32.sp
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Tombol aksi
                Button(
                    onClick = { navController.navigate(Screen.Transaction.createRoute(m.id)) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = CoffeeGreen)
                ) { Text("Tambah Transaksi & Riwayat") }

                Spacer(Modifier.height(12.dp))

                OutlinedButton(
                    onClick = { navController.navigate(Screen.Reward.createRoute(m.id)) },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Tukar Reward") }
            }
        } ?: Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = CoffeeGreen)
        }
    }
}