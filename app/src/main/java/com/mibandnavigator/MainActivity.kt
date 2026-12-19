package com.mibandnavigator

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(18, 24, 35))
        layout.setPadding(24, 24, 24, 24)

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this)
            view.text = text
            view.textSize = size
            view.setTextColor(color)
            view.gravity = Gravity.CENTER
            layout.addView(view)
        }

        addText("MiBandNavigator", 28f, Color.WHITE)
        addText("Ứng dụng dẫn đường Mi Band 7 Pro", 18f, Color.LTGRAY)
        addText("➤", 80f, Color.GREEN)
        addText("Chưa có dữ liệu chỉ đường", 20f, Color.WHITE)
        addText("Phiên bản thử nghiệm 1.0", 14f, Color.GRAY)

        setContentView(layout)
    }
}
