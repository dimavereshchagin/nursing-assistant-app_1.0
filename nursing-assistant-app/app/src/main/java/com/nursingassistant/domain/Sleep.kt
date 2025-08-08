package com.nursingassistant.domain

data class Sleep(
    val id: Long = 0,
    val childId: Int = 0,
    val startTime: Long,
    val endTime: Long? = null
)