package com.dvlogue18.shimeji

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.TextView

class ShimejiService : Service() {
    private lateinit var windowManager: WindowManager
    private var character: TextView? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        val view = TextView(this).apply {
            text = "🐱"
            textSize = 48f
            setTextColor(Color.WHITE)
            setPadding(12, 8, 12, 8)
            setOnClickListener { text = if (text == "🐱") "💬" else "🐱" }
        }
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.START; x = 80; y = 180 }
        view.setOnTouchListener(object : android.view.View.OnTouchListener {
            private var downX = 0f; private var downY = 0f
            private var startX = 0; private var startY = 0
            override fun onTouch(v: android.view.View, event: MotionEvent): Boolean {
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> { downX = event.rawX; downY = event.rawY; startX = params.x; startY = params.y; return true }
                    MotionEvent.ACTION_MOVE -> { params.x = startX + (event.rawX - downX).toInt(); params.y = startY + (event.rawY - downY).toInt(); windowManager.updateViewLayout(v, params); return true }
                }
                return false
            }
        })
        windowManager.addView(view, params)
        character = view
    }

    override fun onDestroy() {
        character?.let { windowManager.removeView(it) }
        character = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
