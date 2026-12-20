package W1;

import N1.C;
import N1.G;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N1.o f8753a = new N1.o();

    public static void a(C c10, String str) {
        G g10;
        boolean z10;
        WorkDatabase workDatabase = c10.f4883c;
        V1.s sVarV = workDatabase.v();
        V1.b bVarQ = workDatabase.q();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo$State workInfo$StateP = sVarV.p(str2);
            if (workInfo$StateP != WorkInfo$State.SUCCEEDED && workInfo$StateP != WorkInfo$State.FAILED) {
                sVarV.l(str2, WorkInfo$State.CANCELLED);
            }
            linkedList.addAll(bVarQ.a(str2));
        }
        N1.q qVar = c10.f4886f;
        synchronized (qVar.f4953l) {
            try {
                androidx.work.l.e().a(N1.q.f4941m, "Processor cancelling " + str);
                qVar.f4951j.add(str);
                g10 = (G) qVar.f4947f.remove(str);
                z10 = g10 != null;
                if (g10 == null) {
                    g10 = (G) qVar.f4948g.remove(str);
                }
                if (g10 != null) {
                    qVar.f4949h.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        N1.q.c(g10, str);
        if (z10) {
            qVar.i();
        }
        Iterator<N1.s> it = c10.f4885e.iterator();
        while (it.hasNext()) {
            it.next().c(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        N1.o oVar = this.f8753a;
        try {
            b();
            oVar.a(androidx.work.n.f16168a);
        } catch (Throwable th) {
            oVar.a(new androidx.work.n.b.a(th));
        }
    }
}
