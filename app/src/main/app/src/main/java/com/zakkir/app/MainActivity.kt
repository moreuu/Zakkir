package com.zakkir.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    private val darkGreen = Color.rgb(18, 61, 48)
    private val gold = Color.rgb(198, 166, 106)
    private val ivory = Color.rgb(247, 244, 236)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(ivory)
        }

        val logo = TextView(this).apply {
            text = "ذَكِّر"
            textSize = 42f
            setTextColor(darkGreen)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "لحظات من الذكر، طوال يومك."
            textSize = 16f
            setTextColor(darkGreen)
            gravity = Gravity.CENTER
        }

        val permissionButton = Button(this).apply {
            text = "تفعيل الظهور فوق التطبيقات"
            setTextColor(Color.WHITE)
            setBackgroundColor(darkGreen)
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                }
            }
        }

        layout.addView(logo)
        layout.addView(subtitle)

        layout.addView(
            permissionButton,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 40
            }
        )

        setContentView(layout)
    }
}
