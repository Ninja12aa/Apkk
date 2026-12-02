package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f6865a;

    /* renamed from: b, reason: collision with root package name */
    private final EventStore f6866b;

    /* renamed from: c, reason: collision with root package name */
    private final WorkScheduler f6867c;

    /* renamed from: d, reason: collision with root package name */
    private final SynchronizationGuard f6868d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public o(Executor executor, EventStore eventStore, WorkScheduler workScheduler, SynchronizationGuard synchronizationGuard) {
        this.f6865a = executor;
        this.f6866b = eventStore;
        this.f6867c = workScheduler;
        this.f6868d = synchronizationGuard;
    }

    public static /* synthetic */ Object a(o oVar) {
        Iterator it = oVar.f6866b.w().iterator();
        while (it.hasNext()) {
            oVar.f6867c.a((com.google.android.datatransport.runtime.k) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f6865a.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.m
            @Override // java.lang.Runnable
            public final void run() {
                r0.f6868d.b(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.n
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return o.a(o.this);
                    }
                });
            }
        });
    }
}
