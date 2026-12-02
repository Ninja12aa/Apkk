package com.easytrip.user.ui.fragments.home.myAccount;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.AccountData;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyAccountFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/MyAccountFragmentDirections;", "", "()V", "ActionNavAccountToEditAccountFragment", "ActionNavAccountToEditCorporateAccountFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyAccountFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MyAccountFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/MyAccountFragmentDirections$ActionNavAccountToEditAccountFragment;", "Landroidx/navigation/NavDirections;", "accountData", "Lcom/easytrip/user/core/models/AccountData;", "(Lcom/easytrip/user/core/models/AccountData;)V", "getAccountData", "()Lcom/easytrip/user/core/models/AccountData;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavAccountToEditAccountFragment implements NavDirections {
        private final AccountData accountData;
        private final int actionId;

        public static /* synthetic */ ActionNavAccountToEditAccountFragment copy$default(ActionNavAccountToEditAccountFragment actionNavAccountToEditAccountFragment, AccountData accountData, int i, Object obj) {
            if ((i & 1) != 0) {
                accountData = actionNavAccountToEditAccountFragment.accountData;
            }
            return actionNavAccountToEditAccountFragment.copy(accountData);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountData getAccountData() {
            return this.accountData;
        }

        public final ActionNavAccountToEditAccountFragment copy(AccountData accountData) {
            Intrinsics.checkNotNullParameter(accountData, "accountData");
            return new ActionNavAccountToEditAccountFragment(accountData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavAccountToEditAccountFragment) && Intrinsics.areEqual(this.accountData, ((ActionNavAccountToEditAccountFragment) other).accountData);
        }

        public int hashCode() {
            return this.accountData.hashCode();
        }

        public String toString() {
            return "ActionNavAccountToEditAccountFragment(accountData=" + this.accountData + ")";
        }

        public ActionNavAccountToEditAccountFragment(AccountData accountData) {
            Intrinsics.checkNotNullParameter(accountData, "accountData");
            this.accountData = accountData;
            this.actionId = R.id.action_nav_account_to_editAccountFragment;
        }

        public final AccountData getAccountData() {
            return this.accountData;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(AccountData.class)) {
                Object obj = this.accountData;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("accountData", (Parcelable) obj);
            } else if (Serializable.class.isAssignableFrom(AccountData.class)) {
                AccountData accountData = this.accountData;
                Intrinsics.checkNotNull(accountData, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("accountData", accountData);
            } else {
                throw new UnsupportedOperationException(AccountData.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    private MyAccountFragmentDirections() {
    }

    /* compiled from: MyAccountFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/MyAccountFragmentDirections$ActionNavAccountToEditCorporateAccountFragment;", "Landroidx/navigation/NavDirections;", "accountData", "Lcom/easytrip/user/core/models/AccountData;", "(Lcom/easytrip/user/core/models/AccountData;)V", "getAccountData", "()Lcom/easytrip/user/core/models/AccountData;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavAccountToEditCorporateAccountFragment implements NavDirections {
        private final AccountData accountData;
        private final int actionId;

        public static /* synthetic */ ActionNavAccountToEditCorporateAccountFragment copy$default(ActionNavAccountToEditCorporateAccountFragment actionNavAccountToEditCorporateAccountFragment, AccountData accountData, int i, Object obj) {
            if ((i & 1) != 0) {
                accountData = actionNavAccountToEditCorporateAccountFragment.accountData;
            }
            return actionNavAccountToEditCorporateAccountFragment.copy(accountData);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountData getAccountData() {
            return this.accountData;
        }

        public final ActionNavAccountToEditCorporateAccountFragment copy(AccountData accountData) {
            Intrinsics.checkNotNullParameter(accountData, "accountData");
            return new ActionNavAccountToEditCorporateAccountFragment(accountData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavAccountToEditCorporateAccountFragment) && Intrinsics.areEqual(this.accountData, ((ActionNavAccountToEditCorporateAccountFragment) other).accountData);
        }

        public int hashCode() {
            return this.accountData.hashCode();
        }

        public String toString() {
            return "ActionNavAccountToEditCorporateAccountFragment(accountData=" + this.accountData + ")";
        }

        public ActionNavAccountToEditCorporateAccountFragment(AccountData accountData) {
            Intrinsics.checkNotNullParameter(accountData, "accountData");
            this.accountData = accountData;
            this.actionId = R.id.action_nav_account_to_editCorporateAccountFragment;
        }

        public final AccountData getAccountData() {
            return this.accountData;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(AccountData.class)) {
                Object obj = this.accountData;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("accountData", (Parcelable) obj);
            } else if (Serializable.class.isAssignableFrom(AccountData.class)) {
                AccountData accountData = this.accountData;
                Intrinsics.checkNotNull(accountData, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("accountData", accountData);
            } else {
                throw new UnsupportedOperationException(AccountData.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    /* compiled from: MyAccountFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/MyAccountFragmentDirections$Companion;", "", "()V", "actionGlobalNavMyBillingHistory", "Landroidx/navigation/NavDirections;", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "actionNavAccountToAddressesFragment", "actionNavAccountToAddressesInvoicesFragment", "actionNavAccountToChangePasswordFragment", "actionNavAccountToDeletePaymentsMethodsFragment", "actionNavAccountToEditAccountFragment", "accountData", "Lcom/easytrip/user/core/models/AccountData;", "actionNavAccountToEditCorporateAccountFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionNavAccountToChangePasswordFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_account_to_changePasswordFragment);
        }

        public final NavDirections actionNavAccountToEditAccountFragment(AccountData accountData) {
            Intrinsics.checkNotNullParameter(accountData, "accountData");
            return new ActionNavAccountToEditAccountFragment(accountData);
        }

        public final NavDirections actionNavAccountToDeletePaymentsMethodsFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_account_to_deletePaymentsMethodsFragment);
        }

        public final NavDirections actionNavAccountToEditCorporateAccountFragment(AccountData accountData) {
            Intrinsics.checkNotNullParameter(accountData, "accountData");
            return new ActionNavAccountToEditCorporateAccountFragment(accountData);
        }

        public final NavDirections actionNavAccountToAddressesFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_account_to_addressesFragment);
        }

        public final NavDirections actionNavAccountToAddressesInvoicesFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_account_to_addressesInvoicesFragment);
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
