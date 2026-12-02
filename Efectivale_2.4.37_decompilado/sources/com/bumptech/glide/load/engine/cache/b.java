package com.bumptech.glide.load.engine.cache;

import a1.j;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private final Map f6188a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final C0076b f6189b = new C0076b();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Lock f6190a = new ReentrantLock();

        /* renamed from: b, reason: collision with root package name */
        int f6191b;

        a() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.bumptech.glide.load.engine.cache.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0076b {

        /* renamed from: a, reason: collision with root package name */
        private final Queue f6192a = new ArrayDeque();

        C0076b() {
        }

        a a() {
            a aVar;
            synchronized (this.f6192a) {
                aVar = (a) this.f6192a.poll();
            }
            if (aVar == null) {
                return new a();
            }
            return aVar;
        }

        void b(a aVar) {
            synchronized (this.f6192a) {
                try {
                    if (this.f6192a.size() < 10) {
                        this.f6192a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) this.f6188a.get(str);
                if (aVar == null) {
                    aVar = this.f6189b.a();
                    this.f6188a.put(str, aVar);
                }
                aVar.f6191b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f6190a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) j.e((a) this.f6188a.get(str));
                int i6 = aVar.f6191b;
                if (i6 >= 1) {
                    int i7 = i6 - 1;
                    aVar.f6191b = i7;
                    if (i7 == 0) {
                        a aVar2 = (a) this.f6188a.remove(str);
                        if (aVar2.equals(aVar)) {
                            this.f6189b.b(aVar2);
                        } else {
                            throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                        }
                    }
                } else {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f6191b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f6190a.unlock();
    }
}
