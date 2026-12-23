package com.sujshsj.joyarktoolkit

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 36, 24, 24)
            setBackgroundColor(Color.rgb(15, 20, 35))
        }

        fun addText(value: String, size: Float) {
            layout.addView(TextView(this).apply {
                text = value
                textSize = size
                setTextColor(Color.WHITE)
                setPadding(0, 12, 0, 12)
            })
        }

        addText("JOYARK TOOLKIT", 26f)
        addText("APK Static Analysis • API Inventory", 15f)

        val info = """
            JoyArk service hosts:
            api.joyark.com
            api-game.joyark.com
            edge-api.joyark.com
            activity.joyark.com

            Found code symbols:
            checkRedeemCode
            getGameTime
            getPlaytime

            Note: Symbols are not verified API endpoints.
        """.trimIndent()

        addText(info, 15f)

        val button = Button(this).apply {
            text = "Copy API Inventory"
            setOnClickListener {
                val clipboard = getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager
                clipboard.setPrimaryClip(android.content.ClipData.newPlainText("JoyArk API Inventory", info))
                Toast.makeText(this@MainActivity, "Copied", Toast.LENGTH_SHORT).show()
            }
        }
        layout.addView(button)
        setContentView(layout)
    }
}
