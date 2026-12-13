package S0;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import v0.AbstractC1352O;
import y0.AbstractC1506a;

/* renamed from: S0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0262l extends AbstractC0251a {

    /* renamed from: u, reason: collision with root package name */
    public final HashMap f6108u = new HashMap();

    /* renamed from: v, reason: collision with root package name */
    public Handler f6109v;

    /* renamed from: w, reason: collision with root package name */
    public A0.B f6110w;

    public abstract void A(Object obj, AbstractC0251a abstractC0251a, AbstractC1352O abstractC1352O);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [S0.K, S0.i] */
    public final void B(final Object obj, AbstractC0251a abstractC0251a) {
        HashMap hashMap = this.f6108u;
        AbstractC1506a.c(!hashMap.containsKey(obj));
        ?? r12 = new K() { // from class: S0.i
            @Override // S0.K
            public final void a(AbstractC0251a abstractC0251a2, AbstractC1352O abstractC1352O) {
                AbstractC0262l.this.A(obj, abstractC0251a2, abstractC1352O);
            }
        };
        C0260j c0260j = new C0260j(this, obj);
        hashMap.put(obj, new C0261k(abstractC0251a, r12, c0260j));
        Handler handler = this.f6109v;
        handler.getClass();
        abstractC0251a.getClass();
        H0.f fVar = abstractC0251a.f5963c;
        fVar.getClass();
        O o8 = new O();
        o8.f5916a = handler;
        o8.f5917b = c0260j;
        fVar.f2489c.add(o8);
        this.f6109v.getClass();
        H0.f fVar2 = abstractC0251a.f5964d;
        fVar2.getClass();
        H0.e eVar = new H0.e();
        eVar.f2486a = c0260j;
        fVar2.f2489c.add(eVar);
        A0.B b9 = this.f6110w;
        D0.o oVar = this.f5967t;
        AbstractC1506a.j(oVar);
        abstractC0251a.m(r12, b9, oVar);
        if (this.f5962b.isEmpty()) {
            abstractC0251a.c(r12);
        }
    }

    @Override // S0.AbstractC0251a
    public void e() {
        for (C0261k c0261k : this.f6108u.values()) {
            c0261k.f6105a.c(c0261k.f6106b);
        }
    }

    @Override // S0.AbstractC0251a
    public void g() {
        for (C0261k c0261k : this.f6108u.values()) {
            c0261k.f6105a.f(c0261k.f6106b);
        }
    }

    @Override // S0.AbstractC0251a
    public void l() {
        Iterator it = this.f6108u.values().iterator();
        while (it.hasNext()) {
            ((C0261k) it.next()).f6105a.l();
        }
    }

    @Override // S0.AbstractC0251a
    public void t() {
        HashMap hashMap = this.f6108u;
        for (C0261k c0261k : hashMap.values()) {
            c0261k.f6105a.s(c0261k.f6106b);
            C0260j c0260j = c0261k.f6107c;
            AbstractC0251a abstractC0251a = c0261k.f6105a;
            abstractC0251a.v(c0260j);
            abstractC0251a.u(c0260j);
        }
        hashMap.clear();
    }

    public abstract J x(Object obj, J j9);

    public long y(Object obj, long j9) {
        return j9;
    }

    public int z(int i9, Object obj) {
        return i9;
    }
}
