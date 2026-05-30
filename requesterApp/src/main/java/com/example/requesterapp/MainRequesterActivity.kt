package com.example.requesterapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.common.base.BaseActivity
import com.example.common.manager.OrderManager
import com.example.common.model.OrderItem
import com.example.common.repository.PartsRepository

class MainRequesterActivity : BaseActivity() {

    private lateinit var adapter: PartsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_requester)
        setScreenTitle("Parts Requester")

        adapter = PartsAdapter(PartsRepository.getParts())

        findViewById<RecyclerView>(R.id.partsRecyclerView).apply {
            layoutManager = LinearLayoutManager(this@MainRequesterActivity)
            adapter = this@MainRequesterActivity.adapter
        }

        findViewById<Button>(R.id.createOrderButton).setOnClickListener {
            val selectedParts = adapter.getSelectedParts()
            if (selectedParts.isEmpty()) {
                showMessage("Select at least one part")
            } else {
                val order = OrderManager.createOrder(
                    requester = PartsRepository.currentRequester,
                    items = selectedParts.map { OrderItem(part = it, quantity = 1) }
                )
                adapter.clearSelection()
                showMessage("Order #${order.id} created")
            }
        }

        findViewById<Button>(R.id.myOrdersButton).setOnClickListener {
            startActivity(Intent(this, MyOrdersActivity::class.java))
        }
    }
}
