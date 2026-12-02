package com.swmansion.gesturehandler;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes2.dex */
public class GestureHandlerOrchestrator {
    private static final float DEFAULT_MIN_ALPHA_FOR_TRAVERSAL = 0.0f;
    private static final int SIMULTANEOUS_GESTURE_HANDLER_LIMIT = 20;
    private final GestureHandlerRegistry mHandlerRegistry;
    private final ViewConfigurationHelper mViewConfigHelper;
    private final ViewGroup mWrapperView;
    private static final PointF sTempPoint = new PointF();
    private static final float[] sMatrixTransformCoords = new float[2];
    private static final Matrix sInverseMatrix = new Matrix();
    private static final float[] sTempCoords = new float[2];
    private static final Comparator<GestureHandler> sHandlersComparator = new Comparator<GestureHandler>() { // from class: com.swmansion.gesturehandler.GestureHandlerOrchestrator.1
        @Override // java.util.Comparator
        public int compare(GestureHandler a, GestureHandler b) {
            if ((a.mIsActive && b.mIsActive) || (a.mIsAwaiting && b.mIsAwaiting)) {
                return Integer.signum(b.mActivationIndex - a.mActivationIndex);
            }
            if (a.mIsActive) {
                return -1;
            }
            if (b.mIsActive) {
                return 1;
            }
            if (a.mIsAwaiting) {
                return -1;
            }
            return b.mIsAwaiting ? 1 : 0;
        }
    };
    private final GestureHandler[] mGestureHandlers = new GestureHandler[20];
    private final GestureHandler[] mAwaitingHandlers = new GestureHandler[20];
    private final GestureHandler[] mPreparedHandlers = new GestureHandler[20];
    private final GestureHandler[] mHandlersToCancel = new GestureHandler[20];
    private int mGestureHandlersCount = 0;
    private int mAwaitingHandlersCount = 0;
    private boolean mIsHandlingTouch = false;
    private int mHandlingChangeSemaphore = 0;
    private boolean mFinishedHandlersCleanupScheduled = false;
    private int mActivationIndex = 0;
    private float mMinAlphaForTraversal = 0.0f;

    private static boolean isFinished(int state) {
        return state == 3 || state == 1 || state == 5;
    }

    public GestureHandlerOrchestrator(ViewGroup wrapperView, GestureHandlerRegistry registry, ViewConfigurationHelper viewConfigurationHelper) {
        this.mWrapperView = wrapperView;
        this.mHandlerRegistry = registry;
        this.mViewConfigHelper = viewConfigurationHelper;
    }

    public void setMinimumAlphaForTraversal(float alpha) {
        this.mMinAlphaForTraversal = alpha;
    }

    public boolean onTouchEvent(MotionEvent event) {
        this.mIsHandlingTouch = true;
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0 || actionMasked == 5) {
            extractGestureHandlers(event);
        } else if (actionMasked == 3) {
            cancelAll();
        }
        deliverEventToGestureHandlers(event);
        this.mIsHandlingTouch = false;
        if (this.mFinishedHandlersCleanupScheduled && this.mHandlingChangeSemaphore == 0) {
            cleanupFinishedHandlers();
        }
        return true;
    }

    private void scheduleFinishedHandlersCleanup() {
        if (this.mIsHandlingTouch || this.mHandlingChangeSemaphore != 0) {
            this.mFinishedHandlersCleanupScheduled = true;
        } else {
            cleanupFinishedHandlers();
        }
    }

    private void cleanupFinishedHandlers() {
        boolean z = false;
        for (int i = this.mGestureHandlersCount - 1; i >= 0; i--) {
            GestureHandler gestureHandler = this.mGestureHandlers[i];
            if (isFinished(gestureHandler.getState()) && !gestureHandler.mIsAwaiting) {
                this.mGestureHandlers[i] = null;
                gestureHandler.reset();
                gestureHandler.mIsActive = false;
                gestureHandler.mIsAwaiting = false;
                gestureHandler.mActivationIndex = Integer.MAX_VALUE;
                z = true;
            }
        }
        if (z) {
            int i2 = 0;
            for (int i3 = 0; i3 < this.mGestureHandlersCount; i3++) {
                GestureHandler[] gestureHandlerArr = this.mGestureHandlers;
                if (gestureHandlerArr[i3] != null) {
                    gestureHandlerArr[i2] = gestureHandlerArr[i3];
                    i2++;
                }
            }
            this.mGestureHandlersCount = i2;
        }
        this.mFinishedHandlersCleanupScheduled = false;
    }

    private boolean hasOtherHandlerToWaitFor(GestureHandler handler) {
        for (int i = 0; i < this.mGestureHandlersCount; i++) {
            GestureHandler gestureHandler = this.mGestureHandlers[i];
            if (!isFinished(gestureHandler.getState()) && shouldHandlerWaitForOther(handler, gestureHandler)) {
                return true;
            }
        }
        return false;
    }

    private void tryActivate(GestureHandler handler) {
        if (hasOtherHandlerToWaitFor(handler)) {
            addAwaitingHandler(handler);
        } else {
            makeActive(handler);
            handler.mIsAwaiting = false;
        }
    }

    private void cleanupAwaitingHandlers() {
        int i = 0;
        for (int i2 = 0; i2 < this.mAwaitingHandlersCount; i2++) {
            if (this.mAwaitingHandlers[i2].mIsAwaiting) {
                GestureHandler[] gestureHandlerArr = this.mAwaitingHandlers;
                gestureHandlerArr[i] = gestureHandlerArr[i2];
                i++;
            }
        }
        this.mAwaitingHandlersCount = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onHandlerStateChange(GestureHandler handler, int newState, int prevState) {
        this.mHandlingChangeSemaphore++;
        if (isFinished(newState)) {
            for (int i = 0; i < this.mAwaitingHandlersCount; i++) {
                GestureHandler gestureHandler = this.mAwaitingHandlers[i];
                if (shouldHandlerWaitForOther(gestureHandler, handler)) {
                    if (newState == 5) {
                        gestureHandler.cancel();
                        gestureHandler.mIsAwaiting = false;
                    } else {
                        tryActivate(gestureHandler);
                    }
                }
            }
            cleanupAwaitingHandlers();
        }
        if (newState == 4) {
            tryActivate(handler);
        } else if (prevState == 4 || prevState == 5) {
            if (handler.mIsActive) {
                handler.dispatchStateChange(newState, prevState);
            }
        } else {
            handler.dispatchStateChange(newState, prevState);
        }
        this.mHandlingChangeSemaphore--;
        scheduleFinishedHandlersCleanup();
    }

    private void makeActive(GestureHandler handler) {
        int state = handler.getState();
        handler.mIsAwaiting = false;
        handler.mIsActive = true;
        int i = this.mActivationIndex;
        this.mActivationIndex = i + 1;
        handler.mActivationIndex = i;
        int i2 = 0;
        for (int i3 = 0; i3 < this.mGestureHandlersCount; i3++) {
            GestureHandler gestureHandler = this.mGestureHandlers[i3];
            if (shouldHandlerBeCancelledBy(gestureHandler, handler)) {
                this.mHandlersToCancel[i2] = gestureHandler;
                i2++;
            }
        }
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            this.mHandlersToCancel[i4].cancel();
        }
        for (int i5 = this.mAwaitingHandlersCount - 1; i5 >= 0; i5--) {
            GestureHandler gestureHandler2 = this.mAwaitingHandlers[i5];
            if (shouldHandlerBeCancelledBy(gestureHandler2, handler)) {
                gestureHandler2.cancel();
                gestureHandler2.mIsAwaiting = false;
            }
        }
        cleanupAwaitingHandlers();
        handler.dispatchStateChange(4, 2);
        if (state != 4) {
            handler.dispatchStateChange(5, 4);
            if (state != 5) {
                handler.dispatchStateChange(0, 5);
            }
        }
    }

    public void deliverEventToGestureHandlers(MotionEvent event) {
        int i = this.mGestureHandlersCount;
        System.arraycopy(this.mGestureHandlers, 0, this.mPreparedHandlers, 0, i);
        Arrays.sort(this.mPreparedHandlers, 0, i, sHandlersComparator);
        for (int i2 = 0; i2 < i; i2++) {
            deliverEventToGestureHandler(this.mPreparedHandlers[i2], event);
        }
    }

    private void cancelAll() {
        for (int i = this.mAwaitingHandlersCount - 1; i >= 0; i--) {
            this.mAwaitingHandlers[i].cancel();
        }
        int i2 = this.mGestureHandlersCount;
        for (int i3 = 0; i3 < i2; i3++) {
            this.mPreparedHandlers[i3] = this.mGestureHandlers[i3];
        }
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            this.mPreparedHandlers[i4].cancel();
        }
    }

    private void deliverEventToGestureHandler(GestureHandler handler, MotionEvent event) {
        if (!isViewAttachedUnderWrapper(handler.getView())) {
            handler.cancel();
            return;
        }
        if (handler.wantEvents()) {
            int actionMasked = event.getActionMasked();
            if (handler.mIsAwaiting && actionMasked == 2) {
                return;
            }
            float[] fArr = sTempCoords;
            extractCoordsForView(handler.getView(), event, fArr);
            float x = event.getX();
            float y = event.getY();
            event.setLocation(fArr[0], fArr[1]);
            handler.handle(event);
            if (handler.mIsActive) {
                handler.dispatchTouchEvent(event);
            }
            event.setLocation(x, y);
            if (actionMasked == 1 || actionMasked == 6) {
                handler.stopTrackingPointer(event.getPointerId(event.getActionIndex()));
            }
        }
    }

    private boolean isViewAttachedUnderWrapper(View view) {
        if (view == null) {
            return false;
        }
        if (view == this.mWrapperView) {
            return true;
        }
        ViewParent parent = view.getParent();
        while (parent != null && parent != this.mWrapperView) {
            parent = parent.getParent();
        }
        return parent == this.mWrapperView;
    }

    private void extractCoordsForView(View view, MotionEvent event, float[] outputCoords) {
        if (view == this.mWrapperView) {
            outputCoords[0] = event.getX();
            outputCoords[1] = event.getY();
        } else {
            if (view == null || !(view.getParent() instanceof ViewGroup)) {
                throw new IllegalArgumentException("Parent is null? View is no longer in the tree");
            }
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            extractCoordsForView(viewGroup, event, outputCoords);
            PointF pointF = sTempPoint;
            transformTouchPointToViewCoords(outputCoords[0], outputCoords[1], viewGroup, view, pointF);
            outputCoords[0] = pointF.x;
            outputCoords[1] = pointF.y;
        }
    }

    private void addAwaitingHandler(GestureHandler handler) {
        int i = 0;
        while (true) {
            int i2 = this.mAwaitingHandlersCount;
            if (i < i2) {
                if (this.mAwaitingHandlers[i] == handler) {
                    return;
                } else {
                    i++;
                }
            } else {
                GestureHandler[] gestureHandlerArr = this.mAwaitingHandlers;
                if (i2 >= gestureHandlerArr.length) {
                    throw new IllegalStateException("Too many recognizers");
                }
                this.mAwaitingHandlersCount = i2 + 1;
                gestureHandlerArr[i2] = handler;
                handler.mIsAwaiting = true;
                int i3 = this.mActivationIndex;
                this.mActivationIndex = i3 + 1;
                handler.mActivationIndex = i3;
                return;
            }
        }
    }

    private void recordHandlerIfNotPresent(GestureHandler handler, View view) {
        int i = 0;
        while (true) {
            int i2 = this.mGestureHandlersCount;
            if (i < i2) {
                if (this.mGestureHandlers[i] == handler) {
                    return;
                } else {
                    i++;
                }
            } else {
                GestureHandler[] gestureHandlerArr = this.mGestureHandlers;
                if (i2 >= gestureHandlerArr.length) {
                    throw new IllegalStateException("Too many recognizers");
                }
                this.mGestureHandlersCount = i2 + 1;
                gestureHandlerArr[i2] = handler;
                handler.mIsActive = false;
                handler.mIsAwaiting = false;
                handler.mActivationIndex = Integer.MAX_VALUE;
                handler.prepare(view, this);
                return;
            }
        }
    }

    private boolean recordViewHandlersForPointer(View view, float[] coords, int pointerId) {
        ArrayList<GestureHandler> handlersForView = this.mHandlerRegistry.getHandlersForView(view);
        if (handlersForView == null) {
            return false;
        }
        int size = handlersForView.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            GestureHandler gestureHandler = handlersForView.get(i);
            if (gestureHandler.isEnabled() && gestureHandler.isWithinBounds(view, coords[0], coords[1])) {
                recordHandlerIfNotPresent(gestureHandler, view);
                gestureHandler.startTrackingPointer(pointerId);
                z = true;
            }
        }
        return z;
    }

    private void extractGestureHandlers(MotionEvent event) {
        int actionIndex = event.getActionIndex();
        int pointerId = event.getPointerId(actionIndex);
        float[] fArr = sTempCoords;
        fArr[0] = event.getX(actionIndex);
        fArr[1] = event.getY(actionIndex);
        traverseWithPointerEvents(this.mWrapperView, fArr, pointerId);
        extractGestureHandlers(this.mWrapperView, fArr, pointerId);
    }

    private boolean extractGestureHandlers(ViewGroup viewGroup, float[] coords, int pointerId) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childInDrawingOrderAtIndex = this.mViewConfigHelper.getChildInDrawingOrderAtIndex(viewGroup, childCount);
            if (canReceiveEvents(childInDrawingOrderAtIndex)) {
                PointF pointF = sTempPoint;
                transformTouchPointToViewCoords(coords[0], coords[1], viewGroup, childInDrawingOrderAtIndex, pointF);
                float f = coords[0];
                float f2 = coords[1];
                coords[0] = pointF.x;
                coords[1] = pointF.y;
                boolean traverseWithPointerEvents = (!isClipping(childInDrawingOrderAtIndex) || isTransformedTouchPointInView(coords[0], coords[1], childInDrawingOrderAtIndex)) ? traverseWithPointerEvents(childInDrawingOrderAtIndex, coords, pointerId) : false;
                coords[0] = f;
                coords[1] = f2;
                if (traverseWithPointerEvents) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean shouldHandlerlessViewBecomeTouchTarget(View view, float[] coords) {
        return (!(view instanceof ViewGroup) || view.getBackground() != null) && isTransformedTouchPointInView(coords[0], coords[1], view);
    }

    private boolean traverseWithPointerEvents(View view, float[] coords, int pointerId) {
        PointerEventsConfig pointerEventsConfigForView = this.mViewConfigHelper.getPointerEventsConfigForView(view);
        if (pointerEventsConfigForView == PointerEventsConfig.NONE) {
            return false;
        }
        if (pointerEventsConfigForView == PointerEventsConfig.BOX_ONLY) {
            return recordViewHandlersForPointer(view, coords, pointerId) || shouldHandlerlessViewBecomeTouchTarget(view, coords);
        }
        if (pointerEventsConfigForView == PointerEventsConfig.BOX_NONE) {
            if (view instanceof ViewGroup) {
                return extractGestureHandlers((ViewGroup) view, coords, pointerId);
            }
            return false;
        }
        if (pointerEventsConfigForView == PointerEventsConfig.AUTO) {
            return recordViewHandlersForPointer(view, coords, pointerId) || (view instanceof ViewGroup ? extractGestureHandlers((ViewGroup) view, coords, pointerId) : false) || shouldHandlerlessViewBecomeTouchTarget(view, coords);
        }
        throw new IllegalArgumentException("Unknown pointer event type: " + pointerEventsConfigForView.toString());
    }

    private boolean canReceiveEvents(View view) {
        return view.getVisibility() == 0 && view.getAlpha() >= this.mMinAlphaForTraversal;
    }

    private static void transformTouchPointToViewCoords(float x, float y, ViewGroup parent, View child, PointF outLocalPoint) {
        float scrollX = (x + parent.getScrollX()) - child.getLeft();
        float scrollY = (y + parent.getScrollY()) - child.getTop();
        Matrix matrix = child.getMatrix();
        if (!matrix.isIdentity()) {
            float[] fArr = sMatrixTransformCoords;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            Matrix matrix2 = sInverseMatrix;
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f = fArr[0];
            scrollY = fArr[1];
            scrollX = f;
        }
        outLocalPoint.set(scrollX, scrollY);
    }

    private boolean isClipping(View view) {
        return !(view instanceof ViewGroup) || this.mViewConfigHelper.isViewClippingChildren((ViewGroup) view);
    }

    private static boolean isTransformedTouchPointInView(float x, float y, View child) {
        return x >= 0.0f && x <= ((float) child.getWidth()) && y >= 0.0f && y < ((float) child.getHeight());
    }

    private static boolean shouldHandlerWaitForOther(GestureHandler handler, GestureHandler other) {
        return handler != other && (handler.shouldWaitForHandlerFailure(other) || other.shouldRequireToWaitForFailure(handler));
    }

    private static boolean canRunSimultaneously(GestureHandler a, GestureHandler b) {
        return a == b || a.shouldRecognizeSimultaneously(b) || b.shouldRecognizeSimultaneously(a);
    }

    private static boolean shouldHandlerBeCancelledBy(GestureHandler handler, GestureHandler other) {
        if (!handler.hasCommonPointers(other) || canRunSimultaneously(handler, other)) {
            return false;
        }
        if (handler == other) {
            return true;
        }
        if (handler.mIsAwaiting || handler.getState() == 4) {
            return handler.shouldBeCancelledBy(other);
        }
        return true;
    }
}
