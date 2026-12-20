package com.appsflyer.internal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AFd1uSDK f16897b;

    public /* synthetic */ h(AFd1uSDK aFd1uSDK, int i10) {
        this.f16896a = i10;
        this.f16897b = aFd1uSDK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16896a) {
            case 0:
                AFd1uSDK.getMonetizationNetwork(this.f16897b);
                break;
            default:
                AFd1uSDK.getCurrencyIso4217Code(this.f16897b);
                break;
        }
    }
}
