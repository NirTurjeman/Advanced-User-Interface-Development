package com.example.common.manager

import com.example.common.model.Order
import com.example.common.model.OrderItem
import com.example.common.model.OrderStatus
import com.example.common.model.User
import com.example.common.repository.PartsRepository

object OrderManager {

    fun createOrder(requester: User, items: List<OrderItem>): Order {
        return PartsRepository.addOrder(requester, items)
    }

    fun getAllOrders(): List<Order> {
        return PartsRepository.getAllOrders()
    }

    fun getOrdersForRequester(userId: String): List<Order> {
        return PartsRepository.getOrdersForRequester(userId)
    }

    fun getOrderById(orderId: Int): Order? {
        return PartsRepository.getOrderById(orderId)
    }

    fun updateOrderStatus(orderId: Int, status: OrderStatus): Boolean {
        return PartsRepository.updateStoredOrderStatus(orderId, status)
    }

    fun getStatusDisplayText(status: OrderStatus): String {
        return when (status) {
            OrderStatus.NEW -> "New"
            OrderStatus.IN_PROGRESS -> "In Progress"
            OrderStatus.READY -> "Ready"
            OrderStatus.COLLECTED -> "Collected"
        }
    }

    fun getItemsCount(order: Order): Int {
        return order.items.sumOf { it.quantity }
    }
}
