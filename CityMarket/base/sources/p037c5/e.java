package p037c5;

import Z4.b;
import Z4.d;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.medallia.digital.mobilesdk.C2527f4;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import p100g5.a;

/* JADX INFO: compiled from: SchedulingConfigModule_ConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements b<SchedulerConfig> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<a> f16488a;

    private e(d<a> dVar) {
        this.f16488a = dVar;
    }

    public static e a(p100g5.b bVar) {
        return new e(bVar);
    }

    @Override // Yc.a
    public final Object get() {
        a aVar = this.f16488a.get();
        SchedulerConfig.a aVar2 = new SchedulerConfig.a();
        Priority priority = Priority.DEFAULT;
        com.google.android.datatransport.runtime.scheduling.jobscheduling.b.C0223b c0223b = new com.google.android.datatransport.runtime.scheduling.jobscheduling.b.C0223b();
        Set<SchedulerConfig.Flag> setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        c0223b.f17101c = setEmptySet;
        c0223b.f17099a = 30000L;
        c0223b.f17100b = Long.valueOf(C2527f4.b.f24738d);
        aVar2.f17093b.put(priority, c0223b.a());
        Priority priority2 = Priority.HIGHEST;
        com.google.android.datatransport.runtime.scheduling.jobscheduling.b.C0223b c0223b2 = new com.google.android.datatransport.runtime.scheduling.jobscheduling.b.C0223b();
        Set<SchedulerConfig.Flag> setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        c0223b2.f17101c = setEmptySet2;
        c0223b2.f17099a = 1000L;
        c0223b2.f17100b = Long.valueOf(C2527f4.b.f24738d);
        aVar2.f17093b.put(priority2, c0223b2.a());
        Priority priority3 = Priority.VERY_LOW;
        com.google.android.datatransport.runtime.scheduling.jobscheduling.b.C0223b c0223b3 = new com.google.android.datatransport.runtime.scheduling.jobscheduling.b.C0223b();
        Set<SchedulerConfig.Flag> setEmptySet3 = Collections.emptySet();
        if (setEmptySet3 == null) {
            throw new NullPointerException("Null flags");
        }
        c0223b3.f17101c = setEmptySet3;
        c0223b3.f17099a = Long.valueOf(C2527f4.b.f24738d);
        c0223b3.f17100b = Long.valueOf(C2527f4.b.f24738d);
        Set<SchedulerConfig.Flag> setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(SchedulerConfig.Flag.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        c0223b3.f17101c = setUnmodifiableSet;
        aVar2.f17093b.put(priority3, c0223b3.a());
        aVar2.f17092a = aVar;
        if (aVar == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (aVar2.f17093b.keySet().size() < Priority.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        HashMap map = aVar2.f17093b;
        aVar2.f17093b = new HashMap();
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(aVar2.f17092a, map);
    }
}
