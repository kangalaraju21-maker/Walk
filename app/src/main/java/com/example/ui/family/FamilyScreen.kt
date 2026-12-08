package com.example.ui.family

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.FamilyMember
import com.example.ui.theme.*

@Composable
fun FamilyScreen(
  familyMembers: List<FamilyMember>,
  onTriggerSos: () -> Unit
) {
  var selectedTab by remember { mutableStateOf(0) }
  var showInviteDialog by remember { mutableStateOf(false) }
  var gpsStatus by remember { mutableStateOf("Acquiring Live GPS Satellite Fix...") }

  val permissionLauncher = rememberLauncherForActivityResult(
    contract = ActivityResultContracts.RequestPermission()
  ) { isGranted ->
    gpsStatus = if (isGranted) {
      "Live GPS Radar Active (High Precision)"
    } else {
      "GPS Permission Required for Live Tracking"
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
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    // Header
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      IconButton(onClick = {}) {
        Icon(Icons.Default.Menu, contentDescription = "Menu", tint = MaterialTheme.colorScheme.onSurface)
      }
      Text("Family", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      IconButton(onClick = {}) {
        Icon(Icons.Outlined.Notifications, contentDescription = "Notifications", tint = MaterialTheme.colorScheme.onSurface)
      }
    }

    // Tabs: Live Location / Safe Journey
    TabRow(
      selectedTabIndex = selectedTab,
      containerColor = MaterialTheme.colorScheme.surface,
      contentColor = ElectricBlue
    ) {
      Tab(
        selected = selectedTab == 0,
        onClick = { selectedTab = 0 },
        text = { Text("Live Location", fontWeight = FontWeight.Bold) }
      )
      Tab(
        selected = selectedTab == 1,
        onClick = { selectedTab = 1 },
        text = { Text("Safe Journey", fontWeight = FontWeight.Bold) }
      )
    }

    // Map View Mockup Card with live GPS status
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      modifier = Modifier.fillMaxWidth()
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(180.dp)
          .background(DeepNavy),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Icon(Icons.Default.LocationOn, contentDescription = "Pin", tint = EmergencyRed, modifier = Modifier.size(36.dp))
          Text(gpsStatus, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
          Text("Geofence Safe Zones Active", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
        }
      }
    }

    // Family Members List matching mockup
    LazyColumn(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      items(
        listOf(
          FamilyMember("1", "Ramesh (You)", "Home", 80, "Home", 0.0, 0.0, true, "Just now"),
          FamilyMember("2", "Lakshmi", "Office", 65, "Office", 0.0, 0.0, true, "2 min ago"),
          FamilyMember("3", "Chinnu", "School", 70, "School", 0.0, 0.0, true, "1 min ago"),
          FamilyMember("4", "Nanna", "Market", 60, "Market", 0.0, 0.0, true, "3 min ago")
        )
      ) { member ->
        FamilyMemberDesignCard(member)
      }
    }

    // Add Family Member Button
    Button(
      onClick = { showInviteDialog = true },
      colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
      shape = RoundedCornerShape(14.dp),
      modifier = Modifier
        .fillMaxWidth()
        .height(50.dp)
    ) {
      Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
      Spacer(Modifier.width(8.dp))
      Text("Add Family Member", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
  }

  if (showInviteDialog) {
    AlertDialog(
      onDismissRequest = { showInviteDialog = false },
      title = { Text("Add Family Member") },
      text = { Text("Share secure invite link or QR code to add family members with consent-based GPS tracking.") },
      confirmButton = {
        Button(onClick = { showInviteDialog = false }) { Text("Generate Link") }
      }
    )
  }
}

@Composable
fun FamilyMemberDesignCard(member: FamilyMember) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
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
            .size(46.dp)
            .clip(CircleShape)
            .background(ElectricBlue.copy(alpha = 0.15f)),
          contentAlignment = Alignment.Center
        ) {
          Text(member.name.take(1), fontWeight = FontWeight.Bold, color = ElectricBlue, fontSize = 18.sp)
        }
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(member.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface)
          Text("Last Update: ${member.lastUpdated}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
          Text(member.locationName, fontSize = 13.sp, color = ElectricBlue, fontWeight = FontWeight.SemiBold)
        }
      }

      Badge(containerColor = EmeraldGreen.copy(alpha = 0.15f)) {
        Text("${member.batteryLevel}%", color = EmeraldGreen, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
      }
    }
  }
}
