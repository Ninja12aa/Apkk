package com.google.android.material.floatingactionbutton;

import G.a;
import G.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class FloatingActionButton$BaseBehavior<T> extends a {
    public FloatingActionButton$BaseBehavior() {
    }

    @Override // G.a
    public final boolean a(View view) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final void c(d dVar) {
        if (dVar.f2282h == 0) {
            dVar.f2282h = 80;
        }
    }

    @Override // G.a
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        throw new ClassCastException();
    }

    public FloatingActionButton$BaseBehavior(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f4993g);
        obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
    }
}
