package com.example.lr_3_1

import android.os.Bundle
import android.view.WindowManager
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class ColorActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_COLOR = "color"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_color)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        val color = intent.getIntExtra(EXTRA_COLOR, 0xFFFFFFFF.toInt())
        findViewById<FrameLayout>(R.id.colorRoot).setBackgroundColor(color)
    }
}
