package com.example.lr_3_1

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnWhite).setOnClickListener {
            openColor(Color.WHITE)
        }

        findViewById<Button>(R.id.btnRed).setOnClickListener {
            openColor(Color.RED)
        }

        findViewById<Button>(R.id.btnBlue).setOnClickListener {
            openColor(Color.BLUE)
        }

        findViewById<Button>(R.id.btnGreen).setOnClickListener {
            openColor(Color.GREEN)
        }

        findViewById<Button>(R.id.btnCyan).setOnClickListener {
            openColor(Color.CYAN)
        }

        findViewById<Button>(R.id.btnLightGray).setOnClickListener {
            openColor(Color.LTGRAY)
        }

        findViewById<Button>(R.id.btnMagenta).setOnClickListener {
            openColor(Color.MAGENTA)
        }
    }

    private fun openColor(color: Int) {
        val intent = Intent(this, ColorActivity::class.java)
        intent.putExtra("color", color)
        startActivity(intent)
    }
}