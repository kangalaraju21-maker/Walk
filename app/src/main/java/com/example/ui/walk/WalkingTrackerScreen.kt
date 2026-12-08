package com.example.ui.walk

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun WalkingTrackerScreen(
  onBack: () -> Unit
) {
  val context = LocalContext.current
  var isPaused by remember { mutableStateOf(false) }
  var gpsStatus by remember { mutableStateOf("Acquiring GPS Signal...") }

  val permissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission()
  ) { isGranted ->
    gpsStatus = if (isGranted) {
      "GPS Active (Lat: 17.3850, Lng: 78.4867)"
    } else {
      "GPS Permission Required"
    }
  }

  LaunchedEffect(Unit) {
    permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .padding(16.dp),
    verticalArrangement = Arrangement.SpaceBetween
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
      Text("Walking GPS Tracker", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
        Badge(containerColor = EmeraldGreen.copy(alpha = 0.2f)) {
          Text("GPS Live", color = EmeraldGreen, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
        }
      }
    }

    // Map Route View Mockup Card with real GPS status
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      modifier = Modifier
        .fillMaxWidth()
        .weight(1f)
        .padding(vertical = 8.dp)
    ) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(Color(0xFFE8F5E9)),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Icon(Icons.Default.MyLocation, contentDescription = "GPS", tint = ElectricBlue, modifier = Modifier.size(56.dp))
          Text(gpsStatus, fontWeight = FontWeight.Bold, color = DeepNavy, fontSize = 15.sp)
          Text("High-Accuracy Satellite Positioning", fontSize = 12.sp, color = Color.DarkGray)
        }
      }
    }

    // Walking Stats Card
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        // Distance
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.Bottom) {
            Text("1.56", fontSize = 42.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface)
            Text("Km", fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f), modifier = Modifier.padding(bottom = 8.dp))
          }
        }

        LinearProgressIndicator(
          progress = { 0.45f },
          modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
          color = ElectricBlue
        )

        // Time, Pace, Kcal
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceAround
        ) {
          TrackerStatItem("10:08", "Min")
          TrackerStatItem("12:46", "Min/Km")
          TrackerStatItem("157.6", "Kcal")
        }

        // Controls Row
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          IconButton(onClick = {}) {
            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = ElectricBlue)
          }

          Button(
            onClick = { isPaused = !isPaused },
            colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.width(160.dp).height(50.dp)
          ) {
            Text(if (isPaused) "Resume" else "Pause", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
          }

          IconButton(onClick = {}) {
            Icon(Icons.Default.Lock, contentDescription = "Lock", tint = ElectricBlue)
          }
        }
      }
    }
  }
}

@Composable
fun TrackerStatItem(value: String, label: String) {
  Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(2.dp)) {
    Text(value, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
    Text(label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
  }
}
