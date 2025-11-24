package com.example.jeev_app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lottiefiles.dotlottie.core.model.Config
import com.dotlottie.dlplayer.Mode
import com.lottiefiles.dotlottie.core.util.DotLottieSource
import com.lottiefiles.dotlottie.core.widget.DotLottieAnimation
import android.content.Intent
import android.os.Handler
import android.os.Looper





class SplashScreen : AppCompatActivity() {

    private val SPLASH_MS = 5000L               // change to how long you want the splash (ms)
    private val handler = Handler(Looper.getMainLooper())
    private val navigateRunnable = Runnable {
        startMainAndFinish()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val dotLottieAnimationView = findViewById<DotLottieAnimation>(R.id.lottie_view)

        val config = Config.Builder()
            .autoplay(true)
            .speed(1f)
            .loop(true)
            .source(DotLottieSource.Res(R.raw.biometric))
//    .source(DotLottieSource.Asset("file.json")) // asset from the asset folder .json or .lottie
//    .source(DotLottieSource.Res(R.raw.animation)) // resource from raw resources .json or .lottie
            .useFrameInterpolation(true)
            .playMode(Mode.FORWARD)
            .build()
        dotLottieAnimationView.load(config)

        // Schedule navigation after SPLASH_MS
        handler.postDelayed(navigateRunnable, SPLASH_MS)

    }
    private fun startMainAndFinish() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
        // optional: overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    override fun onDestroy() {
        // Cancel pending navigation to avoid memory leak if activity destroyed early
        handler.removeCallbacks(navigateRunnable)
        super.onDestroy()
    }
}