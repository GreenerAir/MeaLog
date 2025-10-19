package GreenerAIr.Hplus.MeaLog.intro

import GreenerAIr.Hplus.MeaLog.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import GreenerAIr.Hplus.MeaLog.resources.inAnimation.animationUI
import android.content.Context
import android.content.Intent
import androidx.compose.ui.platform.LocalContext

class intro_log {
    val context = LocalContext.current
    val imageResources = listOf(
        R.drawable.lightmd,
        R.drawable.lightmd,
        R.drawable.lightmd,
        R.drawable.lightmd,
        R.drawable.lightmd,
        R.drawable.lightmd // Make the last one your logo/brand image
    )

    var showLogin by remember { mutableStateOf(false) }

    if (showLogin) { goToLogIn(context = context)
    } else {
        animationUI(imageResources = imageResources, onAnimationComplete = { showLogin = true })
    }

    private fun goToLogIn(context: Context){
        val intent = Intent(context, LogIn::class.java)
        context.startActivity(intent)
    }
}