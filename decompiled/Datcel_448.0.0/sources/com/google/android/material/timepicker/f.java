package com.google.android.material.timepicker;

import U.L;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.linn.datcel.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class f extends ConstraintLayout {

    /* renamed from: C, reason: collision with root package name */
    public final e f10604C;

    /* renamed from: D, reason: collision with root package name */
    public int f10605D;

    /* renamed from: E, reason: collision with root package name */
    public final i4.g f10606E;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        i4.g gVar = new i4.g();
        this.f10606E = gVar;
        i4.h hVar = new i4.h(0.5f);
        i4.j e9 = gVar.f12493a.f12469a.e();
        e9.f12511e = hVar;
        e9.f12512f = hVar;
        e9.f12513g = hVar;
        e9.f12514h = hVar;
        gVar.setShapeAppearanceModel(e9.a());
        this.f10606E.j(ColorStateList.valueOf(-1));
        i4.g gVar2 = this.f10606E;
        WeakHashMap weakHashMap = L.f6624a;
        setBackground(gVar2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f5004t, R.attr.materialClockStyle, 0);
        this.f10605D = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f10604C = new e(this, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i9, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = L.f6624a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f10604C;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    public abstract void f();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        f();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            e eVar = this.f10604C;
            handler.removeCallbacks(eVar);
            handler.post(eVar);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i9) {
        this.f10606E.j(ColorStateList.valueOf(i9));
    }
}
