package com.example.ui.walk

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.ui.theme.*

@Composable
fun ChallengeScreen(
  onBack: () -> Unit
) {
  var challengeTab by remember { mutableStateOf(0) } // 0: Active, 1: Upcoming, 2: Completed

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
      Text("Challenge", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      Spacer(Modifier.width(48.dp)) // balance layout
    }

    // Tabs: Active / Upcoming / Completed
    TabRow(
      selectedTabIndex = challengeTab,
      containerColor = MaterialTheme.colorScheme.surface,
      contentColor = ElectricBlue
    ) {
      Tab(selected = challengeTab == 0, onClick = { challengeTab = 0 }, text = { Text("Active", fontWeight = FontWeight.Bold) })
      Tab(selected = challengeTab == 1, onClick = { challengeTab = 1 }, text = { Text("Upcoming", fontWeight = FontWeight.Bold) })
      Tab(selected = challengeTab == 2, onClick = { challengeTab = 2 }, text = { Text("Completed", fontWeight = FontWeight.Bold) })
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

    // Leaderboard List
    LazyColumn(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      items(
        listOf(
          Triple("1", "Aravind", "12,125 Steps" to "500"),
          Triple("2", "Priya", "11,250 Steps" to "300"),
          Triple("3", "Karthik", "10,500 Steps" to "200"),
          Triple("12", "Ramesh (You)", "7,258 Steps" to "")
        )
      ) { item ->
        LeaderboardCard(item.first, item.second, item.third.first, item.third.second)
      }
    }
  }
}

@Composable
fun LeaderboardCard(rank: String, name: String, steps: String, coins: String) {
  val badgeColor = when (rank) {
    "1" -> PremiumGold
    "2" -> Color(0xFF90A4AE)
    "3" -> Color(0xFFBCAAA4)
    else -> ElectricBlue
  }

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
