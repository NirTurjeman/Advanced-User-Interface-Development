package com.example.warehouseapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.common.manager.OrderManager
import com.example.common.model.Order

class WarehouseOrdersAdapter(
    private val orders: List<Order>,
    private val onOrderClick: (Order) -> Unit
) : RecyclerView.Adapter<WarehouseOrdersAdapter.OrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_warehouse_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position], onOrderClick)
    }

    override fun getItemCount(): Int = orders.size

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleTextView: TextView = itemView.findViewById(R.id.orderTitleTextView)
        private val requesterTextView: TextView = itemView.findViewById(R.id.orderRequesterTextView)
        private val detailsTextView: TextView = itemView.findViewById(R.id.orderDetailsTextView)

        fun bind(order: Order, onOrderClick: (Order) -> Unit) {
            titleTextView.text = "Order #${order.id}"
            requesterTextView.text = "Requester: ${order.requester.name}"
            val statusText = OrderManager.getStatusDisplayText(order.status)
            detailsTextView.text = "Items: ${OrderManager.getItemsCount(order)} | Status: $statusText"
            itemView.setOnClickListener { onOrderClick(order) }
        }
    }
}
