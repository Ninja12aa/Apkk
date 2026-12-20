package u1;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
import v1.c;

/* loaded from: classes.dex */
abstract class t {

    /* renamed from: b, reason: collision with root package name */
    private static androidx.collection.h f34428b;

    /* renamed from: a, reason: collision with root package name */
    private static final Interpolator f34427a = new LinearInterpolator();

    /* renamed from: c, reason: collision with root package name */
    static c.a f34429c = c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* renamed from: d, reason: collision with root package name */
    static c.a f34430d = c.a.a("x", "y");

    private static WeakReference a(int i10) {
        WeakReference weakReference;
        synchronized (t.class) {
            weakReference = (WeakReference) g().e(i10);
        }
        return weakReference;
    }

    private static Interpolator b(PointF pointF, PointF pointF2) {
        Interpolator a10;
        pointF.x = w1.k.b(pointF.x, -1.0f, 1.0f);
        pointF.y = w1.k.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = w1.k.b(pointF2.x, -1.0f, 1.0f);
        float b10 = w1.k.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = b10;
        int i10 = w1.l.i(pointF.x, pointF.y, pointF2.x, b10);
        WeakReference a11 = k1.e.d() ? null : a(i10);
        Interpolator interpolator = a11 != null ? (Interpolator) a11.get() : null;
        if (a11 == null || interpolator == null) {
            try {
                a10 = androidx.core.view.animation.a.a(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e10) {
                a10 = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? androidx.core.view.animation.a.a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
            }
            interpolator = a10;
            if (!k1.e.d()) {
                try {
                    h(i10, new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    static x1.a c(v1.c cVar, k1.i iVar, float f10, n0 n0Var, boolean z10, boolean z11) {
        return (z10 && z11) ? e(iVar, cVar, f10, n0Var) : z10 ? d(iVar, cVar, f10, n0Var) : f(cVar, f10, n0Var);
    }

    private static x1.a d(k1.i iVar, v1.c cVar, float f10, n0 n0Var) {
        Interpolator b10;
        Object obj;
        cVar.c();
        PointF pointF = null;
        PointF pointF2 = null;
        Object obj2 = null;
        Object obj3 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        boolean z10 = false;
        float f11 = 0.0f;
        while (cVar.f()) {
            switch (cVar.u(f34429c)) {
                case 0:
                    f11 = (float) cVar.h();
                    break;
                case 1:
                    obj3 = n0Var.a(cVar, f10);
                    break;
                case 2:
                    obj2 = n0Var.a(cVar, f10);
                    break;
                case 3:
                    pointF = s.e(cVar, 1.0f);
                    break;
                case 4:
                    pointF2 = s.e(cVar, 1.0f);
                    break;
                case 5:
                    if (cVar.i() != 1) {
                        z10 = false;
                        break;
                    } else {
                        z10 = true;
                        break;
                    }
                case 6:
                    pointF3 = s.e(cVar, f10);
                    break;
                case 7:
                    pointF4 = s.e(cVar, f10);
                    break;
                default:
                    cVar.w();
                    break;
            }
        }
        cVar.e();
        if (z10) {
            b10 = f34427a;
            obj = obj3;
        } else {
            b10 = (pointF == null || pointF2 == null) ? f34427a : b(pointF, pointF2);
            obj = obj2;
        }
        x1.a aVar = new x1.a(iVar, obj3, obj, b10, f11, null);
        aVar.f35855o = pointF3;
        aVar.f35856p = pointF4;
        return aVar;
    }

    private static x1.a e(k1.i iVar, v1.c cVar, float f10, n0 n0Var) {
        Interpolator interpolator;
        Interpolator b10;
        Interpolator b11;
        Object obj;
        PointF pointF;
        x1.a aVar;
        PointF pointF2;
        float f11;
        cVar.c();
        PointF pointF3 = null;
        boolean z10 = false;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        Object obj2 = null;
        PointF pointF7 = null;
        PointF pointF8 = null;
        PointF pointF9 = null;
        float f12 = 0.0f;
        PointF pointF10 = null;
        Object obj3 = null;
        while (cVar.f()) {
            switch (cVar.u(f34429c)) {
                case 0:
                    pointF2 = pointF3;
                    f12 = (float) cVar.h();
                    pointF3 = pointF2;
                    break;
                case 1:
                    pointF2 = pointF3;
                    obj2 = n0Var.a(cVar, f10);
                    pointF3 = pointF2;
                    break;
                case 2:
                    pointF2 = pointF3;
                    obj3 = n0Var.a(cVar, f10);
                    pointF3 = pointF2;
                    break;
                case 3:
                    pointF2 = pointF3;
                    f11 = f12;
                    PointF pointF11 = pointF10;
                    if (cVar.p() == c.b.BEGIN_OBJECT) {
                        cVar.c();
                        float f13 = 0.0f;
                        float f14 = 0.0f;
                        float f15 = 0.0f;
                        float f16 = 0.0f;
                        while (cVar.f()) {
                            int u10 = cVar.u(f34430d);
                            if (u10 == 0) {
                                c.b p10 = cVar.p();
                                c.b bVar = c.b.NUMBER;
                                if (p10 == bVar) {
                                    f15 = (float) cVar.h();
                                    f13 = f15;
                                } else {
                                    cVar.b();
                                    f13 = (float) cVar.h();
                                    f15 = cVar.p() == bVar ? (float) cVar.h() : f13;
                                    cVar.d();
                                }
                            } else if (u10 != 1) {
                                cVar.w();
                            } else {
                                c.b p11 = cVar.p();
                                c.b bVar2 = c.b.NUMBER;
                                if (p11 == bVar2) {
                                    f16 = (float) cVar.h();
                                    f14 = f16;
                                } else {
                                    cVar.b();
                                    f14 = (float) cVar.h();
                                    f16 = cVar.p() == bVar2 ? (float) cVar.h() : f14;
                                    cVar.d();
                                }
                            }
                        }
                        PointF pointF12 = new PointF(f13, f14);
                        PointF pointF13 = new PointF(f15, f16);
                        cVar.e();
                        pointF7 = pointF13;
                        pointF6 = pointF12;
                        pointF10 = pointF11;
                        f12 = f11;
                        pointF3 = pointF2;
                        break;
                    } else {
                        pointF4 = s.e(cVar, f10);
                        f12 = f11;
                        pointF10 = pointF11;
                        pointF3 = pointF2;
                    }
                case 4:
                    if (cVar.p() == c.b.BEGIN_OBJECT) {
                        cVar.c();
                        float f17 = 0.0f;
                        float f18 = 0.0f;
                        float f19 = 0.0f;
                        float f20 = 0.0f;
                        while (cVar.f()) {
                            PointF pointF14 = pointF10;
                            int u11 = cVar.u(f34430d);
                            PointF pointF15 = pointF3;
                            if (u11 == 0) {
                                float f21 = f12;
                                c.b p12 = cVar.p();
                                c.b bVar3 = c.b.NUMBER;
                                if (p12 == bVar3) {
                                    f19 = (float) cVar.h();
                                    f12 = f21;
                                    f17 = f19;
                                } else {
                                    cVar.b();
                                    f17 = (float) cVar.h();
                                    f19 = cVar.p() == bVar3 ? (float) cVar.h() : f17;
                                    cVar.d();
                                    f12 = f21;
                                }
                            } else if (u11 != 1) {
                                cVar.w();
                            } else {
                                c.b p13 = cVar.p();
                                c.b bVar4 = c.b.NUMBER;
                                if (p13 == bVar4) {
                                    f20 = (float) cVar.h();
                                    f12 = f12;
                                    f18 = f20;
                                } else {
                                    float f22 = f12;
                                    cVar.b();
                                    float h10 = (float) cVar.h();
                                    float h11 = cVar.p() == bVar4 ? (float) cVar.h() : h10;
                                    cVar.d();
                                    f12 = f22;
                                    pointF10 = pointF14;
                                    pointF3 = pointF15;
                                    f20 = h11;
                                    f18 = h10;
                                }
                            }
                            pointF10 = pointF14;
                            pointF3 = pointF15;
                        }
                        pointF2 = pointF3;
                        f11 = f12;
                        PointF pointF16 = new PointF(f17, f18);
                        PointF pointF17 = new PointF(f19, f20);
                        cVar.e();
                        pointF9 = pointF17;
                        pointF8 = pointF16;
                        f12 = f11;
                        pointF3 = pointF2;
                        break;
                    } else {
                        pointF2 = pointF3;
                        pointF5 = s.e(cVar, f10);
                        pointF3 = pointF2;
                    }
                case 5:
                    if (cVar.i() != 1) {
                        z10 = false;
                        break;
                    } else {
                        z10 = true;
                        break;
                    }
                case 6:
                    pointF10 = s.e(cVar, f10);
                    break;
                case 7:
                    pointF3 = s.e(cVar, f10);
                    break;
                default:
                    cVar.w();
                    break;
            }
        }
        PointF pointF18 = pointF3;
        float f23 = f12;
        PointF pointF19 = pointF10;
        cVar.e();
        if (z10) {
            interpolator = f34427a;
            obj = obj2;
        } else {
            if (pointF4 != null && pointF5 != null) {
                interpolator = b(pointF4, pointF5);
            } else {
                if (pointF6 != null && pointF7 != null && pointF8 != null && pointF9 != null) {
                    b10 = b(pointF6, pointF8);
                    b11 = b(pointF7, pointF9);
                    obj = obj3;
                    interpolator = null;
                    if (b10 != null || b11 == null) {
                        pointF = pointF19;
                        aVar = new x1.a(iVar, obj2, obj, interpolator, f23, null);
                    } else {
                        pointF = pointF19;
                        aVar = new x1.a(iVar, obj2, obj, b10, b11, f23, null);
                    }
                    aVar.f35855o = pointF;
                    aVar.f35856p = pointF18;
                    return aVar;
                }
                interpolator = f34427a;
            }
            obj = obj3;
        }
        b10 = null;
        b11 = null;
        if (b10 != null) {
        }
        pointF = pointF19;
        aVar = new x1.a(iVar, obj2, obj, interpolator, f23, null);
        aVar.f35855o = pointF;
        aVar.f35856p = pointF18;
        return aVar;
    }

    private static x1.a f(v1.c cVar, float f10, n0 n0Var) {
        return new x1.a(n0Var.a(cVar, f10));
    }

    private static androidx.collection.h g() {
        if (f34428b == null) {
            f34428b = new androidx.collection.h();
        }
        return f34428b;
    }

    private static void h(int i10, WeakReference weakReference) {
        synchronized (t.class) {
            f34428b.i(i10, weakReference);
        }
    }
}
