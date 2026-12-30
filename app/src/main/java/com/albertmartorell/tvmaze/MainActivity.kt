package com.albertmartorell.tvmaze

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.albertmartorell.tvmaze.ui.navigation.TVMazeNavHost
import com.albertmartorell.tvmaze.ui.navigation.rememberTVMazeAppState
import com.albertmartorell.tvmaze.ui.theme.TVMazeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private var splashExitAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setOnExitAnimationListener { splashScreenView ->
            val splashView = splashScreenView.view
            if (!splashView.isAttachedToWindow) {
                splashScreenView.remove()
                return@setOnExitAnimationListener
            }

            var removed = false
            val removeOnce = {
                if (!removed) {
                    removed = true
                    splashExitAnimator = null
                    splashScreenView.remove()
                }
            }

            splashExitAnimator?.cancel()
            splashExitAnimator = ObjectAnimator.ofFloat(splashView, View.ALPHA, 1f, 0f).apply {
                duration = SPLASH_FADE_OUT_DURATION_MS
                addListener(
                    object : AnimatorListenerAdapter() {
                        override fun onAnimationEnd(animation: Animator) = removeOnce()

                        override fun onAnimationCancel(animation: Animator) = removeOnce()
                    },
                )
                start()
            }
        }

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        setContent {
            TVMazeTheme {
                val appState = rememberTVMazeAppState()
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    TVMazeNavHost(
                        appState = appState,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        splashExitAnimator?.cancel()
        splashExitAnimator = null
        super.onDestroy()
    }

    private companion object {
        // Short alpha fade-out eases the handoff into SearchRoute without delaying startup.
        const val SPLASH_FADE_OUT_DURATION_MS = 250L
    }
}
