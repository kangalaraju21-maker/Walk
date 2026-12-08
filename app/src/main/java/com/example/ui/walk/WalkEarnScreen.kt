package com.example.ui.walk

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.UserProfile
import com.example.ui.theme.*

@Composable
fun WalkEarnScreen(
  userProfile: UserProfile,
  onSimulateWalk: () -> Unit
) {
  var selectedMainTab by remember { mutableStateOf(0) } // 0: Challenge, 1: Rewards
  var challengeTab by remember { mutableStateOf(0) } // 0: Active, 1: Upcoming, 2: Completed
  var showRedeemDialog by remember { mutableStateOf(false) }
  var selectedRewardItem by remember { mutableStateOf("") }

  val scrollState = rememberScrollState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(scrollState)
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Top Tabs: Challenge / Rewards
    TabRow(
      selectedTabIndex = selectedMainTab,
      containerColor = MaterialTheme.colorScheme.surface,
      contentColor = ElectricBlue
    ) {
      Tab(
        selected = selectedMainTab == 0,
        onClick = { selectedMainTab = 0 },
        text = { Text("Challenge", fontWeight = FontWeight.Bold) }
      )
      Tab(
        selected = selectedMainTab == 1,
        onClick = { selectedMainTab = 1 },
        text = { Text("Rewards", fontWeight = FontWeight.Bold) }
      )
    }

    if (selectedMainTab == 0) {
      // Challenge Screen Mockup
      TabRow(
        selectedTabIndex = challengeTab,
        containerColor = Color.Transparent,
        contentColor = ElectricBlue,
        indicator = {}
      ) {
        Tab(selected = challengeTab == 0, onClick = { challengeTab = 0 }) { Text("Active", fontWeight = FontWeight.Bold, color = if (challengeTab == 0) ElectricBlue else Color.Gray, modifier = Modifier.padding(8.dp)) }
        Tab(selected = challengeTab == 1, onClick = { challengeTab = 1 }) { Text("Upcoming", fontWeight = FontWeight.Bold, color = if (challengeTab == 1) ElectricBlue else Color.Gray, modifier = Modifier.padding(8.dp)) }
        Tab(selected = challengeTab == 2, onClick = { challengeTab = 2 }) { Text("Completed", fontWeight = FontWeight.Bold, color = if (challengeTab == 2) ElectricBlue else Color.Gray, modifier = Modifier.padding(8.dp)) }
      }

      // Daily Challenge Banner Card (Gold gradient)
      Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = Modifier.fillMaxWidth()
      ) {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .background(Brush.linearGradient(listOf(Color(0xFFFFEEB3), Color(0xFFFFD54F))))
            .padding(20.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
              Text("Daily Challenge", fontSize = 12.sp, color = Color.DarkGray, fontWeight = FontWeight.SemiBold)
              Text("10,000 Steps Challenge", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Color.Black)
              Spacer(Modifier.height(8.dp))
              Text("Ends in", fontSize = 11.sp, color = Color.DarkGray)
              Text("06 : 12 : 45", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = EmergencyRed)
            }
            Icon(Icons.Default.EmojiEvents, contentDescription = "Trophy", tint = Color(0xFFB78103), modifier = Modifier.size(64.dp))
          }
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text("Leaderboard", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        TextButton(onClick = {}) { Text("View All", color = ElectricBlue) }
      }

      // Leaderboard Items matching mockup
      LeaderboardItem("1", "Aravind", "12,125 Steps", "500", PremiumGold)
      LeaderboardItem("2", "Priya", "11,250 Steps", "300", Color(0xFFB0BEC5))
      LeaderboardItem("3", "Karthik", "10,500 Steps", "200", Color(0xFFD7CCC8))
      LeaderboardItem("12", "Ramesh (You)", "7,258 Steps", "", ElectricBlue)

    } else {
      // Rewards & Wallet Screen Mockup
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
              Text("${userProfile.walkingPoints}", color = PremiumGold, fontSize = 36.sp, fontWeight = FontWeight.ExtraBold)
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
        RedeemOptionCard("Mobile Recharge", Icons.Default.PhoneAndroid, Modifier.weight(1f)) {
          selectedRewardItem = "Mobile Recharge"
          showRedeemDialog = true
        }
        RedeemOptionCard("Amazon Voucher", Icons.Default.ShoppingBag, Modifier.weight(1f)) {
          selectedRewardItem = "Amazon Voucher"
          showRedeemDialog = true
        }
        RedeemOptionCard("Flipkart Voucher", Icons.Default.LocalMall, Modifier.weight(1f)) {
          selectedRewardItem = "Flipkart Voucher"
          showRedeemDialog = true
        }
        RedeemOptionCard("Paytm Cash", Icons.Default.AccountBalanceWallet, Modifier.weight(1f)) {
          selectedRewardItem = "Paytm Cash"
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

      TransactionRowItem("Daily Steps Reward", "Today, 08:30 AM", "+20", EmeraldGreen)
      TransactionRowItem("Challenge Reward", "Today, 07:15 AM", "+100", PremiumGold)
      TransactionRowItem("Referral Bonus", "Yesterday, 06:45 PM", "+50", ElectricBlue)
    }

    Spacer(Modifier.height(24.dp))
  }

  if (showRedeemDialog) {
    AlertDialog(
      onDismissRequest = { showRedeemDialog = false },
      title = { Text("Redeem $selectedRewardItem") },
      text = { Text("Exchange your coins for $selectedRewardItem. Processed instantly into your verified account.") },
      confirmButton = {
        Button(onClick = { showRedeemDialog = false }) { Text("Confirm Redeem") }
      },
      dismissButton = {
        TextButton(onClick = { showRedeemDialog = false }) { Text("Cancel") }
      }
    )
  }
}

@Composable
fun LeaderboardItem(rank: String, name: String, steps: String, coins: String, badgeColor: Color) {
  Card(
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = Modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(
          modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(badgeColor.copy(alpha = 0.2f)),
          contentAlignment = Alignment.Center
        ) {
          Text(rank, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = badgeColor)
        }
        Column {
          Text(name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface)
          Text(steps, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
      }

      if (coins.isNotEmpty()) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(4.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(Icons.Default.MonetizationOn, contentDescription = "Coin", tint = PremiumGold, modifier = Modifier.size(16.dp))
          Text(coins, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = PremiumGold)
        }
      }
    }
  }
}

@Composable
fun RedeemOptionCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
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
fun TransactionRowItem(title: String, time: String, amount: String, color: Color) {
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
