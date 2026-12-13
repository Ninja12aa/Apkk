package v4;

/* loaded from: classes.dex */
public final class c extends z {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f17112t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f17113u;

    public /* synthetic */ c(Object obj, int i9) {
        this.f17112t = i9;
        this.f17113u = obj;
    }

    @Override // v4.z
    public final void b() {
        switch (this.f17112t) {
            case 0:
                d dVar = (d) ((p4.o) this.f17113u).f14932b;
                dVar.f17116b.b("unlinkToDeath", new Object[0]);
                dVar.f17126n.asBinder().unlinkToDeath(dVar.f17125k, 0);
                dVar.f17126n = null;
                dVar.f17121g = false;
                return;
            default:
                synchronized (((d) this.f17113u).f17120f) {
                    try {
                        if (((d) this.f17113u).l.get() > 0 && ((d) this.f17113u).l.decrementAndGet() > 0) {
                            ((d) this.f17113u).f17116b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        d dVar2 = (d) this.f17113u;
                        if (dVar2.f17126n != null) {
                            dVar2.f17116b.b("Unbind from service.", new Object[0]);
                            d dVar3 = (d) this.f17113u;
                            dVar3.f17115a.unbindService(dVar3.m);
                            d dVar4 = (d) this.f17113u;
                            dVar4.f17121g = false;
                            dVar4.f17126n = null;
                            dVar4.m = null;
                        }
                        ((d) this.f17113u).e();
                        return;
                    } finally {
                    }
                }
        }
    }
}
