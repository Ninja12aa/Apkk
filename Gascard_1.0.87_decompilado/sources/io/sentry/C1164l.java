package io.sentry;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1164l extends TimerTask {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ ArrayList f9962H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1168n f9963L;

    public C1164l(C1168n c1168n, ArrayList arrayList) {
        this.f9963L = c1168n;
        this.f9962H = arrayList;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        ITransaction iTransaction;
        this.f9962H.clear();
        C1186w0 c1186w0 = new C1186w0(this.f9963L.f9981g.getDateProvider().a().e());
        Iterator it = this.f9963L.f9978d.iterator();
        while (it.hasNext()) {
            ((G) it.next()).a(c1186w0);
        }
        for (C1166m c1166m : this.f9963L.f9977c.values()) {
            long j = c1186w0.f10460g;
            synchronized (c1166m.f9967a) {
                c1166m.f9967a.add(c1186w0);
            }
            if (c1166m.f9968b != null) {
                if (j > TimeUnit.MILLISECONDS.toNanos(30000L) + c1166m.f9969c && (iTransaction = c1166m.f9968b) != null) {
                    this.f9962H.add(iTransaction);
                }
            }
        }
        Iterator it2 = this.f9962H.iterator();
        while (it2.hasNext()) {
            this.f9963L.e((ITransaction) it2.next());
        }
    }
}
