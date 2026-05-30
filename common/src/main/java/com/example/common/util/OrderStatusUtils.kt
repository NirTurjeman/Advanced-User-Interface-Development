package com.example.common.util

import com.example.common.model.OrderStatus

fun OrderStatus.displayText(): String {
    return com.example.common.manager.OrderManager.getStatusDisplayText(this)
}
