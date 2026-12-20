package n1;

import android.graphics.Color;
import android.graphics.Paint;
import n1.a;

/* loaded from: classes.dex */
public class c implements a.b {

    /* renamed from: a, reason: collision with root package name */
    private final a.b f31477a;

    /* renamed from: b, reason: collision with root package name */
    private final n1.a f31478b;

    /* renamed from: c, reason: collision with root package name */
    private final n1.a f31479c;

    /* renamed from: d, reason: collision with root package name */
    private final n1.a f31480d;

    /* renamed from: e, reason: collision with root package name */
    private final n1.a f31481e;

    /* renamed from: f, reason: collision with root package name */
    private final n1.a f31482f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f31483g = true;

    class a extends x1.c {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ x1.c f31484d;

        a(x1.c cVar) {
            this.f31484d = cVar;
        }

        @Override // x1.c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float a(x1.b bVar) {
            Float f10 = (Float) this.f31484d.a(bVar);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public c(a.b bVar, s1.b bVar2, u1.j jVar) {
        this.f31477a = bVar;
        n1.a a10 = jVar.a().a();
        this.f31478b = a10;
        a10.a(this);
        bVar2.i(a10);
        n1.a a11 = jVar.d().a();
        this.f31479c = a11;
        a11.a(this);
        bVar2.i(a11);
        n1.a a12 = jVar.b().a();
        this.f31480d = a12;
        a12.a(this);
        bVar2.i(a12);
        n1.a a13 = jVar.c().a();
        this.f31481e = a13;
        a13.a(this);
        bVar2.i(a13);
        n1.a a14 = jVar.e().a();
        this.f31482f = a14;
        a14.a(this);
        bVar2.i(a14);
    }

    @Override // n1.a.b
    public void a() {
        this.f31483g = true;
        this.f31477a.a();
    }

    public void b(Paint paint) {
        if (this.f31483g) {
            this.f31483g = false;
            double floatValue = ((Float) this.f31480d.h()).floatValue() * 0.017453292519943295d;
            float floatValue2 = ((Float) this.f31481e.h()).floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = ((Integer) this.f31478b.h()).intValue();
            paint.setShadowLayer(((Float) this.f31482f.h()).floatValue(), sin, cos, Color.argb(Math.round(((Float) this.f31479c.h()).floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }

    public void c(x1.c cVar) {
        this.f31478b.n(cVar);
    }

    public void d(x1.c cVar) {
        this.f31480d.n(cVar);
    }

    public void e(x1.c cVar) {
        this.f31481e.n(cVar);
    }

    public void f(x1.c cVar) {
        if (cVar == null) {
            this.f31479c.n(null);
        } else {
            this.f31479c.n(new a(cVar));
        }
    }

    public void g(x1.c cVar) {
        this.f31482f.n(cVar);
    }
}
