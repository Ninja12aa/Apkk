package d4;

import e3.b0;
import u3.g0;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final i f26116a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f26117b;

    /* renamed from: c, reason: collision with root package name */
    private final x4.d f26118c;

    /* renamed from: d, reason: collision with root package name */
    private s3.a f26119d;

    /* renamed from: e, reason: collision with root package name */
    private String f26120e = "";

    public e(i iVar, b0 b0Var, s3.a aVar) {
        this.f26116a = iVar;
        this.f26117b = b0Var;
        this.f26119d = aVar;
        x4.d a10 = g0.f34456a.h().a();
        this.f26118c = a10;
        if (a10 != null) {
            a10.s(b0Var, iVar.a());
            a10.r(aVar);
        }
    }

    public b0 a() {
        return this.f26117b;
    }

    public String b() {
        return this.f26120e;
    }

    public String c() {
        return this.f26117b.getName();
    }

    public x4.d d() {
        return this.f26118c;
    }

    public s3.a e() {
        return this.f26119d;
    }

    public void f(String str) {
        this.f26120e = str;
    }

    void g(int i10) {
        this.f26118c.u(i10);
    }

    public void h(s3.a aVar) {
        if (this.f26117b != aVar.d()) {
            throw new IllegalArgumentException(String.format("Uri data source does not match model data source (%s =/= %s).", aVar.d(), this.f26117b));
        }
        this.f26119d = aVar;
        this.f26118c.r(aVar);
    }

    public String toString() {
        return c();
    }
}
