package com.swmansion.gesturehandler;

import android.os.Handler;
import android.view.MotionEvent;

/* loaded from: classes2.dex */
public class TapGestureHandler extends GestureHandler<TapGestureHandler> {
    private static final long DEFAULT_MAX_DELAY_MS = 500;
    private static final long DEFAULT_MAX_DURATION_MS = 500;
    private static final int DEFAULT_MIN_NUMBER_OF_POINTERS = 1;
    private static final int DEFAULT_NUMBER_OF_TAPS = 1;
    private static float MAX_VALUE_IGNORE = Float.MIN_VALUE;
    private final Runnable mFailDelayed;
    private Handler mHandler;
    private float mLastX;
    private float mLastY;
    private long mMaxDelayMs;
    private float mMaxDeltaX;
    private float mMaxDeltaY;
    private float mMaxDistSq;
    private long mMaxDurationMs;
    private int mMinNumberOfPointers;
    private int mNumberOfPointers;
    private int mNumberOfTaps;
    private float mOffsetX;
    private float mOffsetY;
    private float mStartX;
    private float mStartY;
    private int mTapsSoFar;

    public TapGestureHandler setNumberOfTaps(int numberOfTaps) {
        this.mNumberOfTaps = numberOfTaps;
        return this;
    }

    public TapGestureHandler setMaxDelayMs(long maxDelayMs) {
        this.mMaxDelayMs = maxDelayMs;
        return this;
    }

    public TapGestureHandler setMaxDurationMs(long maxDurationMs) {
        this.mMaxDurationMs = maxDurationMs;
        return this;
    }

    public TapGestureHandler setMaxDx(float deltaX) {
        this.mMaxDeltaX = deltaX;
        return this;
    }

    public TapGestureHandler setMaxDy(float deltaY) {
        this.mMaxDeltaY = deltaY;
        return this;
    }

    public TapGestureHandler setMaxDist(float maxDist) {
        this.mMaxDistSq = maxDist * maxDist;
        return this;
    }

    public TapGestureHandler setMinNumberOfPointers(int minNumberOfPointers) {
        this.mMinNumberOfPointers = minNumberOfPointers;
        return this;
    }

    public TapGestureHandler() {
        float f = MAX_VALUE_IGNORE;
        this.mMaxDeltaX = f;
        this.mMaxDeltaY = f;
        this.mMaxDistSq = f;
        this.mMaxDurationMs = 500L;
        this.mMaxDelayMs = 500L;
        this.mNumberOfTaps = 1;
        this.mMinNumberOfPointers = 1;
        this.mNumberOfPointers = 1;
        this.mFailDelayed = new Runnable() { // from class: com.swmansion.gesturehandler.TapGestureHandler.1
            @Override // java.lang.Runnable
            public void run() {
                TapGestureHandler.this.fail();
            }
        };
        setShouldCancelWhenOutside(true);
    }

    private void startTap() {
        Handler handler = this.mHandler;
        if (handler == null) {
            this.mHandler = new Handler();
        } else {
            handler.removeCallbacksAndMessages(null);
        }
        this.mHandler.postDelayed(this.mFailDelayed, this.mMaxDurationMs);
    }

    private void endTap() {
        Handler handler = this.mHandler;
        if (handler == null) {
            this.mHandler = new Handler();
        } else {
            handler.removeCallbacksAndMessages(null);
        }
        int i = this.mTapsSoFar + 1;
        this.mTapsSoFar = i;
        if (i == this.mNumberOfTaps && this.mNumberOfPointers >= this.mMinNumberOfPointers) {
            activate();
            end();
        } else {
            this.mHandler.postDelayed(this.mFailDelayed, this.mMaxDelayMs);
        }
    }

    private boolean shouldFail() {
        float f = (this.mLastX - this.mStartX) + this.mOffsetX;
        if (this.mMaxDeltaX != MAX_VALUE_IGNORE && Math.abs(f) > this.mMaxDeltaX) {
            return true;
        }
        float f2 = (this.mLastY - this.mStartY) + this.mOffsetY;
        if (this.mMaxDeltaY != MAX_VALUE_IGNORE && Math.abs(f2) > this.mMaxDeltaY) {
            return true;
        }
        float f3 = (f2 * f2) + (f * f);
        float f4 = this.mMaxDistSq;
        return f4 != MAX_VALUE_IGNORE && f3 > f4;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onHandle(MotionEvent event) {
        int state = getState();
        int actionMasked = event.getActionMasked();
        if (state == 0) {
            this.mOffsetX = 0.0f;
            this.mOffsetY = 0.0f;
            this.mStartX = event.getRawX();
            this.mStartY = event.getRawY();
        }
        if (actionMasked == 6 || actionMasked == 5) {
            this.mOffsetX += this.mLastX - this.mStartX;
            this.mOffsetY += this.mLastY - this.mStartY;
            this.mLastX = GestureUtils.getLastPointerX(event, true);
            float lastPointerY = GestureUtils.getLastPointerY(event, true);
            this.mLastY = lastPointerY;
            this.mStartX = this.mLastX;
            this.mStartY = lastPointerY;
        } else {
            this.mLastX = GestureUtils.getLastPointerX(event, true);
            this.mLastY = GestureUtils.getLastPointerY(event, true);
        }
        if (this.mNumberOfPointers < event.getPointerCount()) {
            this.mNumberOfPointers = event.getPointerCount();
        }
        if (shouldFail()) {
            fail();
            return;
        }
        if (state == 0) {
            if (actionMasked == 0) {
                begin();
            }
            startTap();
        } else if (state == 2) {
            if (actionMasked == 1) {
                endTap();
            } else if (actionMasked == 0) {
                startTap();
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
        this.mTapsSoFar = 0;
        this.mNumberOfPointers = 0;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
