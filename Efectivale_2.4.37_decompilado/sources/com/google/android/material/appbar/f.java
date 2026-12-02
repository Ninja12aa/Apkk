package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class f extends g {

    /* renamed from: d, reason: collision with root package name */
    final Rect f9081d;

    /* renamed from: e, reason: collision with root package name */
    final Rect f9082e;

    /* renamed from: f, reason: collision with root package name */
    private int f9083f;

    /* renamed from: g, reason: collision with root package name */
    private int f9084g;

    public f() {
        this.f9081d = new Rect();
        this.f9082e = new Rect();
        this.f9083f = 0;
    }

    private static int N(int i6) {
        if (i6 == 0) {
            return 8388659;
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.appbar.g
    public void F(CoordinatorLayout coordinatorLayout, View view, int i6) {
        View H = H(coordinatorLayout.s(view));
        if (H != null) {
            CoordinatorLayout.d dVar = (CoordinatorLayout.d) view.getLayoutParams();
            Rect rect = this.f9081d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin, H.getBottom() + ((ViewGroup.MarginLayoutParams) dVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) dVar).rightMargin, ((coordinatorLayout.getHeight() + H.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) dVar).bottomMargin);
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.y(coordinatorLayout) && !ViewCompat.y(view)) {
                rect.left += lastWindowInsets.k();
                rect.right -= lastWindowInsets.l();
            }
            Rect rect2 = this.f9082e;
            androidx.core.view.e.a(N(dVar.f2537c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i6);
            int I = I(H);
            view.layout(rect2.left, rect2.top - I, rect2.right, rect2.bottom - I);
            this.f9083f = rect2.top - H.getBottom();
            return;
        }
        super.F(coordinatorLayout, view, i6);
        this.f9083f = 0;
    }

    abstract View H(List list);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int I(View view) {
        if (this.f9084g == 0) {
            return 0;
        }
        float J = J(view);
        int i6 = this.f9084g;
        return q.a.b((int) (J * i6), 0, i6);
    }

    abstract float J(View view);

    public final int K() {
        return this.f9084g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int L(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int M() {
        return this.f9083f;
    }

    public final void O(int i6) {
        this.f9084g = i6;
    }

    protected boolean P() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
        View H;
        int i10;
        WindowInsetsCompat lastWindowInsets;
        int i11 = view.getLayoutParams().height;
        if ((i11 == -1 || i11 == -2) && (H = H(coordinatorLayout.s(view))) != null) {
            int size = View.MeasureSpec.getSize(i8);
            if (size > 0) {
                if (ViewCompat.y(H) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                    size += lastWindowInsets.m() + lastWindowInsets.j();
                }
            } else {
                size = coordinatorLayout.getHeight();
            }
            int L = size + L(H);
            int measuredHeight = H.getMeasuredHeight();
            if (P()) {
                view.setTranslationY(-measuredHeight);
            } else {
                view.setTranslationY(0.0f);
                L -= measuredHeight;
            }
            if (i11 == -1) {
                i10 = 1073741824;
            } else {
                i10 = Integer.MIN_VALUE;
            }
            coordinatorLayout.K(view, i6, i7, View.MeasureSpec.makeMeasureSpec(L, i10), i9);
            return true;
        }
        return false;
    }

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9081d = new Rect();
        this.f9082e = new Rect();
        this.f9083f = 0;
    }
}
