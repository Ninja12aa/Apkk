package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class SchedulerConfig {

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p100g5.a f17092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap f17093b = new HashMap();
    }

    public static abstract class b {

        public static abstract class a {
        }

        public abstract long a();

        public abstract Set<Flag> b();

        public abstract long c();
    }

    public abstract p100g5.a a();

    public final long b(Priority priority, long j10, int i10, boolean z10) {
        long jA = j10 - a().a();
        b bVar = c().get(priority);
        long jA2 = z10 ? 1L : bVar.a();
        int i11 = i10 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i11) * jA2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((jA2 > 1 ? jA2 : 2L) * ((long) i11)))), jA), bVar.c());
    }

    public abstract Map<Priority, b> c();
}
