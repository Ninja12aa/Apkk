package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class o implements TransportInternal {

    /* renamed from: e, reason: collision with root package name */
    private static volatile TransportRuntimeComponent f6817e;

    /* renamed from: a, reason: collision with root package name */
    private final Clock f6818a;

    /* renamed from: b, reason: collision with root package name */
    private final Clock f6819b;

    /* renamed from: c, reason: collision with root package name */
    private final Scheduler f6820c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.jobscheduling.l f6821d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public o(@WallTime Clock clock, @Monotonic Clock clock2, Scheduler scheduler, com.google.android.datatransport.runtime.scheduling.jobscheduling.l lVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.o oVar) {
        this.f6818a = clock;
        this.f6819b = clock2;
        this.f6820c = scheduler;
        this.f6821d = lVar;
        oVar.c();
    }

    private f b(j jVar) {
        return f.a().i(this.f6818a.a()).k(this.f6819b.a()).j(jVar.g()).h(new e(jVar.b(), jVar.d())).g(jVar.c().a()).d();
    }

    public static o c() {
        TransportRuntimeComponent transportRuntimeComponent = f6817e;
        if (transportRuntimeComponent != null) {
            return transportRuntimeComponent.c();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(Destination destination) {
        if (destination instanceof EncodedDestination) {
            return DesugarCollections.unmodifiableSet(((EncodedDestination) destination).a());
        }
        return Collections.singleton(c1.b.b("proto"));
    }

    public static void f(Context context) {
        if (f6817e == null) {
            synchronized (o.class) {
                try {
                    if (f6817e == null) {
                        f6817e = d.j().setApplicationContext(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.datatransport.runtime.TransportInternal
    public void a(j jVar, TransportScheduleCallback transportScheduleCallback) {
        this.f6820c.a(jVar.f().e(jVar.c().c()), b(jVar), transportScheduleCallback);
    }

    public com.google.android.datatransport.runtime.scheduling.jobscheduling.l e() {
        return this.f6821d;
    }

    public TransportFactory g(Destination destination) {
        return new l(d(destination), k.a().b(destination.getName()).c(destination.getExtras()).a(), this);
    }
}
