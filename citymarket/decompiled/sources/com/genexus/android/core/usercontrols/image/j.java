package com.genexus.android.core.usercontrols.image;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public abstract class j extends k {
    protected int A;
    protected GestureDetector.OnGestureListener B;
    protected ScaleGestureDetector.OnScaleGestureListener C;
    protected boolean D;
    protected boolean E;
    protected boolean F;
    private b G;

    /* renamed from: v, reason: collision with root package name */
    protected ScaleGestureDetector f7438v;

    /* renamed from: w, reason: collision with root package name */
    protected GestureDetector f7439w;

    /* renamed from: x, reason: collision with root package name */
    protected int f7440x;

    /* renamed from: y, reason: collision with root package name */
    protected float f7441y;

    /* renamed from: z, reason: collision with root package name */
    protected float f7442z;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            j jVar = j.this;
            if (jVar.D) {
                float scale = jVar.getScale();
                j jVar2 = j.this;
                float min = Math.min(j.this.getMaxZoom(), Math.max(jVar2.e0(scale, jVar2.getMaxZoom()), j.this.getMinZoom()));
                j jVar3 = j.this;
                jVar3.f7441y = min;
                jVar3.c0(min, motionEvent.getX(), motionEvent.getY(), 200.0f);
                j.this.invalidate();
            }
            if (j.this.G != null) {
                j.this.G.onDoubleTap();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            b bVar;
            String str;
            if (j.this.G != null) {
                float y10 = motionEvent2.getY() - motionEvent.getY();
                float x10 = motionEvent2.getX() - motionEvent.getX();
                if (Math.abs(x10) > Math.abs(y10)) {
                    if (x10 > 0.0f) {
                        bVar = j.this.G;
                        str = "SwipeRight";
                    } else {
                        bVar = j.this.G;
                        str = "SwipeLeft";
                    }
                } else if (y10 > 0.0f) {
                    bVar = j.this.G;
                    str = "SwipeDown";
                } else {
                    bVar = j.this.G;
                    str = "SwipeUp";
                }
                bVar.b(str);
            }
            return j.this.f0(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (j.this.f7438v.isInProgress()) {
                return;
            }
            j.this.setPressed(true);
            j.this.performLongClick();
            if (j.this.G != null) {
                j.this.G.a(motionEvent);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return j.this.g0(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (j.this.G == null) {
                return true;
            }
            j.this.G.c(motionEvent);
            return true;
        }
    }

    public interface b {
        void a(MotionEvent motionEvent);

        void b(String str);

        void c(MotionEvent motionEvent);

        void onDoubleTap();
    }

    public class c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = j.this.f7441y * scaleGestureDetector.getScaleFactor();
            j jVar = j.this;
            if (!jVar.E) {
                return false;
            }
            float min = Math.min(jVar.getMaxZoom(), Math.max(scaleFactor, j.this.getMinZoom() - 0.1f));
            j.this.b0(min, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            j jVar2 = j.this;
            jVar2.f7441y = Math.min(jVar2.getMaxZoom(), Math.max(min, j.this.getMinZoom() - 1.0f));
            j jVar3 = j.this;
            jVar3.A = 1;
            jVar3.invalidate();
            return true;
        }
    }

    public j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.D = true;
        this.E = true;
        this.F = true;
    }

    @Override // com.genexus.android.core.usercontrols.image.k
    protected void E() {
        super.E();
        this.f7440x = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.B = getGestureListener();
        this.C = getScaleListener();
        this.f7438v = new ScaleGestureDetector(getContext(), this.C);
        this.f7439w = new GestureDetector(getContext(), this.B, null, true);
        this.f7441y = 1.0f;
        this.A = 1;
    }

    @Override // com.genexus.android.core.usercontrols.image.k
    protected void K(Drawable drawable) {
        super.K(drawable);
        float[] fArr = new float[9];
        this.f7447c.getValues(fArr);
        this.f7441y = fArr[0];
    }

    @Override // com.genexus.android.core.usercontrols.image.k
    protected void L(float f10) {
        super.L(f10);
        if (this.f7438v.isInProgress()) {
            return;
        }
        this.f7441y = f10;
    }

    @Override // com.genexus.android.core.usercontrols.image.k
    protected void M(float f10) {
        super.M(f10);
        if (!this.f7438v.isInProgress()) {
            this.f7441y = f10;
        }
        if (f10 < getMinZoom()) {
            a0(getMinZoom(), 50.0f);
        }
    }

    @Override // com.genexus.android.core.usercontrols.image.k
    protected void W(Drawable drawable, boolean z10, Matrix matrix, float f10) {
        super.W(drawable, z10, matrix, f10);
        this.f7442z = getMaxZoom() / 3.0f;
    }

    protected float e0(float f10, float f11) {
        if (this.A != 1) {
            this.A = 1;
            return 1.0f;
        }
        float f12 = this.f7442z;
        if ((2.0f * f12) + f10 <= f11) {
            return f10 + f12;
        }
        this.A = -1;
        return f11;
    }

    public boolean f0(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (!this.F || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1 || this.f7438v.isInProgress()) {
            return false;
        }
        float x10 = motionEvent2.getX() - motionEvent.getX();
        float y10 = motionEvent2.getY() - motionEvent.getY();
        if (Math.abs(f10) <= 800.0f && Math.abs(f11) <= 800.0f) {
            return false;
        }
        R(x10 / 2.0f, y10 / 2.0f, 300.0d);
        invalidate();
        return true;
    }

    public boolean g0(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (!this.F || motionEvent == null || motionEvent2 == null || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1 || this.f7438v.isInProgress() || getScale() == 1.0f) {
            return false;
        }
        Q(-f10, -f11);
        invalidate();
        return true;
    }

    public float getCurrentScaleFactor() {
        return this.f7441y;
    }

    public boolean getDoubleTapEnabled() {
        return this.D;
    }

    protected GestureDetector.OnGestureListener getGestureListener() {
        return new a();
    }

    protected ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new c();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!getZoomOutsideControl()) {
            this.f7438v.onTouchEvent(motionEvent);
            if ((motionEvent.getAction() & j3.f23711c) == 1 && getScale() < getMinZoom()) {
                a0(getMinZoom(), 50.0f);
            }
        }
        if (!this.f7438v.isInProgress()) {
            this.f7439w.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setDoubleTapEnabled(boolean z10) {
        this.D = z10;
    }

    public void setScaleEnabled(boolean z10) {
        this.E = z10;
    }

    public void setScrollEnabled(boolean z10) {
        this.F = z10;
    }

    public void setTapListener(b bVar) {
        this.G = bVar;
    }
}
