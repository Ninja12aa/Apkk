package com.appsflyer.internal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16894b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f16893a = i10;
        this.f16894b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16893a) {
            case 0:
                AFb1kSDK.getMediationNetwork((AFb1kSDK) this.f16894b);
                break;
            default:
                ((AFj1nSDK) this.f16894b).component2();
                break;
        }
    }
}
