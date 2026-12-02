package com.swmansion.gesturehandler;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* loaded from: classes2.dex */
public class PanGestureHandler extends GestureHandler<PanGestureHandler> {
    private static int DEFAULT_MAX_POINTERS = 10;
    private static int DEFAULT_MIN_POINTERS = 1;
    private static float MAX_VALUE_IGNORE = Float.MIN_VALUE;
    private static float MIN_VALUE_IGNORE = Float.MAX_VALUE;
    private float mActiveOffsetXEnd;
    private float mActiveOffsetXStart;
    private float mActiveOffsetYEnd;
    private float mActiveOffsetYStart;
    private boolean mAverageTouches;
    private float mFailOffsetXEnd;
    private float mFailOffsetXStart;
    private float mFailOffsetYEnd;
    private float mFailOffsetYStart;
    private float mLastVelocityX;
    private float mLastVelocityY;
    private float mLastX;
    private float mLastY;
    private int mMaxPointers;
    private float mMinDistSq;
    private int mMinPointers;
    private float mMinVelocitySq;
    private float mMinVelocityX;
    private float mMinVelocityY;
    private float mOffsetX;
    private float mOffsetY;
    private float mStartX;
    private float mStartY;
    private VelocityTracker mVelocityTracker;

    public PanGestureHandler(Context context) {
        float f = MAX_VALUE_IGNORE;
        this.mMinDistSq = f;
        float f2 = MIN_VALUE_IGNORE;
        this.mActiveOffsetXStart = f2;
        this.mActiveOffsetXEnd = f;
        this.mFailOffsetXStart = f;
        this.mFailOffsetXEnd = f2;
        this.mActiveOffsetYStart = f2;
        this.mActiveOffsetYEnd = f;
        this.mFailOffsetYStart = f;
        this.mFailOffsetYEnd = f2;
        this.mMinVelocityX = f2;
        this.mMinVelocityY = f2;
        this.mMinVelocitySq = f2;
        this.mMinPointers = DEFAULT_MIN_POINTERS;
        this.mMaxPointers = DEFAULT_MAX_POINTERS;
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mMinDistSq = scaledTouchSlop * scaledTouchSlop;
    }

    public PanGestureHandler setActiveOffsetXStart(float activeOffsetXStart) {
        this.mActiveOffsetXStart = activeOffsetXStart;
        return this;
    }

    public PanGestureHandler setActiveOffsetXEnd(float activeOffsetXEnd) {
        this.mActiveOffsetXEnd = activeOffsetXEnd;
        return this;
    }

    public PanGestureHandler setFailOffsetXStart(float failOffsetXStart) {
        this.mFailOffsetXStart = failOffsetXStart;
        return this;
    }

    public PanGestureHandler setFailOffsetXEnd(float failOffsetXEnd) {
        this.mFailOffsetXEnd = failOffsetXEnd;
        return this;
    }

    public PanGestureHandler setActiveOffsetYStart(float activeOffsetYStart) {
        this.mActiveOffsetYStart = activeOffsetYStart;
        return this;
    }

    public PanGestureHandler setActiveOffsetYEnd(float activeOffsetYEnd) {
        this.mActiveOffsetYEnd = activeOffsetYEnd;
        return this;
    }

    public PanGestureHandler setFailOffsetYStart(float failOffsetYStart) {
        this.mFailOffsetYStart = failOffsetYStart;
        return this;
    }

    public PanGestureHandler setFailOffsetYEnd(float failOffsetYEnd) {
        this.mFailOffsetYEnd = failOffsetYEnd;
        return this;
    }

    public PanGestureHandler setMinDist(float minDist) {
        this.mMinDistSq = minDist * minDist;
        return this;
    }

    public PanGestureHandler setMinPointers(int minPointers) {
        this.mMinPointers = minPointers;
        return this;
    }

    public PanGestureHandler setMaxPointers(int maxPointers) {
        this.mMaxPointers = maxPointers;
        return this;
    }

    public PanGestureHandler setAverageTouches(boolean averageTouches) {
        this.mAverageTouches = averageTouches;
        return this;
    }

    public PanGestureHandler setMinVelocity(float minVelocity) {
        this.mMinVelocitySq = minVelocity * minVelocity;
        return this;
    }

    public PanGestureHandler setMinVelocityX(float minVelocityX) {
        this.mMinVelocityX = minVelocityX;
        return this;
    }

    public PanGestureHandler setMinVelocityY(float minVelocityY) {
        this.mMinVelocityY = minVelocityY;
        return this;
    }

    private boolean shouldActivate() {
        float f = (this.mLastX - this.mStartX) + this.mOffsetX;
        float f2 = this.mActiveOffsetXStart;
        float f3 = MIN_VALUE_IGNORE;
        if (f2 != f3 && f < f2) {
            return true;
        }
        float f4 = this.mActiveOffsetXEnd;
        float f5 = MAX_VALUE_IGNORE;
        if (f4 != f5 && f > f4) {
            return true;
        }
        float f6 = (this.mLastY - this.mStartY) + this.mOffsetY;
        float f7 = this.mActiveOffsetYStart;
        if (f7 != f3 && f6 < f7) {
            return true;
        }
        float f8 = this.mActiveOffsetYEnd;
        if (f8 != f5 && f6 > f8) {
            return true;
        }
        float f9 = (f * f) + (f6 * f6);
        float f10 = this.mMinDistSq;
        if (f10 != f3 && f9 >= f10) {
            return true;
        }
        float f11 = this.mLastVelocityX;
        float f12 = this.mMinVelocityX;
        if (f12 != f3 && ((f12 < 0.0f && f11 <= f12) || (f12 >= 0.0f && f11 >= f12))) {
            return true;
        }
        float f13 = this.mLastVelocityY;
        float f14 = this.mMinVelocityY;
        if (f14 != f3 && ((f14 < 0.0f && f11 <= f14) || (f14 >= 0.0f && f11 >= f14))) {
            return true;
        }
        float f15 = (f11 * f11) + (f13 * f13);
        float f16 = this.mMinVelocitySq;
        return f16 != f3 && f15 >= f16;
    }

    private boolean shouldFail() {
        float f = (this.mLastX - this.mStartX) + this.mOffsetX;
        float f2 = this.mFailOffsetXStart;
        float f3 = MAX_VALUE_IGNORE;
        if (f2 != f3 && f < f2) {
            return true;
        }
        float f4 = this.mFailOffsetXEnd;
        float f5 = MIN_VALUE_IGNORE;
        if (f4 != f5 && f > f4) {
            return true;
        }
        float f6 = (this.mLastY - this.mStartY) + this.mOffsetY;
        float f7 = this.mFailOffsetYStart;
        if (f7 != f3 && f6 < f7) {
            return true;
        }
        float f8 = this.mFailOffsetYEnd;
        return f8 != f5 && f6 > f8;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onHandle(MotionEvent event) {
        int state = getState();
        int actionMasked = event.getActionMasked();
        if (actionMasked == 6 || actionMasked == 5) {
            this.mOffsetX += this.mLastX - this.mStartX;
            this.mOffsetY += this.mLastY - this.mStartY;
            this.mLastX = GestureUtils.getLastPointerX(event, this.mAverageTouches);
            float lastPointerY = GestureUtils.getLastPointerY(event, this.mAverageTouches);
            this.mLastY = lastPointerY;
            this.mStartX = this.mLastX;
            this.mStartY = lastPointerY;
        } else {
            this.mLastX = GestureUtils.getLastPointerX(event, this.mAverageTouches);
            this.mLastY = GestureUtils.getLastPointerY(event, this.mAverageTouches);
        }
        if (state == 0 && event.getPointerCount() >= this.mMinPointers) {
            this.mStartX = this.mLastX;
            this.mStartY = this.mLastY;
            this.mOffsetX = 0.0f;
            this.mOffsetY = 0.0f;
            VelocityTracker obtain = VelocityTracker.obtain();
            this.mVelocityTracker = obtain;
            addVelocityMovement(obtain, event);
            begin();
        } else {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                addVelocityMovement(velocityTracker, event);
                this.mVelocityTracker.computeCurrentVelocity(1000);
                this.mLastVelocityX = this.mVelocityTracker.getXVelocity();
                this.mLastVelocityY = this.mVelocityTracker.getYVelocity();
            }
        }
        if (actionMasked == 1) {
            if (state == 4 || state == 2) {
                end();
                return;
            } else {
                fail();
                return;
            }
        }
        if (actionMasked == 5 && event.getPointerCount() > this.mMaxPointers) {
            if (state == 4) {
                cancel();
                return;
            } else {
                fail();
                return;
            }
        }
        if (actionMasked == 6 && state == 4 && event.getPointerCount() < this.mMinPointers) {
            fail();
            return;
        }
        if (state == 2) {
            if (shouldFail()) {
                fail();
            } else if (shouldActivate()) {
                this.mStartX = this.mLastX;
                this.mStartY = this.mLastY;
                activate();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void onReset() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public float getTranslationX() {
        return (this.mLastX - this.mStartX) + this.mOffsetX;
    }

    public float getTranslationY() {
        return (this.mLastY - this.mStartY) + this.mOffsetY;
    }

    public float getVelocityX() {
        return this.mLastVelocityX;
    }

    public float getVelocityY() {
        return this.mLastVelocityY;
    }

    private static void addVelocityMovement(VelocityTracker tracker, MotionEvent event) {
        float rawX = event.getRawX() - event.getX();
        float rawY = event.getRawY() - event.getY();
        event.offsetLocation(rawX, rawY);
        tracker.addMovement(event);
        event.offsetLocation(-rawX, -rawY);
    }
}
