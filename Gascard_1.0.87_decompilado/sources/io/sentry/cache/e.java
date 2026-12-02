package io.sentry.cache;

import io.sentry.Breadcrumb;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9823H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ PersistingScopeObserver f9824L;

    public /* synthetic */ e(PersistingScopeObserver persistingScopeObserver, int i6) {
        this.f9823H = i6;
        this.f9824L = persistingScopeObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isEmpty;
        boolean isEmpty2;
        switch (this.f9823H) {
            case 0:
                PersistingScopeObserver persistingScopeObserver = this.f9824L;
                ConcurrentLinkedQueue concurrentLinkedQueue = persistingScopeObserver.f9808d;
                ConcurrentHashMap concurrentHashMap = persistingScopeObserver.f9807c;
                AtomicBoolean atomicBoolean = persistingScopeObserver.f9809e;
                try {
                    try {
                        new e(persistingScopeObserver, 1).run();
                    } catch (Throwable th) {
                        persistingScopeObserver.f9805a.getLogger().E(SentryLevel.ERROR, "Serialization task failed", th);
                    }
                    if (isEmpty) {
                        if (isEmpty2) {
                            return;
                        }
                    }
                    return;
                } finally {
                    atomicBoolean.set(false);
                    if (!concurrentHashMap.isEmpty() || !concurrentLinkedQueue.isEmpty()) {
                        persistingScopeObserver.l();
                    }
                }
            default:
                PersistingScopeObserver persistingScopeObserver2 = this.f9824L;
                SentryAndroidOptions sentryAndroidOptions = persistingScopeObserver2.f9805a;
                ConcurrentHashMap concurrentHashMap2 = persistingScopeObserver2.f9807c;
                for (String str : concurrentHashMap2.keySet()) {
                    Object remove = concurrentHashMap2.remove(str);
                    if (remove != null) {
                        if (remove == PersistingScopeObserver.f9803g) {
                            persistingScopeObserver2.i(str);
                        } else {
                            b.d(sentryAndroidOptions, remove, ".scope-cache", str);
                        }
                    }
                }
                io.sentry.cache.tape.e eVar = (io.sentry.cache.tape.e) persistingScopeObserver2.f9806b.a();
                boolean z3 = false;
                while (true) {
                    Object poll = persistingScopeObserver2.f9808d.poll();
                    if (poll != null) {
                        try {
                            if (poll == PersistingScopeObserver.f9804h) {
                                eVar.clear();
                            } else {
                                eVar.P((Breadcrumb) poll);
                            }
                            z3 = true;
                        } catch (IOException e5) {
                            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to apply breadcrumb change to file queue", e5);
                        }
                    } else {
                        if (z3) {
                            try {
                                eVar.S();
                                return;
                            } catch (IOException e6) {
                                sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to sync breadcrumbs file queue", e6);
                                return;
                            }
                        }
                        return;
                    }
                }
        }
    }
}
