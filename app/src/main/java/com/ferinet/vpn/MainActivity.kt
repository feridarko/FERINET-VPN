
package com.ferinet.vpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private var protocol = "V2Ray"
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(10, 12, 20)
        window.navigationBarColor = Color.rgb(10, 12, 20)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(Color.rgb(10, 12, 20))
        }

        fun text(value: String, size: Float): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                setPadding(8, 18, 8, 18)
            }
        }

        layout.addView(text("F E R I N E T", 30f))
        layout.addView(text("SECURE VPN CONNECTION", 13f))

        status = text("Disconnected", 17f)
        layout.addView(status)

        val config = EditText(this).apply {
            hint = "Paste VPN Configuration"
            setHintTextColor(Color.LTGRAY)
            setTextColor(Color.WHITE)
            setSingleLine(false)
        }
        layout.addView(config)

        val v2ray = Button(this).apply {
            text = "V2Ray"
            setOnClickListener {
                protocol = "V2Ray"
                status.text = "Selected: V2Ray"
            }
        }
        layout.addView(v2ray)

        val wireguard = Button(this).apply {
            text = "WireGuard"
            setOnClickListener {
                protocol = "WireGuard"
                status.text = "Selected: WireGuard"
            }
        }
        layout.addView(wireguard)

        val connect = Button(this).apply {
            text = "CONNECT"
            setOnClickListener {
                status.text =
                    "$protocol selected - VPN engine not configured"
            }
        }
        layout.addView(connect)

        setContentView(layout)
    }
}
