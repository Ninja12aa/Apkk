package com.appsflyer.internal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AFj1rSDK f16905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f16906c;

    public /* synthetic */ k(AFj1rSDK aFj1rSDK, Runnable runnable, int i10) {
        this.f16904a = i10;
        this.f16905b = aFj1rSDK;
        this.f16906c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16904a) {
            case 0:
                this.f16905b.getRevenue(this.f16906c);
                break;
            case 1:
                this.f16905b.AFAdRevenueData(this.f16906c);
                break;
            default:
                this.f16905b.component1(this.f16906c);
                break;
        }
    }
}
