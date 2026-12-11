package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8200S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ MemoryGaugeCollector f8201T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Timer f8202U;

    public /* synthetic */ c(MemoryGaugeCollector memoryGaugeCollector, Timer timer, int i5) {
        this.f8200S = i5;
        this.f8201T = memoryGaugeCollector;
        this.f8202U = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8200S) {
            case 0:
                this.f8201T.lambda$scheduleMemoryMetricCollectionWithRate$0(this.f8202U);
                break;
            default:
                this.f8201T.lambda$scheduleMemoryMetricCollectionOnce$1(this.f8202U);
                break;
        }
    }
}
