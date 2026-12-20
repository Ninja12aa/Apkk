package cd;

import nc.a1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;

/* loaded from: classes3.dex */
public class d extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final int f5958a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5959b;

    /* renamed from: c, reason: collision with root package name */
    private final wd.a f5960c;

    public d(int i10, int i11, wd.a aVar) {
        this.f5958a = i10;
        this.f5959b = i11;
        this.f5960c = new wd.a(aVar);
    }

    public static d v(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(new nc.k(this.f5958a));
        eVar.a(new nc.k(this.f5959b));
        eVar.a(new w0(this.f5960c.c()));
        return new a1(eVar);
    }

    public wd.a u() {
        return new wd.a(this.f5960c);
    }

    public int w() {
        return this.f5958a;
    }

    public int x() {
        return this.f5959b;
    }

    private d(t tVar) {
        this.f5958a = ((nc.k) tVar.D(0)).J();
        this.f5959b = ((nc.k) tVar.D(1)).J();
        this.f5960c = new wd.a(((o) tVar.D(2)).E());
    }
}
