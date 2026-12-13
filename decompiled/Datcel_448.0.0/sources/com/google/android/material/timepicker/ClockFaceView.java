package com.google.android.material.timepicker;

import E.n;
import U.L;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
class ClockFaceView extends f implements d {

    /* renamed from: F, reason: collision with root package name */
    public final ClockHandView f10570F;

    /* renamed from: G, reason: collision with root package name */
    public final Rect f10571G;

    /* renamed from: H, reason: collision with root package name */
    public final RectF f10572H;

    /* renamed from: I, reason: collision with root package name */
    public final Rect f10573I;

    /* renamed from: J, reason: collision with root package name */
    public final SparseArray f10574J;

    /* renamed from: K, reason: collision with root package name */
    public final c f10575K;

    /* renamed from: L, reason: collision with root package name */
    public final int[] f10576L;

    /* renamed from: M, reason: collision with root package name */
    public final float[] f10577M;

    /* renamed from: N, reason: collision with root package name */
    public final int f10578N;

    /* renamed from: O, reason: collision with root package name */
    public final int f10579O;
    public final int P;

    /* renamed from: Q, reason: collision with root package name */
    public final int f10580Q;

    /* renamed from: R, reason: collision with root package name */
    public final String[] f10581R;

    /* renamed from: S, reason: collision with root package name */
    public float f10582S;

    /* renamed from: T, reason: collision with root package name */
    public final ColorStateList f10583T;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10571G = new Rect();
        this.f10572H = new RectF();
        this.f10573I = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f10574J = sparseArray;
        this.f10577M = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f4990d, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList E8 = D3.c.E(context, obtainStyledAttributes, 1);
        this.f10583T = E8;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f10570F = clockHandView;
        this.f10578N = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = E8.getColorForState(new int[]{android.R.attr.state_selected}, E8.getDefaultColor());
        this.f10576L = new int[]{colorForState, colorForState, E8.getDefaultColor()};
        clockHandView.f10586c.add(this);
        int defaultColor = J.d.c(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList E9 = D3.c.E(context, obtainStyledAttributes, 0);
        setBackgroundColor(E9 != null ? E9.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f10575K = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, StringUtils.EMPTY);
        this.f10581R = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z8 = false;
        for (int i9 = 0; i9 < Math.max(this.f10581R.length, size); i9++) {
            TextView textView = (TextView) sparseArray.get(i9);
            if (i9 >= this.f10581R.length) {
                removeView(textView);
                sparseArray.remove(i9);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i9, textView);
                    addView(textView);
                }
                textView.setText(this.f10581R[i9]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i9));
                int i10 = (i9 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i10));
                z8 = i10 > 1 ? true : z8;
                L.m(textView, this.f10575K);
                textView.setTextColor(this.f10583T);
            }
        }
        ClockHandView clockHandView2 = this.f10570F;
        if (clockHandView2.f10585b && !z8) {
            clockHandView2.f10596z = 1;
        }
        clockHandView2.f10585b = z8;
        clockHandView2.invalidate();
        this.f10579O = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.P = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f10580Q = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.f
    public final void f() {
        n nVar = new n();
        nVar.b(this);
        HashMap hashMap = new HashMap();
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i10 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i10 == null) {
                    i10 = 1;
                }
                if (!hashMap.containsKey(i10)) {
                    hashMap.put(i10, new ArrayList());
                }
                ((List) hashMap.get(i10)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List list = (List) entry.getValue();
            int round = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f10605D * 0.66f) : this.f10605D;
            Iterator it = list.iterator();
            float f9 = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                HashMap hashMap2 = nVar.f1778c;
                if (!hashMap2.containsKey(Integer.valueOf(id))) {
                    hashMap2.put(Integer.valueOf(id), new E.i());
                }
                E.j jVar = ((E.i) hashMap2.get(Integer.valueOf(id))).f1693d;
                jVar.f1750w = R.id.circle_center;
                jVar.f1751x = round;
                jVar.f1752y = f9;
                f9 += 360.0f / list.size();
            }
        }
        nVar.a(this);
        setConstraintSet(null);
        requestLayout();
        int i11 = 0;
        while (true) {
            SparseArray sparseArray = this.f10574J;
            if (i11 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i11)).setVisibility(0);
            i11++;
        }
    }

    public final void g() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.f10570F.f10590t;
        float f9 = Float.MAX_VALUE;
        TextView textView = null;
        int i9 = 0;
        while (true) {
            sparseArray = this.f10574J;
            int size = sparseArray.size();
            rectF = this.f10572H;
            rect = this.f10571G;
            if (i9 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i9);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float height = rectF.height() * rectF.width();
                if (height < f9) {
                    textView = textView2;
                    f9 = height;
                }
            }
            i9++;
        }
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            TextView textView3 = (TextView) sparseArray.get(i10);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.f10573I);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f10576L, this.f10577M, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f10581R.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        super.onLayout(z8, i9, i10, i11, i12);
        g();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (this.f10580Q / Math.max(Math.max(this.f10579O / displayMetrics.heightPixels, this.P / displayMetrics.widthPixels), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
