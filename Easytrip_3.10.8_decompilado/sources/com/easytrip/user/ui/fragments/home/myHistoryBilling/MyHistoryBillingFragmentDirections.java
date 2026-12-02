package com.easytrip.user.ui.fragments.home.myHistoryBilling;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.billingInvoices.AccountInvoice;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyHistoryBillingFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/MyHistoryBillingFragmentDirections;", "", "()V", "ActionNavMyBillingHistoryToBillDetailFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyHistoryBillingFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MyHistoryBillingFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/MyHistoryBillingFragmentDirections$ActionNavMyBillingHistoryToBillDetailFragment;", "Landroidx/navigation/NavDirections;", "accountInvoice", "Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", "(Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;)V", "getAccountInvoice", "()Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavMyBillingHistoryToBillDetailFragment implements NavDirections {
        private final AccountInvoice accountInvoice;
        private final int actionId;

        public static /* synthetic */ ActionNavMyBillingHistoryToBillDetailFragment copy$default(ActionNavMyBillingHistoryToBillDetailFragment actionNavMyBillingHistoryToBillDetailFragment, AccountInvoice accountInvoice, int i, Object obj) {
            if ((i & 1) != 0) {
                accountInvoice = actionNavMyBillingHistoryToBillDetailFragment.accountInvoice;
            }
            return actionNavMyBillingHistoryToBillDetailFragment.copy(accountInvoice);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountInvoice getAccountInvoice() {
            return this.accountInvoice;
        }

        public final ActionNavMyBillingHistoryToBillDetailFragment copy(AccountInvoice accountInvoice) {
            Intrinsics.checkNotNullParameter(accountInvoice, "accountInvoice");
            return new ActionNavMyBillingHistoryToBillDetailFragment(accountInvoice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavMyBillingHistoryToBillDetailFragment) && Intrinsics.areEqual(this.accountInvoice, ((ActionNavMyBillingHistoryToBillDetailFragment) other).accountInvoice);
        }

        public int hashCode() {
            return this.accountInvoice.hashCode();
        }

        public String toString() {
            return "ActionNavMyBillingHistoryToBillDetailFragment(accountInvoice=" + this.accountInvoice + ")";
        }

        public ActionNavMyBillingHistoryToBillDetailFragment(AccountInvoice accountInvoice) {
            Intrinsics.checkNotNullParameter(accountInvoice, "accountInvoice");
            this.accountInvoice = accountInvoice;
            this.actionId = R.id.action_nav_my_billing_history_to_billDetailFragment;
        }

        public final AccountInvoice getAccountInvoice() {
            return this.accountInvoice;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(AccountInvoice.class)) {
                Object obj = this.accountInvoice;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("accountInvoice", (Parcelable) obj);
            } else if (Serializable.class.isAssignableFrom(AccountInvoice.class)) {
                AccountInvoice accountInvoice = this.accountInvoice;
                Intrinsics.checkNotNull(accountInvoice, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("accountInvoice", accountInvoice);
            } else {
                throw new UnsupportedOperationException(AccountInvoice.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    private MyHistoryBillingFragmentDirections() {
    }

    /* compiled from: MyHistoryBillingFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004¨\u0006\r"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/MyHistoryBillingFragmentDirections$Companion;", "", "()V", "actionGlobalNavMyBillingHistory", "Landroidx/navigation/NavDirections;", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "actionNavMyBillingHistoryToAddressesInvoicesFragment", "actionNavMyBillingHistoryToBillDetailFragment", "accountInvoice", "Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", "actionNavMyBillingHistoryToConfigAutomaticBillingFragment", "actionNavMyBillingHistoryToFilterBilling", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionNavMyBillingHistoryToFilterBilling() {
            return new ActionOnlyNavDirections(R.id.action_nav_my_billing_history_to_filterBilling);
        }

        public final NavDirections actionNavMyBillingHistoryToConfigAutomaticBillingFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_my_billing_history_to_configAutomaticBillingFragment);
        }

        public final NavDirections actionNavMyBillingHistoryToBillDetailFragment(AccountInvoice accountInvoice) {
            Intrinsics.checkNotNullParameter(accountInvoice, "accountInvoice");
            return new ActionNavMyBillingHistoryToBillDetailFragment(accountInvoice);
        }

        public final NavDirections actionNavMyBillingHistoryToAddressesInvoicesFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_my_billing_history_to_addressesInvoicesFragment);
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
