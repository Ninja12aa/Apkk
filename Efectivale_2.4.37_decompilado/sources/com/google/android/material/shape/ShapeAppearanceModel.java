package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.RestrictTo;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ShapeAppearanceModel {

    /* renamed from: m, reason: collision with root package name */
    public static final CornerSize f9837m = new h3.d(0.5f);

    /* renamed from: a, reason: collision with root package name */
    h3.c f9838a;

    /* renamed from: b, reason: collision with root package name */
    h3.c f9839b;

    /* renamed from: c, reason: collision with root package name */
    h3.c f9840c;

    /* renamed from: d, reason: collision with root package name */
    h3.c f9841d;

    /* renamed from: e, reason: collision with root package name */
    CornerSize f9842e;

    /* renamed from: f, reason: collision with root package name */
    CornerSize f9843f;

    /* renamed from: g, reason: collision with root package name */
    CornerSize f9844g;

    /* renamed from: h, reason: collision with root package name */
    CornerSize f9845h;

    /* renamed from: i, reason: collision with root package name */
    com.google.android.material.shape.b f9846i;

    /* renamed from: j, reason: collision with root package name */
    com.google.android.material.shape.b f9847j;

    /* renamed from: k, reason: collision with root package name */
    com.google.android.material.shape.b f9848k;

    /* renamed from: l, reason: collision with root package name */
    com.google.android.material.shape.b f9849l;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface CornerSizeUnaryOperator {
        CornerSize a(CornerSize cornerSize);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i6, int i7) {
        return c(context, i6, i7, 0);
    }

    private static b c(Context context, int i6, int i7, int i8) {
        return d(context, i6, i7, new h3.a(i8));
    }

    private static b d(Context context, int i6, int i7, CornerSize cornerSize) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i6);
        if (i7 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i7);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(k.f14974m5);
        try {
            int i8 = obtainStyledAttributes.getInt(k.f14981n5, 0);
            int i9 = obtainStyledAttributes.getInt(k.f15002q5, i8);
            int i10 = obtainStyledAttributes.getInt(k.f15009r5, i8);
            int i11 = obtainStyledAttributes.getInt(k.f14995p5, i8);
            int i12 = obtainStyledAttributes.getInt(k.f14988o5, i8);
            CornerSize m6 = m(obtainStyledAttributes, k.f15016s5, cornerSize);
            CornerSize m7 = m(obtainStyledAttributes, k.f15037v5, m6);
            CornerSize m8 = m(obtainStyledAttributes, k.f15044w5, m6);
            CornerSize m9 = m(obtainStyledAttributes, k.f15030u5, m6);
            return new b().y(i9, m7).C(i10, m8).u(i11, m9).q(i12, m(obtainStyledAttributes, k.f15023t5, m6));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i6, int i7) {
        return f(context, attributeSet, i6, i7, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i6, int i7, int i8) {
        return g(context, attributeSet, i6, i7, new h3.a(i8));
    }

    public static b g(Context context, AttributeSet attributeSet, int i6, int i7, CornerSize cornerSize) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.J3, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(k.K3, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(k.L3, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cornerSize);
    }

    private static CornerSize m(TypedArray typedArray, int i6, CornerSize cornerSize) {
        TypedValue peekValue = typedArray.peekValue(i6);
        if (peekValue != null) {
            int i7 = peekValue.type;
            if (i7 == 5) {
                return new h3.a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i7 == 6) {
                return new h3.d(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cornerSize;
    }

    public com.google.android.material.shape.b h() {
        return this.f9848k;
    }

    public h3.c i() {
        return this.f9841d;
    }

    public CornerSize j() {
        return this.f9845h;
    }

    public h3.c k() {
        return this.f9840c;
    }

    public CornerSize l() {
        return this.f9844g;
    }

    public com.google.android.material.shape.b n() {
        return this.f9849l;
    }

    public com.google.android.material.shape.b o() {
        return this.f9847j;
    }

    public com.google.android.material.shape.b p() {
        return this.f9846i;
    }

    public h3.c q() {
        return this.f9838a;
    }

    public CornerSize r() {
        return this.f9842e;
    }

    public h3.c s() {
        return this.f9839b;
    }

    public CornerSize t() {
        return this.f9843f;
    }

    public boolean u(RectF rectF) {
        boolean z6;
        boolean z7;
        boolean z8;
        if (this.f9849l.getClass().equals(com.google.android.material.shape.b.class) && this.f9847j.getClass().equals(com.google.android.material.shape.b.class) && this.f9846i.getClass().equals(com.google.android.material.shape.b.class) && this.f9848k.getClass().equals(com.google.android.material.shape.b.class)) {
            z6 = true;
        } else {
            z6 = false;
        }
        float a7 = this.f9842e.a(rectF);
        if (this.f9843f.a(rectF) == a7 && this.f9845h.a(rectF) == a7 && this.f9844g.a(rectF) == a7) {
            z7 = true;
        } else {
            z7 = false;
        }
        if ((this.f9839b instanceof d) && (this.f9838a instanceof d) && (this.f9840c instanceof d) && (this.f9841d instanceof d)) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!z6 || !z7 || !z8) {
            return false;
        }
        return true;
    }

    public b v() {
        return new b(this);
    }

    public ShapeAppearanceModel w(float f6) {
        return v().o(f6).m();
    }

    public ShapeAppearanceModel x(CornerSize cornerSize) {
        return v().p(cornerSize).m();
    }

    public ShapeAppearanceModel y(CornerSizeUnaryOperator cornerSizeUnaryOperator) {
        return v().B(cornerSizeUnaryOperator.a(r())).F(cornerSizeUnaryOperator.a(t())).t(cornerSizeUnaryOperator.a(j())).x(cornerSizeUnaryOperator.a(l())).m();
    }

    private ShapeAppearanceModel(b bVar) {
        this.f9838a = bVar.f9850a;
        this.f9839b = bVar.f9851b;
        this.f9840c = bVar.f9852c;
        this.f9841d = bVar.f9853d;
        this.f9842e = bVar.f9854e;
        this.f9843f = bVar.f9855f;
        this.f9844g = bVar.f9856g;
        this.f9845h = bVar.f9857h;
        this.f9846i = bVar.f9858i;
        this.f9847j = bVar.f9859j;
        this.f9848k = bVar.f9860k;
        this.f9849l = bVar.f9861l;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private h3.c f9850a;

        /* renamed from: b, reason: collision with root package name */
        private h3.c f9851b;

        /* renamed from: c, reason: collision with root package name */
        private h3.c f9852c;

        /* renamed from: d, reason: collision with root package name */
        private h3.c f9853d;

        /* renamed from: e, reason: collision with root package name */
        private CornerSize f9854e;

        /* renamed from: f, reason: collision with root package name */
        private CornerSize f9855f;

        /* renamed from: g, reason: collision with root package name */
        private CornerSize f9856g;

        /* renamed from: h, reason: collision with root package name */
        private CornerSize f9857h;

        /* renamed from: i, reason: collision with root package name */
        private com.google.android.material.shape.b f9858i;

        /* renamed from: j, reason: collision with root package name */
        private com.google.android.material.shape.b f9859j;

        /* renamed from: k, reason: collision with root package name */
        private com.google.android.material.shape.b f9860k;

        /* renamed from: l, reason: collision with root package name */
        private com.google.android.material.shape.b f9861l;

        public b() {
            this.f9850a = c.b();
            this.f9851b = c.b();
            this.f9852c = c.b();
            this.f9853d = c.b();
            this.f9854e = new h3.a(0.0f);
            this.f9855f = new h3.a(0.0f);
            this.f9856g = new h3.a(0.0f);
            this.f9857h = new h3.a(0.0f);
            this.f9858i = c.c();
            this.f9859j = c.c();
            this.f9860k = c.c();
            this.f9861l = c.c();
        }

        private static float n(h3.c cVar) {
            if (cVar instanceof d) {
                return ((d) cVar).f9881a;
            }
            if (cVar instanceof com.google.android.material.shape.a) {
                return ((com.google.android.material.shape.a) cVar).f9880a;
            }
            return -1.0f;
        }

        public b A(float f6) {
            this.f9854e = new h3.a(f6);
            return this;
        }

        public b B(CornerSize cornerSize) {
            this.f9854e = cornerSize;
            return this;
        }

        public b C(int i6, CornerSize cornerSize) {
            return D(c.a(i6)).F(cornerSize);
        }

        public b D(h3.c cVar) {
            this.f9851b = cVar;
            float n6 = n(cVar);
            if (n6 != -1.0f) {
                E(n6);
            }
            return this;
        }

        public b E(float f6) {
            this.f9855f = new h3.a(f6);
            return this;
        }

        public b F(CornerSize cornerSize) {
            this.f9855f = cornerSize;
            return this;
        }

        public ShapeAppearanceModel m() {
            return new ShapeAppearanceModel(this);
        }

        public b o(float f6) {
            return A(f6).E(f6).w(f6).s(f6);
        }

        public b p(CornerSize cornerSize) {
            return B(cornerSize).F(cornerSize).x(cornerSize).t(cornerSize);
        }

        public b q(int i6, CornerSize cornerSize) {
            return r(c.a(i6)).t(cornerSize);
        }

        public b r(h3.c cVar) {
            this.f9853d = cVar;
            float n6 = n(cVar);
            if (n6 != -1.0f) {
                s(n6);
            }
            return this;
        }

        public b s(float f6) {
            this.f9857h = new h3.a(f6);
            return this;
        }

        public b t(CornerSize cornerSize) {
            this.f9857h = cornerSize;
            return this;
        }

        public b u(int i6, CornerSize cornerSize) {
            return v(c.a(i6)).x(cornerSize);
        }

        public b v(h3.c cVar) {
            this.f9852c = cVar;
            float n6 = n(cVar);
            if (n6 != -1.0f) {
                w(n6);
            }
            return this;
        }

        public b w(float f6) {
            this.f9856g = new h3.a(f6);
            return this;
        }

        public b x(CornerSize cornerSize) {
            this.f9856g = cornerSize;
            return this;
        }

        public b y(int i6, CornerSize cornerSize) {
            return z(c.a(i6)).B(cornerSize);
        }

        public b z(h3.c cVar) {
            this.f9850a = cVar;
            float n6 = n(cVar);
            if (n6 != -1.0f) {
                A(n6);
            }
            return this;
        }

        public b(ShapeAppearanceModel shapeAppearanceModel) {
            this.f9850a = c.b();
            this.f9851b = c.b();
            this.f9852c = c.b();
            this.f9853d = c.b();
            this.f9854e = new h3.a(0.0f);
            this.f9855f = new h3.a(0.0f);
            this.f9856g = new h3.a(0.0f);
            this.f9857h = new h3.a(0.0f);
            this.f9858i = c.c();
            this.f9859j = c.c();
            this.f9860k = c.c();
            this.f9861l = c.c();
            this.f9850a = shapeAppearanceModel.f9838a;
            this.f9851b = shapeAppearanceModel.f9839b;
            this.f9852c = shapeAppearanceModel.f9840c;
            this.f9853d = shapeAppearanceModel.f9841d;
            this.f9854e = shapeAppearanceModel.f9842e;
            this.f9855f = shapeAppearanceModel.f9843f;
            this.f9856g = shapeAppearanceModel.f9844g;
            this.f9857h = shapeAppearanceModel.f9845h;
            this.f9858i = shapeAppearanceModel.f9846i;
            this.f9859j = shapeAppearanceModel.f9847j;
            this.f9860k = shapeAppearanceModel.f9848k;
            this.f9861l = shapeAppearanceModel.f9849l;
        }
    }

    public ShapeAppearanceModel() {
        this.f9838a = c.b();
        this.f9839b = c.b();
        this.f9840c = c.b();
        this.f9841d = c.b();
        this.f9842e = new h3.a(0.0f);
        this.f9843f = new h3.a(0.0f);
        this.f9844g = new h3.a(0.0f);
        this.f9845h = new h3.a(0.0f);
        this.f9846i = c.c();
        this.f9847j = c.c();
        this.f9848k = c.c();
        this.f9849l = c.c();
    }
}
