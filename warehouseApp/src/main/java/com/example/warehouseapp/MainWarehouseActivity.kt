package com.example.warehouseapp

import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.common.base.BaseActivity
import com.example.common.manager.OrderManager

class MainWarehouseActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_warehouse)
        setScreenTitle("Warehouse Orders")
    }

    override fun onResume() {
        super.onResume()
        findViewById<RecyclerView>(R.id.ordersRecyclerView).apply {
            layoutManager = LinearLayoutManager(this@MainWarehouseActivity)
            adapter = WarehouseOrdersAdapter(OrderManager.getAllOrders()) { order ->
                val intent = Intent(this@MainWarehouseActivity, OrderDetailsActivity::class.java)
                intent.putExtra(OrderDetailsActivity.EXTRA_ORDER_ID, order.id)
                startActivity(intent)
            }
        }
    }
}
