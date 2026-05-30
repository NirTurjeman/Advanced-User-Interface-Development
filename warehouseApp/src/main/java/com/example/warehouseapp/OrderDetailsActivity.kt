package com.example.warehouseapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.example.common.base.BaseActivity
import com.example.common.manager.OrderManager
import com.example.common.model.Order
import com.example.common.model.OrderStatus

class OrderDetailsActivity : BaseActivity() {

    private var orderId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_details)
        setScreenTitle("Order Details")

        orderId = intent.getIntExtra(EXTRA_ORDER_ID, -1)
        setupButtons()
        showOrder()
    }

    private fun setupButtons() {
        findViewById<Button>(R.id.markInProgressButton).setOnClickListener {
            updateStatus(OrderStatus.IN_PROGRESS)
        }
        findViewById<Button>(R.id.markReadyButton).setOnClickListener {
            updateStatus(OrderStatus.READY)
        }
        findViewById<Button>(R.id.markCollectedButton).setOnClickListener {
            updateStatus(OrderStatus.COLLECTED)
        }
    }

    private fun updateStatus(status: OrderStatus) {
        if (OrderManager.updateOrderStatus(orderId, status)) {
            showMessage("Status changed to ${OrderManager.getStatusDisplayText(status)}")
            showOrder()
        } else {
            showMessage("Order not found")
        }
    }

    private fun showOrder() {
        val order = OrderManager.getOrderById(orderId)
        if (order == null) {
            showMessage("Order not found")
            finish()
            return
        }
        bindOrder(order)
    }

    private fun bindOrder(order: Order) {
        findViewById<TextView>(R.id.orderNumberTextView).text = "Order #${order.id}"
        findViewById<TextView>(R.id.requesterTextView).text = "Requester: ${order.requester.name}"
        findViewById<TextView>(R.id.statusTextView).text =
            "Status: ${OrderManager.getStatusDisplayText(order.status)}"
        findViewById<TextView>(R.id.itemsTextView).text = order.items.joinToString(separator = "\n\n") {
            "Part number: ${it.part.catalogNumber}\nDescription: ${it.part.name}\nQuantity: ${it.quantity}"
        }
    }

    companion object {
        const val EXTRA_ORDER_ID = "extra_order_id"
    }
}
