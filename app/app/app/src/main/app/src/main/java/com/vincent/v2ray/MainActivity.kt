
package com.vincent.v2ray

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(Color.rgb(16, 28, 53))
        }

        val title = TextView(this).apply {
            text = "VINCENT V2RAY"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your network, your configuration"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "DISCONNECTED"
            textSize = 18f
            setTextColor(Color.rgb(255, 190, 80))
            gravity = Gravity.CENTER
            setPadding(0, 50, 0, 30)
        }

        val connect = TextView(this).apply {
            text = "CONNECT"
            textSize = 20f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(23, 109, 85))
            setPadding(45, 22, 45, 22)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(connect)

        setContentView(layout)
    }
}
