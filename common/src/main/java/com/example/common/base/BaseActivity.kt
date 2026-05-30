package com.example.common.base

import android.widget.Toast
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

abstract class BaseActivity : AppCompatActivity() {

    protected fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    protected fun setScreenTitle(title: String) {
        this.title = title
        supportActionBar?.title = title

        val titleViewId = resources.getIdentifier("screenTitleTextView", "id", packageName)
        if (titleViewId != 0) {
            findViewById<TextView?>(titleViewId)?.text = title
        }
    }
}
