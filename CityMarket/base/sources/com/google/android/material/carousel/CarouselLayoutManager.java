package com.google.android.material.carousel;

import E0.L;
import E0.V;
import F6.m;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.citymarket.nuevaapp.R;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import p133i6.d;
import p133i6.e;
import p133i6.f;
import p133i6.g;
import p133i6.h;
import p133i6.i;

/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.m implements RecyclerView.w.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f19735A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f19736B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f19737C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f19740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f19741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public final g f19742t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.google.android.material.carousel.c f19743u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.google.android.material.carousel.b f19744v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f19745w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public HashMap f19746x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f f19747y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final View.OnLayoutChangeListener f19748z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f19749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f19750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f19751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f19752d;

        public a(View view, float f10, float f11, c cVar) {
            this.f19749a = view;
            this.f19750b = f10;
            this.f19751c = f11;
            this.f19752d = cVar;
        }
    }

    public static class b extends RecyclerView.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f19753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<com.google.android.material.carousel.b.c> f19754b;

        public b() {
            Paint paint = new Paint();
            this.f19753a = paint;
            this.f19754b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public final void d(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
            Paint paint = this.f19753a;
            paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
            for (com.google.android.material.carousel.b.c cVar : this.f19754b) {
                float f10 = cVar.f19772c;
                ThreadLocal<double[]> threadLocal = p318u0.a.f36474a;
                float f11 = 1.0f - f10;
                paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * f10) + (Color.alpha(-65281) * f11)), (int) ((Color.red(-16776961) * f10) + (Color.red(-65281) * f11)), (int) ((Color.green(-16776961) * f10) + (Color.green(-65281) * f11)), (int) ((Color.blue(-16776961) * f10) + (Color.blue(-65281) * f11))));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).L0()) {
                    float fI = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f19747y.i();
                    float fD = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f19747y.d();
                    float f12 = cVar.f19771b;
                    canvas.drawLine(f12, fI, f12, fD, paint);
                } else {
                    float f13 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f19747y.f();
                    float fG = ((CarouselLayoutManager) recyclerView.getLayoutManager()).f19747y.g();
                    float f14 = cVar.f19771b;
                    canvas.drawLine(f13, f14, fG, f14, paint);
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.material.carousel.b.c f19755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.material.carousel.b.c f19756b;

        public c(com.google.android.material.carousel.b.c cVar, com.google.android.material.carousel.b.c cVar2) {
            D0.f.b(cVar.f19770a <= cVar2.f19770a);
            this.f19755a = cVar;
            this.f19756b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new i());
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f19741s = new b();
        this.f19745w = 0;
        this.f19748z = new View.OnLayoutChangeListener() { // from class: i6.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager carouselLayoutManager = this.f28735a;
                carouselLayoutManager.getClass();
                if (i12 == i16 && i13 == i17 && i14 == i18 && i15 == i19) {
                    return;
                }
                view.post(new m(carouselLayoutManager, 28));
            }
        };
        this.f19736B = -1;
        this.f19737C = 0;
        this.f19742t = new i();
        S0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10556f);
            this.f19737C = typedArrayObtainStyledAttributes.getInt(0, 0);
            S0();
            U0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public CarouselLayoutManager(@NonNull g gVar) {
        this(gVar, 0);
    }

    public CarouselLayoutManager(@NonNull g gVar, int i10) {
        this.f19741s = new b();
        this.f19745w = 0;
        this.f19748z = new View.OnLayoutChangeListener() { // from class: i6.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager carouselLayoutManager = this.f28735a;
                carouselLayoutManager.getClass();
                if (i12 == i16 && i13 == i17 && i14 == i18 && i15 == i19) {
                    return;
                }
                view.post(new m(carouselLayoutManager, 28));
            }
        };
        this.f19736B = -1;
        this.f19737C = 0;
        this.f19742t = gVar;
        S0();
        U0(i10);
    }

    public static c K0(float f10, List list, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            com.google.android.material.carousel.b.c cVar = (com.google.android.material.carousel.b.c) list.get(i14);
            float f15 = z10 ? cVar.f19771b : cVar.f19770a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new c((com.google.android.material.carousel.b.c) list.get(i10), (com.google.android.material.carousel.b.c) list.get(i12));
    }

    public final float A0(float f10, float f11) {
        return M0() ? f10 - f11 : f10 + f11;
    }

    public final void B0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        float fE0 = E0(i10);
        while (i10 < xVar.b()) {
            a aVarP0 = P0(sVar, fE0, i10);
            float f10 = aVarP0.f19751c;
            c cVar = aVarP0.f19752d;
            if (N0(f10, cVar)) {
                return;
            }
            fE0 = A0(fE0, this.f19744v.f19757a);
            if (!O0(f10, cVar)) {
                z0(aVarP0.f19749a, -1, aVarP0);
            }
            i10++;
        }
    }

    public final void C0(RecyclerView.s sVar, int i10) {
        float fE0 = E0(i10);
        while (i10 >= 0) {
            a aVarP0 = P0(sVar, fE0, i10);
            float f10 = aVarP0.f19751c;
            c cVar = aVarP0.f19752d;
            if (O0(f10, cVar)) {
                return;
            }
            float f11 = this.f19744v.f19757a;
            fE0 = M0() ? fE0 + f11 : fE0 - f11;
            if (!N0(f10, cVar)) {
                z0(aVarP0.f19749a, 0, aVarP0);
            }
            i10--;
        }
    }

    public final float D0(View view, float f10, c cVar) {
        com.google.android.material.carousel.b.c cVar2 = cVar.f19755a;
        float f11 = cVar2.f19771b;
        com.google.android.material.carousel.b.c cVar3 = cVar.f19756b;
        float f12 = cVar3.f19771b;
        float f13 = cVar2.f19770a;
        float f14 = cVar3.f19770a;
        float fB = p022b6.b.b(f11, f12, f13, f14, f10);
        if (cVar3 != this.f19744v.b()) {
            if (cVar.f19755a != this.f19744v.d()) {
                return fB;
            }
        }
        return fB + (((1.0f - cVar3.f19772c) + (this.f19747y.b((RecyclerView.n) view.getLayoutParams()) / this.f19744v.f19757a)) * (f10 - f14));
    }

    public final float E0(int i10) {
        return A0(this.f19747y.h() - this.f19738p, this.f19744v.f19757a * i10);
    }

    public final void F0(RecyclerView.s sVar, RecyclerView.x xVar) {
        while (v() > 0) {
            View viewU = u(0);
            Rect rect = new Rect();
            super.y(viewU, rect);
            float fCenterX = L0() ? rect.centerX() : rect.centerY();
            if (!O0(fCenterX, K0(fCenterX, this.f19744v.f19758b, true))) {
                break;
            } else {
                h0(viewU, sVar);
            }
        }
        while (v() - 1 >= 0) {
            View viewU2 = u(v() - 1);
            Rect rect2 = new Rect();
            super.y(viewU2, rect2);
            float fCenterX2 = L0() ? rect2.centerX() : rect2.centerY();
            if (!N0(fCenterX2, K0(fCenterX2, this.f19744v.f19758b, true))) {
                break;
            } else {
                h0(viewU2, sVar);
            }
        }
        if (v() == 0) {
            C0(sVar, this.f19745w - 1);
            B0(this.f19745w, sVar, xVar);
        } else {
            int iF = RecyclerView.m.F(u(0));
            int iF2 = RecyclerView.m.F(u(v() - 1));
            C0(sVar, iF - 1);
            B0(iF2 + 1, sVar, xVar);
        }
    }

    public final int G0() {
        return L0() ? this.f15633n : this.f15634o;
    }

    public final com.google.android.material.carousel.b H0(int i10) {
        com.google.android.material.carousel.b bVar;
        HashMap map = this.f19746x;
        return (map == null || (bVar = (com.google.android.material.carousel.b) map.get(Integer.valueOf(p397z0.a.b(i10, 0, Math.max(0, z() + (-1)))))) == null) ? this.f19743u.f19776a : bVar;
    }

    public final int I0(int i10, com.google.android.material.carousel.b bVar) {
        if (!M0()) {
            return (int) ((bVar.f19757a / 2.0f) + ((i10 * bVar.f19757a) - bVar.a().f19770a));
        }
        float fG0 = G0() - bVar.c().f19770a;
        float f10 = bVar.f19757a;
        return (int) ((fG0 - (i10 * f10)) - (f10 / 2.0f));
    }

    public final int J0(int i10, @NonNull com.google.android.material.carousel.b bVar) {
        int i11 = Integer.MAX_VALUE;
        for (com.google.android.material.carousel.b.c cVar : bVar.f19758b.subList(bVar.f19759c, bVar.f19760d + 1)) {
            float f10 = bVar.f19757a;
            float f11 = (f10 / 2.0f) + (i10 * f10);
            int iG0 = (M0() ? (int) ((G0() - cVar.f19770a) - f11) : (int) (f11 - cVar.f19770a)) - this.f19738p;
            if (Math.abs(i11) > Math.abs(iG0)) {
                i11 = iG0;
            }
        }
        return i11;
    }

    public final boolean L0() {
        return this.f19747y.f28739a == 0;
    }

    public final boolean M0() {
        return L0() && A() == 1;
    }

    public final boolean N0(float f10, c cVar) {
        com.google.android.material.carousel.b.c cVar2 = cVar.f19755a;
        float f11 = cVar2.f19773d;
        com.google.android.material.carousel.b.c cVar3 = cVar.f19756b;
        float fB = p022b6.b.b(f11, cVar3.f19773d, cVar2.f19771b, cVar3.f19771b, f10) / 2.0f;
        float f12 = M0() ? f10 + fB : f10 - fB;
        if (M0()) {
            if (f12 >= 0.0f) {
                return false;
            }
        } else if (f12 <= G0()) {
            return false;
        }
        return true;
    }

    public final boolean O0(float f10, c cVar) {
        com.google.android.material.carousel.b.c cVar2 = cVar.f19755a;
        float f11 = cVar2.f19773d;
        com.google.android.material.carousel.b.c cVar3 = cVar.f19756b;
        float fA0 = A0(f10, p022b6.b.b(f11, cVar3.f19773d, cVar2.f19771b, cVar3.f19771b, f10) / 2.0f);
        if (M0()) {
            if (fA0 <= G0()) {
                return false;
            }
        } else if (fA0 >= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void P(RecyclerView recyclerView) {
        S0();
        recyclerView.addOnLayoutChangeListener(this.f19748z);
    }

    public final a P0(RecyclerView.s sVar, float f10, int i10) {
        View view = sVar.i(i10, Long.MAX_VALUE).f15585a;
        Q0(view);
        float fA0 = A0(f10, this.f19744v.f19757a / 2.0f);
        c cVarK0 = K0(fA0, this.f19744v.f19758b, false);
        return new a(view, fA0, D0(view, fA0, cVarK0), cVarK0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Q(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f19748z);
    }

    public final void Q0(@NonNull View view) {
        if (!(view instanceof h)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        Rect rect = new Rect();
        RecyclerView recyclerView = this.f15621b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.J(view));
        }
        int i10 = rect.left + rect.right;
        int i11 = rect.top + rect.bottom;
        com.google.android.material.carousel.c cVar = this.f19743u;
        view.measure(RecyclerView.m.w(this.f15633n, this.f15631l, D() + C() + ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin + i10, (int) ((cVar == null || this.f19747y.f28739a != 0) ? ((ViewGroup.MarginLayoutParams) nVar).width : cVar.f19776a.f19757a), L0()), RecyclerView.m.w(this.f15634o, this.f15632m, B() + E() + ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin + i11, (int) ((cVar == null || this.f19747y.f28739a != 1) ? ((ViewGroup.MarginLayoutParams) nVar).height : cVar.f19776a.f19757a), e()));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final View R(@NonNull View view, int i10, @NonNull RecyclerView.s sVar, @NonNull RecyclerView.x xVar) {
        byte b10;
        if (v() == 0) {
            return null;
        }
        int i11 = this.f19747y.f28739a;
        if (i10 == 1) {
            b10 = -1;
        } else if (i10 == 2) {
            b10 = 1;
        } else if (i10 != 17) {
            if (i10 != 33) {
                if (i10 != 66) {
                    if (i10 != 130) {
                        Log.d("CarouselLayoutManager", "Unknown focus request:" + i10);
                    } else if (i11 == 1) {
                        b10 = 1;
                    }
                    b10 = -2147483648;
                } else if (i11 != 0) {
                    b10 = -2147483648;
                } else if (M0()) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
            } else if (i11 == 1) {
                b10 = -1;
            } else {
                b10 = -2147483648;
            }
        } else if (i11 != 0) {
            b10 = -2147483648;
        } else if (M0()) {
            b10 = 1;
        } else {
            b10 = -1;
        }
        if (b10 == -2147483648) {
            return null;
        }
        if (b10 == -1) {
            if (RecyclerView.m.F(view) == 0) {
                return null;
            }
            int iF = RecyclerView.m.F(u(0)) - 1;
            if (iF >= 0 && iF < z()) {
                a aVarP0 = P0(sVar, E0(iF), iF);
                z0(aVarP0.f19749a, 0, aVarP0);
            }
            return u(M0() ? v() - 1 : 0);
        }
        if (RecyclerView.m.F(view) == z() - 1) {
            return null;
        }
        int iF2 = RecyclerView.m.F(u(v() - 1)) + 1;
        if (iF2 >= 0 && iF2 < z()) {
            a aVarP1 = P0(sVar, E0(iF2), iF2);
            z0(aVarP1.f19749a, -1, aVarP1);
        }
        return u(M0() ? 0 : v() - 1);
    }

    public final void R0(RecyclerView.s sVar) {
        View view = sVar.i(0, Long.MAX_VALUE).f15585a;
        Q0(view);
        com.google.android.material.carousel.b bVarB = this.f19742t.b(this, view);
        if (M0()) {
            float fG0 = G0();
            com.google.android.material.carousel.b.C0225b c0225b = new com.google.android.material.carousel.b.C0225b(bVarB.f19757a, fG0);
            float f10 = (fG0 - bVarB.d().f19771b) - (bVarB.d().f19773d / 2.0f);
            List<com.google.android.material.carousel.b.c> list = bVarB.f19758b;
            int size = list.size() - 1;
            while (size >= 0) {
                com.google.android.material.carousel.b.c cVar = list.get(size);
                float f11 = cVar.f19773d;
                c0225b.a((f11 / 2.0f) + f10, cVar.f19772c, f11, size >= bVarB.f19759c && size <= bVarB.f19760d, cVar.f19774e);
                f10 += cVar.f19773d;
                size--;
            }
            bVarB = c0225b.d();
        }
        this.f19743u = com.google.android.material.carousel.c.a(this, bVarB);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void S(@NonNull AccessibilityEvent accessibilityEvent) {
        super.S(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(RecyclerView.m.F(u(0)));
            accessibilityEvent.setToIndex(RecyclerView.m.F(u(v() - 1)));
        }
    }

    public final void S0() {
        this.f19743u = null;
        k0();
    }

    public final int T0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (v() == 0 || i10 == 0) {
            return 0;
        }
        if (this.f19743u == null) {
            R0(sVar);
        }
        int i11 = this.f19738p;
        int i12 = this.f19739q;
        int i13 = this.f19740r;
        int i14 = i11 + i10;
        if (i14 < i12) {
            i10 = i12 - i11;
        } else if (i14 > i13) {
            i10 = i13 - i11;
        }
        this.f19738p = i11 + i10;
        W0(this.f19743u);
        float f10 = this.f19744v.f19757a / 2.0f;
        float fE0 = E0(RecyclerView.m.F(u(0)));
        Rect rect = new Rect();
        float f11 = M0() ? this.f19744v.c().f19771b : this.f19744v.a().f19771b;
        float f12 = Float.MAX_VALUE;
        for (int i15 = 0; i15 < v(); i15++) {
            View viewU = u(i15);
            float fA0 = A0(fE0, f10);
            c cVarK0 = K0(fA0, this.f19744v.f19758b, false);
            float fD0 = D0(viewU, fA0, cVarK0);
            super.y(viewU, rect);
            V0(viewU, fA0, cVarK0);
            this.f19747y.l(viewU, rect, f10, fD0);
            float fAbs = Math.abs(f11 - fD0);
            if (fAbs < f12) {
                this.f19736B = RecyclerView.m.F(viewU);
                f12 = fAbs;
            }
            fE0 = A0(fE0, this.f19744v.f19757a);
        }
        F0(sVar, xVar);
        return i10;
    }

    public final void U0(int i10) {
        f eVar;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(Dc.a.k(i10, "invalid orientation:"));
        }
        c(null);
        f fVar = this.f19747y;
        if (fVar == null || i10 != fVar.f28739a) {
            if (i10 == 0) {
                eVar = new e(0, this);
            } else {
                if (i10 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                eVar = new d(1, this);
            }
            this.f19747y = eVar;
            S0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void V(int i10, int i11) {
        int iZ = z();
        int i12 = this.f19735A;
        if (iZ == i12 || this.f19743u == null) {
            return;
        }
        if (this.f19742t.c(i12, this)) {
            S0();
        }
        this.f19735A = iZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(View view, float f10, c cVar) {
        if (view instanceof h) {
            com.google.android.material.carousel.b.c cVar2 = cVar.f19755a;
            float f11 = cVar2.f19772c;
            com.google.android.material.carousel.b.c cVar3 = cVar.f19756b;
            float fB = p022b6.b.b(f11, cVar3.f19772c, cVar2.f19770a, cVar3.f19770a, f10);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFC = this.f19747y.c(height, width, p022b6.b.b(0.0f, height / 2.0f, 0.0f, 1.0f, fB), p022b6.b.b(0.0f, width / 2.0f, 0.0f, 1.0f, fB));
            float fD0 = D0(view, f10, cVar);
            RectF rectF = new RectF(fD0 - (rectFC.width() / 2.0f), fD0 - (rectFC.height() / 2.0f), (rectFC.width() / 2.0f) + fD0, (rectFC.height() / 2.0f) + fD0);
            RectF rectF2 = new RectF(this.f19747y.f(), this.f19747y.i(), this.f19747y.g(), this.f19747y.d());
            this.f19742t.getClass();
            this.f19747y.a(rectFC, rectF, rectF2);
            this.f19747y.k(rectFC, rectF, rectF2);
            ((h) view).a();
        }
    }

    public final void W0(@NonNull com.google.android.material.carousel.c cVar) {
        com.google.android.material.carousel.b bVar;
        int i10 = this.f19740r;
        int i11 = this.f19739q;
        if (i10 <= i11) {
            if (M0()) {
                List<com.google.android.material.carousel.b> list = cVar.f19778c;
                bVar = list.get(list.size() - 1);
            } else {
                List<com.google.android.material.carousel.b> list2 = cVar.f19777b;
                bVar = list2.get(list2.size() - 1);
            }
            this.f19744v = bVar;
        } else {
            this.f19744v = cVar.b(this.f19738p, i11, i10);
        }
        List<com.google.android.material.carousel.b.c> list3 = this.f19744v.f19758b;
        b bVar2 = this.f19741s;
        bVar2.getClass();
        bVar2.f19754b = Collections.unmodifiableList(list3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void Y(int i10, int i11) {
        int iZ = z();
        int i12 = this.f19735A;
        if (iZ == i12 || this.f19743u == null) {
            return;
        }
        if (this.f19742t.c(i12, this)) {
            S0();
        }
        this.f19735A = iZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w.b
    public final PointF a(int i10) {
        if (this.f19743u == null) {
            return null;
        }
        int iI0 = I0(i10, H0(i10)) - this.f19738p;
        return L0() ? new PointF(iI0, 0.0f) : new PointF(0.0f, iI0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void a0(RecyclerView.s sVar, RecyclerView.x xVar) {
        com.google.android.material.carousel.b bVar;
        int paddingStart;
        com.google.android.material.carousel.b bVar2;
        int paddingEnd;
        if (xVar.b() <= 0 || G0() <= 0.0f) {
            f0(sVar);
            this.f19745w = 0;
            return;
        }
        boolean zM0 = M0();
        boolean z10 = this.f19743u == null;
        if (z10) {
            R0(sVar);
        }
        com.google.android.material.carousel.c cVar = this.f19743u;
        boolean zM1 = M0();
        if (zM1) {
            List<com.google.android.material.carousel.b> list = cVar.f19778c;
            bVar = list.get(list.size() - 1);
        } else {
            List<com.google.android.material.carousel.b> list2 = cVar.f19777b;
            bVar = list2.get(list2.size() - 1);
        }
        com.google.android.material.carousel.b.c cVarC = zM1 ? bVar.c() : bVar.a();
        RecyclerView recyclerView = this.f15621b;
        if (recyclerView != null) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            paddingStart = recyclerView.getPaddingStart();
        } else {
            paddingStart = 0;
        }
        float f10 = paddingStart * (zM1 ? 1 : -1);
        float f11 = cVarC.f19770a;
        float f12 = bVar.f19757a / 2.0f;
        int iH = (int) ((f10 + this.f19747y.h()) - (M0() ? f11 + f12 : f11 - f12));
        com.google.android.material.carousel.c cVar2 = this.f19743u;
        boolean zM2 = M0();
        if (zM2) {
            List<com.google.android.material.carousel.b> list3 = cVar2.f19777b;
            bVar2 = list3.get(list3.size() - 1);
        } else {
            List<com.google.android.material.carousel.b> list4 = cVar2.f19778c;
            bVar2 = list4.get(list4.size() - 1);
        }
        com.google.android.material.carousel.b.c cVarA = zM2 ? bVar2.a() : bVar2.c();
        float fB = (xVar.b() - 1) * bVar2.f19757a;
        RecyclerView recyclerView2 = this.f15621b;
        if (recyclerView2 != null) {
            WeakHashMap<View, V> weakHashMap2 = L.f1469a;
            paddingEnd = recyclerView2.getPaddingEnd();
        } else {
            paddingEnd = 0;
        }
        int iH2 = (int) ((((fB + paddingEnd) * (zM2 ? -1.0f : 1.0f)) - (cVarA.f19770a - this.f19747y.h())) + (this.f19747y.e() - cVarA.f19770a));
        int iMin = zM2 ? Math.min(0, iH2) : Math.max(0, iH2);
        this.f19739q = zM0 ? iMin : iH;
        if (zM0) {
            iMin = iH;
        }
        this.f19740r = iMin;
        if (z10) {
            this.f19738p = iH;
            com.google.android.material.carousel.c cVar3 = this.f19743u;
            int iZ = z();
            int i10 = this.f19739q;
            int i11 = this.f19740r;
            boolean zM3 = M0();
            float f13 = cVar3.f19776a.f19757a;
            HashMap map = new HashMap();
            int i12 = 0;
            for (int i13 = 0; i13 < iZ; i13++) {
                int i14 = zM3 ? (iZ - i13) - 1 : i13;
                float f14 = i14 * f13 * (zM3 ? -1 : 1);
                float f15 = i11 - cVar3.f19782g;
                List<com.google.android.material.carousel.b> list5 = cVar3.f19778c;
                if (f14 > f15 || i13 >= iZ - list5.size()) {
                    map.put(Integer.valueOf(i14), list5.get(p397z0.a.b(i12, 0, list5.size() - 1)));
                    i12++;
                }
            }
            int i15 = 0;
            for (int i16 = iZ - 1; i16 >= 0; i16--) {
                int i17 = zM3 ? (iZ - i16) - 1 : i16;
                float f16 = i17 * f13 * (zM3 ? -1 : 1);
                float f17 = i10 + cVar3.f19781f;
                List<com.google.android.material.carousel.b> list6 = cVar3.f19777b;
                if (f16 < f17 || i16 < list6.size()) {
                    map.put(Integer.valueOf(i17), list6.get(p397z0.a.b(i15, 0, list6.size() - 1)));
                    i15++;
                }
            }
            this.f19746x = map;
            int i18 = this.f19736B;
            if (i18 != -1) {
                this.f19738p = I0(i18, H0(i18));
            }
        }
        int i19 = this.f19738p;
        int i20 = this.f19739q;
        int i21 = this.f19740r;
        this.f19738p = (i19 < i20 ? i20 - i19 : i19 > i21 ? i21 - i19 : 0) + i19;
        this.f19745w = p397z0.a.b(this.f19745w, 0, xVar.b());
        W0(this.f19743u);
        p(sVar);
        F0(sVar, xVar);
        this.f19735A = z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void b0(RecyclerView.x xVar) {
        if (v() == 0) {
            this.f19745w = 0;
        } else {
            this.f19745w = RecyclerView.m.F(u(0));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean d() {
        return L0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean e() {
        return !L0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int j(@NonNull RecyclerView.x xVar) {
        if (v() == 0 || this.f19743u == null || z() <= 1) {
            return 0;
        }
        return (int) (this.f15633n * (this.f19743u.f19776a.f19757a / l(xVar)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final boolean j0(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
        int iJ0;
        if (this.f19743u == null || (iJ0 = J0(RecyclerView.m.F(view), H0(RecyclerView.m.F(view)))) == 0) {
            return false;
        }
        int i10 = this.f19738p;
        int i11 = this.f19739q;
        int i12 = this.f19740r;
        int i13 = i10 + iJ0;
        if (i13 < i11) {
            iJ0 = i11 - i10;
        } else if (i13 > i12) {
            iJ0 = i12 - i10;
        }
        int iJ1 = J0(RecyclerView.m.F(view), this.f19743u.b(i10 + iJ0, i11, i12));
        if (L0()) {
            recyclerView.scrollBy(iJ1, 0);
            return true;
        }
        recyclerView.scrollBy(0, iJ1);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int k(@NonNull RecyclerView.x xVar) {
        return this.f19738p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int l(@NonNull RecyclerView.x xVar) {
        return this.f19740r - this.f19739q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int l0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (L0()) {
            return T0(i10, sVar, xVar);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int m(@NonNull RecyclerView.x xVar) {
        if (v() == 0 || this.f19743u == null || z() <= 1) {
            return 0;
        }
        return (int) (this.f15634o * (this.f19743u.f19776a.f19757a / o(xVar)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void m0(int i10) {
        this.f19736B = i10;
        if (this.f19743u == null) {
            return;
        }
        this.f19738p = I0(i10, H0(i10));
        this.f19745w = p397z0.a.b(i10, 0, Math.max(0, z() - 1));
        W0(this.f19743u);
        k0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int n(@NonNull RecyclerView.x xVar) {
        return this.f19738p;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int n0(int i10, RecyclerView.s sVar, RecyclerView.x xVar) {
        if (e()) {
            return T0(i10, sVar, xVar);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final int o(@NonNull RecyclerView.x xVar) {
        return this.f19740r - this.f19739q;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final RecyclerView.n r() {
        return new RecyclerView.n(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void w0(RecyclerView recyclerView, int i10) {
        p133i6.c cVar = new p133i6.c(this, recyclerView.getContext());
        cVar.f15662a = i10;
        x0(cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void y(@NonNull View view, @NonNull Rect rect) {
        super.y(view, rect);
        float fCenterY = rect.centerY();
        if (L0()) {
            fCenterY = rect.centerX();
        }
        c cVarK0 = K0(fCenterY, this.f19744v.f19758b, true);
        com.google.android.material.carousel.b.c cVar = cVarK0.f19755a;
        float f10 = cVar.f19773d;
        com.google.android.material.carousel.b.c cVar2 = cVarK0.f19756b;
        float fB = p022b6.b.b(f10, cVar2.f19773d, cVar.f19771b, cVar2.f19771b, fCenterY);
        float fWidth = L0() ? (rect.width() - fB) / 2.0f : 0.0f;
        float fHeight = L0() ? 0.0f : (rect.height() - fB) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public final void z0(View view, int i10, a aVar) {
        float f10 = this.f19744v.f19757a / 2.0f;
        b(view, i10, false);
        float f11 = aVar.f19751c;
        this.f19747y.j(view, (int) (f11 - f10), (int) (f11 + f10));
        V0(view, aVar.f19750b, aVar.f19752d);
    }
}
