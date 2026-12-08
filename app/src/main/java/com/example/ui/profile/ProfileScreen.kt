package com.example.ui.profile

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
import com.example.data.model.UserProfile
import com.example.ui.theme.*

@Composable
fun ProfileScreen(
  userProfile: UserProfile,
  onUpdateSubscription: (String, Boolean) -> Unit,
  onNavigateToAdmin: () -> Unit
) {
  val scrollState = rememberScrollState()
  var showCheckoutDialog by remember { mutableStateOf(false) }
  var selectedPlanToCheckout by remember { mutableStateOf("") }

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
        Text("Account & Membership", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
        Text("Manage Subscription & Family Access", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
      }
      if (userProfile.isAdmin) {
        Button(
          onClick = onNavigateToAdmin,
          colors = ButtonDefaults.buttonColors(containerColor = PremiumGold),
          shape = RoundedCornerShape(10.dp),
          contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
          modifier = Modifier.height(34.dp)
        ) {
          Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin", tint = Color.Black, modifier = Modifier.size(16.dp))
          Spacer(Modifier.width(4.dp))
          Text("Admin", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
      }
    }

    // User Profile Card
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(20.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(
          modifier = Modifier
            .size(64.dp)
            .clip(CircleShape)
            .background(ElectricBlue),
          contentAlignment = Alignment.Center
        ) {
          Icon(Icons.Default.Person, contentDescription = "User", tint = Color.White, modifier = Modifier.size(36.dp))
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(userProfile.name, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onSurface)
          Text(userProfile.email, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
          Badge(containerColor = if (userProfile.isPremium) PremiumGold.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceVariant) {
            Text(
              if (userProfile.isPremium) "⭐ ${userProfile.premiumTier}" else "Free Plan",
              color = if (userProfile.isPremium) PremiumGold else MaterialTheme.colorScheme.onSurface,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }
      }
    }

    Text("Subscription Plans", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)

    // Membership Plans
    PlanCard(
      title = "Free Tier",
      price = "\$0 / month",
      features = listOf("Basic step tracking", "1 Family member monitoring", "Standard rewards wallet"),
      isCurrent = !userProfile.isPremium,
      onSelect = {
        onUpdateSubscription("Free Plan", false)
      }
    )

    PlanCard(
      title = "Monthly Premium Pro",
      price = "\$9.99 / month",
      features = listOf("Unlimited family members", "Live GPS geofence radar", "Fall detection & voice SOS", "Double walking points"),
      isCurrent = userProfile.isPremium && userProfile.premiumTier.contains("Monthly"),
      onSelect = {
        selectedPlanToCheckout = "Monthly Premium Pro (\$9.99/mo)"
        showCheckoutDialog = true
      }
    )

    PlanCard(
      title = "Annual Family Pro",
      price = "\$99.99 / year (Save 20%)",
      features = listOf("All Pro Features included", "Priority emergency dispatch", "Exclusive sponsor prize pool entries", "Family health reports"),
      isCurrent = userProfile.isPremium && userProfile.premiumTier.contains("Annual"),
      onSelect = {
        selectedPlanToCheckout = "Annual Family Pro (\$99.99/yr)"
        showCheckoutDialog = true
      }
    )

    Spacer(Modifier.height(24.dp))
  }

  if (showCheckoutDialog) {
    var selectedPaymentMethod by remember { mutableStateOf("Razorpay (UPI / Cards / NetBanking)") }
    val paymentMethods = listOf(
      "Razorpay (UPI / Cards / NetBanking)",
      "Google Pay / PhonePe UPI",
      "Credit / Debit Card",
      "Net Banking",
      "Paytm Wallet"
    )

    AlertDialog(
      onDismissRequest = { showCheckoutDialog = false },
      title = {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Default.Security, contentDescription = "Secure", tint = ElectricBlue)
          Text("Razorpay Secure Checkout")
        }
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text("Selected Plan: $selectedPlanToCheckout", fontWeight = FontWeight.Bold, color = ElectricBlue)
          Text("Choose Payment Method:", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
          paymentMethods.forEach { method ->
            Row(
              modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              RadioButton(
                selected = (selectedPaymentMethod == method),
                onClick = { selectedPaymentMethod = method }
              )
              Text(method, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurface)
            }
          }
        }
      },
      confirmButton = {
        Button(
          onClick = {
            onUpdateSubscription(selectedPlanToCheckout, true)
            showCheckoutDialog = false
          },
          colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Pay Securely via Razorpay", color = Color.White, fontWeight = FontWeight.Bold)
        }
      }
    )
  }
}

@Composable
fun PlanCard(
  title: String,
  price: String,
  features: List<String>,
  isCurrent: Boolean,
  onSelect: () -> Unit
) {
  Card(
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = if (isCurrent) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface),
    elevation = CardDefaults.cardElevation(defaultElevation = if (isCurrent) 3.dp else 1.dp),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(20.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column {
          Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
          Text(price, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = ElectricBlue)
        }
        if (isCurrent) {
          Badge(containerColor = EmeraldGreen.copy(alpha = 0.2f)) {
            Text("Current Plan", color = EmeraldGreen, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
          }
        }
      }

      Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        features.forEach { feature ->
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.Check, contentDescription = "Check", tint = EmeraldGreen, modifier = Modifier.size(16.dp))
            Text(feature, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
          }
        }
      }

      if (!isCurrent) {
        Button(
          onClick = onSelect,
          colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
          shape = RoundedCornerShape(10.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text("Upgrade Now", color = Color.White, fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}
