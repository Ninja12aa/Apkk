package com.swmansion.gesturehandler;

import android.os.Handler;
import android.view.MotionEvent;

/* loaded from: classes2.dex */
public class FlingGestureHandler extends GestureHandler<FlingGestureHandler> {
    private static final int DEFAULT_DIRECTION = 1;
    private static final long DEFAULT_MAX_DURATION_MS = 800;
    private static final long DEFAULT_MIN_ACCEPTABLE_DELTA = 160;
    private static final int DEFAULT_NUMBER_OF_TOUCHES_REQUIRED = 1;
    private Handler mHandler;
    private int mMaxNumberOfPointersSimultaneously;
    private float mStartX;
    private float mStartY;
    private long mMaxDurationMs = DEFAULT_MAX_DURATION_MS;
    private long mMinAcceptableDelta = DEFAULT_MIN_ACCEPTABLE_DELTA;
    private int mDirection = 1;
    private int mNumberOfPointersRequired = 1;
    private final Runnable mFailDelayed = new Runnable() { // from class: com.swmansion.gesturehandler.FlingGestureHandler.1
        @Override // java.lang.Runnable
        public void run() {
            FlingGestureHandler.this.fail();
        }
    };

    public void setNumberOfPointersRequired(int numberOfPointersRequired) {
        this.mNumberOfPointersRequired = numberOfPointersRequired;
    }

    public void setDirection(int direction) {
        this.mDirection = direction;
    }

    private void startFling(MotionEvent event) {
        this.mStartX = event.getRawX();
        this.mStartY = event.getRawY();
        begin();
        this.mMaxNumberOfPointersSimultaneously = 1;
        Handler handler = this.mHandler;
        if (handler == null) {
            this.mHandler = new Handler();
        } else {
            handler.removeCallbacksAndMessages(null);
        }
        this.mHandler.postDelayed(this.mFailDelayed, this.mMaxDurationMs);
    }

    private boolean tryEndFling(MotionEvent event) {
        if (this.mMaxNumberOfPointersSimultaneously != this.mNumberOfPointersRequired) {
            return false;
        }
        if (((this.mDirection & 1) == 0 || event.getRawX() - this.mStartX <= ((float) this.mMinAcceptableDelta)) && (((this.mDirection & 2) == 0 || this.mStartX - event.getRawX() <= ((float) this.mMinAcceptableDelta)) && (((this.mDirection & 4) == 0 || this.mStartY - event.getRawY() <= ((float) this.mMinAcceptableDelta)) && ((this.mDirection & 8) == 0 || event.getRawY() - this.mStartY <= ((float) this.mMinAcceptableDelta))))) {
            return false;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        activate();
        end();
        return true;
    }

    private void endFling(MotionEvent event) {
        if (tryEndFling(event)) {
            return;
        }
        fail();
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onHandle(MotionEvent event) {
        int state = getState();
        if (state == 0) {
            startFling(event);
        }
        if (state == 2) {
            tryEndFling(event);
            if (event.getPointerCount() > this.mMaxNumberOfPointersSimultaneously) {
                this.mMaxNumberOfPointersSimultaneously = event.getPointerCount();
            }
            if (event.getActionMasked() == 1) {
                endFling(event);
            }
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onCancel() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onReset() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
