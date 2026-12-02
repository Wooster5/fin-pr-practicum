package com.example.sprint3.data

import com.example.sprint3.data.dto.BaseResponse

interface NetworkClient {
    suspend fun doRequest(dto: Any): BaseResponse
}
