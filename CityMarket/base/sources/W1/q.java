package W1;

import N1.C;
import N1.G;
import androidx.annotation.NonNull;
import java.util.Set;

/* JADX INFO: compiled from: StopWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f8772d = androidx.work.l.g("StopWorkRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f8773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N1.u f8774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8775c;

    public q(@NonNull C c10, @NonNull N1.u uVar, boolean z10) {
        this.f8773a = c10;
        this.f8774b = uVar;
        this.f8775c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zC;
        G g10;
        if (this.f8775c) {
            N1.q qVar = this.f8773a.f4886f;
            N1.u uVar = this.f8774b;
            qVar.getClass();
            String str = uVar.f4959a.f8436a;
            synchronized (qVar.f4953l) {
                try {
                    androidx.work.l.e().a(N1.q.f4941m, "Processor stopping foreground work " + str);
                    g10 = (G) qVar.f4947f.remove(str);
                    if (g10 != null) {
                        qVar.f4949h.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zC = N1.q.c(g10, str);
        } else {
            N1.q qVar2 = this.f8773a.f4886f;
            N1.u uVar2 = this.f8774b;
            qVar2.getClass();
            String str2 = uVar2.f4959a.f8436a;
            synchronized (qVar2.f4953l) {
                try {
                    G g11 = (G) qVar2.f4948g.remove(str2);
                    if (g11 == null) {
                        androidx.work.l.e().a(N1.q.f4941m, "WorkerWrapper could not be found for " + str2);
                    } else {
                        Set set = (Set) qVar2.f4949h.get(str2);
                        if (set != null && set.contains(uVar2)) {
                            androidx.work.l.e().a(N1.q.f4941m, "Processor stopping background work " + str2);
                            qVar2.f4949h.remove(str2);
                            zC = N1.q.c(g11, str2);
                        }
                    }
                    zC = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        androidx.work.l.e().a(f8772d, "StopWorkRunnable for " + this.f8774b.f4959a.f8436a + "; Processor.stopWork = " + zC);
    }
}
