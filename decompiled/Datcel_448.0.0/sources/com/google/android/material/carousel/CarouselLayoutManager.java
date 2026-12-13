package com.google.android.material.carousel;

import A6.m;
import B0.a;
import N1.C0162x;
import N1.I;
import N1.J;
import N1.O;
import N1.T;
import N1.U;
import V3.b;
import V3.c;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import h.e;
import z5.C1563d;

/* loaded from: classes.dex */
public class CarouselLayoutManager extends I implements T {

    /* renamed from: p, reason: collision with root package name */
    public a f10338p;

    /* renamed from: q, reason: collision with root package name */
    public final View.OnLayoutChangeListener f10339q;

    public CarouselLayoutManager() {
        new C1563d(24);
        new b();
        this.f10339q = new View.OnLayoutChangeListener() { // from class: V3.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                if (i9 == i13 && i10 == i14 && i11 == i15 && i12 == i16) {
                    return;
                }
                view.post(new m(carouselLayoutManager, 23));
            }
        };
        j0();
        A0(0);
    }

    public final void A0(int i9) {
        c cVar;
        if (i9 != 0 && i9 != 1) {
            throw new IllegalArgumentException(e.i(i9, "invalid orientation:"));
        }
        c(null);
        a aVar = this.f10338p;
        if (aVar == null || i9 != aVar.f240b) {
            if (i9 == 0) {
                cVar = new c(this, 1);
            } else {
                if (i9 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                cVar = new c(this, 0);
            }
            this.f10338p = cVar;
            j0();
        }
    }

    @Override // N1.I
    public final void O(RecyclerView recyclerView) {
        j0();
        recyclerView.addOnLayoutChangeListener(this.f10339q);
    }

    @Override // N1.I
    public final void P(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f10339q);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x003a, code lost:
    
        if (r6 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0044, code lost:
    
        if (z0() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0048, code lost:
    
        if (r6 == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0051, code lost:
    
        if (z0() != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // N1.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View Q(View view, int i9, O o8, U u6) {
        char c3;
        if (v() == 0) {
            return null;
        }
        int i10 = this.f10338p.f240b;
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 == 17) {
                    if (i10 == 0) {
                    }
                    c3 = 0;
                } else if (i9 != 33) {
                    if (i9 != 66) {
                        if (i9 != 130) {
                            Log.d("CarouselLayoutManager", "Unknown focus request:" + i9);
                        }
                        c3 = 0;
                    } else {
                        if (i10 == 0) {
                        }
                        c3 = 0;
                    }
                }
                if (c3 == 0) {
                    return null;
                }
                if (c3 == 65535) {
                    if (I.F(view) == 0) {
                        return null;
                    }
                    int F5 = I.F(u(0)) - 1;
                    if (F5 < 0 || F5 >= z()) {
                        return u(z0() ? v() - 1 : 0);
                    }
                    this.f10338p.y();
                    throw null;
                }
                if (I.F(view) == z() - 1) {
                    return null;
                }
                int F8 = I.F(u(v() - 1)) + 1;
                if (F8 < 0 || F8 >= z()) {
                    return u(z0() ? 0 : v() - 1);
                }
                this.f10338p.y();
                throw null;
            }
            c3 = 1;
            if (c3 == 0) {
            }
        }
        c3 = 65535;
        if (c3 == 0) {
        }
    }

    @Override // N1.I
    public final void R(AccessibilityEvent accessibilityEvent) {
        super.R(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(I.F(u(0)));
            accessibilityEvent.setToIndex(I.F(u(v() - 1)));
        }
    }

    @Override // N1.I
    public final void U(int i9, int i10) {
        z();
    }

    @Override // N1.I
    public final void X(int i9, int i10) {
        z();
    }

    @Override // N1.I
    public final void Z(O o8, U u6) {
        if (u6.b() > 0) {
            if ((y0() ? this.f4444n : this.f4445o) > 0.0f) {
                z0();
                View view = o8.i(0, Long.MAX_VALUE).f4492a;
                throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            }
        }
        e0(o8);
    }

    @Override // N1.T
    public final PointF a(int i9) {
        return null;
    }

    @Override // N1.I
    public final void a0(U u6) {
        if (v() == 0) {
            return;
        }
        I.F(u(0));
    }

    @Override // N1.I
    public final boolean d() {
        return y0();
    }

    @Override // N1.I
    public final boolean e() {
        return !y0();
    }

    @Override // N1.I
    public final boolean i0(RecyclerView recyclerView, View view, Rect rect, boolean z8, boolean z9) {
        return false;
    }

    @Override // N1.I
    public final int j(U u6) {
        v();
        return 0;
    }

    @Override // N1.I
    public final int k(U u6) {
        return 0;
    }

    @Override // N1.I
    public final int k0(int i9, O o8, U u6) {
        if (!y0() || v() == 0 || i9 == 0) {
            return 0;
        }
        View view = o8.i(0, Long.MAX_VALUE).f4492a;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // N1.I
    public final int l(U u6) {
        return 0;
    }

    @Override // N1.I
    public final void l0(int i9) {
    }

    @Override // N1.I
    public final int m(U u6) {
        v();
        return 0;
    }

    @Override // N1.I
    public final int m0(int i9, O o8, U u6) {
        if (!e() || v() == 0 || i9 == 0) {
            return 0;
        }
        View view = o8.i(0, Long.MAX_VALUE).f4492a;
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // N1.I
    public final int n(U u6) {
        return 0;
    }

    @Override // N1.I
    public final int o(U u6) {
        return 0;
    }

    @Override // N1.I
    public final J r() {
        return new J(-2, -2);
    }

    @Override // N1.I
    public final void v0(RecyclerView recyclerView, int i9) {
        C0162x c0162x = new C0162x(this, recyclerView.getContext(), 1);
        c0162x.f4674a = i9;
        w0(c0162x);
    }

    @Override // N1.I
    public final void y(View view, Rect rect) {
        super.y(view, rect);
        rect.centerY();
        if (y0()) {
            rect.centerX();
        }
        throw null;
    }

    public final boolean y0() {
        return this.f10338p.f240b == 0;
    }

    public final boolean z0() {
        return y0() && A() == 1;
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i9, int i10) {
        new b();
        this.f10339q = new View.OnLayoutChangeListener() { // from class: V3.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i92, int i102, int i11, int i12, int i13, int i14, int i15, int i16) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                if (i92 == i13 && i102 == i14 && i11 == i15 && i12 == i16) {
                    return;
                }
                view.post(new m(carouselLayoutManager, 23));
            }
        };
        new C1563d(24);
        j0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O3.a.f4988b);
            obtainStyledAttributes.getInt(0, 0);
            j0();
            A0(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
