package com.swmansion.gesturehandler;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public class NativeViewGestureHandler extends GestureHandler<NativeViewGestureHandler> {
    private boolean mDisallowInterruption;
    private boolean mShouldActivateOnStart;

    public NativeViewGestureHandler() {
        setShouldCancelWhenOutside(true);
    }

    public NativeViewGestureHandler setShouldActivateOnStart(boolean shouldActivateOnStart) {
        this.mShouldActivateOnStart = shouldActivateOnStart;
        return this;
    }

    public NativeViewGestureHandler setDisallowInterruption(boolean disallowInterruption) {
        this.mDisallowInterruption = disallowInterruption;
        return this;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public boolean shouldRequireToWaitForFailure(GestureHandler handler) {
        return super.shouldRequireToWaitForFailure(handler);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public boolean shouldRecognizeSimultaneously(GestureHandler handler) {
        if (handler instanceof NativeViewGestureHandler) {
            NativeViewGestureHandler nativeViewGestureHandler = (NativeViewGestureHandler) handler;
            if (nativeViewGestureHandler.getState() == 4 && nativeViewGestureHandler.mDisallowInterruption) {
                return false;
            }
        }
        boolean z = !this.mDisallowInterruption;
        int state = getState();
        return !(state == 4 && handler.getState() == 4 && z) && state == 4 && z;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public boolean shouldBeCancelledBy(GestureHandler handler) {
        return !this.mDisallowInterruption;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onHandle(MotionEvent event) {
        View view = getView();
        int state = getState();
        if (event.getActionMasked() == 1) {
            view.onTouchEvent(event);
            if ((state == 0 || state == 2) && view.isPressed()) {
                activate();
            }
            end();
            return;
        }
        if (state != 0 && state != 2) {
            if (state == 4) {
                view.onTouchEvent(event);
            }
        } else if (this.mShouldActivateOnStart) {
            tryIntercept(view, event);
            view.onTouchEvent(event);
            activate();
        } else if (tryIntercept(view, event)) {
            view.onTouchEvent(event);
            activate();
        } else if (state != 2) {
            begin();
        }
    }

    private static boolean tryIntercept(View view, MotionEvent event) {
        return (view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(event);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onCancel() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        obtain.setAction(3);
        getView().onTouchEvent(obtain);
    }
}
