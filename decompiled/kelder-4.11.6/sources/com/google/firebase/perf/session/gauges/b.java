package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.v1.ApplicationProcessState;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8196S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ GaugeManager f8197T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f8198U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ ApplicationProcessState f8199V;

    public /* synthetic */ b(GaugeManager gaugeManager, String str, ApplicationProcessState applicationProcessState, int i5) {
        this.f8196S = i5;
        this.f8197T = gaugeManager;
        this.f8198U = str;
        this.f8199V = applicationProcessState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8196S) {
            case 0:
                this.f8197T.lambda$stopCollectingGauges$3(this.f8198U, this.f8199V);
                break;
            default:
                this.f8197T.lambda$startCollectingGauges$2(this.f8198U, this.f8199V);
                break;
        }
    }
}
