package com.facebook.appevents.iap;

import com.facebook.appevents.iap.InAppPurchaseUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6684S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ InAppPurchaseBillingClientWrapperV2V4 f6685T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ InAppPurchaseUtils.IAPProductType f6686U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Runnable f6687V;

    public /* synthetic */ b(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable, int i5) {
        this.f6684S = i5;
        this.f6685T = inAppPurchaseBillingClientWrapperV2V4;
        this.f6686U = iAPProductType;
        this.f6687V = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6684S) {
            case 0:
                InAppPurchaseBillingClientWrapperV2V4.queryPurchaseHistory$lambda$2(this.f6685T, this.f6686U, this.f6687V);
                break;
            default:
                InAppPurchaseBillingClientWrapperV2V4.queryPurchases$lambda$0(this.f6685T, this.f6686U, this.f6687V);
                break;
        }
    }
}
