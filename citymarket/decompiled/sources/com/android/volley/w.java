package com.android.volley;

import com.android.volley.b;
import com.android.volley.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes.dex */
class w implements n.b {

    /* renamed from: b, reason: collision with root package name */
    private final q f6254b;

    /* renamed from: d, reason: collision with root package name */
    private final c f6256d;

    /* renamed from: e, reason: collision with root package name */
    private final BlockingQueue f6257e;

    /* renamed from: a, reason: collision with root package name */
    private final Map f6253a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final o f6255c = null;

    w(c cVar, BlockingQueue blockingQueue, q qVar) {
        this.f6254b = qVar;
        this.f6256d = cVar;
        this.f6257e = blockingQueue;
    }

    @Override // com.android.volley.n.b
    public synchronized void a(n nVar) {
        BlockingQueue blockingQueue;
        try {
            String cacheKey = nVar.getCacheKey();
            List list = (List) this.f6253a.remove(cacheKey);
            if (list != null && !list.isEmpty()) {
                if (v.f6245b) {
                    v.e("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(list.size()), cacheKey);
                }
                n nVar2 = (n) list.remove(0);
                this.f6253a.put(cacheKey, list);
                nVar2.setNetworkRequestCompleteListener(this);
                o oVar = this.f6255c;
                if (oVar != null) {
                    oVar.f(nVar2);
                } else if (this.f6256d != null && (blockingQueue = this.f6257e) != null) {
                    try {
                        blockingQueue.put(nVar2);
                    } catch (InterruptedException e10) {
                        v.c("Couldn't add request to queue. %s", e10.toString());
                        Thread.currentThread().interrupt();
                        this.f6256d.d();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.volley.n.b
    public void b(n nVar, p pVar) {
        List list;
        b.a aVar = pVar.f6205b;
        if (aVar == null || aVar.a()) {
            a(nVar);
            return;
        }
        String cacheKey = nVar.getCacheKey();
        synchronized (this) {
            list = (List) this.f6253a.remove(cacheKey);
        }
        if (list != null) {
            if (v.f6245b) {
                v.e("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(list.size()), cacheKey);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f6254b.a((n) it.next(), pVar);
            }
        }
    }

    synchronized boolean c(n nVar) {
        try {
            String cacheKey = nVar.getCacheKey();
            if (!this.f6253a.containsKey(cacheKey)) {
                this.f6253a.put(cacheKey, null);
                nVar.setNetworkRequestCompleteListener(this);
                if (v.f6245b) {
                    v.b("new request, sending to network %s", cacheKey);
                }
                return false;
            }
            List list = (List) this.f6253a.get(cacheKey);
            if (list == null) {
                list = new ArrayList();
            }
            nVar.addMarker("waiting-for-response");
            list.add(nVar);
            this.f6253a.put(cacheKey, list);
            if (v.f6245b) {
                v.b("Request for cacheKey=%s is in flight, putting on hold.", cacheKey);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
