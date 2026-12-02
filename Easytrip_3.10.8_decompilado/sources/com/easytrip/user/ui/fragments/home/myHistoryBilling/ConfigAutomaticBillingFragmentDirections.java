package com.easytrip.user.ui.fragments.home.myHistoryBilling;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigAutomaticBillingFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/ConfigAutomaticBillingFragmentDirections;", "", "()V", "ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConfigAutomaticBillingFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ConfigAutomaticBillingFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/ConfigAutomaticBillingFragmentDirections$ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment;", "Landroidx/navigation/NavDirections;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "(Lcom/easytrip/user/core/models/addresses/get/AccountAddress;)V", "getAccountAddress", "()Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment implements NavDirections {
        private final AccountAddress accountAddress;
        private final int actionId = R.id.action_configAutomaticBillingFragment_to_addAddressesInvoicesFragment;

        public static /* synthetic */ ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment copy$default(ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment actionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment, AccountAddress accountAddress, int i, Object obj) {
            if ((i & 1) != 0) {
                accountAddress = actionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment.accountAddress;
            }
            return actionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment.copy(accountAddress);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountAddress getAccountAddress() {
            return this.accountAddress;
        }

        public final ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment copy(AccountAddress accountAddress) {
            return new ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment(accountAddress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment) && Intrinsics.areEqual(this.accountAddress, ((ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment) other).accountAddress);
        }

        public int hashCode() {
            AccountAddress accountAddress = this.accountAddress;
            if (accountAddress == null) {
                return 0;
            }
            return accountAddress.hashCode();
        }

        public String toString() {
            return "ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment(accountAddress=" + this.accountAddress + ")";
        }

        public ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment(AccountAddress accountAddress) {
            this.accountAddress = accountAddress;
        }

        public final AccountAddress getAccountAddress() {
            return this.accountAddress;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(AccountAddress.class)) {
                bundle.putParcelable("accountAddress", (Parcelable) this.accountAddress);
            } else if (Serializable.class.isAssignableFrom(AccountAddress.class)) {
                bundle.putSerializable("accountAddress", this.accountAddress);
            } else {
                throw new UnsupportedOperationException(AccountAddress.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    private ConfigAutomaticBillingFragmentDirections() {
    }

    /* compiled from: ConfigAutomaticBillingFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/ConfigAutomaticBillingFragmentDirections$Companion;", "", "()V", "actionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment", "Landroidx/navigation/NavDirections;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "actionGlobalNavMyBillingHistory", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment(AccountAddress accountAddress) {
            return new ActionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment(accountAddress);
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
