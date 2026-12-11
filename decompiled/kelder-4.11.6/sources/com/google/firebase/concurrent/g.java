package com.google.firebase.concurrent;

import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.perf.session.gauges.CpuGaugeCollector;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.session.gauges.MemoryGaugeCollector;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import j2.InterfaceC1471g;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Provider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8081a;

    public /* synthetic */ g(int i5) {
        this.f8081a = i5;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        ScheduledExecutorService lambda$static$0;
        ScheduledExecutorService lambda$static$1;
        ScheduledExecutorService lambda$static$2;
        ScheduledExecutorService lambda$static$3;
        InterfaceC1471g lambda$clearTransportFactoryForTest$12;
        InterfaceC1471g lambda$static$02;
        CpuGaugeCollector lambda$new$0;
        MemoryGaugeCollector lambda$new$1;
        AnalyticsConnector lambda$getFetchHandler$0;
        switch (this.f8081a) {
            case 0:
                lambda$static$0 = ExecutorsRegistrar.lambda$static$0();
                return lambda$static$0;
            case 1:
                lambda$static$1 = ExecutorsRegistrar.lambda$static$1();
                return lambda$static$1;
            case 2:
                lambda$static$2 = ExecutorsRegistrar.lambda$static$2();
                return lambda$static$2;
            case 3:
                lambda$static$3 = ExecutorsRegistrar.lambda$static$3();
                return lambda$static$3;
            case 4:
                lambda$clearTransportFactoryForTest$12 = FirebaseMessaging.lambda$clearTransportFactoryForTest$12();
                return lambda$clearTransportFactoryForTest$12;
            case 5:
                lambda$static$02 = FirebaseMessaging.lambda$static$0();
                return lambda$static$02;
            case 6:
                return Executors.newSingleThreadScheduledExecutor();
            case 7:
                lambda$new$0 = GaugeManager.lambda$new$0();
                return lambda$new$0;
            case 8:
                lambda$new$1 = GaugeManager.lambda$new$1();
                return lambda$new$1;
            default:
                lambda$getFetchHandler$0 = RemoteConfigComponent.lambda$getFetchHandler$0();
                return lambda$getFetchHandler$0;
        }
    }
}
