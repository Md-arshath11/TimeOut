package com.example.timeout

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.Runnable

class MainActivity : AppCompatActivity() {

    private lateinit var mHandler: Handler
    private lateinit var mRunnable: Runnable
    private var mTime: Long = 2000


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        mHandler = Handler(Looper.getMainLooper())
        mRunnable = Runnable {
            Toast.makeText(applicationContext, "User is inactive", Toast.LENGTH_SHORT).show()
        }

        startHandler()
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {

        stopHandler()

        startHandler()
        return super.onTouchEvent(event)
    }

    private fun startHandler(){
        mHandler.postDelayed(mRunnable, mTime)
    }

    private fun stopHandler(){
        mHandler.removeCallbacks(mRunnable)
    }
}