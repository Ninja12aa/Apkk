package com.google.firebase.components;

import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class r implements Subscriber, Publisher {

    /* renamed from: a, reason: collision with root package name */
    private final Map f10349a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Queue f10350b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private final Executor f10351c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(Executor executor) {
        this.f10351c = executor;
    }

    private synchronized Set e(a4.a aVar) {
        throw null;
    }

    @Override // com.google.firebase.events.Subscriber
    public void a(Class cls, EventHandler eventHandler) {
        b(cls, this.f10351c, eventHandler);
    }

    @Override // com.google.firebase.events.Subscriber
    public synchronized void b(Class cls, Executor executor, EventHandler eventHandler) {
        try {
            a0.b(cls);
            a0.b(eventHandler);
            a0.b(executor);
            if (!this.f10349a.containsKey(cls)) {
                this.f10349a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f10349a.get(cls)).put(eventHandler, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f10350b;
                if (queue != null) {
                    this.f10350b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                android.support.v4.media.session.a.a(it.next());
                f(null);
            }
        }
    }

    public void f(final a4.a aVar) {
        a0.b(aVar);
        synchronized (this) {
            try {
                Queue queue = this.f10350b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry entry : e(aVar)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, aVar) { // from class: com.google.firebase.components.q

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ Map.Entry f10348b;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((EventHandler) this.f10348b.getKey()).a(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
