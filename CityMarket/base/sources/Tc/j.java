package Tc;

import Fc.q;

/* JADX INFO: compiled from: QueueDrainHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    private j() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean a(boolean z10, boolean z11, q qVar, Kc.e eVar, Gc.b bVar, Lc.q qVar2) {
        if (qVar2.f4627d) {
            eVar.clear();
            bVar.dispose();
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th = qVar2.f4629f;
        if (th != null) {
            eVar.clear();
            if (bVar != null) {
                bVar.dispose();
            }
            qVar.onError(th);
            return true;
        }
        if (!z11) {
            return false;
        }
        if (bVar != null) {
            bVar.dispose();
        }
        qVar.onComplete();
        return true;
    }

    public static void b(Kc.e eVar, q qVar, Gc.b bVar, Lc.q qVar2) {
        int iAddAndGet = 1;
        while (!a(qVar2.f4628e, eVar.isEmpty(), qVar, eVar, bVar, qVar2)) {
            while (true) {
                boolean z10 = qVar2.f4628e;
                T tPoll = eVar.poll();
                boolean z11 = tPoll == 0;
                if (a(z10, z11, qVar, eVar, bVar, qVar2)) {
                    return;
                }
                if (z11) {
                    break;
                } else {
                    qVar2.a(qVar, tPoll);
                }
            }
            iAddAndGet = qVar2.f4630a.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }
}
