package p4;

/* loaded from: classes.dex */
public final class m extends k {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f14927b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14928c;

    public /* synthetic */ m(Object obj, int i9) {
        this.f14927b = i9;
        this.f14928c = obj;
    }

    @Override // p4.k
    public final void a() {
        switch (this.f14927b) {
            case 0:
                synchronized (((p) this.f14928c).f14939f) {
                    try {
                        if (((p) this.f14928c).f14944k.get() > 0 && ((p) this.f14928c).f14944k.decrementAndGet() > 0) {
                            ((p) this.f14928c).f14935b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        p pVar = (p) this.f14928c;
                        if (pVar.m != null) {
                            pVar.f14935b.d("Unbind from service.", new Object[0]);
                            p pVar2 = (p) this.f14928c;
                            pVar2.f14934a.unbindService(pVar2.l);
                            p pVar3 = (p) this.f14928c;
                            pVar3.f14940g = false;
                            pVar3.m = null;
                            pVar3.l = null;
                        }
                        ((p) this.f14928c).d();
                        return;
                    } finally {
                    }
                }
            default:
                p pVar4 = (p) ((o) this.f14928c).f14932b;
                pVar4.f14935b.d("unlinkToDeath", new Object[0]);
                pVar4.m.asBinder().unlinkToDeath(pVar4.f14943j, 0);
                pVar4.m = null;
                pVar4.f14940g = false;
                return;
        }
    }
}
