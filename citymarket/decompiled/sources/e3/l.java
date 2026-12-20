package e3;

/* loaded from: classes.dex */
public class l extends h {

    /* renamed from: q, reason: collision with root package name */
    private final boolean f27150q;

    public l(t3.b bVar) {
        super(l1(bVar));
        b("Name", k1(bVar));
        this.f27150q = bVar.a("@isKey");
        j1(bVar.k("@internalType"));
    }

    private static String k1(t3.b bVar) {
        return l3.i.a(bVar.l("@attribute"));
    }

    private static g0 l1(t3.b bVar) {
        return u3.g0.f34456a.getDefinition().e(k1(bVar));
    }

    @Override // e3.h
    public boolean c1() {
        return this.f27150q;
    }
}
