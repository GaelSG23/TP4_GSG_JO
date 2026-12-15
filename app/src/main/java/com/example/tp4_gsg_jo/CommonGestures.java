package com.example.tp4_gsg_jo;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;

/**
 * Classe poour la gestion des animations
 */
public class CommonGestures extends GestureDetector.SimpleOnGestureListener {

    private final View vue;
    private boolean agrandie = false;

    public CommonGestures(View vue) {
        this.vue = vue;
    }

    @Override
    public boolean onDown(MotionEvent event) {
        return true;
    }

    @Override
    public boolean onDoubleTap(MotionEvent event) {
        int animation = agrandie ? R.anim.zoom_out : R.anim.zoom_in;
        vue.startAnimation(AnimationUtils.loadAnimation(vue.getContext(), animation));
        agrandie = !agrandie;
        return true;
    }

    @Override
    public void onLongPress(MotionEvent event) {
        vue.startAnimation(AnimationUtils.loadAnimation(
                vue.getContext(), R.anim.rotation));
    }
}
