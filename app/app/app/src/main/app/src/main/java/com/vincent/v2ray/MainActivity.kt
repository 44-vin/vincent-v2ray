
package com.vincent.v2ray

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        try {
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

            layout.addView(title)
            layout.addView(subtitle)

            setContentView(layout)

        } catch (e: Exception) {
            val error = TextView(this).apply {
                text = "STARTUP ERROR:\n${e.javaClass.name}\n${e.message}"
                textSize = 16f
                setTextColor(Color.RED)
                setPadding(24, 24, 24, 24)
            }
            setContentView(error)
        }
    }
}

