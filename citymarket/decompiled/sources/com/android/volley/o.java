package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f6193a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f6194b;

    /* renamed from: c, reason: collision with root package name */
    private final PriorityBlockingQueue f6195c;

    /* renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue f6196d;

    /* renamed from: e, reason: collision with root package name */
    private final b f6197e;

    /* renamed from: f, reason: collision with root package name */
    private final h f6198f;

    /* renamed from: g, reason: collision with root package name */
    private final q f6199g;

    /* renamed from: h, reason: collision with root package name */
    private final i[] f6200h;

    /* renamed from: i, reason: collision with root package name */
    private c f6201i;

    /* renamed from: j, reason: collision with root package name */
    private final List f6202j;

    /* renamed from: k, reason: collision with root package name */
    private final List f6203k;

    public o(b bVar, h hVar) {
        this(bVar, hVar, 4);
    }

    public n a(n nVar) {
        nVar.setRequestQueue(this);
        synchronized (this.f6194b) {
            this.f6194b.add(nVar);
        }
        nVar.setSequence(d());
        nVar.addMarker("add-to-queue");
        e(nVar, 0);
        b(nVar);
        return nVar;
    }

    void b(n nVar) {
        if (nVar.shouldCache()) {
            this.f6195c.add(nVar);
        } else {
            f(nVar);
        }
    }

    void c(n nVar) {
        synchronized (this.f6194b) {
            this.f6194b.remove(nVar);
        }
        synchronized (this.f6202j) {
            Iterator it = this.f6202j.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }
        e(nVar, 5);
    }

    public int d() {
        return this.f6193a.incrementAndGet();
    }

    void e(n nVar, int i10) {
        synchronized (this.f6203k) {
            try {
                Iterator it = this.f6203k.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void f(n nVar) {
        this.f6196d.add(nVar);
    }

    public void g() {
        h();
        c cVar = new c(this.f6195c, this.f6196d, this.f6197e, this.f6199g);
        this.f6201i = cVar;
        cVar.start();
        for (int i10 = 0; i10 < this.f6200h.length; i10++) {
            i iVar = new i(this.f6196d, this.f6198f, this.f6197e, this.f6199g);
            this.f6200h[i10] = iVar;
            iVar.start();
        }
    }

    public void h() {
        c cVar = this.f6201i;
        if (cVar != null) {
            cVar.d();
        }
        for (i iVar : this.f6200h) {
            if (iVar != null) {
                iVar.e();
            }
        }
    }

    public o(b bVar, h hVar, int i10) {
        this(bVar, hVar, i10, new f(new Handler(Looper.getMainLooper())));
    }

    public o(b bVar, h hVar, int i10, q qVar) {
        this.f6193a = new AtomicInteger();
        this.f6194b = new HashSet();
        this.f6195c = new PriorityBlockingQueue();
        this.f6196d = new PriorityBlockingQueue();
        this.f6202j = new ArrayList();
        this.f6203k = new ArrayList();
        this.f6197e = bVar;
        this.f6198f = hVar;
        this.f6200h = new i[i10];
        this.f6199g = qVar;
    }
}
