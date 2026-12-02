package com.easytrip.user.ui.fragments.home.paymentMethods;

import com.stripe.android.payments.paymentlauncher.PaymentLauncher;
import com.stripe.android.payments.paymentlauncher.PaymentResult;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OxxoRechargeFragment.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class OxxoRechargeFragment$initPaymentLauncher$1 implements PaymentLauncher.PaymentResultCallback, FunctionAdapter {
    final /* synthetic */ OxxoRechargeFragment $tmp0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OxxoRechargeFragment$initPaymentLauncher$1(OxxoRechargeFragment oxxoRechargeFragment) {
        this.$tmp0 = oxxoRechargeFragment;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof PaymentLauncher.PaymentResultCallback) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, OxxoRechargeFragment.class, "onPaymentResult", "onPaymentResult(Lcom/stripe/android/payments/paymentlauncher/PaymentResult;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.stripe.android.payments.paymentlauncher.PaymentLauncher.PaymentResultCallback
    public final void onPaymentResult(PaymentResult p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.$tmp0.onPaymentResult(p0);
    }
}
