package n1;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;
import k1.x;
import n1.a;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final Matrix f31511a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    private final Matrix f31512b;

    /* renamed from: c, reason: collision with root package name */
    private final Matrix f31513c;

    /* renamed from: d, reason: collision with root package name */
    private final Matrix f31514d;

    /* renamed from: e, reason: collision with root package name */
    private final float[] f31515e;

    /* renamed from: f, reason: collision with root package name */
    private a f31516f;

    /* renamed from: g, reason: collision with root package name */
    private a f31517g;

    /* renamed from: h, reason: collision with root package name */
    private a f31518h;

    /* renamed from: i, reason: collision with root package name */
    private a f31519i;

    /* renamed from: j, reason: collision with root package name */
    private a f31520j;

    /* renamed from: k, reason: collision with root package name */
    private d f31521k;

    /* renamed from: l, reason: collision with root package name */
    private d f31522l;

    /* renamed from: m, reason: collision with root package name */
    private a f31523m;

    /* renamed from: n, reason: collision with root package name */
    private a f31524n;

    public p(q1.l lVar) {
        this.f31516f = lVar.c() == null ? null : lVar.c().a();
        this.f31517g = lVar.f() == null ? null : lVar.f().a();
        this.f31518h = lVar.h() == null ? null : lVar.h().a();
        this.f31519i = lVar.g() == null ? null : lVar.g().a();
        d dVar = lVar.i() == null ? null : (d) lVar.i().a();
        this.f31521k = dVar;
        if (dVar != null) {
            this.f31512b = new Matrix();
            this.f31513c = new Matrix();
            this.f31514d = new Matrix();
            this.f31515e = new float[9];
        } else {
            this.f31512b = null;
            this.f31513c = null;
            this.f31514d = null;
            this.f31515e = null;
        }
        this.f31522l = lVar.j() == null ? null : (d) lVar.j().a();
        if (lVar.e() != null) {
            this.f31520j = lVar.e().a();
        }
        if (lVar.k() != null) {
            this.f31523m = lVar.k().a();
        } else {
            this.f31523m = null;
        }
        if (lVar.d() != null) {
            this.f31524n = lVar.d().a();
        } else {
            this.f31524n = null;
        }
    }

    private void d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f31515e[i10] = 0.0f;
        }
    }

    public void a(s1.b bVar) {
        bVar.i(this.f31520j);
        bVar.i(this.f31523m);
        bVar.i(this.f31524n);
        bVar.i(this.f31516f);
        bVar.i(this.f31517g);
        bVar.i(this.f31518h);
        bVar.i(this.f31519i);
        bVar.i(this.f31521k);
        bVar.i(this.f31522l);
    }

    public void b(a.b bVar) {
        a aVar = this.f31520j;
        if (aVar != null) {
            aVar.a(bVar);
        }
        a aVar2 = this.f31523m;
        if (aVar2 != null) {
            aVar2.a(bVar);
        }
        a aVar3 = this.f31524n;
        if (aVar3 != null) {
            aVar3.a(bVar);
        }
        a aVar4 = this.f31516f;
        if (aVar4 != null) {
            aVar4.a(bVar);
        }
        a aVar5 = this.f31517g;
        if (aVar5 != null) {
            aVar5.a(bVar);
        }
        a aVar6 = this.f31518h;
        if (aVar6 != null) {
            aVar6.a(bVar);
        }
        a aVar7 = this.f31519i;
        if (aVar7 != null) {
            aVar7.a(bVar);
        }
        d dVar = this.f31521k;
        if (dVar != null) {
            dVar.a(bVar);
        }
        d dVar2 = this.f31522l;
        if (dVar2 != null) {
            dVar2.a(bVar);
        }
    }

    public boolean c(Object obj, x1.c cVar) {
        a aVar;
        if (obj == x.f30010f) {
            aVar = this.f31516f;
            if (aVar == null) {
                this.f31516f = new q(cVar, new PointF());
                return true;
            }
        } else if (obj == x.f30011g) {
            aVar = this.f31517g;
            if (aVar == null) {
                this.f31517g = new q(cVar, new PointF());
                return true;
            }
        } else {
            if (obj == x.f30012h) {
                a aVar2 = this.f31517g;
                if (aVar2 instanceof n) {
                    ((n) aVar2).r(cVar);
                    return true;
                }
            }
            if (obj == x.f30013i) {
                a aVar3 = this.f31517g;
                if (aVar3 instanceof n) {
                    ((n) aVar3).s(cVar);
                    return true;
                }
            }
            if (obj == x.f30019o) {
                aVar = this.f31518h;
                if (aVar == null) {
                    this.f31518h = new q(cVar, new x1.d());
                    return true;
                }
            } else if (obj == x.f30020p) {
                aVar = this.f31519i;
                if (aVar == null) {
                    this.f31519i = new q(cVar, Float.valueOf(0.0f));
                    return true;
                }
            } else if (obj == x.f30007c) {
                aVar = this.f31520j;
                if (aVar == null) {
                    this.f31520j = new q(cVar, 100);
                    return true;
                }
            } else if (obj == x.C) {
                aVar = this.f31523m;
                if (aVar == null) {
                    this.f31523m = new q(cVar, Float.valueOf(100.0f));
                    return true;
                }
            } else if (obj == x.D) {
                aVar = this.f31524n;
                if (aVar == null) {
                    this.f31524n = new q(cVar, Float.valueOf(100.0f));
                    return true;
                }
            } else if (obj == x.f30021q) {
                if (this.f31521k == null) {
                    this.f31521k = new d(Collections.singletonList(new x1.a(Float.valueOf(0.0f))));
                }
                aVar = this.f31521k;
            } else {
                if (obj != x.f30022r) {
                    return false;
                }
                if (this.f31522l == null) {
                    this.f31522l = new d(Collections.singletonList(new x1.a(Float.valueOf(0.0f))));
                }
                aVar = this.f31522l;
            }
        }
        aVar.n(cVar);
        return true;
    }

    public a e() {
        return this.f31524n;
    }

    public Matrix f() {
        PointF pointF;
        PointF pointF2;
        this.f31511a.reset();
        a aVar = this.f31517g;
        if (aVar != null && (pointF2 = (PointF) aVar.h()) != null) {
            float f10 = pointF2.x;
            if (f10 != 0.0f || pointF2.y != 0.0f) {
                this.f31511a.preTranslate(f10, pointF2.y);
            }
        }
        a aVar2 = this.f31519i;
        if (aVar2 != null) {
            float floatValue = aVar2 instanceof q ? ((Float) aVar2.h()).floatValue() : ((d) aVar2).p();
            if (floatValue != 0.0f) {
                this.f31511a.preRotate(floatValue);
            }
        }
        if (this.f31521k != null) {
            float cos = this.f31522l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.p()) + 90.0f));
            float sin = this.f31522l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.p()) + 90.0f));
            float tan = (float) Math.tan(Math.toRadians(r0.p()));
            d();
            float[] fArr = this.f31515e;
            fArr[0] = cos;
            fArr[1] = sin;
            float f11 = -sin;
            fArr[3] = f11;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.f31512b.setValues(fArr);
            d();
            float[] fArr2 = this.f31515e;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f31513c.setValues(fArr2);
            d();
            float[] fArr3 = this.f31515e;
            fArr3[0] = cos;
            fArr3[1] = f11;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.f31514d.setValues(fArr3);
            this.f31513c.preConcat(this.f31512b);
            this.f31514d.preConcat(this.f31513c);
            this.f31511a.preConcat(this.f31514d);
        }
        a aVar3 = this.f31518h;
        if (aVar3 != null) {
            x1.d dVar = (x1.d) aVar3.h();
            if (dVar.b() != 1.0f || dVar.c() != 1.0f) {
                this.f31511a.preScale(dVar.b(), dVar.c());
            }
        }
        a aVar4 = this.f31516f;
        if (aVar4 != null && (((pointF = (PointF) aVar4.h()) != null && pointF.x != 0.0f) || pointF.y != 0.0f)) {
            this.f31511a.preTranslate(-pointF.x, -pointF.y);
        }
        return this.f31511a;
    }

    public Matrix g(float f10) {
        a aVar = this.f31517g;
        PointF pointF = aVar == null ? null : (PointF) aVar.h();
        a aVar2 = this.f31518h;
        x1.d dVar = aVar2 == null ? null : (x1.d) aVar2.h();
        this.f31511a.reset();
        if (pointF != null) {
            this.f31511a.preTranslate(pointF.x * f10, pointF.y * f10);
        }
        if (dVar != null) {
            double d10 = f10;
            this.f31511a.preScale((float) Math.pow(dVar.b(), d10), (float) Math.pow(dVar.c(), d10));
        }
        a aVar3 = this.f31519i;
        if (aVar3 != null) {
            float floatValue = ((Float) aVar3.h()).floatValue();
            a aVar4 = this.f31516f;
            PointF pointF2 = aVar4 != null ? (PointF) aVar4.h() : null;
            this.f31511a.preRotate(floatValue * f10, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return this.f31511a;
    }

    public a h() {
        return this.f31520j;
    }

    public a i() {
        return this.f31523m;
    }

    public void j(float f10) {
        a aVar = this.f31520j;
        if (aVar != null) {
            aVar.m(f10);
        }
        a aVar2 = this.f31523m;
        if (aVar2 != null) {
            aVar2.m(f10);
        }
        a aVar3 = this.f31524n;
        if (aVar3 != null) {
            aVar3.m(f10);
        }
        a aVar4 = this.f31516f;
        if (aVar4 != null) {
            aVar4.m(f10);
        }
        a aVar5 = this.f31517g;
        if (aVar5 != null) {
            aVar5.m(f10);
        }
        a aVar6 = this.f31518h;
        if (aVar6 != null) {
            aVar6.m(f10);
        }
        a aVar7 = this.f31519i;
        if (aVar7 != null) {
            aVar7.m(f10);
        }
        d dVar = this.f31521k;
        if (dVar != null) {
            dVar.m(f10);
        }
        d dVar2 = this.f31522l;
        if (dVar2 != null) {
            dVar2.m(f10);
        }
    }
}
