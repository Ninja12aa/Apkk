package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.backends.e;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.WallTime;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6856a;

    /* renamed from: b, reason: collision with root package name */
    private final BackendRegistry f6857b;

    /* renamed from: c, reason: collision with root package name */
    private final EventStore f6858c;

    /* renamed from: d, reason: collision with root package name */
    private final WorkScheduler f6859d;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f6860e;

    /* renamed from: f, reason: collision with root package name */
    private final SynchronizationGuard f6861f;

    /* renamed from: g, reason: collision with root package name */
    private final Clock f6862g;

    @Inject
    public l(Context context, BackendRegistry backendRegistry, EventStore eventStore, WorkScheduler workScheduler, Executor executor, SynchronizationGuard synchronizationGuard, @WallTime Clock clock) {
        this.f6856a = context;
        this.f6857b = backendRegistry;
        this.f6858c = eventStore;
        this.f6859d = workScheduler;
        this.f6860e = executor;
        this.f6861f = synchronizationGuard;
        this.f6862g = clock;
    }

    public static /* synthetic */ Object a(l lVar, com.google.android.datatransport.runtime.backends.e eVar, Iterable iterable, com.google.android.datatransport.runtime.k kVar, int i6) {
        lVar.getClass();
        if (eVar.c() == e.a.TRANSIENT_ERROR) {
            lVar.f6858c.l0(iterable);
            lVar.f6859d.a(kVar, i6 + 1);
            return null;
        }
        lVar.f6858c.g(iterable);
        if (eVar.c() == e.a.OK) {
            lVar.f6858c.t(kVar, lVar.f6862g.a() + eVar.b());
        }
        if (lVar.f6858c.k0(kVar)) {
            lVar.f6859d.b(kVar, 1, true);
            return null;
        }
        return null;
    }

    public static /* synthetic */ Object b(l lVar, com.google.android.datatransport.runtime.k kVar, int i6) {
        lVar.f6859d.a(kVar, i6 + 1);
        return null;
    }

    public static /* synthetic */ void c(final l lVar, final com.google.android.datatransport.runtime.k kVar, final int i6, Runnable runnable) {
        lVar.getClass();
        try {
            try {
                SynchronizationGuard synchronizationGuard = lVar.f6861f;
                final EventStore eventStore = lVar.f6858c;
                Objects.requireNonNull(eventStore);
                synchronizationGuard.b(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.h
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return Integer.valueOf(EventStore.this.e());
                    }
                });
                if (!lVar.e()) {
                    lVar.f6861f.b(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.i
                        @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                        public final Object execute() {
                            return l.b(l.this, kVar, i6);
                        }
                    });
                } else {
                    lVar.f(kVar, i6);
                }
                runnable.run();
            } catch (i1.a unused) {
                lVar.f6859d.a(kVar, i6 + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    boolean e() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f6856a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    void f(final com.google.android.datatransport.runtime.k kVar, final int i6) {
        com.google.android.datatransport.runtime.backends.e a7;
        TransportBackend a8 = this.f6857b.a(kVar.b());
        final Iterable iterable = (Iterable) this.f6861f.b(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.j
            @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
            public final Object execute() {
                Iterable q6;
                q6 = l.this.f6858c.q(kVar);
                return q6;
            }
        });
        if (!iterable.iterator().hasNext()) {
            return;
        }
        if (a8 == null) {
            f1.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", kVar);
            a7 = com.google.android.datatransport.runtime.backends.e.a();
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((com.google.android.datatransport.runtime.scheduling.persistence.h) it.next()).b());
            }
            a7 = a8.a(com.google.android.datatransport.runtime.backends.d.a().b(arrayList).c(kVar.c()).a());
        }
        final com.google.android.datatransport.runtime.backends.e eVar = a7;
        this.f6861f.b(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.k
            @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
            public final Object execute() {
                return l.a(l.this, eVar, iterable, kVar, i6);
            }
        });
    }

    public void g(final com.google.android.datatransport.runtime.k kVar, final int i6, final Runnable runnable) {
        this.f6860e.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.g
            @Override // java.lang.Runnable
            public final void run() {
                l.c(l.this, kVar, i6, runnable);
            }
        });
    }
}
