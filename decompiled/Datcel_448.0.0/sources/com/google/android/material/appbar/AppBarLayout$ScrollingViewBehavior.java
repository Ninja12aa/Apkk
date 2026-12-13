package com.google.android.material.appbar;

import D3.c;
import G.d;
import Q3.a;
import U.L;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class AppBarLayout$ScrollingViewBehavior extends a {

    /* renamed from: b, reason: collision with root package name */
    public final int f10237b;

    public AppBarLayout$ScrollingViewBehavior() {
        new Rect();
        new Rect();
    }

    public static void s(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
        }
    }

    @Override // G.a
    public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        G.a aVar = ((d) view2.getLayoutParams()).f2275a;
        if (aVar instanceof AppBarLayout$BaseBehavior) {
            int bottom = view2.getBottom() - view.getTop();
            ((AppBarLayout$BaseBehavior) aVar).getClass();
            int i9 = this.f10237b;
            int m = bottom - (i9 == 0 ? 0 : c.m((int) (0.0f * i9), 0, i9));
            WeakHashMap weakHashMap = L.f6624a;
            view.offsetTopAndBottom(m);
        }
        return false;
    }

    @Override // G.a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11) {
        int i12 = view.getLayoutParams().height;
        if (i12 != -1 && i12 != -2) {
            return false;
        }
        s(coordinatorLayout.j(view));
        return false;
    }

    @Override // G.a
    public final void l(CoordinatorLayout coordinatorLayout, View view) {
        s(coordinatorLayout.j(view));
    }

    @Override // Q3.a
    public final void r(CoordinatorLayout coordinatorLayout, View view, int i9) {
        s(coordinatorLayout.j(view));
        coordinatorLayout.q(view, i9);
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        new Rect();
        new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f5005u);
        this.f10237b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // G.a
    public final void b(View view) {
    }
}
