package com.android.volley;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes.dex */
public class i extends Thread {

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue f6174a;

    /* renamed from: b, reason: collision with root package name */
    private final h f6175b;

    /* renamed from: c, reason: collision with root package name */
    private final b f6176c;

    /* renamed from: d, reason: collision with root package name */
    private final q f6177d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f6178e = false;

    public i(BlockingQueue blockingQueue, h hVar, b bVar, q qVar) {
        this.f6174a = blockingQueue;
        this.f6175b = hVar;
        this.f6176c = bVar;
        this.f6177d = qVar;
    }

    private void a(n nVar) {
        TrafficStats.setThreadStatsTag(nVar.getTrafficStatsTag());
    }

    private void b(n nVar, u uVar) {
        this.f6177d.c(nVar, nVar.parseNetworkError(uVar));
    }

    private void c() {
        d((n) this.f6174a.take());
    }

    void d(n nVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        nVar.sendEvent(3);
        try {
            try {
                try {
                    nVar.addMarker("network-queue-take");
                } catch (u e10) {
                    e10.a(SystemClock.elapsedRealtime() - elapsedRealtime);
                    b(nVar, e10);
                    nVar.notifyListenerResponseNotUsable();
                }
            } catch (Exception e11) {
                v.d(e11, "Unhandled exception %s", e11.toString());
                u uVar = new u(e11);
                uVar.a(SystemClock.elapsedRealtime() - elapsedRealtime);
                this.f6177d.c(nVar, uVar);
                nVar.notifyListenerResponseNotUsable();
            }
            if (nVar.isCanceled()) {
                nVar.finish("network-discard-cancelled");
                nVar.notifyListenerResponseNotUsable();
                return;
            }
            a(nVar);
            k a10 = this.f6175b.a(nVar);
            nVar.addMarker("network-http-complete");
            if (a10.f6183e && nVar.hasHadResponseDelivered()) {
                nVar.finish("not-modified");
                nVar.notifyListenerResponseNotUsable();
                return;
            }
            p parseNetworkResponse = nVar.parseNetworkResponse(a10);
            nVar.addMarker("network-parse-complete");
            if (nVar.shouldCache() && parseNetworkResponse.f6205b != null) {
                this.f6176c.b(nVar.getCacheKey(), parseNetworkResponse.f6205b);
                nVar.addMarker("network-cache-written");
            }
            nVar.markDelivered();
            this.f6177d.a(nVar, parseNetworkResponse);
            nVar.notifyListenerResponseReceived(parseNetworkResponse);
        } finally {
            nVar.sendEvent(4);
        }
    }

    public void e() {
        this.f6178e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                c();
            } catch (InterruptedException unused) {
                if (this.f6178e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                v.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
