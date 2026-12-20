package m1;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import k1.x;
import n1.a;
import r1.j;
import r1.s;

/* loaded from: classes.dex */
public class n implements m, a.b, k {

    /* renamed from: b, reason: collision with root package name */
    private final String f30911b;

    /* renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.o f30912c;

    /* renamed from: d, reason: collision with root package name */
    private final j.a f30913d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f30914e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f30915f;

    /* renamed from: g, reason: collision with root package name */
    private final n1.a f30916g;

    /* renamed from: h, reason: collision with root package name */
    private final n1.a f30917h;

    /* renamed from: i, reason: collision with root package name */
    private final n1.a f30918i;

    /* renamed from: j, reason: collision with root package name */
    private final n1.a f30919j;

    /* renamed from: k, reason: collision with root package name */
    private final n1.a f30920k;

    /* renamed from: l, reason: collision with root package name */
    private final n1.a f30921l;

    /* renamed from: m, reason: collision with root package name */
    private final n1.a f30922m;

    /* renamed from: o, reason: collision with root package name */
    private boolean f30924o;

    /* renamed from: a, reason: collision with root package name */
    private final Path f30910a = new Path();

    /* renamed from: n, reason: collision with root package name */
    private final b f30923n = new b();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30925a;

        static {
            int[] iArr = new int[j.a.values().length];
            f30925a = iArr;
            try {
                iArr[j.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30925a[j.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public n(com.airbnb.lottie.o oVar, s1.b bVar, r1.j jVar) {
        n1.a aVar;
        this.f30912c = oVar;
        this.f30911b = jVar.d();
        j.a j10 = jVar.j();
        this.f30913d = j10;
        this.f30914e = jVar.k();
        this.f30915f = jVar.l();
        n1.a a10 = jVar.g().a();
        this.f30916g = a10;
        n1.a a11 = jVar.h().a();
        this.f30917h = a11;
        n1.a a12 = jVar.i().a();
        this.f30918i = a12;
        n1.a a13 = jVar.e().a();
        this.f30920k = a13;
        n1.a a14 = jVar.f().a();
        this.f30922m = a14;
        j.a aVar2 = j.a.STAR;
        if (j10 == aVar2) {
            this.f30919j = jVar.b().a();
            aVar = jVar.c().a();
        } else {
            aVar = null;
            this.f30919j = null;
        }
        this.f30921l = aVar;
        bVar.i(a10);
        bVar.i(a11);
        bVar.i(a12);
        bVar.i(a13);
        bVar.i(a14);
        if (j10 == aVar2) {
            bVar.i(this.f30919j);
            bVar.i(this.f30921l);
        }
        a10.a(this);
        a11.a(this);
        a12.a(this);
        a13.a(this);
        a14.a(this);
        if (j10 == aVar2) {
            this.f30919j.a(this);
            this.f30921l.a(this);
        }
    }

    private void d() {
        int i10;
        double d10;
        double d11;
        double d12;
        int floor = (int) Math.floor(((Float) this.f30916g.h()).floatValue());
        double radians = Math.toRadians((this.f30918i == null ? 0.0d : ((Float) r2.h()).floatValue()) - 90.0d);
        double d13 = floor;
        float floatValue = ((Float) this.f30922m.h()).floatValue() / 100.0f;
        float floatValue2 = ((Float) this.f30920k.h()).floatValue();
        double d14 = floatValue2;
        float cos = (float) (Math.cos(radians) * d14);
        float sin = (float) (Math.sin(radians) * d14);
        this.f30910a.moveTo(cos, sin);
        double d15 = (float) (6.283185307179586d / d13);
        double d16 = radians + d15;
        double ceil = Math.ceil(d13);
        int i11 = 0;
        while (i11 < ceil) {
            float cos2 = (float) (Math.cos(d16) * d14);
            double d17 = ceil;
            float sin2 = (float) (d14 * Math.sin(d16));
            if (floatValue != 0.0f) {
                d11 = d14;
                i10 = i11;
                d10 = d16;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                d12 = d15;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float f10 = floatValue2 * floatValue * 0.25f;
                this.f30910a.cubicTo(cos - (cos3 * f10), sin - (sin3 * f10), cos2 + (((float) Math.cos(atan22)) * f10), sin2 + (f10 * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                i10 = i11;
                d10 = d16;
                d11 = d14;
                d12 = d15;
                this.f30910a.lineTo(cos2, sin2);
            }
            d16 = d10 + d12;
            i11 = i10 + 1;
            sin = sin2;
            cos = cos2;
            ceil = d17;
            d14 = d11;
            d15 = d12;
        }
        PointF pointF = (PointF) this.f30917h.h();
        this.f30910a.offset(pointF.x, pointF.y);
        this.f30910a.close();
    }

    private void i() {
        int i10;
        float f10;
        float f11;
        double d10;
        float f12;
        float f13;
        float f14;
        float f15;
        double d11;
        float f16;
        float f17;
        float f18;
        double d12;
        float floatValue = ((Float) this.f30916g.h()).floatValue();
        double radians = Math.toRadians((this.f30918i == null ? 0.0d : ((Float) r2.h()).floatValue()) - 90.0d);
        double d13 = floatValue;
        float f19 = (float) (6.283185307179586d / d13);
        if (this.f30915f) {
            f19 *= -1.0f;
        }
        float f20 = f19 / 2.0f;
        float f21 = floatValue - ((int) floatValue);
        int i11 = (f21 > 0.0f ? 1 : (f21 == 0.0f ? 0 : -1));
        if (i11 != 0) {
            radians += (1.0f - f21) * f20;
        }
        float floatValue2 = ((Float) this.f30920k.h()).floatValue();
        float floatValue3 = ((Float) this.f30919j.h()).floatValue();
        n1.a aVar = this.f30921l;
        float floatValue4 = aVar != null ? ((Float) aVar.h()).floatValue() / 100.0f : 0.0f;
        n1.a aVar2 = this.f30922m;
        float floatValue5 = aVar2 != null ? ((Float) aVar2.h()).floatValue() / 100.0f : 0.0f;
        if (i11 != 0) {
            f13 = ((floatValue2 - floatValue3) * f21) + floatValue3;
            i10 = i11;
            double d14 = f13;
            float cos = (float) (d14 * Math.cos(radians));
            f12 = (float) (d14 * Math.sin(radians));
            this.f30910a.moveTo(cos, f12);
            d10 = radians + ((f19 * f21) / 2.0f);
            f10 = cos;
            f11 = f20;
        } else {
            i10 = i11;
            double d15 = floatValue2;
            float cos2 = (float) (Math.cos(radians) * d15);
            float sin = (float) (d15 * Math.sin(radians));
            this.f30910a.moveTo(cos2, sin);
            f10 = cos2;
            f11 = f20;
            d10 = radians + f11;
            f12 = sin;
            f13 = 0.0f;
        }
        double ceil = Math.ceil(d13) * 2.0d;
        int i12 = 0;
        float f22 = f11;
        float f23 = f10;
        boolean z10 = false;
        while (true) {
            double d16 = i12;
            if (d16 >= ceil) {
                PointF pointF = (PointF) this.f30917h.h();
                this.f30910a.offset(pointF.x, pointF.y);
                this.f30910a.close();
                return;
            }
            float f24 = z10 ? floatValue2 : floatValue3;
            if (f13 == 0.0f || d16 != ceil - 2.0d) {
                f14 = f19;
                f15 = f22;
            } else {
                f14 = f19;
                f15 = (f19 * f21) / 2.0f;
            }
            if (f13 == 0.0f || d16 != ceil - 1.0d) {
                d11 = d16;
                f16 = f13;
                f13 = f24;
            } else {
                d11 = d16;
                f16 = f13;
            }
            double d17 = f13;
            double d18 = ceil;
            float cos3 = (float) (d17 * Math.cos(d10));
            float sin2 = (float) (d17 * Math.sin(d10));
            if (floatValue4 == 0.0f && floatValue5 == 0.0f) {
                this.f30910a.lineTo(cos3, sin2);
                d12 = d10;
                f17 = floatValue4;
                f18 = floatValue5;
            } else {
                f17 = floatValue4;
                double atan2 = (float) (Math.atan2(f12, f23) - 1.5707963267948966d);
                float cos4 = (float) Math.cos(atan2);
                float sin3 = (float) Math.sin(atan2);
                f18 = floatValue5;
                d12 = d10;
                double atan22 = (float) (Math.atan2(sin2, cos3) - 1.5707963267948966d);
                float cos5 = (float) Math.cos(atan22);
                float sin4 = (float) Math.sin(atan22);
                float f25 = z10 ? f17 : f18;
                float f26 = z10 ? f18 : f17;
                float f27 = (z10 ? floatValue3 : floatValue2) * f25 * 0.47829f;
                float f28 = cos4 * f27;
                float f29 = f27 * sin3;
                float f30 = (z10 ? floatValue2 : floatValue3) * f26 * 0.47829f;
                float f31 = cos5 * f30;
                float f32 = f30 * sin4;
                if (i10 != 0) {
                    if (i12 == 0) {
                        f28 *= f21;
                        f29 *= f21;
                    } else if (d11 == d18 - 1.0d) {
                        f31 *= f21;
                        f32 *= f21;
                    }
                }
                this.f30910a.cubicTo(f23 - f28, f12 - f29, cos3 + f31, sin2 + f32, cos3, sin2);
            }
            d10 = d12 + f15;
            z10 = !z10;
            i12++;
            f23 = cos3;
            f12 = sin2;
            floatValue5 = f18;
            floatValue4 = f17;
            f13 = f16;
            f19 = f14;
            ceil = d18;
        }
    }

    private void j() {
        this.f30924o = false;
        this.f30912c.invalidateSelf();
    }

    @Override // n1.a.b
    public void a() {
        j();
    }

    @Override // m1.c
    public void b(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = (c) list.get(i10);
            if (cVar instanceof u) {
                u uVar = (u) cVar;
                if (uVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f30923n.a(uVar);
                    uVar.d(this);
                }
            }
        }
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        w1.k.k(eVar, i10, list, eVar2, this);
    }

    @Override // p1.f
    public void g(Object obj, x1.c cVar) {
        n1.a aVar;
        n1.a aVar2;
        if (obj == x.f30027w) {
            aVar = this.f30916g;
        } else if (obj == x.f30028x) {
            aVar = this.f30918i;
        } else {
            if (obj != x.f30018n) {
                if (obj != x.f30029y || (aVar2 = this.f30919j) == null) {
                    if (obj == x.f30030z) {
                        aVar = this.f30920k;
                    } else if (obj != x.A || (aVar2 = this.f30921l) == null) {
                        if (obj != x.B) {
                            return;
                        } else {
                            aVar = this.f30922m;
                        }
                    }
                }
                aVar2.n(cVar);
                return;
            }
            aVar = this.f30917h;
        }
        aVar.n(cVar);
    }

    @Override // m1.c
    public String getName() {
        return this.f30911b;
    }

    @Override // m1.m
    public Path getPath() {
        if (this.f30924o) {
            return this.f30910a;
        }
        this.f30910a.reset();
        if (!this.f30914e) {
            int i10 = a.f30925a[this.f30913d.ordinal()];
            if (i10 == 1) {
                i();
            } else if (i10 == 2) {
                d();
            }
            this.f30910a.close();
            this.f30923n.b(this.f30910a);
        }
        this.f30924o = true;
        return this.f30910a;
    }
}
