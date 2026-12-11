package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8193S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ CpuGaugeCollector f8194T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Timer f8195U;

    public /* synthetic */ a(CpuGaugeCollector cpuGaugeCollector, Timer timer, int i5) {
        this.f8193S = i5;
        this.f8194T = cpuGaugeCollector;
        this.f8195U = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8193S) {
            case 0:
                this.f8194T.lambda$scheduleCpuMetricCollectionWithRate$0(this.f8195U);
                break;
            default:
                this.f8194T.lambda$scheduleCpuMetricCollectionOnce$1(this.f8195U);
                break;
        }
    }
}
