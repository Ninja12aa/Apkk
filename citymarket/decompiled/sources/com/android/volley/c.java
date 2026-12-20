package com.android.volley;

import android.os.Process;
import com.android.volley.b;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes.dex */
public class c extends Thread {

    /* renamed from: g, reason: collision with root package name */
    private static final boolean f6153g = v.f6245b;

    /* renamed from: a, reason: collision with root package name */
    private final BlockingQueue f6154a;

    /* renamed from: b, reason: collision with root package name */
    private final BlockingQueue f6155b;

    /* renamed from: c, reason: collision with root package name */
    private final b f6156c;

    /* renamed from: d, reason: collision with root package name */
    private final q f6157d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f6158e = false;

    /* renamed from: f, reason: collision with root package name */
    private final w f6159f;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f6160a;

        a(n nVar) {
            this.f6160a = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.f6155b.put(this.f6160a);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public c(BlockingQueue blockingQueue, BlockingQueue blockingQueue2, b bVar, q qVar) {
        this.f6154a = blockingQueue;
        this.f6155b = blockingQueue2;
        this.f6156c = bVar;
        this.f6157d = qVar;
        this.f6159f = new w(this, blockingQueue2, qVar);
    }

    private void b() {
        c((n) this.f6154a.take());
    }

    void c(n nVar) {
        q qVar;
        nVar.addMarker("cache-queue-take");
        nVar.sendEvent(1);
        try {
            if (nVar.isCanceled()) {
                nVar.finish("cache-discard-canceled");
                return;
            }
            b.a aVar = this.f6156c.get(nVar.getCacheKey());
            if (aVar == null) {
                nVar.addMarker("cache-miss");
                if (!this.f6159f.c(nVar)) {
                    this.f6155b.put(nVar);
                }
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (aVar.b(currentTimeMillis)) {
                nVar.addMarker("cache-hit-expired");
                nVar.setCacheEntry(aVar);
                if (!this.f6159f.c(nVar)) {
                    this.f6155b.put(nVar);
                }
                return;
            }
            nVar.addMarker("cache-hit");
            p parseNetworkResponse = nVar.parseNetworkResponse(new k(aVar.f6145a, aVar.f6151g));
            nVar.addMarker("cache-hit-parsed");
            if (!parseNetworkResponse.b()) {
                nVar.addMarker("cache-parsing-failed");
                this.f6156c.a(nVar.getCacheKey(), true);
                nVar.setCacheEntry(null);
                if (!this.f6159f.c(nVar)) {
                    this.f6155b.put(nVar);
                }
                return;
            }
            if (aVar.c(currentTimeMillis)) {
                nVar.addMarker("cache-hit-refresh-needed");
                nVar.setCacheEntry(aVar);
                parseNetworkResponse.f6207d = true;
                if (!this.f6159f.c(nVar)) {
                    this.f6157d.b(nVar, parseNetworkResponse, new a(nVar));
                }
                qVar = this.f6157d;
            } else {
                qVar = this.f6157d;
            }
            qVar.a(nVar, parseNetworkResponse);
        } finally {
            nVar.sendEvent(2);
        }
    }

    public void d() {
        this.f6158e = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (f6153g) {
            v.e("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f6156c.initialize();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f6158e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                v.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
