package x2;

import g3.q;

/* loaded from: classes.dex */
public class g1 extends b {

    /* renamed from: h, reason: collision with root package name */
    private final String f35933h;

    /* renamed from: i, reason: collision with root package name */
    private final String f35934i;

    /* renamed from: j, reason: collision with root package name */
    private final String f35935j;

    protected g1(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35933h = aVar.k("@executeNamespace");
        this.f35934i = aVar.k("@executeMethod");
        this.f35935j = aVar.k("@returnValue");
    }

    public static boolean L(e3.a aVar) {
        return u3.g0.f34473r.i(aVar.k("@executeNamespace")) && u3.g0.f34473r.i(aVar.k("@executeMethod"));
    }

    @Override // x2.b
    public boolean d() {
        Integer num;
        u3.g0.f34465j.b(" Sync method " + this.f35933h + " " + this.f35934i);
        if (this.f35934i.equalsIgnoreCase("send")) {
            u3.g0.f34465j.b("callOfflineReplicator (Sync.Send) from Action Do ");
            num = Integer.valueOf(w3.c.c());
        } else {
            num = null;
        }
        if (this.f35934i.equalsIgnoreCase("receive")) {
            u3.g0.f34465j.b("callSynchronizer (Sync.Receive) from Action Do ");
            num = Integer.valueOf(u3.g0.f34474s.g(true, true));
        }
        if (this.f35934i.equalsIgnoreCase("serverstatus")) {
            num = Integer.valueOf(u3.g0.f34474s.p());
        }
        if (this.f35934i.equalsIgnoreCase("ResetOfflineDatabase")) {
            l3.l.g(u3.g0.f34456a.get());
        }
        if (this.f35934i.equalsIgnoreCase("SetSendCheckpoint")) {
            num = Integer.valueOf(u3.g0.f34474s.e());
        }
        if (num != null) {
            F(this.f35935j, q.b.H(num));
        }
        return true;
    }

    @Override // x2.b
    public String r() {
        return "";
    }
}
