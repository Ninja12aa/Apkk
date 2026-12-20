package cd;

import nc.a1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;

/* loaded from: classes3.dex */
public class a extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private int f5941a;

    /* renamed from: b, reason: collision with root package name */
    private int f5942b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f5943c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f5944d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f5945e;

    /* renamed from: f, reason: collision with root package name */
    private tc.a f5946f;

    public a(int i10, int i11, wd.b bVar, wd.i iVar, wd.h hVar, tc.a aVar) {
        this.f5941a = i10;
        this.f5942b = i11;
        this.f5943c = bVar.e();
        this.f5944d = iVar.h();
        this.f5945e = hVar.a();
        this.f5946f = aVar;
    }

    public static a x(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(t.C(obj));
        }
        return null;
    }

    public wd.h A() {
        return new wd.h(this.f5945e);
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(new nc.k(this.f5941a));
        eVar.a(new nc.k(this.f5942b));
        eVar.a(new w0(this.f5943c));
        eVar.a(new w0(this.f5944d));
        eVar.a(new w0(this.f5945e));
        eVar.a(this.f5946f);
        return new a1(eVar);
    }

    public tc.a u() {
        return this.f5946f;
    }

    public wd.b v() {
        return new wd.b(this.f5943c);
    }

    public wd.i w() {
        return new wd.i(v(), this.f5944d);
    }

    public int y() {
        return this.f5942b;
    }

    public int z() {
        return this.f5941a;
    }

    private a(t tVar) {
        this.f5941a = ((nc.k) tVar.D(0)).J();
        this.f5942b = ((nc.k) tVar.D(1)).J();
        this.f5943c = ((o) tVar.D(2)).E();
        this.f5944d = ((o) tVar.D(3)).E();
        this.f5945e = ((o) tVar.D(4)).E();
        this.f5946f = tc.a.v(tVar.D(5));
    }
}
