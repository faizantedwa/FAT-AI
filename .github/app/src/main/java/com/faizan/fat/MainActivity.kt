package com.faizan.fat

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(12, 18, 35))

        val title = TextView(this)
        title.text = "FAT AI"
        title.textSize = 38f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Faizan Ahmad Tedwa"
        subtitle.textSize = 18f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "Your AI Voice Assistant"
        status.textSize = 16f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        val voiceButton = Button(this)
        voiceButton.text = "🎙  Talk to FAT"
        voiceButton.textSize = 18f

        voiceButton.setOnClickListener {
            status.text = "Voice Assistant will be activated soon"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)

        layout.addView(voiceButton)

        setContentView(layout)
    }
}
