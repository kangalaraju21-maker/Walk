package com.example.ui.walk

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.UserProfile
import com.example.ui.theme.*

@Composable
fun RewardsScreen(
  userProfile: UserProfile,
  onBack: () -> Unit
) {
  var showRedeemDialog by remember { mutableStateOf(false) }
  var selectedReward by remember { mutableStateOf("") }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Top Bar
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(onClick = onBack) {
        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onSurface)
      }
      Text("Rewards", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      Spacer(Modifier.width(48.dp))
    }

    // Your Coins Banner Card
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = Color.Transparent),
      modifier = Modifier.fillMaxWidth()
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .background(Brush.linearGradient(listOf(DeepNavy, ElectricBlue)))
          .padding(24.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Your Coins", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
            Text("${userProfile.walkingPoints}", color = PremiumGold, fontSize = 38.sp, fontWeight = FontWeight.ExtraBold)
          }
          Icon(Icons.Default.MonetizationOn, contentDescription = "Coins", tint = PremiumGold, modifier = Modifier.size(56.dp))
        }
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text("Redeem & Win", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      TextButton(onClick = {}) { Text("View All", color = ElectricBlue) }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      RedeemCard("Mobile Recharge", Icons.Default.PhoneAndroid, Modifier.weight(1f)) {
        selectedReward = "Mobile Recharge"
        showRedeemDialog = true
      }
      RedeemCard("Amazon Voucher", Icons.Default.ShoppingBag, Modifier.weight(1f)) {
        selectedReward = "Amazon Voucher"
        showRedeemDialog = true
      }
      RedeemCard("Flipkart Voucher", Icons.Default.LocalMall, Modifier.weight(1f)) {
        selectedReward = "Flipkart Voucher"
        showRedeemDialog = true
      }
      RedeemCard("Paytm Cash", Icons.Default.AccountBalanceWallet, Modifier.weight(1f)) {
        selectedReward = "Paytm Cash"
        showRedeemDialog = true
      }
    }

    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text("Transaction History", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      TextButton(onClick = {}) { Text("View All", color = ElectricBlue) }
    }

    LazyColumn(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      items(
        listOf(
          Triple("Daily Steps Reward", "Today, 08:30 AM" to "+20", EmeraldGreen),
          Triple("Challenge Reward", "Today, 07:15 AM" to "+100", PremiumGold),
          Triple("Referral Bonus", "Yesterday, 06:45 PM" to "+50", ElectricBlue)
        )
      ) { item ->
        TransactionCard(item.first, item.second.first, item.second.second, item.third)
      }
    }
  }

  if (showRedeemDialog) {
    AlertDialog(
      onDismissRequest = { showRedeemDialog = false },
      title = { Text("Redeem $selectedReward") },
      text = { Text("Exchange your coins for $selectedReward. Processed instantly.") },
      confirmButton = {
        Button(onClick = { showRedeemDialog = false }) { Text("Confirm") }
      },
      dismissButton = {
        TextButton(onClick = { showRedeemDialog = false }) { Text("Cancel") }
      }
    )
  }
}

@Composable
fun RedeemCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
  Card(
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = modifier,
    onClick = onClick
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Icon(icon, contentDescription = title, tint = ElectricBlue, modifier = Modifier.size(28.dp))
      Text(title, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface, maxLines = 1)
    }
  }
}

@Composable
fun TransactionCard(title: String, time: String, amount: String, color: Color) {
  Card(
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
        Text(time, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
      }
      Text(amount, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = color)
    }
  }
}
