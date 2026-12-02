package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.p;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import t2.f;
import t2.h;
import t2.j;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class ClockFaceView extends d implements ClockHandView.OnRotateListener {
    private final ClockHandView E;
    private final Rect F;
    private final RectF G;
    private final Rect H;
    private final SparseArray I;
    private final androidx.core.view.a J;
    private final int[] K;
    private final float[] L;
    private final int M;
    private final int N;
    private final int O;
    private final int P;
    private String[] Q;
    private float R;
    private final ColorStateList S;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.F(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.E.i()) - ClockFaceView.this.M);
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            super.g(view, pVar);
            int intValue = ((Integer) view.getTag(f.f14797q)).intValue();
            if (intValue > 0) {
                pVar.A0((View) ClockFaceView.this.I.get(intValue - 1));
            }
            pVar.e0(p.c.a(0, 1, intValue, 1, false, view.isSelected()));
            pVar.c0(true);
            pVar.b(p.a.f2994i);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i6, Bundle bundle) {
            if (i6 == 16) {
                long uptimeMillis = SystemClock.uptimeMillis();
                view.getHitRect(ClockFaceView.this.F);
                float centerX = ClockFaceView.this.F.centerX();
                float centerY = ClockFaceView.this.F.centerY();
                ClockFaceView.this.E.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
                ClockFaceView.this.E.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
                return true;
            }
            return super.j(view, i6, bundle);
        }
    }

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, t2.b.f14733y);
    }

    private void N() {
        boolean z6;
        RectF e6 = this.E.e();
        TextView P = P(e6);
        for (int i6 = 0; i6 < this.I.size(); i6++) {
            TextView textView = (TextView) this.I.get(i6);
            if (textView != null) {
                if (textView == P) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                textView.setSelected(z6);
                textView.getPaint().setShader(O(e6, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient O(RectF rectF, TextView textView) {
        textView.getHitRect(this.F);
        this.G.set(this.F);
        textView.getLineBounds(0, this.H);
        RectF rectF2 = this.G;
        Rect rect = this.H;
        rectF2.inset(rect.left, rect.top);
        if (!RectF.intersects(rectF, this.G)) {
            return null;
        }
        return new RadialGradient(rectF.centerX() - this.G.left, rectF.centerY() - this.G.top, rectF.width() * 0.5f, this.K, this.L, Shader.TileMode.CLAMP);
    }

    private TextView P(RectF rectF) {
        float f6 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i6 = 0; i6 < this.I.size(); i6++) {
            TextView textView2 = (TextView) this.I.get(i6);
            if (textView2 != null) {
                textView2.getHitRect(this.F);
                this.G.set(this.F);
                this.G.union(rectF);
                float width = this.G.width() * this.G.height();
                if (width < f6) {
                    textView = textView2;
                    f6 = width;
                }
            }
        }
        return textView;
    }

    private static float Q(float f6, float f7, float f8) {
        return Math.max(Math.max(f6, f7), f8);
    }

    private void S(int i6) {
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = this.I.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < Math.max(this.Q.length, size); i7++) {
            TextView textView = (TextView) this.I.get(i7);
            if (i7 >= this.Q.length) {
                removeView(textView);
                this.I.remove(i7);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(h.f14818i, (ViewGroup) this, false);
                    this.I.put(i7, textView);
                    addView(textView);
                }
                textView.setText(this.Q[i7]);
                textView.setTag(f.f14797q, Integer.valueOf(i7));
                int i8 = (i7 / 12) + 1;
                textView.setTag(f.f14791k, Integer.valueOf(i8));
                if (i8 > 1) {
                    z6 = true;
                }
                ViewCompat.p0(textView, this.J);
                textView.setTextColor(this.S);
                if (i6 != 0) {
                    textView.setContentDescription(getResources().getString(i6, this.Q[i7]));
                }
            }
        }
        this.E.p(z6);
    }

    @Override // com.google.android.material.timepicker.d
    public void F(int i6) {
        if (i6 != E()) {
            super.F(i6);
            this.E.l(E());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.timepicker.d
    public void H() {
        super.H();
        for (int i6 = 0; i6 < this.I.size(); i6++) {
            ((TextView) this.I.get(i6)).setVisibility(0);
        }
    }

    public void R(String[] strArr, int i6) {
        this.Q = strArr;
        S(i6);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    public void a(float f6, boolean z6) {
        if (Math.abs(this.R - f6) > 0.001f) {
            this.R = f6;
            N();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        p.D0(accessibilityNodeInfo).d0(p.b.b(1, this.Q.length, false, 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        N();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i6, int i7) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int Q = (int) (this.P / Q(this.N / displayMetrics.heightPixels, this.O / displayMetrics.widthPixels, 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Q, 1073741824);
        setMeasuredDimension(Q, Q);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.F = new Rect();
        this.G = new RectF();
        this.H = new Rect();
        this.I = new SparseArray();
        this.L = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f14899c1, i6, j.f14879s);
        Resources resources = getResources();
        ColorStateList a7 = e3.b.a(context, obtainStyledAttributes, k.f14914e1);
        this.S = a7;
        LayoutInflater.from(context).inflate(h.f14819j, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(f.f14790j);
        this.E = clockHandView;
        this.M = resources.getDimensionPixelSize(t2.d.f14756l);
        int colorForState = a7.getColorForState(new int[]{R.attr.state_selected}, a7.getDefaultColor());
        this.K = new int[]{colorForState, colorForState, a7.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = d.a.a(context, t2.c.f14740f).getDefaultColor();
        ColorStateList a8 = e3.b.a(context, obtainStyledAttributes, k.f14907d1);
        setBackgroundColor(a8 != null ? a8.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.J = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        R(strArr, 0);
        this.N = resources.getDimensionPixelSize(t2.d.f14769y);
        this.O = resources.getDimensionPixelSize(t2.d.f14770z);
        this.P = resources.getDimensionPixelSize(t2.d.f14758n);
    }
}
