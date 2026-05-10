package com.example.techcart.utils

import android.view.View
import android.view.animation.AlphaAnimation
import android.view.animation.TranslateAnimation

object AnimationUtils {

    fun setFadeAnimation(view: View) {
        val anim = AlphaAnimation(0.0f, 1.0f)
        anim.duration = 1000
        view.startAnimation(anim)
    }

    fun setSlideUp(view: View) {
        val animate = TranslateAnimation(
            0f,
            0f,
            view.height.toFloat() / 2,
            0f
        )
        animate.duration = 400
        animate.fillAfter = true
        view.startAnimation(animate)
    }
}