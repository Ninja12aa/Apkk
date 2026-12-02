package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class TransportRuntime_Factory implements Factory<o> {
    private final Provider<Clock> eventClockProvider;
    private final Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.o> initializerProvider;
    private final Provider<Scheduler> schedulerProvider;
    private final Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.l> uploaderProvider;
    private final Provider<Clock> uptimeClockProvider;

    public TransportRuntime_Factory(Provider<Clock> provider, Provider<Clock> provider2, Provider<Scheduler> provider3, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.l> provider4, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.o> provider5) {
        this.eventClockProvider = provider;
        this.uptimeClockProvider = provider2;
        this.schedulerProvider = provider3;
        this.uploaderProvider = provider4;
        this.initializerProvider = provider5;
    }

    public static TransportRuntime_Factory create(Provider<Clock> provider, Provider<Clock> provider2, Provider<Scheduler> provider3, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.l> provider4, Provider<com.google.android.datatransport.runtime.scheduling.jobscheduling.o> provider5) {
        return new TransportRuntime_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static o newInstance(Clock clock, Clock clock2, Scheduler scheduler, com.google.android.datatransport.runtime.scheduling.jobscheduling.l lVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.o oVar) {
        return new o(clock, clock2, scheduler, lVar, oVar);
    }

    @Override // javax.inject.Provider
    public o get() {
        return newInstance((Clock) this.eventClockProvider.get(), (Clock) this.uptimeClockProvider.get(), (Scheduler) this.schedulerProvider.get(), (com.google.android.datatransport.runtime.scheduling.jobscheduling.l) this.uploaderProvider.get(), (com.google.android.datatransport.runtime.scheduling.jobscheduling.o) this.initializerProvider.get());
    }
}
