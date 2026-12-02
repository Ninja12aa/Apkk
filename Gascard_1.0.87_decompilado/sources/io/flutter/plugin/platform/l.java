package io.flutter.plugin.platform;

import V4.AbstractActivityC0630d;
import V4.C0627a;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import b5.ViewTreeObserverOnGlobalFocusChangeListenerC0738a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends FrameLayout {

    /* renamed from: H, reason: collision with root package name */
    public int f7925H;

    /* renamed from: L, reason: collision with root package name */
    public int f7926L;

    /* renamed from: M, reason: collision with root package name */
    public int f7927M;

    /* renamed from: Q, reason: collision with root package name */
    public int f7928Q;

    /* renamed from: a0, reason: collision with root package name */
    public C0627a f7929a0;

    /* renamed from: b0, reason: collision with root package name */
    public k f7930b0;

    /* renamed from: c0, reason: collision with root package name */
    public ViewTreeObserverOnGlobalFocusChangeListenerC0738a f7931c0;

    public l(AbstractActivityC0630d abstractActivityC0630d) {
        super(abstractActivityC0630d);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        k kVar = this.f7930b0;
        if (kVar == null) {
            super.draw(canvas);
            Log.e("PlatformViewWrapper", "Platform view cannot be composed without a RenderTarget.");
            return;
        }
        Surface surface = kVar.getSurface();
        if (!surface.isValid()) {
            Log.e("PlatformViewWrapper", "Platform view cannot be composed without a valid RenderTarget surface.");
            return;
        }
        Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
        if (lockHardwareCanvas == null) {
            invalidate();
            return;
        }
        try {
            lockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            super.draw(lockHardwareCanvas);
        } finally {
            this.f7930b0.scheduleFrame();
            surface.unlockCanvasAndPost(lockHardwareCanvas);
        }
    }

    public ViewTreeObserver.OnGlobalFocusChangeListener getActiveFocusListener() {
        return this.f7931c0;
    }

    public int getRenderTargetHeight() {
        k kVar = this.f7930b0;
        if (kVar != null) {
            return kVar.getHeight();
        }
        return 0;
    }

    public int getRenderTargetWidth() {
        k kVar = this.f7930b0;
        if (kVar != null) {
            return kVar.getWidth();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        invalidate();
        return super.invalidateChildInParent(iArr, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f7929a0 == null) {
            return super.onTouchEvent(motionEvent);
        }
        Matrix matrix = new Matrix();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 2) {
                matrix.postTranslate(this.f7927M, this.f7928Q);
            } else {
                matrix.postTranslate(this.f7925H, this.f7926L);
                this.f7925H = this.f7927M;
                this.f7926L = this.f7928Q;
            }
        } else {
            int i6 = this.f7927M;
            this.f7925H = i6;
            int i7 = this.f7928Q;
            this.f7926L = i7;
            matrix.postTranslate(i6, i7);
        }
        this.f7929a0.d(motionEvent, matrix);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View childAt = getChildAt(0);
        if (childAt != null && childAt.getImportantForAccessibility() == 4) {
            return false;
        }
        return super.requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public void setLayoutParams(FrameLayout.LayoutParams layoutParams) {
        setLayoutParams((ViewGroup.LayoutParams) layoutParams);
        this.f7927M = layoutParams.leftMargin;
        this.f7928Q = layoutParams.topMargin;
    }

    public void setOnDescendantFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        ViewTreeObserverOnGlobalFocusChangeListenerC0738a viewTreeObserverOnGlobalFocusChangeListenerC0738a;
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive() && (viewTreeObserverOnGlobalFocusChangeListenerC0738a = this.f7931c0) != null) {
            this.f7931c0 = null;
            viewTreeObserver.removeOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0738a);
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2.isAlive() && this.f7931c0 == null) {
            ViewTreeObserverOnGlobalFocusChangeListenerC0738a viewTreeObserverOnGlobalFocusChangeListenerC0738a2 = new ViewTreeObserverOnGlobalFocusChangeListenerC0738a(this, onFocusChangeListener);
            this.f7931c0 = viewTreeObserverOnGlobalFocusChangeListenerC0738a2;
            viewTreeObserver2.addOnGlobalFocusChangeListener(viewTreeObserverOnGlobalFocusChangeListenerC0738a2);
        }
    }

    public void setTouchProcessor(C0627a c0627a) {
        this.f7929a0 = c0627a;
    }
}
