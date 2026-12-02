package com.google.android.material.shape;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public float f9882a;

    /* renamed from: b, reason: collision with root package name */
    public float f9883b;

    /* renamed from: c, reason: collision with root package name */
    public float f9884c;

    /* renamed from: d, reason: collision with root package name */
    public float f9885d;

    /* renamed from: e, reason: collision with root package name */
    public float f9886e;

    /* renamed from: f, reason: collision with root package name */
    public float f9887f;

    /* renamed from: g, reason: collision with root package name */
    private final List f9888g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private final List f9889h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private boolean f9890i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends g {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f9891c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f9892d;

        a(List list, Matrix matrix) {
            this.f9891c = list;
            this.f9892d = matrix;
        }

        @Override // com.google.android.material.shape.e.g
        public void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas) {
            Iterator it = this.f9891c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f9892d, aVar, i6, canvas);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: c, reason: collision with root package name */
        private final d f9894c;

        public b(d dVar) {
            this.f9894c = dVar;
        }

        @Override // com.google.android.material.shape.e.g
        public void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f9894c.k(), this.f9894c.o(), this.f9894c.l(), this.f9894c.j()), i6, this.f9894c.m(), this.f9894c.n());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class c extends g {

        /* renamed from: c, reason: collision with root package name */
        private final C0097e f9895c;

        /* renamed from: d, reason: collision with root package name */
        private final float f9896d;

        /* renamed from: e, reason: collision with root package name */
        private final float f9897e;

        public c(C0097e c0097e, float f6, float f7) {
            this.f9895c = c0097e;
            this.f9896d = f6;
            this.f9897e = f7;
        }

        @Override // com.google.android.material.shape.e.g
        public void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f9895c.f9906c - this.f9897e, this.f9895c.f9905b - this.f9896d), 0.0f);
            this.f9909a.set(matrix);
            this.f9909a.preTranslate(this.f9896d, this.f9897e);
            this.f9909a.preRotate(c());
            aVar.b(canvas, this.f9909a, rectF, i6);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f9895c.f9906c - this.f9897e) / (this.f9895c.f9905b - this.f9896d)));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d extends f {

        /* renamed from: h, reason: collision with root package name */
        private static final RectF f9898h = new RectF();

        /* renamed from: b, reason: collision with root package name */
        public float f9899b;

        /* renamed from: c, reason: collision with root package name */
        public float f9900c;

        /* renamed from: d, reason: collision with root package name */
        public float f9901d;

        /* renamed from: e, reason: collision with root package name */
        public float f9902e;

        /* renamed from: f, reason: collision with root package name */
        public float f9903f;

        /* renamed from: g, reason: collision with root package name */
        public float f9904g;

        public d(float f6, float f7, float f8, float f9) {
            q(f6);
            u(f7);
            r(f8);
            p(f9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f9902e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f9899b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f9901d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f9903f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f9904g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f9900c;
        }

        private void p(float f6) {
            this.f9902e = f6;
        }

        private void q(float f6) {
            this.f9899b = f6;
        }

        private void r(float f6) {
            this.f9901d = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f6) {
            this.f9903f = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f6) {
            this.f9904g = f6;
        }

        private void u(float f6) {
            this.f9900c = f6;
        }

        @Override // com.google.android.material.shape.e.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f9907a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f9898h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.android.material.shape.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0097e extends f {

        /* renamed from: b, reason: collision with root package name */
        private float f9905b;

        /* renamed from: c, reason: collision with root package name */
        private float f9906c;

        @Override // com.google.android.material.shape.e.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f9907a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f9905b, this.f9906c);
            path.transform(matrix);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected final Matrix f9907a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class g {

        /* renamed from: b, reason: collision with root package name */
        static final Matrix f9908b = new Matrix();

        /* renamed from: a, reason: collision with root package name */
        final Matrix f9909a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas);

        public final void b(g3.a aVar, int i6, Canvas canvas) {
            a(f9908b, aVar, i6, canvas);
        }
    }

    public e() {
        n(0.0f, 0.0f);
    }

    private void b(float f6) {
        if (g() != f6) {
            float g6 = ((f6 - g()) + 360.0f) % 360.0f;
            if (g6 > 180.0f) {
                return;
            }
            d dVar = new d(i(), j(), i(), j());
            dVar.s(g());
            dVar.t(g6);
            this.f9889h.add(new b(dVar));
            p(f6);
        }
    }

    private void c(g gVar, float f6, float f7) {
        b(f6);
        this.f9889h.add(gVar);
        p(f7);
    }

    private float g() {
        return this.f9886e;
    }

    private float h() {
        return this.f9887f;
    }

    private void p(float f6) {
        this.f9886e = f6;
    }

    private void q(float f6) {
        this.f9887f = f6;
    }

    private void r(float f6) {
        this.f9884c = f6;
    }

    private void s(float f6) {
        this.f9885d = f6;
    }

    private void t(float f6) {
        this.f9882a = f6;
    }

    private void u(float f6) {
        this.f9883b = f6;
    }

    public void a(float f6, float f7, float f8, float f9, float f10, float f11) {
        boolean z6;
        float f12;
        d dVar = new d(f6, f7, f8, f9);
        dVar.s(f10);
        dVar.t(f11);
        this.f9888g.add(dVar);
        b bVar = new b(dVar);
        float f13 = f10 + f11;
        if (f11 < 0.0f) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            f10 = (f10 + 180.0f) % 360.0f;
        }
        if (z6) {
            f12 = (180.0f + f13) % 360.0f;
        } else {
            f12 = f13;
        }
        c(bVar, f10, f12);
        double d6 = f13;
        r(((f6 + f8) * 0.5f) + (((f8 - f6) / 2.0f) * ((float) Math.cos(Math.toRadians(d6)))));
        s(((f7 + f9) * 0.5f) + (((f9 - f7) / 2.0f) * ((float) Math.sin(Math.toRadians(d6)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f9888g.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((f) this.f9888g.get(i6)).a(matrix, path);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f9890i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f9889h), new Matrix(matrix));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f9884c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f9885d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float k() {
        return this.f9882a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float l() {
        return this.f9883b;
    }

    public void m(float f6, float f7) {
        C0097e c0097e = new C0097e();
        c0097e.f9905b = f6;
        c0097e.f9906c = f7;
        this.f9888g.add(c0097e);
        c cVar = new c(c0097e, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f6);
        s(f7);
    }

    public void n(float f6, float f7) {
        o(f6, f7, 270.0f, 0.0f);
    }

    public void o(float f6, float f7, float f8, float f9) {
        t(f6);
        u(f7);
        r(f6);
        s(f7);
        p(f8);
        q((f8 + f9) % 360.0f);
        this.f9888g.clear();
        this.f9889h.clear();
        this.f9890i = false;
    }
}
