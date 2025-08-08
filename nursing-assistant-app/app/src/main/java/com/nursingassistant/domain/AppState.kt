package com.nursingassistant.domain

data class AppState(
    val currentFeeding: Feeding? = null,
    val currentSleep: Sleep? = null,
    val lastBreast: Breast? = null,
    val selectedChild: Int = 0
)