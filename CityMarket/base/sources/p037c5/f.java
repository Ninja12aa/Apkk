package p037c5;

import Z4.b;
import Z4.c;
import Z4.d;
import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import p053d5.h;
import p100g5.a;

/* JADX INFO: compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements b<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Context> f16489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<p069e5.d> f16490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d<SchedulerConfig> f16491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d<a> f16492d;

    private f(d<Context> dVar, d<p069e5.d> dVar2, d<SchedulerConfig> dVar3, d<a> dVar4) {
        this.f16489a = dVar;
        this.f16490b = dVar2;
        this.f16491c = dVar3;
        this.f16492d = dVar4;
    }

    public static f a(c cVar, d dVar, e eVar, p100g5.c cVar2) {
        return new f(cVar, dVar, eVar, cVar2);
    }

    @Override // Yc.a
    public final Object get() {
        Context context = this.f16489a.get();
        p069e5.d dVar = this.f16490b.get();
        SchedulerConfig schedulerConfig = this.f16491c.get();
        this.f16492d.get();
        return new p053d5.b(context, dVar, schedulerConfig);
    }
}
