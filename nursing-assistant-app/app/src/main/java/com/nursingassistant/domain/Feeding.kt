package com.nursingassistant.domain

data class Feeding(
    val id: Long = 0,
    val childId: Int = 0,
    val breast: Breast,
    val startTime: Long,
    val endTime: Long? = null
)