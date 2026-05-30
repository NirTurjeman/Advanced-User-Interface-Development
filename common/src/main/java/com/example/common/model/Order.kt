package com.example.common.model

data class Order(
    val id: Int,
    val requester: User,
    val items: List<OrderItem>,
    var status: OrderStatus
)
