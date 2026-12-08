package com.example.ui.health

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.HealthRecord
import com.example.ui.theme.*

@Composable
fun HealthScreen(
  healthRecord: HealthRecord,
  onDrinkWater: () -> Unit
) {
  val scrollState = rememberScrollState()
  var showBreathingDialog by remember { mutableStateOf(false) }
  var showBmiDialog by remember { mutableStateOf(false) }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(scrollState)
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Header
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text("Health & Vitality", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        Text("Holistic Wellness & Vitals Monitor", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
      }
      IconButton(
        onClick = { showBreathingDialog = true },
        modifier = Modifier
          .background(ElectricBlue.copy(alpha = 0.15f), CircleShape)
          .size(44.dp)
      ) {
        Icon(Icons.Default.SelfImprovement, contentDescription = "Breathe", tint = ElectricBlue)
      }
    }

    // Medical Disclaimer Card
    Card(
      shape = RoundedCornerShape(12.dp),
      colors = CardDefaults.cardColors(containerColor = PremiumGold.copy(alpha = 0.15f)),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier.padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(Icons.Default.Info, contentDescription = "Info", tint = PremiumGold)
        Text("Disclaimer: Estimated health measurements are for wellness tracking only and not medical diagnoses.", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
      }
    }

    // Vitals Grid (Heart Rate, BP, Glucose, BMI)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      VitalCard(
        title = "Heart Rate",
        value = "${healthRecord.heartRateBpm} bpm",
        status = "Normal Resting",
        icon = Icons.Default.Favorite,
        color = EmergencyRed,
        modifier = Modifier.weight(1f)
      )
      VitalCard(
        title = "Blood Pressure",
        value = healthRecord.bloodPressure,
        status = "Optimal",
        icon = Icons.Default.MonitorHeart,
        color = ElectricBlue,
        modifier = Modifier.weight(1f)
      )
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      VitalCard(
        title = "Blood Glucose",
        value = healthRecord.bloodGlucose,
        status = "Fasting Normal",
        icon = Icons.Default.Opacity,
        color = EmeraldGreen,
        modifier = Modifier.weight(1f)
      )
      VitalCard(
        title = "BMI Calculator",
        value = "${healthRecord.bmi}",
        status = "Normal Weight",
        icon = Icons.Default.AccessibilityNew,
        color = PremiumGold,
        modifier = Modifier.weight(1f),
        onClick = { showBmiDialog = true }
      )
    }

    // Water Intake Card
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(16.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            modifier = Modifier
              .size(52.dp)
              .clip(CircleShape)
              .background(ElectricBlue.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
          ) {
            Icon(Icons.Default.WaterDrop, contentDescription = "Water", tint = ElectricBlue, modifier = Modifier.size(28.dp))
          }
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Water Intake", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
            Text("${healthRecord.waterIntakeGlasses} of ${healthRecord.waterTargetGlasses} Glasses Drunk", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
          }
        }

        Button(
          onClick = onDrinkWater,
          colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
          shape = RoundedCornerShape(12.dp)
        ) {
          Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
          Spacer(Modifier.width(4.dp))
          Text("+1 Cup", color = Color.White, fontWeight = FontWeight.Bold)
        }
      }
    }

    // Sleep & Stress Card
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.weight(1f)
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Icon(Icons.Default.Bedtime, contentDescription = "Sleep", tint = ElectricBlue)
          Text("Sleep Tracking", fontWeight = FontWeight.Bold, fontSize = 15.sp)
          Text("${healthRecord.sleepHours} hrs", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = ElectricBlue)
          Text("Quality: Deep & Restful", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
      }

      Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.weight(1f)
      ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Icon(Icons.Default.Psychology, contentDescription = "Stress", tint = EmeraldGreen)
          Text("Stress Assessment", fontWeight = FontWeight.Bold, fontSize = 15.sp)
          Text(healthRecord.stressLevel, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = EmeraldGreen)
          Text("Balanced Mind", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
      }
    }

    Spacer(Modifier.height(24.dp))
  }

  if (showBreathingDialog) {
    AlertDialog(
      onDismissRequest = { showBreathingDialog = false },
      title = { Text("Breathing Exercise (Box Breathing)") },
      text = { Text("Inhale for 4 seconds, hold for 4 seconds, exhale for 4 seconds, hold for 4 seconds. Repeat 5 cycles to lower heart rate and reduce stress.") },
      confirmButton = {
        Button(onClick = { showBreathingDialog = false }) { Text("Start Session") }
      }
    )
  }

  if (showBmiDialog) {
    AlertDialog(
      onDismissRequest = { showBmiDialog = false },
      title = { Text("BMI Calculator") },
      text = { Text("Your current BMI is ${healthRecord.bmi}, which falls within the healthy normal weight range (18.5 - 24.9).") },
      confirmButton = {
        Button(onClick = { showBmiDialog = false }) { Text("Close") }
      }
    )
  }
}

@Composable
fun VitalCard(
  title: String,
  value: String,
  status: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  color: Color,
  modifier: Modifier = Modifier,
  onClick: (() -> Unit)? = null
) {
  Card(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    modifier = modifier,
    onClick = onClick ?: {}
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(icon, contentDescription = title, tint = color, modifier = Modifier.size(22.dp))
        Badge(containerColor = color.copy(alpha = 0.15f)) {
          Text(status, color = color, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
        }
      }
      Text(value, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = MaterialTheme.colorScheme.onSurface)
      Text(title, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
    }
  }
}
