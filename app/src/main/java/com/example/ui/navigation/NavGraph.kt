package com.example.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.example.ui.admin.AdminDashboardScreen
import com.example.ui.family.FamilyScreen
import com.example.ui.health.HealthScreen
import com.example.ui.home.HomeScreen
import com.example.ui.profile.ProfileScreen
import com.example.ui.theme.*
import com.example.ui.viewmodel.AppViewModel
import com.example.ui.walk.ChallengeScreen
import com.example.ui.walk.RewardsScreen
import com.example.ui.walk.WalkingTrackerScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector, val outlinedIcon: ImageVector) {
  object Home : Screen("home", "Home", Icons.Filled.Home, Icons.Outlined.Home)
  object Family : Screen("family", "Family", Icons.Filled.Shield, Icons.Outlined.Shield)
  object WalkTracker : Screen("walk_tracker", "Walk", Icons.Filled.DirectionsWalk, Icons.Outlined.DirectionsWalk)
  object Challenge : Screen("challenge", "Challenge", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents)
  object Rewards : Screen("rewards", "Rewards", Icons.Filled.CardGiftcard, Icons.Outlined.CardGiftcard)
  object Health : Screen("health", "Health", Icons.Filled.Favorite, Icons.Outlined.Favorite)
  object Profile : Screen("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person)
  object Admin : Screen("admin", "Admin", Icons.Filled.AdminPanelSettings, Icons.Outlined.AdminPanelSettings)
}

@Composable
fun NavGraph(viewModel: AppViewModel) {
  val navController = rememberNavController()
  val userProfile by viewModel.userProfile.collectAsState()
  val familyMembers by viewModel.familyMembers.collectAsState()
  val dailyWalk by viewModel.dailyWalk.collectAsState()
  val contests by viewModel.contests.collectAsState()
  val auditLogs by viewModel.auditLogs.collectAsState()

  val items = listOf(
    Screen.Home,
    Screen.Family,
    Screen.Challenge,
    Screen.Rewards
  )

  Scaffold(
    floatingActionButton = {
      val navBackStackEntry by navController.currentBackStackEntryAsState()
      val currentRoute = navBackStackEntry?.destination?.route
      if (currentRoute != Screen.Admin.route && currentRoute != Screen.WalkTracker.route) {
        FloatingActionButton(
          onClick = { navController.navigate(Screen.WalkTracker.route) },
          containerColor = PremiumGold,
          contentColor = Color.Black,
          shape = CircleShape,
          modifier = Modifier.size(64.dp)
        ) {
          Icon(Icons.Default.DirectionsWalk, contentDescription = "Walk Tracker", modifier = Modifier.size(32.dp))
        }
      }
    },
    floatingActionButtonPosition = FabPosition.Center,
    bottomBar = {
      val navBackStackEntry by navController.currentBackStackEntryAsState()
      val currentRoute = navBackStackEntry?.destination?.route

      if (currentRoute != Screen.Admin.route && currentRoute != Screen.WalkTracker.route) {
        NavigationBar(
          containerColor = MaterialTheme.colorScheme.surface,
          tonalElevation = 8.dp
        ) {
          items.forEachIndexed { index, screen ->
            val selected = currentRoute == screen.route
            // Leave space in middle for FloatingActionButton if index == 2
            if (index == 2) {
              NavigationBarItem(
                icon = {},
                label = {},
                selected = false,
                onClick = {},
                enabled = false
              )
            }
            NavigationBarItem(
              icon = {
                Icon(
                  imageVector = if (selected) screen.icon else screen.outlinedIcon,
                  contentDescription = screen.title
                )
              },
              label = { Text(screen.title) },
              selected = selected,
              onClick = {
                if (!selected) {
                  navController.navigate(screen.route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                      saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                  }
                }
              },
              colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ElectricBlue,
                unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                selectedTextColor = ElectricBlue,
                unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                indicatorColor = ElectricBlue.copy(alpha = 0.15f)
              )
            )
          }
        }
      }
    }
  ) { innerPadding ->
    NavHost(
      navController = navController,
      startDestination = Screen.Home.route,
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      composable(Screen.Home.route) {
        HomeScreen(
          userProfile = userProfile,
          dailyWalk = dailyWalk,
          onSimulateWalk = { viewModel.simulateWalkSteps() },
          onNavigateToFamily = { navController.navigate(Screen.Family.route) },
          onNavigateToWalk = { navController.navigate(Screen.Challenge.route) },
          onNavigateToHealth = { navController.navigate(Screen.Health.route) },
          onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
          onTriggerSos = { viewModel.triggerSosAlert() }
        )
      }
      composable(Screen.Family.route) {
        FamilyScreen(
          familyMembers = familyMembers,
          onTriggerSos = { viewModel.triggerSosAlert() }
        )
      }
      composable(Screen.WalkTracker.route) {
        WalkingTrackerScreen(onBack = { navController.popBackStack() })
      }
      composable(Screen.Challenge.route) {
        ChallengeScreen(onBack = { navController.popBackStack() })
      }
      composable(Screen.Rewards.route) {
        RewardsScreen(userProfile = userProfile, onBack = { navController.popBackStack() })
      }
      composable(Screen.Health.route) {
        HealthScreen(
          healthRecord = viewModel.healthRecord.collectAsState().value,
          onDrinkWater = { viewModel.drinkWater() }
        )
      }
      composable(Screen.Profile.route) {
        ProfileScreen(
          userProfile = userProfile,
          onUpdateSubscription = { tier, isPremium -> viewModel.updateSubscription(tier, isPremium) },
          onNavigateToAdmin = { navController.navigate(Screen.Admin.route) }
        )
      }
      composable(Screen.Admin.route) {
        AdminDashboardScreen(
          contests = contests,
          auditLogs = auditLogs,
          onCreateContest = { title, type, targetSteps, prizePool, sponsor ->
            viewModel.createContest(title, type, targetSteps, prizePool, sponsor)
          },
          onBack = { navController.popBackStack() }
        )
      }
    }
  }
}
