package com.simats.echolock.api

import com.simats.echolock.model.FileItem

data class FilesResponse(
    val status: String,
    val data: List<FileItem>? = null,
    val message: String? = null
)
