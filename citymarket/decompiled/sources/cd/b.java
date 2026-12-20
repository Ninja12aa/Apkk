package cd;

import nc.a1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;

/* loaded from: classes3.dex */
public class b extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final int f5947a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5948b;

    /* renamed from: c, reason: collision with root package name */
    private final wd.a f5949c;

    /* renamed from: d, reason: collision with root package name */
    private final tc.a f5950d;

    public b(int i10, int i11, wd.a aVar, tc.a aVar2) {
        this.f5947a = i10;
        this.f5948b = i11;
        this.f5949c = new wd.a(aVar.c());
        this.f5950d = aVar2;
    }

    public static b w(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(new nc.k(this.f5947a));
        eVar.a(new nc.k(this.f5948b));
        eVar.a(new w0(this.f5949c.c()));
        eVar.a(this.f5950d);
        return new a1(eVar);
    }

    public tc.a u() {
        return this.f5950d;
    }

    public wd.a v() {
        return this.f5949c;
    }

    public int x() {
        return this.f5947a;
    }

    public int y() {
        return this.f5948b;
    }

    private b(t tVar) {
        this.f5947a = ((nc.k) tVar.D(0)).J();
        this.f5948b = ((nc.k) tVar.D(1)).J();
        this.f5949c = new wd.a(((o) tVar.D(2)).E());
        this.f5950d = tc.a.v(tVar.D(3));
    }
}
