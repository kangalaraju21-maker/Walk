package com.example.ui.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AuditLogItem
import com.example.data.model.Contest
import com.example.ui.theme.*

@Composable
fun AdminDashboardScreen(
  contests: List<Contest>,
  auditLogs: List<AuditLogItem>,
  onCreateContest: (String, String, Int, Double, String) -> Unit,
  onBack: () -> Unit
) {
  val scrollState = rememberScrollState()
  var showCreateContestDialog by remember { mutableStateOf(false) }
  var legalComplianceDisabled by remember { mutableStateOf(true) }

  var contestTitle by remember { mutableStateOf("") }
  var contestType by remember { mutableStateOf("Daily") }
  var contestTargetSteps by remember { mutableStateOf("10000") }
  var contestPrizePool by remember { mutableStateOf("250.0") }
  var contestSponsor by remember { mutableStateOf("Apex Sponsor") }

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
      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        IconButton(onClick = onBack) {
          Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onSurface)
        }
        Column {
          Text("Admin Command Center", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
          Text("Contests, Compliance & Revenue Analytics", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
      }
    }

    // Metrics Overview Grid
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      AdminMetricCard("Total Users", "14,820", Icons.Default.Group, ElectricBlue, Modifier.weight(1f))
      AdminMetricCard("Premium Subs", "3,410", Icons.Default.Star, PremiumGold, Modifier.weight(1f))
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
      AdminMetricCard("Active Contests", "${contests.size}", Icons.Default.EmojiEvents, EmeraldGreen, Modifier.weight(1f))
      AdminMetricCard("Emergency Alerts", "1 Active", Icons.Default.Warning, EmergencyRed, Modifier.weight(1f))
    }

    // Legal Compliance Control Card
    Card(
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.Gavel, contentDescription = "Legal", tint = PremiumGold)
            Text("Legal Compliance & Cash Prize Lock", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
          }
          Switch(
            checked = legalComplianceDisabled,
            onCheckedChange = { legalComplianceDisabled = it },
            colors = SwitchDefaults.colors(checkedThumbColor = PremiumGold)
          )
        }
        val complianceText = if (legalComplianceDisabled) {
          "Paid-entry & direct cash-prizing are locked/disabled until legal approval is filed."
        } else {
          "WARNING: Cash-prizing enabled. Ensure local regulatory compliance."
        }
        val complianceColor = if (legalComplianceDisabled) EmeraldGreen else EmergencyRed
        Text(
          text = complianceText,
          fontSize = 12.sp,
          color = complianceColor,
          fontWeight = FontWeight.SemiBold
        )
      }
    }

    // Contest Management Header & Create Button
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text("Contest Management", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
      Button(
        onClick = { showCreateContestDialog = true },
        colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
        Spacer(Modifier.width(4.dp))
        Text("New Contest", color = Color.White)
      }
    }

    // Contests List
    contests.forEach { contest ->
      AdminContestCard(contest)
    }

    // Audit Logs Section
    Text("Security & Audit Logs", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)

    auditLogs.forEach { log ->
      AuditLogCard(log)
    }

    Spacer(Modifier.height(24.dp))
  }

  if (showCreateContestDialog) {
    AlertDialog(
      onDismissRequest = { showCreateContestDialog = false },
      title = { Text("Create Sponsor Contest") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          OutlinedTextField(value = contestTitle, onValueChange = { contestTitle = it }, label = { Text("Contest Title") })
          OutlinedTextField(value = contestType, onValueChange = { contestType = it }, label = { Text("Type (Daily/Weekly/Monthly)") })
          OutlinedTextField(value = contestTargetSteps, onValueChange = { contestTargetSteps = it }, label = { Text("Target Steps") })
          OutlinedTextField(value = contestPrizePool, onValueChange = { contestPrizePool = it }, label = { Text("Prize Pool USD") })
          OutlinedTextField(value = contestSponsor, onValueChange = { contestSponsor = it }, label = { Text("Sponsor Name") })
        }
      },
      confirmButton = {
        Button(
          onClick = {
            if (contestTitle.isNotBlank()) {
              onCreateContest(
                contestTitle,
                contestType,
                contestTargetSteps.toIntOrNull() ?: 10000,
                contestPrizePool.toDoubleOrNull() ?: 100.0,
                contestSponsor
              )
              contestTitle = ""
              showCreateContestDialog = false
            }
          },
          colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
        ) {
          Text("Publish Contest")
        }
      },
      dismissButton = {
        TextButton(onClick = { showCreateContestDialog = false }) { Text("Cancel") }
      }
    )
  }
}

@Composable
fun AdminMetricCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier = Modifier) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    modifier = modifier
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
        Icon(icon, contentDescription = title, tint = color)
        Badge(containerColor = color.copy(alpha = 0.15f)) {
          Text("Active", color = color, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
        }
      }
      Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, color = MaterialTheme.colorScheme.onSurface)
      Text(title, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
    }
  }
}

@Composable
fun AdminContestCard(contest: Contest) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    modifier = Modifier.fillMaxWidth()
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
        Text(contest.title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
        Badge(containerColor = EmeraldGreen.copy(alpha = 0.2f)) {
          Text("\$${contest.prizePoolUsd}", color = EmeraldGreen, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
        }
      }
      Text("Sponsor: ${contest.sponsor} • Target: ${contest.targetSteps} steps", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
      Text("Participants: ${contest.participantCount} • ${contest.startDate} to ${contest.endDate}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
    }
  }
}

@Composable
fun AuditLogCard(log: AuditLogItem) {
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
      Column(verticalArrangement = Arrangement.spacedBy(2.dp), modifier = Modifier.weight(1f)) {
        Text(log.action, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
        Text("By ${log.adminUser} • ${log.timestamp}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
      }
      Badge(containerColor = if (log.severity == "CRITICAL") EmergencyRed.copy(alpha = 0.2f) else ElectricBlue.copy(alpha = 0.2f)) {
        Text(log.severity, color = if (log.severity == "CRITICAL") EmergencyRed else ElectricBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
      }
    }
  }
}
