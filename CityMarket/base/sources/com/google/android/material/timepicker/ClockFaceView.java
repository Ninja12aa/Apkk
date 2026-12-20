package com.google.android.material.timepicker;

import E0.C0580a;
import E0.L;
import F0.h;
import android.annotation.SuppressLint;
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
import com.citymarket.nuevaapp.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends com.google.android.material.timepicker.b implements ClockHandView.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final float[] f20428A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f20429B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f20430C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f20431D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f20432E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String[] f20433F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f20434G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final ColorStateList f20435H;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ClockHandView f20436t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f20437u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f20438v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f20439w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SparseArray<TextView> f20440x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final b f20441y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int[] f20442z;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ClockFaceView clockFaceView = ClockFaceView.this;
            if (!clockFaceView.isShown()) {
                return true;
            }
            clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
            int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f20436t.f20448d) - clockFaceView.f20429B;
            if (height != clockFaceView.f20463r) {
                clockFaceView.f20463r = height;
                clockFaceView.e();
                int i10 = clockFaceView.f20463r;
                ClockHandView clockHandView = clockFaceView.f20436t;
                clockHandView.f20456l = i10;
                clockHandView.invalidate();
            }
            return true;
        }
    }

    public class b extends C0580a {
        public b() {
        }

        @Override // E0.C0580a
        public final void d(View view, @NonNull h hVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
            if (iIntValue > 0) {
                accessibilityNodeInfo.setTraversalAfter(ClockFaceView.this.f20440x.get(iIntValue - 1));
            }
            hVar.l(new h.f(AccessibilityNodeInfo.CollectionItemInfo.obtain(0, 1, iIntValue, 1, false, view.isSelected())));
            accessibilityNodeInfo.setClickable(true);
            hVar.b(h.a.f1945e);
        }

        @Override // E0.C0580a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.g(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            ClockFaceView clockFaceView = ClockFaceView.this;
            view.getHitRect(clockFaceView.f20437u);
            float fCenterX = clockFaceView.f20437u.centerX();
            float fCenterY = clockFaceView.f20437u.centerY();
            clockFaceView.f20436t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            clockFaceView.f20436t.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(@NonNull Context context) {
        this(context, null);
    }

    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f20437u = new Rect();
        this.f20438v = new RectF();
        this.f20439w = new Rect();
        SparseArray<TextView> sparseArray = new SparseArray<>();
        this.f20440x = sparseArray;
        this.f20428A = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10559i, i10, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListA = p371x6.c.a(context, typedArrayObtainStyledAttributes, 1);
        this.f20435H = colorStateListA;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f20436t = clockHandView;
        this.f20429B = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListA.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.f20442z = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.f20447c.add(this);
        int defaultColor = p270r0.a.b(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListA2 = p371x6.c.a(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f20441y = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f20433F = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f20433F.length, size); i11++) {
            TextView textView = sparseArray.get(i11);
            if (i11 >= this.f20433F.length) {
                removeView(textView);
                sparseArray.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f20433F[i11]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i12));
                z10 = i12 > 1 ? true : z10;
                L.n(textView, this.f20441y);
                textView.setTextColor(this.f20435H);
            }
        }
        ClockHandView clockHandView2 = this.f20436t;
        if (clockHandView2.f20446b && !z10) {
            clockHandView2.f20457m = 1;
        }
        clockHandView2.f20446b = z10;
        clockHandView2.invalidate();
        this.f20430C = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f20431D = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f20432E = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.a
    public final void a(float f10) {
        if (Math.abs(this.f20434G - f10) > 0.001f) {
            this.f20434G = f10;
            f();
        }
    }

    @Override // com.google.android.material.timepicker.b
    public final void e() {
        super.e();
        int i10 = 0;
        while (true) {
            SparseArray<TextView> sparseArray = this.f20440x;
            if (i10 >= sparseArray.size()) {
                return;
            }
            sparseArray.get(i10).setVisibility(0);
            i10++;
        }
    }

    public final void f() {
        SparseArray<TextView> sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.f20436t.f20451g;
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        int i10 = 0;
        while (true) {
            sparseArray = this.f20440x;
            int size = sparseArray.size();
            rectF = this.f20438v;
            rect = this.f20437u;
            if (i10 >= size) {
                break;
            }
            TextView textView2 = sparseArray.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f10) {
                    textView = textView2;
                    f10 = fHeight;
                }
            }
            i10++;
        }
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            TextView textView3 = sparseArray.get(i11);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.f20439w;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(RectF.intersects(rectF2, rectF) ? new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f20442z, this.f20428A, Shader.TileMode.CLAMP) : null);
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        h.m(accessibilityNodeInfo).k(new h.e(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f20433F.length, false, 1)));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        f();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f20432E / Math.max(Math.max(this.f20430C / displayMetrics.heightPixels, this.f20431D / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
