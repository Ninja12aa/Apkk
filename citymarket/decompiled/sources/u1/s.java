package u1;

import android.graphics.Color;
import android.graphics.PointF;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.List;
import v1.c;

/* loaded from: classes.dex */
abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34425a = c.a.a("x", "y");

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34426a;

        static {
            int[] iArr = new int[c.b.values().length];
            f34426a = iArr;
            try {
                iArr[c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34426a[c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34426a[c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static PointF a(v1.c cVar, float f10) {
        cVar.b();
        float h10 = (float) cVar.h();
        float h11 = (float) cVar.h();
        while (cVar.p() != c.b.END_ARRAY) {
            cVar.w();
        }
        cVar.d();
        return new PointF(h10 * f10, h11 * f10);
    }

    private static PointF b(v1.c cVar, float f10) {
        float h10 = (float) cVar.h();
        float h11 = (float) cVar.h();
        while (cVar.f()) {
            cVar.w();
        }
        return new PointF(h10 * f10, h11 * f10);
    }

    private static PointF c(v1.c cVar, float f10) {
        cVar.c();
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (cVar.f()) {
            int u10 = cVar.u(f34425a);
            if (u10 == 0) {
                f11 = g(cVar);
            } else if (u10 != 1) {
                cVar.v();
                cVar.w();
            } else {
                f12 = g(cVar);
            }
        }
        cVar.e();
        return new PointF(f11 * f10, f12 * f10);
    }

    static int d(v1.c cVar) {
        cVar.b();
        int h10 = (int) (cVar.h() * 255.0d);
        int h11 = (int) (cVar.h() * 255.0d);
        int h12 = (int) (cVar.h() * 255.0d);
        while (cVar.f()) {
            cVar.w();
        }
        cVar.d();
        return Color.argb(j3.f23711c, h10, h11, h12);
    }

    static PointF e(v1.c cVar, float f10) {
        int i10 = a.f34426a[cVar.p().ordinal()];
        if (i10 == 1) {
            return b(cVar, f10);
        }
        if (i10 == 2) {
            return a(cVar, f10);
        }
        if (i10 == 3) {
            return c(cVar, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.p());
    }

    static List f(v1.c cVar, float f10) {
        ArrayList arrayList = new ArrayList();
        cVar.b();
        while (cVar.p() == c.b.BEGIN_ARRAY) {
            cVar.b();
            arrayList.add(e(cVar, f10));
            cVar.d();
        }
        cVar.d();
        return arrayList;
    }

    static float g(v1.c cVar) {
        c.b p10 = cVar.p();
        int i10 = a.f34426a[p10.ordinal()];
        if (i10 == 1) {
            return (float) cVar.h();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + p10);
        }
        cVar.b();
        float h10 = (float) cVar.h();
        while (cVar.f()) {
            cVar.w();
        }
        cVar.d();
        return h10;
    }
}
