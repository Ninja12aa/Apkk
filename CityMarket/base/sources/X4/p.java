package X4;

import java.util.HashMap;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class p<T> implements U4.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U4.c f9416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U4.h<T, byte[]> f9417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f9418e;

    public p(n nVar, String str, U4.c cVar, U4.h<T, byte[]> hVar, q qVar) {
        this.f9414a = nVar;
        this.f9415b = str;
        this.f9416c = cVar;
        this.f9417d = hVar;
        this.f9418e = qVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U4.i
    public final void a(U4.d<T> dVar, U4.k kVar) {
        c.b bVar = new c.b();
        n nVar = this.f9414a;
        if (nVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        bVar.f9385a = nVar;
        if (dVar == 0) {
            throw new NullPointerException("Null event");
        }
        bVar.f9387c = dVar;
        String str = this.f9415b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        bVar.f9386b = str;
        U4.h<T, byte[]> hVar = this.f9417d;
        if (hVar == null) {
            throw new NullPointerException("Null transformer");
        }
        bVar.f9388d = hVar;
        U4.c cVar = this.f9416c;
        if (cVar == null) {
            throw new NullPointerException("Null encoding");
        }
        bVar.f9389e = cVar;
        String strL = bVar.f9389e == null ? androidx.camera.camera2.pipe.internal.j.l("", " encoding") : "";
        if (!strL.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strL));
        }
        c cVar2 = new c(bVar.f9385a, bVar.f9386b, bVar.f9387c, bVar.f9388d, bVar.f9389e);
        r rVar = (r) this.f9418e;
        rVar.getClass();
        U4.d<?> dVar2 = cVar2.f9382c;
        n nVarE = cVar2.f9380a.e(dVar2.d());
        b.C0127b c0127b = new b.C0127b();
        c0127b.f9373f = new HashMap();
        c0127b.f9371d = Long.valueOf(rVar.f9420a.a());
        c0127b.f9372e = Long.valueOf(rVar.f9421b.a());
        String str2 = cVar2.f9381b;
        if (str2 == null) {
            throw new NullPointerException("Null transportName");
        }
        c0127b.f9368a = str2;
        c0127b.f9370c = new h(cVar2.f9384e, cVar2.f9383d.apply(dVar2.c()));
        c0127b.f9369b = dVar2.a();
        if (dVar2.e() != null && dVar2.e().a() != null) {
            c0127b.f9374g = dVar2.e().a();
        }
        if (dVar2.b() != null) {
            U4.e eVarB = dVar2.b();
            if (eVarB.d() != null) {
                c0127b.f9375h = eVarB.d();
            }
            if (eVarB.e() != null) {
                c0127b.f9379l = eVarB.e();
            }
            if (eVarB.a() != null) {
                c0127b.f9376i = eVarB.a();
            }
            if (eVarB.b() != null) {
                c0127b.f9377j = eVarB.b();
            }
            if (eVarB.c() != null) {
                c0127b.f9378k = eVarB.c();
            }
        }
        rVar.f9422c.a(nVarE, c0127b.c(), kVar);
    }

    @Override // U4.i
    public final void b(U4.d<T> dVar) {
        a(dVar, new Dc.a(18));
    }
}
