package U1;

import N1.G;
import N1.q;
import V1.r;
import V1.u;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f8264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f8265b;

    public b(c cVar, String str) {
        this.f8265b = cVar;
        this.f8264a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar;
        q qVar = this.f8265b.f8267a.f4886f;
        String str = this.f8264a;
        synchronized (qVar.f4953l) {
            try {
                G g10 = (G) qVar.f4947f.get(str);
                if (g10 == null) {
                    g10 = (G) qVar.f4948g.get(str);
                }
                rVar = g10 != null ? g10.f4901e : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (rVar == null || !rVar.b()) {
            return;
        }
        synchronized (this.f8265b.f8269c) {
            this.f8265b.f8272f.put(u.a(rVar), rVar);
            this.f8265b.f8273g.add(rVar);
            c cVar = this.f8265b;
            ((R1.e) cVar.f8274h).b(cVar.f8273g);
        }
    }
}
