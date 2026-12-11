package com.facebook.appevents.iap;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6681S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ InAppPurchaseUtils.BillingClientVersion f6682T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Context f6683U;

    public /* synthetic */ a(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context, int i5) {
        this.f6681S = i5;
        this.f6682T = billingClientVersion;
        this.f6683U = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6681S) {
            case 0:
                InAppPurchaseAutoLogger.startIapLogging$lambda$1$lambda$0(this.f6682T, this.f6683U);
                break;
            default:
                InAppPurchaseAutoLogger.startIapLogging$lambda$2(this.f6682T, this.f6683U);
                break;
        }
    }
}
