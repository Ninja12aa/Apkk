package com.swmansion.gesturehandler;

import android.view.MotionEvent;
import com.swmansion.gesturehandler.GestureHandler;

/* loaded from: classes2.dex */
public interface OnTouchEventListener<T extends GestureHandler> {
    void onStateChange(T handler, int newState, int oldState);

    void onTouchEvent(T handler, MotionEvent event);
}
