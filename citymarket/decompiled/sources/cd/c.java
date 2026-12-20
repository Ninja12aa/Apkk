package cd;

import nc.a1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;

/* loaded from: classes3.dex */
public class c extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private int f5951a;

    /* renamed from: b, reason: collision with root package name */
    private int f5952b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f5953c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f5954d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f5955e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f5956f;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f5957g;

    public c(int i10, int i11, wd.b bVar, wd.i iVar, wd.h hVar, wd.h hVar2, wd.a aVar) {
        this.f5951a = i10;
        this.f5952b = i11;
        this.f5953c = bVar.e();
        this.f5954d = iVar.h();
        this.f5955e = aVar.c();
        this.f5956f = hVar.a();
        this.f5957g = hVar2.a();
    }

    public static c w(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(t.C(obj));
        }
        return null;
    }

    public wd.h A() {
        return new wd.h(this.f5957g);
    }

    public wd.a B() {
        return new wd.a(this.f5955e);
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(new nc.k(this.f5951a));
        eVar.a(new nc.k(this.f5952b));
        eVar.a(new w0(this.f5953c));
        eVar.a(new w0(this.f5954d));
        eVar.a(new w0(this.f5956f));
        eVar.a(new w0(this.f5957g));
        eVar.a(new w0(this.f5955e));
        return new a1(eVar);
    }

    public wd.b u() {
        return new wd.b(this.f5953c);
    }

    public wd.i v() {
        return new wd.i(u(), this.f5954d);
    }

    public int x() {
        return this.f5952b;
    }

    public int y() {
        return this.f5951a;
    }

    public wd.h z() {
        return new wd.h(this.f5956f);
    }

    private c(t tVar) {
        this.f5951a = ((nc.k) tVar.D(0)).J();
        this.f5952b = ((nc.k) tVar.D(1)).J();
        this.f5953c = ((o) tVar.D(2)).E();
        this.f5954d = ((o) tVar.D(3)).E();
        this.f5956f = ((o) tVar.D(4)).E();
        this.f5957g = ((o) tVar.D(5)).E();
        this.f5955e = ((o) tVar.D(6)).E();
    }
}
