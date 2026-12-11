package com.facebook.appevents.iap;

import com.facebook.appevents.iap.InAppPurchaseUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6688S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ InAppPurchaseBillingClientWrapperV5V7 f6689T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ InAppPurchaseUtils.IAPProductType f6690U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Runnable f6691V;

    public /* synthetic */ c(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable, int i5) {
        this.f6688S = i5;
        this.f6689T = inAppPurchaseBillingClientWrapperV5V7;
        this.f6690U = iAPProductType;
        this.f6691V = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6688S) {
            case 0:
                InAppPurchaseBillingClientWrapperV5V7.queryPurchases$lambda$0(this.f6689T, this.f6690U, this.f6691V);
                break;
            default:
                InAppPurchaseBillingClientWrapperV5V7.queryPurchaseHistory$lambda$1(this.f6689T, this.f6690U, this.f6691V);
                break;
        }
    }
}
