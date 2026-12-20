package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* loaded from: classes.dex */
abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    private static final n0 f4667a;

    /* renamed from: b, reason: collision with root package name */
    static final Property f4668b;

    /* renamed from: c, reason: collision with root package name */
    static final Property f4669c;

    static class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(b0.c(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            b0.g(view, f10.floatValue());
        }
    }

    static class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return androidx.core.view.k0.w(view);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            androidx.core.view.k0.z0(view, rect);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f4667a = i10 >= 29 ? new m0() : i10 >= 23 ? new l0() : i10 >= 22 ? new j0() : new h0();
        f4668b = new a(Float.class, "translationAlpha");
        f4669c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f4667a.a(view);
    }

    static a0 b(View view) {
        return new z(view);
    }

    static float c(View view) {
        return f4667a.c(view);
    }

    static q0 d(View view) {
        return new p0(view);
    }

    static void e(View view) {
        f4667a.d(view);
    }

    static void f(View view, int i10, int i11, int i12, int i13) {
        f4667a.e(view, i10, i11, i12, i13);
    }

    static void g(View view, float f10) {
        f4667a.f(view, f10);
    }

    static void h(View view, int i10) {
        f4667a.g(view, i10);
    }

    static void i(View view, Matrix matrix) {
        f4667a.h(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f4667a.i(view, matrix);
    }
}
