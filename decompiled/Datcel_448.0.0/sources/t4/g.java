package t4;

import p4.o;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16309b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16310c;

    public /* synthetic */ g(Object obj, int i9) {
        this.f16309b = i9;
        this.f16310c = obj;
    }

    @Override // t4.e
    public final void a() {
        switch (this.f16309b) {
            case 0:
                synchronized (((h) this.f16310c).f16317f) {
                    try {
                        if (((h) this.f16310c).f16322k.get() > 0 && ((h) this.f16310c).f16322k.decrementAndGet() > 0) {
                            ((h) this.f16310c).f16313b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        h hVar = (h) this.f16310c;
                        if (hVar.m != null) {
                            hVar.f16313b.d("Unbind from service.", new Object[0]);
                            h hVar2 = (h) this.f16310c;
                            hVar2.f16312a.unbindService(hVar2.l);
                            h hVar3 = (h) this.f16310c;
                            hVar3.f16318g = false;
                            hVar3.m = null;
                            hVar3.l = null;
                        }
                        ((h) this.f16310c).c();
                        return;
                    } finally {
                    }
                }
            default:
                h hVar4 = (h) ((o) this.f16310c).f14932b;
                hVar4.f16313b.d("unlinkToDeath", new Object[0]);
                hVar4.m.asBinder().unlinkToDeath(hVar4.f16321j, 0);
                hVar4.m = null;
                hVar4.f16318g = false;
                return;
        }
    }
}
