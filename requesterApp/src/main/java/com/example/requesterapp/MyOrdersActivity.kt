package com.example.requesterapp

import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.common.base.BaseActivity
import com.example.common.manager.OrderManager
import com.example.common.repository.PartsRepository

class MyOrdersActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_orders)
        setScreenTitle("My Orders")
    }

    override fun onResume() {
        super.onResume()
        val orders = OrderManager.getOrdersForRequester(PartsRepository.currentRequester.id)
        findViewById<RecyclerView>(R.id.myOrdersRecyclerView).apply {
            layoutManager = LinearLayoutManager(this@MyOrdersActivity)
            adapter = OrdersAdapter(orders)
        }
    }
}
