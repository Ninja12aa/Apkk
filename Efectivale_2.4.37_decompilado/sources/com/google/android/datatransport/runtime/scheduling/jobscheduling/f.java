package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.c;
import com.google.android.datatransport.runtime.time.Clock;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Clock f6835a;

        /* renamed from: b, reason: collision with root package name */
        private Map f6836b = new HashMap();

        public a a(c1.d dVar, b bVar) {
            this.f6836b.put(dVar, bVar);
            return this;
        }

        public f b() {
            if (this.f6835a != null) {
                if (this.f6836b.keySet().size() >= c1.d.values().length) {
                    Map map = this.f6836b;
                    this.f6836b = new HashMap();
                    return f.d(this.f6835a, map);
                }
                throw new IllegalStateException("Not all priorities have been configured");
            }
            throw new NullPointerException("missing required property: clock");
        }

        public a c(Clock clock) {
            this.f6835a = clock;
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j6);

            public abstract a c(Set set);

            public abstract a d(long j6);
        }

        public static a a() {
            return new c.b().c(Collections.EMPTY_SET);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract long b();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Set c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract long d();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i6, long j6) {
        long j7;
        int i7 = i6 - 1;
        if (j6 > 1) {
            j7 = j6;
        } else {
            j7 = 2;
        }
        return (long) (Math.pow(3.0d, i7) * j6 * Math.max(1.0d, Math.log(10000.0d) / Math.log(j7 * i7)));
    }

    public static a b() {
        return new a();
    }

    static f d(Clock clock, Map map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(clock, map);
    }

    public static f f(Clock clock) {
        return b().a(c1.d.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(c1.d.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(c1.d.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.NETWORK_UNMETERED, c.DEVICE_IDLE)).a()).c(clock).b();
    }

    private static Set i(Object... objArr) {
        return DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    private void j(JobInfo.Builder builder, Set set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, c1.d dVar, long j6, int i6) {
        builder.setMinimumLatency(g(dVar, j6, i6));
        j(builder, ((b) h().get(dVar)).c());
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Clock e();

    public long g(c1.d dVar, long j6, int i6) {
        long a7 = j6 - e().a();
        b bVar = (b) h().get(dVar);
        return Math.min(Math.max(a(i6, bVar.b()), a7), bVar.d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract Map h();
}
