package h1;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.k;
import com.google.android.datatransport.runtime.o;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements Scheduler {

    /* renamed from: f, reason: collision with root package name */
    private static final Logger f11937f = Logger.getLogger(o.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final WorkScheduler f11938a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f11939b;

    /* renamed from: c, reason: collision with root package name */
    private final BackendRegistry f11940c;

    /* renamed from: d, reason: collision with root package name */
    private final EventStore f11941d;

    /* renamed from: e, reason: collision with root package name */
    private final SynchronizationGuard f11942e;

    @Inject
    public c(Executor executor, BackendRegistry backendRegistry, WorkScheduler workScheduler, EventStore eventStore, SynchronizationGuard synchronizationGuard) {
        this.f11939b = executor;
        this.f11940c = backendRegistry;
        this.f11938a = workScheduler;
        this.f11941d = eventStore;
        this.f11942e = synchronizationGuard;
    }

    public static /* synthetic */ Object b(c cVar, k kVar, com.google.android.datatransport.runtime.f fVar) {
        cVar.f11941d.c0(kVar, fVar);
        cVar.f11938a.a(kVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final k kVar, TransportScheduleCallback transportScheduleCallback, com.google.android.datatransport.runtime.f fVar) {
        cVar.getClass();
        try {
            TransportBackend a7 = cVar.f11940c.a(kVar.b());
            if (a7 == null) {
                String format = String.format("Transport backend '%s' is not registered", kVar.b());
                f11937f.warning(format);
                transportScheduleCallback.a(new IllegalArgumentException(format));
            } else {
                final com.google.android.datatransport.runtime.f b7 = a7.b(fVar);
                cVar.f11942e.b(new SynchronizationGuard.CriticalSection() { // from class: h1.b
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        return c.b(c.this, kVar, b7);
                    }
                });
                transportScheduleCallback.a(null);
            }
        } catch (Exception e6) {
            f11937f.warning("Error scheduling event " + e6.getMessage());
            transportScheduleCallback.a(e6);
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.Scheduler
    public void a(final k kVar, final com.google.android.datatransport.runtime.f fVar, final TransportScheduleCallback transportScheduleCallback) {
        this.f11939b.execute(new Runnable() { // from class: h1.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(c.this, kVar, transportScheduleCallback, fVar);
            }
        });
    }
}
