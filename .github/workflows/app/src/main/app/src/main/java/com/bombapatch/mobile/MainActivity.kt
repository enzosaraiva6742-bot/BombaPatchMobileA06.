
package com.bombapatch.mobile

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(25, 30, 25, 30)
        layout.setBackgroundColor(Color.rgb(16, 24, 32))

        val title = TextView(this)
        title.text = "⚽ BOMBA PATCH MOBILE"
        title.textSize = 25f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "EDIÇÃO A06 • 2025"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val play = Button(this)
        play.text = "JOGAR"
        play.setOnClickListener {
            subtitle.text = "Emulador ainda em desenvolvimento"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(play)

        setContentView(layout)
    }
}
