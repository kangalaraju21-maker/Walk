package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.lifecycle.AndroidViewModel
import com.example.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.sqrt

class AppViewModel(application: Application) : AndroidViewModel(application), SensorEventListener {

  private val sensorManager = application.getSystemService(Context.SENSOR_SERVICE) as SensorManager
  private val stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
  private val accelSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

  private var initialStepCount = -1f

  init {
    stepSensor?.let {
      sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI)
    }
    accelSensor?.let {
      sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI)
    }
  }

  private val _userProfile = MutableStateFlow(UserProfile())
  val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

  private val _familyMembers = MutableStateFlow(
    listOf(
      FamilyMember("1", "Sarah Morgan", "Spouse", 88, "Downtown Office", 37.7749, -122.4194, true),
      FamilyMember("2", "Leo Morgan", "Son (Age 10)", 92, "Lincoln Elementary", 37.7833, -122.4167, true),
      FamilyMember("3", "Elena Morgan", "Mother", 64, "Home Residence", 37.7600, -122.4300, true)
    )
  )
  val familyMembers: StateFlow<List<FamilyMember>> = _familyMembers.asStateFlow()

  private val _dailyWalk = MutableStateFlow(DailyWalkData())
  val dailyWalk: StateFlow<DailyWalkData> = _dailyWalk.asStateFlow()

  private val _challenges = MutableStateFlow(
    listOf(
      Challenge("c1", "10,000 Steps Daily", "Reach 10,000 steps today to earn 50 points", 50, 8420, 10000, "Daily"),
      Challenge("c2", "Family Safety Walk", "Walk 3km together with a family member", 150, 2, 3, "Weekly"),
      Challenge("c3", "Iron Walker Marathon", "Accumulate 150,000 steps this month", 1000, 92000, 150000, "Monthly")
    )
  )
  val challenges: StateFlow<List<Challenge>> = _challenges.asStateFlow()

  private val _healthRecord = MutableStateFlow(HealthRecord())
  val healthRecord: StateFlow<HealthRecord> = _healthRecord.asStateFlow()

  private val _contests = MutableStateFlow(
    listOf(
      Contest("cn1", "Global Spring Step Clash", "Daily", 12000, 500.0, 1420, "2026-06-01", "2026-06-30", "Active", "Apex Health"),
      Contest("cn2", "Weekend Family 5K", "Weekly", 5000, 250.0, 890, "2026-06-05", "2026-06-07", "Active", "VitalGuard"),
      Contest("cn3", "Elite Walker Cup", "Monthly", 200000, 2500.0, 310, "2026-06-01", "2026-06-30", "Active", "Puma & Garmin")
    )
  )
  val contests: StateFlow<List<Contest>> = _contests.asStateFlow()

  private val _transactions = MutableStateFlow(
    listOf(
      TransactionItem("t1", "Daily Step Goal Reward", "Today, 02:30 PM", 0.50, "Earned"),
      TransactionItem("t2", "Weekly Challenge Bonus", "Yesterday", 2.00, "Earned"),
      TransactionItem("t3", "Annual Family Pro Renewal", "May 15, 2026", -99.99, "Subscribed")
    )
  )
  val transactions: StateFlow<List<TransactionItem>> = _transactions.asStateFlow()

  private val _auditLogs = MutableStateFlow(
    listOf(
      AuditLogItem("l1", "Contest 'Global Spring' verified", "10 mins ago", "Admin Alex", "INFO"),
      AuditLogItem("l2", "SOS Alert triggered by Leo Morgan", "1 hour ago", "System", "CRITICAL"),
      AuditLogItem("l3", "Legal Compliance Policy updated", "Yesterday", "Admin Legal", "WARNING")
    )
  )
  val auditLogs: StateFlow<List<AuditLogItem>> = _auditLogs.asStateFlow()

  override fun onSensorChanged(event: SensorEvent?) {
    if (event == null) return
    if (event.sensor.type == Sensor.TYPE_STEP_COUNTER) {
      val totalSteps = event.values[0]
      if (initialStepCount < 0f) {
        initialStepCount = totalSteps
      }
      val sessionSteps = (totalSteps - initialStepCount).toInt().coerceAtLeast(0)
      _dailyWalk.update { current ->
        val updatedSteps = current.steps + sessionSteps
        val newDist = updatedSteps * 0.00075
        val newCal = updatedSteps * 0.04
        current.copy(
          steps = updatedSteps,
          distanceKm = String.format("%.2f", newDist).toDouble(),
          caloriesBurned = newCal.toInt()
        )
      }
    } else if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
      val x = event.values[0]
      val y = event.values[1]
      val z = event.values[2]
      val gForce = sqrt((x * x + y * y + z * z).toDouble()) / SensorManager.GRAVITY_EARTH
      // Fall detection threshold (> 2.7 G-force spike indicates sudden fall)
      if (gForce > 2.7) {
        triggerSosAlert("Fall Detected via Accelerometer Sensor!")
      }
    }
  }

  override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

  // Actions
  fun simulateWalkSteps(addedSteps: Int = 500) {
    _dailyWalk.update { current ->
      val newSteps = current.steps + addedSteps
      val newDist = current.distanceKm + (addedSteps * 0.00075)
      val newCal = current.caloriesBurned + (addedSteps * 0.04)
      current.copy(steps = newSteps, distanceKm = String.format("%.2f", newDist).toDouble(), caloriesBurned = newCal.toInt())
    }
    _userProfile.update { it.copy(walkingPoints = it.walkingPoints + (addedSteps / 100), walletBalanceUsd = it.walletBalanceUsd + 0.05) }
  }

  fun drinkWater() {
    _healthRecord.update { current ->
      if (current.waterIntakeGlasses < current.waterTargetGlasses) {
        current.copy(waterIntakeGlasses = current.waterIntakeGlasses + 1)
      } else current
    }
  }

  fun updateSubscription(tier: String, isPremium: Boolean) {
    _userProfile.update { it.copy(isPremium = isPremium, premiumTier = tier) }
  }

  fun createContest(title: String, type: String, targetSteps: Int, prizePool: Double, sponsor: String) {
    val newContest = Contest(
      id = "cn_${System.currentTimeMillis()}",
      title = title,
      type = type,
      targetSteps = targetSteps,
      prizePoolUsd = prizePool,
      participantCount = 1,
      startDate = "2026-06-06",
      endDate = "2026-06-30",
      status = "Active",
      sponsor = sponsor
    )
    _contests.update { listOf(newContest) + it }
    _auditLogs.update { listOf(AuditLogItem("l_${System.currentTimeMillis()}", "Created Contest: $title", "Just now", "Admin Alex", "INFO")) + it }
  }

  fun triggerSosAlert(customMessage: String = "EMERGENCY SOS BROADCAST SENT TO ALL CONTACTS") {
    _auditLogs.update { listOf(AuditLogItem("l_${System.currentTimeMillis()}", customMessage, "Just now", "System Sensor", "CRITICAL")) + it }
  }

  override fun onCleared() {
    super.onCleared()
    sensorManager.unregisterListener(this)
  }
}
