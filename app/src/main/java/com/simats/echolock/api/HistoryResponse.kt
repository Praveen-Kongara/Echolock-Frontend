package com.simats.echolock.api

import com.simats.echolock.model.HistoryItem

data class HistoryResponse(
    val status: String,
    val today: List<HistoryItem>,
    val yesterday: List<HistoryItem>
)
