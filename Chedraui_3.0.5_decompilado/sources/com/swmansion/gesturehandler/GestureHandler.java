package com.swmansion.gesturehandler;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import com.swmansion.gesturehandler.GestureHandler;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class GestureHandler<T extends GestureHandler> {
    public static final int DIRECTION_DOWN = 8;
    public static final int DIRECTION_LEFT = 2;
    public static final int DIRECTION_RIGHT = 1;
    public static final int DIRECTION_UP = 4;
    private static final int HIT_SLOP_BOTTOM_IDX = 3;
    private static final int HIT_SLOP_HEIGHT_IDX = 5;
    private static final int HIT_SLOP_LEFT_IDX = 0;
    public static final float HIT_SLOP_NONE = Float.NaN;
    private static final int HIT_SLOP_RIGHT_IDX = 2;
    private static final int HIT_SLOP_TOP_IDX = 1;
    private static final int HIT_SLOP_WIDTH_IDX = 4;
    private static int MAX_POINTERS_COUNT = 12;
    public static final int STATE_ACTIVE = 4;
    public static final int STATE_BEGAN = 2;
    public static final int STATE_CANCELLED = 3;
    public static final int STATE_END = 5;
    public static final int STATE_FAILED = 1;
    public static final int STATE_UNDETERMINED = 0;
    private static short sNextEventCoalescingKey;
    private static MotionEvent.PointerCoords[] sPointerCoords;
    private static MotionEvent.PointerProperties[] sPointerProps;
    int mActivationIndex;
    private short mEventCoalescingKey;
    private float[] mHitSlop;
    private GestureHandlerInteractionController mInteractionController;
    boolean mIsActive;
    boolean mIsAwaiting;
    private float mLastEventOffsetX;
    private float mLastEventOffsetY;
    private float mLastX;
    private float mLastY;
    private OnTouchEventListener<T> mListener;
    private GestureHandlerOrchestrator mOrchestrator;
    private boolean mShouldCancelWhenOutside;
    private int mTag;
    private View mView;
    private boolean mWithinBounds;
    private float mX;
    private float mY;
    private final int[] mTrackedPointerIDs = new int[MAX_POINTERS_COUNT];
    private int mTrackedPointersCount = 0;
    private int mState = 0;
    private boolean mEnabled = true;
    private int mNumberOfPointers = 0;

    public static String stateToString(int state) {
        if (state == 0) {
            return "UNDETERMINED";
        }
        if (state == 1) {
            return "FAILED";
        }
        if (state == 2) {
            return "BEGIN";
        }
        if (state == 3) {
            return "CANCELLED";
        }
        if (state == 4) {
            return "ACTIVE";
        }
        if (state != 5) {
            return null;
        }
        return "END";
    }

    protected void onCancel() {
    }

    protected void onReset() {
    }

    protected void onStateChange(int newState, int previousState) {
    }

    private static void initPointerProps(int size) {
        if (sPointerProps == null) {
            int i = MAX_POINTERS_COUNT;
            sPointerProps = new MotionEvent.PointerProperties[i];
            sPointerCoords = new MotionEvent.PointerCoords[i];
        }
        while (size > 0) {
            MotionEvent.PointerProperties[] pointerPropertiesArr = sPointerProps;
            int i2 = size - 1;
            if (pointerPropertiesArr[i2] != null) {
                return;
            }
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
            sPointerCoords[i2] = new MotionEvent.PointerCoords();
            size--;
        }
    }

    private static boolean hitSlopSet(float value) {
        return !Float.isNaN(value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dispatchStateChange(int newState, int prevState) {
        OnTouchEventListener<T> onTouchEventListener = this.mListener;
        if (onTouchEventListener != null) {
            onTouchEventListener.onStateChange(this, newState, prevState);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dispatchTouchEvent(MotionEvent event) {
        OnTouchEventListener<T> onTouchEventListener = this.mListener;
        if (onTouchEventListener != null) {
            onTouchEventListener.onTouchEvent(this, event);
        }
    }

    public boolean hasCommonPointers(GestureHandler other) {
        int i = 0;
        while (true) {
            int[] iArr = this.mTrackedPointerIDs;
            if (i >= iArr.length) {
                return false;
            }
            if (iArr[i] != -1 && other.mTrackedPointerIDs[i] != -1) {
                return true;
            }
            i++;
        }
    }

    public T setShouldCancelWhenOutside(boolean shouldCancelWhenOutside) {
        this.mShouldCancelWhenOutside = shouldCancelWhenOutside;
        return this;
    }

    public T setEnabled(boolean enabled) {
        if (this.mView != null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.GestureHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    GestureHandler.this.cancel();
                }
            });
        }
        this.mEnabled = enabled;
        return this;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public T setHitSlop(float leftPad, float topPad, float rightPad, float bottomPad, float width, float height) {
        if (this.mHitSlop == null) {
            this.mHitSlop = new float[6];
        }
        float[] fArr = this.mHitSlop;
        fArr[0] = leftPad;
        fArr[1] = topPad;
        fArr[2] = rightPad;
        fArr[3] = bottomPad;
        fArr[4] = width;
        fArr[5] = height;
        if (hitSlopSet(width) && hitSlopSet(leftPad) && hitSlopSet(rightPad)) {
            throw new IllegalArgumentException("Cannot have all of left, right and width defined");
        }
        if (hitSlopSet(width) && !hitSlopSet(leftPad) && !hitSlopSet(rightPad)) {
            throw new IllegalArgumentException("When width is set one of left or right pads need to be defined");
        }
        if (hitSlopSet(height) && hitSlopSet(bottomPad) && hitSlopSet(topPad)) {
            throw new IllegalArgumentException("Cannot have all of top, bottom and height defined");
        }
        if (!hitSlopSet(height) || hitSlopSet(bottomPad) || hitSlopSet(topPad)) {
            return this;
        }
        throw new IllegalArgumentException("When height is set one of top or bottom pads need to be defined");
    }

    public T setHitSlop(float padding) {
        return setHitSlop(padding, padding, padding, padding, Float.NaN, Float.NaN);
    }

    public T setInteractionController(GestureHandlerInteractionController controller) {
        this.mInteractionController = controller;
        return this;
    }

    public void setTag(int tag) {
        this.mTag = tag;
    }

    public int getTag() {
        return this.mTag;
    }

    public View getView() {
        return this.mView;
    }

    public float getX() {
        return this.mX;
    }

    public float getY() {
        return this.mY;
    }

    public int getNumberOfPointers() {
        return this.mNumberOfPointers;
    }

    public boolean isWithinBounds() {
        return this.mWithinBounds;
    }

    public short getEventCoalescingKey() {
        return this.mEventCoalescingKey;
    }

    public final void prepare(View view, GestureHandlerOrchestrator orchestrator) {
        if (this.mView != null || this.mOrchestrator != null) {
            throw new IllegalStateException("Already prepared or hasn't been reset");
        }
        Arrays.fill(this.mTrackedPointerIDs, -1);
        this.mTrackedPointersCount = 0;
        this.mState = 0;
        this.mView = view;
        this.mOrchestrator = orchestrator;
    }

    private int findNextLocalPointerId() {
        int[] iArr;
        int i = 0;
        while (i < this.mTrackedPointersCount) {
            int i2 = 0;
            while (true) {
                iArr = this.mTrackedPointerIDs;
                if (i2 >= iArr.length || iArr[i2] == i) {
                    break;
                }
                i2++;
            }
            if (i2 == iArr.length) {
                return i;
            }
            i++;
        }
        return i;
    }

    public void startTrackingPointer(int pointerId) {
        int[] iArr = this.mTrackedPointerIDs;
        if (iArr[pointerId] == -1) {
            iArr[pointerId] = findNextLocalPointerId();
            this.mTrackedPointersCount++;
        }
    }

    public void stopTrackingPointer(int pointerId) {
        int[] iArr = this.mTrackedPointerIDs;
        if (iArr[pointerId] != -1) {
            iArr[pointerId] = -1;
            this.mTrackedPointersCount--;
        }
    }

    private boolean needAdapt(MotionEvent event) {
        if (event.getPointerCount() != this.mTrackedPointersCount) {
            return true;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.mTrackedPointerIDs;
            if (i >= iArr.length) {
                return false;
            }
            if (iArr[i] != -1 && iArr[i] != i) {
                return true;
            }
            i++;
        }
    }

    private MotionEvent adaptEvent(MotionEvent event) {
        int i;
        if (!needAdapt(event)) {
            return event;
        }
        int actionMasked = event.getActionMasked();
        int i2 = 2;
        if (actionMasked == 0 || actionMasked == 5) {
            int actionIndex = event.getActionIndex();
            if (this.mTrackedPointerIDs[event.getPointerId(actionIndex)] != -1) {
                i2 = this.mTrackedPointersCount == 1 ? 0 : 5;
            }
            int i3 = i2;
            i = actionIndex;
            actionMasked = i3;
        } else if (actionMasked == 1 || actionMasked == 6) {
            int actionIndex2 = event.getActionIndex();
            if (this.mTrackedPointerIDs[event.getPointerId(actionIndex2)] != -1) {
                i = actionIndex2;
                actionMasked = this.mTrackedPointersCount == 1 ? 1 : 6;
            } else {
                i = actionIndex2;
                actionMasked = 2;
            }
        } else {
            i = -1;
        }
        initPointerProps(this.mTrackedPointersCount);
        float x = event.getX();
        float y = event.getY();
        event.setLocation(event.getRawX(), event.getRawY());
        int pointerCount = event.getPointerCount();
        int i4 = actionMasked;
        int i5 = 0;
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = event.getPointerId(i6);
            if (this.mTrackedPointerIDs[pointerId] != -1) {
                event.getPointerProperties(i6, sPointerProps[i5]);
                sPointerProps[i5].id = this.mTrackedPointerIDs[pointerId];
                event.getPointerCoords(i6, sPointerCoords[i5]);
                if (i6 == i) {
                    i4 |= i5 << 8;
                }
                i5++;
            }
        }
        MotionEvent obtain = MotionEvent.obtain(event.getDownTime(), event.getEventTime(), i4, i5, sPointerProps, sPointerCoords, event.getMetaState(), event.getButtonState(), event.getXPrecision(), event.getYPrecision(), event.getDeviceId(), event.getEdgeFlags(), event.getSource(), event.getFlags());
        event.setLocation(x, y);
        obtain.setLocation(x, y);
        return obtain;
    }

    public final void handle(MotionEvent origEvent) {
        int i;
        if (!this.mEnabled || (i = this.mState) == 3 || i == 1 || i == 5 || this.mTrackedPointersCount < 1) {
            return;
        }
        MotionEvent adaptEvent = adaptEvent(origEvent);
        this.mX = adaptEvent.getX();
        this.mY = adaptEvent.getY();
        this.mNumberOfPointers = adaptEvent.getPointerCount();
        boolean isWithinBounds = isWithinBounds(this.mView, this.mX, this.mY);
        this.mWithinBounds = isWithinBounds;
        if (this.mShouldCancelWhenOutside && !isWithinBounds) {
            int i2 = this.mState;
            if (i2 == 4) {
                cancel();
                return;
            } else {
                if (i2 == 2) {
                    fail();
                    return;
                }
                return;
            }
        }
        this.mLastX = GestureUtils.getLastPointerX(adaptEvent, true);
        this.mLastY = GestureUtils.getLastPointerY(adaptEvent, true);
        this.mLastEventOffsetX = adaptEvent.getRawX() - adaptEvent.getX();
        this.mLastEventOffsetY = adaptEvent.getRawY() - adaptEvent.getY();
        onHandle(adaptEvent);
        if (adaptEvent != origEvent) {
            adaptEvent.recycle();
        }
    }

    private void moveToState(int newState) {
        UiThreadUtil.assertOnUiThread();
        int i = this.mState;
        if (i == newState) {
            return;
        }
        this.mState = newState;
        if (newState == 4) {
            short s = sNextEventCoalescingKey;
            sNextEventCoalescingKey = (short) (s + 1);
            this.mEventCoalescingKey = s;
        }
        this.mOrchestrator.onHandlerStateChange(this, newState, i);
        onStateChange(newState, i);
    }

    public boolean wantEvents() {
        int i;
        return (!this.mEnabled || (i = this.mState) == 1 || i == 3 || i == 5 || this.mTrackedPointersCount <= 0) ? false : true;
    }

    public int getState() {
        return this.mState;
    }

    public boolean shouldRequireToWaitForFailure(GestureHandler handler) {
        GestureHandlerInteractionController gestureHandlerInteractionController;
        if (handler == this || (gestureHandlerInteractionController = this.mInteractionController) == null) {
            return false;
        }
        return gestureHandlerInteractionController.shouldRequireHandlerToWaitForFailure(this, handler);
    }

    public boolean shouldWaitForHandlerFailure(GestureHandler handler) {
        GestureHandlerInteractionController gestureHandlerInteractionController;
        if (handler == this || (gestureHandlerInteractionController = this.mInteractionController) == null) {
            return false;
        }
        return gestureHandlerInteractionController.shouldWaitForHandlerFailure(this, handler);
    }

    public boolean shouldRecognizeSimultaneously(GestureHandler handler) {
        if (handler == this) {
            return true;
        }
        GestureHandlerInteractionController gestureHandlerInteractionController = this.mInteractionController;
        if (gestureHandlerInteractionController != null) {
            return gestureHandlerInteractionController.shouldRecognizeSimultaneously(this, handler);
        }
        return false;
    }

    public boolean shouldBeCancelledBy(GestureHandler handler) {
        GestureHandlerInteractionController gestureHandlerInteractionController;
        if (handler == this || (gestureHandlerInteractionController = this.mInteractionController) == null) {
            return false;
        }
        return gestureHandlerInteractionController.shouldHandlerBeCancelledBy(this, handler);
    }

    public boolean isWithinBounds(View view, float posX, float posY) {
        float f;
        float width = view.getWidth();
        float height = view.getHeight();
        float[] fArr = this.mHitSlop;
        if (fArr != null) {
            float f2 = fArr[0];
            float f3 = fArr[1];
            float f4 = fArr[2];
            float f5 = fArr[3];
            float f6 = hitSlopSet(f2) ? 0.0f - f2 : 0.0f;
            r4 = hitSlopSet(f3) ? 0.0f - f3 : 0.0f;
            if (hitSlopSet(f4)) {
                width += f4;
            }
            if (hitSlopSet(f5)) {
                height += f5;
            }
            float[] fArr2 = this.mHitSlop;
            float f7 = fArr2[4];
            float f8 = fArr2[5];
            if (hitSlopSet(f7)) {
                if (!hitSlopSet(f2)) {
                    f6 = width - f7;
                } else if (!hitSlopSet(f4)) {
                    width = f7 + f6;
                }
            }
            if (hitSlopSet(f8)) {
                if (!hitSlopSet(f3)) {
                    r4 = height - f8;
                } else if (!hitSlopSet(f5)) {
                    height = r4 + f8;
                }
            }
            f = r4;
            r4 = f6;
        } else {
            f = 0.0f;
        }
        return posX >= r4 && posX <= width && posY >= f && posY <= height;
    }

    public final void cancel() {
        int i = this.mState;
        if (i == 4 || i == 0 || i == 2) {
            onCancel();
            moveToState(3);
        }
    }

    public final void fail() {
        int i = this.mState;
        if (i == 4 || i == 0 || i == 2) {
            moveToState(1);
        }
    }

    public final void activate() {
        int i = this.mState;
        if (i == 0 || i == 2) {
            moveToState(4);
        }
    }

    public final void begin() {
        if (this.mState == 0) {
            moveToState(2);
        }
    }

    public final void end() {
        int i = this.mState;
        if (i == 2 || i == 4) {
            moveToState(5);
        }
    }

    protected void onHandle(MotionEvent event) {
        moveToState(1);
    }

    public final void reset() {
        this.mView = null;
        this.mOrchestrator = null;
        Arrays.fill(this.mTrackedPointerIDs, -1);
        this.mTrackedPointersCount = 0;
        onReset();
    }

    public GestureHandler setOnTouchEventListener(OnTouchEventListener<T> listener) {
        this.mListener = listener;
        return this;
    }

    public String toString() {
        View view = this.mView;
        return getClass().getSimpleName() + "@[" + this.mTag + "]:" + (view == null ? null : view.getClass().getSimpleName());
    }

    public float getLastAbsolutePositionX() {
        return this.mLastX;
    }

    public float getLastAbsolutePositionY() {
        return this.mLastY;
    }

    public float getLastRelativePositionX() {
        return this.mLastX - this.mLastEventOffsetX;
    }

    public float getLastRelativePositionY() {
        return this.mLastY - this.mLastEventOffsetY;
    }
}
