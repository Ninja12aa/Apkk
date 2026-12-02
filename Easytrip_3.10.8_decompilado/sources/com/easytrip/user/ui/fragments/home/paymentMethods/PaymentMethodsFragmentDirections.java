package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.rechargeStatus.RechargeStatusData;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentMethodsFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/PaymentMethodsFragmentDirections;", "", "()V", "ActionNavTagsToAutomaticRechargeFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodsFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: PaymentMethodsFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/PaymentMethodsFragmentDirections$ActionNavTagsToAutomaticRechargeFragment;", "Landroidx/navigation/NavDirections;", "rechargeStatusData", "Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "(Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;)V", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "getRechargeStatusData", "()Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavTagsToAutomaticRechargeFragment implements NavDirections {
        private final int actionId = R.id.action_nav_tags_to_automaticRechargeFragment;
        private final RechargeStatusData rechargeStatusData;

        public static /* synthetic */ ActionNavTagsToAutomaticRechargeFragment copy$default(ActionNavTagsToAutomaticRechargeFragment actionNavTagsToAutomaticRechargeFragment, RechargeStatusData rechargeStatusData, int i, Object obj) {
            if ((i & 1) != 0) {
                rechargeStatusData = actionNavTagsToAutomaticRechargeFragment.rechargeStatusData;
            }
            return actionNavTagsToAutomaticRechargeFragment.copy(rechargeStatusData);
        }

        /* renamed from: component1, reason: from getter */
        public final RechargeStatusData getRechargeStatusData() {
            return this.rechargeStatusData;
        }

        public final ActionNavTagsToAutomaticRechargeFragment copy(RechargeStatusData rechargeStatusData) {
            return new ActionNavTagsToAutomaticRechargeFragment(rechargeStatusData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavTagsToAutomaticRechargeFragment) && Intrinsics.areEqual(this.rechargeStatusData, ((ActionNavTagsToAutomaticRechargeFragment) other).rechargeStatusData);
        }

        public int hashCode() {
            RechargeStatusData rechargeStatusData = this.rechargeStatusData;
            if (rechargeStatusData == null) {
                return 0;
            }
            return rechargeStatusData.hashCode();
        }

        public String toString() {
            return "ActionNavTagsToAutomaticRechargeFragment(rechargeStatusData=" + this.rechargeStatusData + ")";
        }

        public ActionNavTagsToAutomaticRechargeFragment(RechargeStatusData rechargeStatusData) {
            this.rechargeStatusData = rechargeStatusData;
        }

        public final RechargeStatusData getRechargeStatusData() {
            return this.rechargeStatusData;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(RechargeStatusData.class)) {
                bundle.putParcelable("rechargeStatusData", (Parcelable) this.rechargeStatusData);
            } else if (Serializable.class.isAssignableFrom(RechargeStatusData.class)) {
                bundle.putSerializable("rechargeStatusData", this.rechargeStatusData);
            } else {
                throw new UnsupportedOperationException(RechargeStatusData.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    private PaymentMethodsFragmentDirections() {
    }

    /* compiled from: PaymentMethodsFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/PaymentMethodsFragmentDirections$Companion;", "", "()V", "actionGlobalNavMyBillingHistory", "Landroidx/navigation/NavDirections;", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "actionNavTagsToAutomaticRechargeFragment", "rechargeStatusData", "Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "actionPaymentMethodsFragmentToMyCardsFragment", "actionPaymentMethodsFragmentToOxxoRechargeFragment", "actionPaymentMethodsFragmentToPaypalFragment", "actionPaymentMethodsFragmentToSpeiRechargeFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionPaymentMethodsFragmentToMyCardsFragment() {
            return new ActionOnlyNavDirections(R.id.action_paymentMethodsFragment_to_myCardsFragment);
        }

        public final NavDirections actionPaymentMethodsFragmentToOxxoRechargeFragment() {
            return new ActionOnlyNavDirections(R.id.action_paymentMethodsFragment_to_oxxoRechargeFragment);
        }

        public final NavDirections actionPaymentMethodsFragmentToSpeiRechargeFragment() {
            return new ActionOnlyNavDirections(R.id.action_paymentMethodsFragment_to_speiRechargeFragment);
        }

        public final NavDirections actionNavTagsToAutomaticRechargeFragment(RechargeStatusData rechargeStatusData) {
            return new ActionNavTagsToAutomaticRechargeFragment(rechargeStatusData);
        }

        public final NavDirections actionPaymentMethodsFragmentToPaypalFragment() {
            return new ActionOnlyNavDirections(R.id.action_paymentMethodsFragment_to_paypalFragment);
        }

        public final NavDirections actionGlobalNavMyBillingHistory() {
            return MobileNavigationDirections.INSTANCE.actionGlobalNavMyBillingHistory();
        }

        public final NavDirections actionGlobalNavToPaymentMethodsFragment() {
            return MobileNavigationDirections.INSTANCE.actionGlobalNavToPaymentMethodsFragment();
        }

        public final NavDirections actionGlobalToActiveNewTagFragment() {
            return MobileNavigationDirections.INSTANCE.actionGlobalToActiveNewTagFragment();
        }
    }
}
