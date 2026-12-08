package com.example.ui.home

import androidx.compose.foundation.Canvas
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyWalkData
import com.example.data.model.UserProfile
import com.example.ui.theme.*

@Composable
fun HomeScreen(
  userProfile: UserProfile,
  dailyWalk: DailyWalkData,
  onSimulateWalk: () -> Unit,
  onNavigateToFamily: () -> Unit,
  onNavigateToWalk: () -> Unit,
  onNavigateToHealth: () -> Unit,
  onNavigateToProfile: () -> Unit,
  onTriggerSos: () -> Unit
) {
  val scrollState = rememberScrollState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(scrollState)
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Top Bar
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        IconButton(onClick = onNavigateToProfile) {
          Icon(Icons.Default.Menu, contentDescription = "Menu", tint = MaterialTheme.colorScheme.onSurface)
        }
        Text(
          "Walk & Suraksha",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = ElectricBlue
        )
      }
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Coin Badge
        Surface(
          shape = RoundedCornerShape(20.dp),
          color = PremiumGold.copy(alpha = 0.2f),
          modifier = Modifier.height(36.dp)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.MonetizationOn, contentDescription = "Coins", tint = PremiumGold, modifier = Modifier.size(18.dp))
            Text("${userProfile.walkingPoints}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface, fontSize = 14.sp)
          }
        }
        // Notification bell with unread badge 3
        Box {
          IconButton(onClick = {}) {
            Icon(Icons.Outlined.Notifications, contentDescription = "Notifications", tint = MaterialTheme.colorScheme.onSurface)
          }
          Badge(
            containerColor = EmergencyRed,
            modifier = Modifier.align(Alignment.TopEnd)
          ) {
            Text("3", color = Color.White, fontSize = 10.sp)
          }
        }
      }
    }

    // Good Morning greeting
    Text(
      "Good Morning, ${userProfile.name}! 👋",
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface
    )

    // 1. Gomly Safety Status Card (exact match to screenshot)
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = ElectricBlue),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text("Gomly Safety Status", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f))
          Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("All Family Members\nare Safe", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
            Icon(Icons.Default.CheckCircle, contentDescription = "Safe", tint = EmeraldGreen, modifier = Modifier.size(24.dp))
          }
        }
        Box(
          modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(Color.White),
          contentAlignment = Alignment.Center
        ) {
          Icon(Icons.Default.Shield, contentDescription = "Shield", tint = EmeraldGreen, modifier = Modifier.size(36.dp))
        }
      }
    }

    // 2. Today's Steps Circular Progress & Metrics Card (exact match to screenshot)
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Left: Circular Progress Ring with shoe icon & steps
        Box(
          modifier = Modifier.size(150.dp),
          contentAlignment = Alignment.Center
        ) {
          val progress = (dailyWalk.steps.toFloat() / dailyWalk.stepGoal.toFloat()).coerceIn(0f, 1f)
          Canvas(modifier = Modifier.size(140.dp)) {
            // Background track
            drawArc(
              color = Color.LightGray.copy(alpha = 0.4f),
              startAngle = -90f,
              sweepAngle = 360f,
              useCenter = false,
              style = Stroke(width = 16f, cap = StrokeCap.Round)
            )
            // Progress arc
            drawArc(
              color = EmeraldGreen,
              startAngle = -90f,
              sweepAngle = 360f * progress,
              useCenter = false,
              style = Stroke(width = 16f, cap = StrokeCap.Round)
            )
          }

          Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
          ) {
            Icon(Icons.Default.DirectionsWalk, contentDescription = "Shoe", tint = ElectricBlue, modifier = Modifier.size(22.dp))
            Text("TODAY'S STEPS", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Text("${dailyWalk.steps}", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface)
            Text("/ ${dailyWalk.stepGoal}\nSteps", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), lineHeight = 12.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
          }
        }

        // Right: Distance, Calories, Time
        Column(
          verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
          StatRowItem(
            icon = Icons.Default.LocationOn,
            iconTint = ElectricBlue,
            iconBg = ElectricBlue.copy(alpha = 0.1f),
            label = "Distance",
            value = "${dailyWalk.distanceKm} km"
          )
          StatRowItem(
            icon = Icons.Default.LocalFireDepartment,
            iconTint = EmergencyRed,
            iconBg = EmergencyRed.copy(alpha = 0.1f),
            label = "Calories",
            value = "${dailyWalk.caloriesBurned} kcal"
          )
          StatRowItem(
            icon = Icons.Default.Schedule,
            iconTint = EmeraldGreen,
            iconBg = EmeraldGreen.copy(alpha = 0.1f),
            label = "Time",
            value = "01:08:24"
          )
        }
      }
    }

    // 3. Daily Challenge Card (exact match to screenshot)
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E7)),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            modifier = Modifier
              .size(56.dp)
              .clip(CircleShape)
              .background(Color.White),
            contentAlignment = Alignment.Center
          ) {
            Icon(Icons.Default.EmojiEvents, contentDescription = "Trophy", tint = PremiumGold, modifier = Modifier.size(32.dp))
          }
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
              Text("Daily Challenge", fontSize = 11.sp, color = Color(0xFFD68910), fontWeight = FontWeight.Bold)
              Spacer(Modifier.width(32.dp))
              Text("Ends in", fontSize = 11.sp, color = Color.Gray)
            }
            Text("10,000 Steps Challenge", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Black)
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
              Surface(shape = RoundedCornerShape(6.dp), color = Color.White) {
                Text(" 06 : 12 : 45 ", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = EmergencyRed, modifier = Modifier.padding(vertical = 4.dp, horizontal = 2.dp))
              }
            }
          }
        }
      }
    }

    // Button to view challenge
    Button(
      onClick = onNavigateToWalk,
      colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF39C12)),
      shape = RoundedCornerShape(14.dp),
      modifier = Modifier
        .fillMaxWidth()
        .height(48.dp)
    ) {
      Text("View Challenge", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }

    // Prize Pool & Participants Row
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.weight(1f)
      ) {
        Row(
          modifier = Modifier.padding(16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(Icons.Default.CardGiftcard, contentDescription = "Prize", tint = EmergencyRed, modifier = Modifier.size(28.dp))
          Column {
            Text("Prize", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Text("₹ 5,000", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
            Text("Total Prize", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
          }
        }
      }

      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.weight(1f)
      ) {
        Row(
          modifier = Modifier.padding(16.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Icon(Icons.Default.Group, contentDescription = "Participants", tint = ElectricBlue, modifier = Modifier.size(28.dp))
          Column {
            Text("256", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
            Text("Participants", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
          }
        }
      }
    }

    // Today's Health Section
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text("Today's Health", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      TextButton(onClick = onNavigateToHealth) {
        Text("View All", color = ElectricBlue)
      }
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      // Drink Water Card
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.weight(1f)
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.WaterDrop, contentDescription = "Water", tint = ElectricBlue)
            Text("Drink Water", fontWeight = FontWeight.Bold, fontSize = 14.sp)
          }
          Text("1.5 / 2.5 L", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = ElectricBlue)
          LinearProgressIndicator(
            progress = { 0.6f },
            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
            color = ElectricBlue
          )
          OutlinedButton(
            onClick = onNavigateToHealth,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Text("+ Add Water", fontSize = 12.sp)
          }
        }
      }

      // Heart Rate Card
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.weight(1f)
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Favorite, contentDescription = "Heart", tint = EmergencyRed)
            Text("Heart Rate", fontWeight = FontWeight.Bold, fontSize = 14.sp)
          }
          Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.Bottom) {
            Text("72", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface)
            Text("BPM", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
          }
          Text("Normal", fontSize = 12.sp, color = EmeraldGreen, fontWeight = FontWeight.Bold)
          Button(
            onClick = onNavigateToHealth,
            colors = ButtonDefaults.buttonColors(containerColor = EmergencyRed),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
          ) {
            Text("Measure", fontSize = 12.sp, color = Color.White)
          }
        }
      }
    }

    Spacer(Modifier.height(32.dp))
  }
}

@Composable
fun StatRowItem(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  iconTint: Color,
  iconBg: Color,
  label: String,
  value: String
) {
  Row(
    horizontalArrangement = Arrangement.spacedBy(10.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Box(
      modifier = Modifier
        .size(36.dp)
        .clip(CircleShape)
        .background(iconBg),
      contentAlignment = Alignment.Center
    ) {
      Icon(icon, contentDescription = label, tint = iconTint, modifier = Modifier.size(20.dp))
    }
    Column {
      Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
      Text(value, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
    }
  }
}
