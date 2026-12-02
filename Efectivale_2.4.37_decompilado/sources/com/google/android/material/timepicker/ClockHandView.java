package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.ViewUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t2.j;
import t2.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ClockHandView extends View {

    /* renamed from: b, reason: collision with root package name */
    private final int f10178b;

    /* renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f10179e;

    /* renamed from: f, reason: collision with root package name */
    private final ValueAnimator f10180f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f10181g;

    /* renamed from: h, reason: collision with root package name */
    private float f10182h;

    /* renamed from: i, reason: collision with root package name */
    private float f10183i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f10184j;

    /* renamed from: k, reason: collision with root package name */
    private final int f10185k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10186l;

    /* renamed from: m, reason: collision with root package name */
    private final List f10187m;

    /* renamed from: n, reason: collision with root package name */
    private final int f10188n;

    /* renamed from: o, reason: collision with root package name */
    private final float f10189o;

    /* renamed from: p, reason: collision with root package name */
    private final Paint f10190p;

    /* renamed from: q, reason: collision with root package name */
    private final RectF f10191q;

    /* renamed from: r, reason: collision with root package name */
    private final int f10192r;

    /* renamed from: s, reason: collision with root package name */
    private float f10193s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f10194t;

    /* renamed from: u, reason: collision with root package name */
    private OnActionUpListener f10195u;

    /* renamed from: v, reason: collision with root package name */
    private double f10196v;

    /* renamed from: w, reason: collision with root package name */
    private int f10197w;

    /* renamed from: x, reason: collision with root package name */
    private int f10198x;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnActionUpListener {
        void a(float f6, boolean z6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnRotateListener {
        void a(float f6, boolean z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14733y);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f6, float f7) {
        int i6 = 2;
        if (b3.a.a(getWidth() / 2, getHeight() / 2, f6, f7) > h(2) + ViewUtils.b(getContext(), 12)) {
            i6 = 1;
        }
        this.f10198x = i6;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f6 = width;
        float h6 = h(this.f10198x);
        float cos = (((float) Math.cos(this.f10196v)) * h6) + f6;
        float f7 = height;
        float sin = (h6 * ((float) Math.sin(this.f10196v))) + f7;
        this.f10190p.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f10188n, this.f10190p);
        double sin2 = Math.sin(this.f10196v);
        double cos2 = Math.cos(this.f10196v);
        this.f10190p.setStrokeWidth(this.f10192r);
        canvas.drawLine(f6, f7, width + ((int) (cos2 * r2)), height + ((int) (r2 * sin2)), this.f10190p);
        canvas.drawCircle(f6, f7, this.f10189o, this.f10190p);
    }

    private int f(float f6, float f7) {
        int degrees = (int) Math.toDegrees(Math.atan2(f7 - (getHeight() / 2), f6 - (getWidth() / 2)));
        int i6 = degrees + 90;
        if (i6 < 0) {
            return degrees + 450;
        }
        return i6;
    }

    private int h(int i6) {
        if (i6 == 2) {
            return Math.round(this.f10197w * 0.66f);
        }
        return this.f10197w;
    }

    private Pair j(float f6) {
        float g6 = g();
        if (Math.abs(g6 - f6) > 180.0f) {
            if (g6 > 180.0f && f6 < 180.0f) {
                f6 += 360.0f;
            }
            if (g6 < 180.0f && f6 > 180.0f) {
                g6 += 360.0f;
            }
        }
        return new Pair(Float.valueOf(g6), Float.valueOf(f6));
    }

    private boolean k(float f6, float f7, boolean z6, boolean z7, boolean z8) {
        boolean z9;
        float f8 = f(f6, f7);
        boolean z10 = false;
        if (g() != f8) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z7 && z9) {
            return true;
        }
        if (!z9 && !z6) {
            return false;
        }
        if (z8 && this.f10181g) {
            z10 = true;
        }
        n(f8, z10);
        return true;
    }

    private void o(float f6, boolean z6) {
        float f7 = f6 % 360.0f;
        this.f10193s = f7;
        this.f10196v = Math.toRadians(f7 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float h6 = h(this.f10198x);
        float cos = width + (((float) Math.cos(this.f10196v)) * h6);
        float sin = height + (h6 * ((float) Math.sin(this.f10196v)));
        RectF rectF = this.f10191q;
        int i6 = this.f10188n;
        rectF.set(cos - i6, sin - i6, cos + i6, sin + i6);
        Iterator it = this.f10187m.iterator();
        while (it.hasNext()) {
            ((OnRotateListener) it.next()).a(f7, z6);
        }
        invalidate();
    }

    public void b(OnRotateListener onRotateListener) {
        this.f10187m.add(onRotateListener);
    }

    public RectF e() {
        return this.f10191q;
    }

    public float g() {
        return this.f10193s;
    }

    public int i() {
        return this.f10188n;
    }

    public void l(int i6) {
        this.f10197w = i6;
        invalidate();
    }

    public void m(float f6) {
        n(f6, false);
    }

    public void n(float f6, boolean z6) {
        ValueAnimator valueAnimator = this.f10180f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z6) {
            o(f6, false);
            return;
        }
        Pair j6 = j(f6);
        this.f10180f.setFloatValues(((Float) j6.first).floatValue(), ((Float) j6.second).floatValue());
        this.f10180f.setDuration(this.f10178b);
        this.f10180f.setInterpolator(this.f10179e);
        this.f10180f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.a(ClockHandView.this, valueAnimator2);
            }
        });
        this.f10180f.addListener(new a());
        this.f10180f.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        if (!this.f10180f.isRunning()) {
            m(g());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z6;
        boolean z7;
        boolean z8;
        OnActionUpListener onActionUpListener;
        boolean z9;
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        float x6 = motionEvent.getX();
        float y6 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 2) {
                z7 = false;
                z6 = false;
                z8 = false;
            } else {
                int i6 = (int) (x6 - this.f10182h);
                int i7 = (int) (y6 - this.f10183i);
                if ((i6 * i6) + (i7 * i7) > this.f10185k) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                this.f10184j = z9;
                z7 = this.f10194t;
                if (actionMasked == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f10186l) {
                    c(x6, y6);
                }
                z8 = z10;
                z6 = false;
            }
        } else {
            this.f10182h = x6;
            this.f10183i = y6;
            this.f10184j = true;
            this.f10194t = false;
            z6 = true;
            z7 = false;
            z8 = false;
        }
        boolean k6 = this.f10194t | k(x6, y6, z7, z6, z8);
        this.f10194t = k6;
        if (k6 && z8 && (onActionUpListener = this.f10195u) != null) {
            onActionUpListener.a(f(x6, y6), this.f10184j);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(boolean z6) {
        if (this.f10186l && !z6) {
            this.f10198x = 1;
        }
        this.f10186l = z6;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f10180f = new ValueAnimator();
        this.f10187m = new ArrayList();
        Paint paint = new Paint();
        this.f10190p = paint;
        this.f10191q = new RectF();
        this.f10198x = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f14921f1, i6, j.f14879s);
        this.f10178b = c3.a.f(context, t2.b.A, 200);
        this.f10179e = c3.a.g(context, t2.b.J, u2.a.f15238b);
        this.f10197w = obtainStyledAttributes.getDimensionPixelSize(k.f14935h1, 0);
        this.f10188n = obtainStyledAttributes.getDimensionPixelSize(k.f14942i1, 0);
        this.f10192r = getResources().getDimensionPixelSize(t2.d.f14757m);
        this.f10189o = r7.getDimensionPixelSize(t2.d.f14755k);
        int color = obtainStyledAttributes.getColor(k.f14928g1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m(0.0f);
        this.f10185k = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.z0(this, 2);
        obtainStyledAttributes.recycle();
    }
}
