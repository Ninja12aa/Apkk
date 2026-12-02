package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t2.f;
import t2.h;
import t2.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d extends ConstraintLayout {
    private final Runnable B;
    private int C;
    private MaterialShapeDrawable D;

    public d(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        LayoutInflater.from(context).inflate(h.f14820k, this);
        ViewCompat.t0(this, C());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f14895b5, i6, 0);
        this.C = obtainStyledAttributes.getDimensionPixelSize(k.f14903c5, 0);
        this.B = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                d.this.H();
            }
        };
        obtainStyledAttributes.recycle();
    }

    private void B(List list, androidx.constraintlayout.widget.d dVar, int i6) {
        Iterator it = list.iterator();
        float f6 = 0.0f;
        while (it.hasNext()) {
            dVar.g(((View) it.next()).getId(), f.f14783c, i6, f6);
            f6 += 360.0f / list.size();
        }
    }

    private Drawable C() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.D = materialShapeDrawable;
        materialShapeDrawable.R(new h3.d(0.5f));
        this.D.T(ColorStateList.valueOf(-1));
        return this.D;
    }

    private static boolean G(View view) {
        return "skip".equals(view.getTag());
    }

    private void I() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.B);
            handler.post(this.B);
        }
    }

    int D(int i6) {
        if (i6 == 2) {
            return Math.round(this.C * 0.66f);
        }
        return this.C;
    }

    public int E() {
        return this.C;
    }

    public void F(int i6) {
        this.C = i6;
        H();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void H() {
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.f(this);
        HashMap hashMap = new HashMap();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getId() != f.f14783c && !G(childAt)) {
                int i7 = (Integer) childAt.getTag(f.f14791k);
                if (i7 == null) {
                    i7 = 1;
                }
                if (!hashMap.containsKey(i7)) {
                    hashMap.put(i7, new ArrayList());
                }
                ((List) hashMap.get(i7)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            B((List) entry.getValue(), dVar, D(((Integer) entry.getKey()).intValue()));
        }
        dVar.c(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (view.getId() == -1) {
            view.setId(ViewCompat.k());
        }
        I();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        H();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        I();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        this.D.T(ColorStateList.valueOf(i6));
    }
}
