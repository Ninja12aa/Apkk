package com.appsflyer.internal;

import android.content.Context;
import android.hardware.SensorEvent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16892c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f16890a = i10;
        this.f16891b = obj;
        this.f16892c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16890a) {
            case 0:
                AFb1kSDK.AFAdRevenueData((AFb1kSDK) this.f16891b, (AFh1pSDK) this.f16892c);
                break;
            case 1:
                ((AFa1uSDK) this.f16891b).getCurrencyIso4217Code((AFh1qSDK) this.f16892c);
                break;
            case 2:
                ((AFj1oSDK) this.f16891b).G_((SensorEvent) this.f16892c);
                break;
            case 3:
                ((AFj1rSDK) this.f16891b).getCurrencyIso4217Code((Runnable) this.f16892c);
                break;
            default:
                ((AFj1wSDK) this.f16891b).getCurrencyIso4217Code((Context) this.f16892c);
                break;
        }
    }
}
