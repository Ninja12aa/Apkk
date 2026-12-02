package com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.easytrip.user.core.models.addressesInvoices.get.AccountAddressInvoices;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressesInvoicesFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddressesInvoicesFragmentDirections;", "", "()V", "ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment", "ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressesInvoicesFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: AddressesInvoicesFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddressesInvoicesFragmentDirections$ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment;", "Landroidx/navigation/NavDirections;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "(Lcom/easytrip/user/core/models/addresses/get/AccountAddress;)V", "getAccountAddress", "()Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment implements NavDirections {
        private final AccountAddress accountAddress;
        private final int actionId = R.id.action_addressesInvoicesFragment_to_addAddressesInvoicesFragment;

        public static /* synthetic */ ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment copy$default(ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment, AccountAddress accountAddress, int i, Object obj) {
            if ((i & 1) != 0) {
                accountAddress = actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment.accountAddress;
            }
            return actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment.copy(accountAddress);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountAddress getAccountAddress() {
            return this.accountAddress;
        }

        public final ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment copy(AccountAddress accountAddress) {
            return new ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(accountAddress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment) && Intrinsics.areEqual(this.accountAddress, ((ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment) other).accountAddress);
        }

        public int hashCode() {
            AccountAddress accountAddress = this.accountAddress;
            if (accountAddress == null) {
                return 0;
            }
            return accountAddress.hashCode();
        }

        public String toString() {
            return "ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(accountAddress=" + this.accountAddress + ")";
        }

        public ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(AccountAddress accountAddress) {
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

    private AddressesInvoicesFragmentDirections() {
    }

    /* compiled from: AddressesInvoicesFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddressesInvoicesFragmentDirections$ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment;", "Landroidx/navigation/NavDirections;", "accountAddressInvoice", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "(Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;)V", "getAccountAddressInvoice", "()Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment implements NavDirections {
        private final AccountAddressInvoices accountAddressInvoice;
        private final int actionId;

        public static /* synthetic */ ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment copy$default(ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment actionAddressesInvoicesFragmentToEditAddressInvoiceFragment, AccountAddressInvoices accountAddressInvoices, int i, Object obj) {
            if ((i & 1) != 0) {
                accountAddressInvoices = actionAddressesInvoicesFragmentToEditAddressInvoiceFragment.accountAddressInvoice;
            }
            return actionAddressesInvoicesFragmentToEditAddressInvoiceFragment.copy(accountAddressInvoices);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountAddressInvoices getAccountAddressInvoice() {
            return this.accountAddressInvoice;
        }

        public final ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment copy(AccountAddressInvoices accountAddressInvoice) {
            Intrinsics.checkNotNullParameter(accountAddressInvoice, "accountAddressInvoice");
            return new ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment(accountAddressInvoice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment) && Intrinsics.areEqual(this.accountAddressInvoice, ((ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment) other).accountAddressInvoice);
        }

        public int hashCode() {
            return this.accountAddressInvoice.hashCode();
        }

        public String toString() {
            return "ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment(accountAddressInvoice=" + this.accountAddressInvoice + ")";
        }

        public ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment(AccountAddressInvoices accountAddressInvoice) {
            Intrinsics.checkNotNullParameter(accountAddressInvoice, "accountAddressInvoice");
            this.accountAddressInvoice = accountAddressInvoice;
            this.actionId = R.id.action_addressesInvoicesFragment_to_editAddressInvoiceFragment;
        }

        public final AccountAddressInvoices getAccountAddressInvoice() {
            return this.accountAddressInvoice;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(AccountAddressInvoices.class)) {
                Object obj = this.accountAddressInvoice;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("accountAddressInvoice", (Parcelable) obj);
            } else if (Serializable.class.isAssignableFrom(AccountAddressInvoices.class)) {
                AccountAddressInvoices accountAddressInvoices = this.accountAddressInvoice;
                Intrinsics.checkNotNull(accountAddressInvoices, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("accountAddressInvoice", accountAddressInvoices);
            } else {
                throw new UnsupportedOperationException(AccountAddressInvoices.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    /* compiled from: AddressesInvoicesFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddressesInvoicesFragmentDirections$Companion;", "", "()V", "actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment", "Landroidx/navigation/NavDirections;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "actionAddressesInvoicesFragmentToConfigAutomaticBillingFragment", "actionAddressesInvoicesFragmentToEditAddressInvoiceFragment", "accountAddressInvoice", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "actionGlobalNavMyBillingHistory", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(AccountAddress accountAddress) {
            return new ActionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(accountAddress);
        }

        public final NavDirections actionAddressesInvoicesFragmentToEditAddressInvoiceFragment(AccountAddressInvoices accountAddressInvoice) {
            Intrinsics.checkNotNullParameter(accountAddressInvoice, "accountAddressInvoice");
            return new ActionAddressesInvoicesFragmentToEditAddressInvoiceFragment(accountAddressInvoice);
        }

        public final NavDirections actionAddressesInvoicesFragmentToConfigAutomaticBillingFragment() {
            return new ActionOnlyNavDirections(R.id.action_addressesInvoicesFragment_to_configAutomaticBillingFragment);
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
