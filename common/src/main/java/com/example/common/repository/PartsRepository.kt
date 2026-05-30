package com.example.common.repository

import com.example.common.model.Order
import com.example.common.model.OrderItem
import com.example.common.model.OrderStatus
import com.example.common.model.Part
import com.example.common.model.User

object PartsRepository {

    private var nextOrderId = 1004

    private val demoUsers = mutableListOf(
        User(
            id = "u1",
            name = "Dana Cohen",
            department = "Maintenance"
        ),
        User(
            id = "u2",
            name = "Maya Rosen",
            department = "Quality"
        ),
        User(
            id = "u3",
            name = "Amit Levi",
            department = "Production"
        )
    )

    val currentRequester: User
        get() = demoUsers[0]

    private val demoParts = mutableListOf(
        Part(1, "Hydraulic Pump", "HP-100", 4),
        Part(2, "Bearing Set", "BR-220", 18),
        Part(3, "Drive Belt", "DB-330", 9),
        Part(4, "Control Relay", "CR-410", 12),
        Part(5, "Safety Sensor", "SS-510", 7)
    )

    private val demoOrders = mutableListOf(
        Order(
            id = 1001,
            requester = currentRequester,
            items = listOf(
                OrderItem(demoParts[1], 2),
                OrderItem(demoParts[2], 1)
            ),
            status = OrderStatus.NEW
        ),
        Order(
            id = 1002,
            requester = demoUsers[2],
            items = listOf(
                OrderItem(demoParts[0], 1),
                OrderItem(demoParts[3], 2)
            ),
            status = OrderStatus.IN_PROGRESS
        ),
        Order(
            id = 1003,
            requester = demoUsers[1],
            items = listOf(
                OrderItem(demoParts[4], 2),
                OrderItem(demoParts[2], 4)
            ),
            status = OrderStatus.READY
        )
    )

    fun getParts(): List<Part> = demoParts.toList()

    fun getDemoUsers(): List<User> = demoUsers.toList()

    fun getAllOrders(): List<Order> = demoOrders.toList()

    fun getOrdersForRequester(userId: String): List<Order> {
        return demoOrders.filter { it.requester.id == userId }
    }

    fun getOrderById(orderId: Int): Order? {
        return demoOrders.firstOrNull { it.id == orderId }
    }

    fun addOrder(requester: User, items: List<OrderItem>): Order {
        val order = Order(
            id = nextOrderId++,
            requester = requester,
            items = items,
            status = OrderStatus.NEW
        )
        demoOrders.add(0, order)
        return order
    }

    fun updateStoredOrderStatus(orderId: Int, status: OrderStatus): Boolean {
        val order = getOrderById(orderId) ?: return false
        order.status = status
        return true
    }
}
