package com.example.data.model

data class UserProfile(
  val uid: String = "user_123",
  val name: String = "Alex Morgan",
  val email: String = "alex.morgan@family.com",
  val isPremium: Boolean = true,
  val premiumTier: String = "Annual Family Pro",
  val walkingPoints: Int = 3450,
  val walletBalanceUsd: Double = 34.50,
  val isAdmin: Boolean = true
)

data class FamilyMember(
  val id: String,
  val name: String,
  val relation: String,
  val batteryLevel: Int,
  val locationName: String,
  val latitude: Double,
  val longitude: Double,
  val isSafe: Boolean,
  val avatarUrl: String = "",
  val lastUpdated: String = "2 mins ago"
)

data class DailyWalkData(
  val steps: Int = 8420,
  val stepGoal: Int = 10000,
  val distanceKm: Double = 6.4,
  val caloriesBurned: Int = 430,
  val activeMinutes: Int = 54
)

data class Challenge(
  val id: String,
  val title: String,
  val description: String,
  val rewardPoints: Int,
  val progressSteps: Int,
  val targetSteps: Int,
  val category: String, // Daily, Weekly, Monthly
  val isCompleted: Boolean = false
)

data class HealthRecord(
  val sleepHours: Double = 7.5,
  val waterIntakeGlasses: Int = 6,
  val waterTargetGlasses: Int = 8,
  val heartRateBpm: Int = 72,
  val bloodPressure: String = "120/80 mmHg",
  val bloodGlucose: String = "95 mg/dL",
  val bmi: Double = 22.4,
  val stressLevel: String = "Low (18%)"
)

data class Contest(
  val id: String,
  val title: String,
  val type: String, // Daily, Weekly, Monthly
  val targetSteps: Int,
  val prizePoolUsd: Double,
  val participantCount: Int,
  val startDate: String,
  val endDate: String,
  val status: String, // Active, Pending Approval, Completed
  val sponsor: String
)

data class TransactionItem(
  val id: String,
  val title: String,
  val date: String,
  val amount: Double,
  val type: String // Earned, Redeemed, Subscribed
)

data class AuditLogItem(
  val id: String,
  val action: String,
  val timestamp: String,
  val adminUser: String,
  val severity: String // INFO, WARNING, CRITICAL
)
