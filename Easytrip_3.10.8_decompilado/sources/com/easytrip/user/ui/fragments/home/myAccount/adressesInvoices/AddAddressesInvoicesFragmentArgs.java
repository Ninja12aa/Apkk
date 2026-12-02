package com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddAddressesInvoicesFragmentArgs.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddAddressesInvoicesFragmentArgs;", "Landroidx/navigation/NavArgs;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "(Lcom/easytrip/user/core/models/addresses/get/AccountAddress;)V", "getAccountAddress", "()Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toSavedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toString", "", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AddAddressesInvoicesFragmentArgs implements NavArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountAddress accountAddress;

    public static /* synthetic */ AddAddressesInvoicesFragmentArgs copy$default(AddAddressesInvoicesFragmentArgs addAddressesInvoicesFragmentArgs, AccountAddress accountAddress, int i, Object obj) {
        if ((i & 1) != 0) {
            accountAddress = addAddressesInvoicesFragmentArgs.accountAddress;
        }
        return addAddressesInvoicesFragmentArgs.copy(accountAddress);
    }

    @JvmStatic
    public static final AddAddressesInvoicesFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    public static final AddAddressesInvoicesFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        return INSTANCE.fromSavedStateHandle(savedStateHandle);
    }

    /* renamed from: component1, reason: from getter */
    public final AccountAddress getAccountAddress() {
        return this.accountAddress;
    }

    public final AddAddressesInvoicesFragmentArgs copy(AccountAddress accountAddress) {
        return new AddAddressesInvoicesFragmentArgs(accountAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AddAddressesInvoicesFragmentArgs) && Intrinsics.areEqual(this.accountAddress, ((AddAddressesInvoicesFragmentArgs) other).accountAddress);
    }

    public int hashCode() {
        AccountAddress accountAddress = this.accountAddress;
        if (accountAddress == null) {
            return 0;
        }
        return accountAddress.hashCode();
    }

    public String toString() {
        return "AddAddressesInvoicesFragmentArgs(accountAddress=" + this.accountAddress + ")";
    }

    public AddAddressesInvoicesFragmentArgs(AccountAddress accountAddress) {
        this.accountAddress = accountAddress;
    }

    public final AccountAddress getAccountAddress() {
        return this.accountAddress;
    }

    public final Bundle toBundle() {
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

    public final SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (Parcelable.class.isAssignableFrom(AccountAddress.class)) {
            savedStateHandle.set("accountAddress", (Parcelable) this.accountAddress);
        } else if (Serializable.class.isAssignableFrom(AccountAddress.class)) {
            savedStateHandle.set("accountAddress", this.accountAddress);
        } else {
            throw new UnsupportedOperationException(AccountAddress.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return savedStateHandle;
    }

    /* compiled from: AddAddressesInvoicesFragmentArgs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddAddressesInvoicesFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddAddressesInvoicesFragmentArgs;", "bundle", "Landroid/os/Bundle;", "fromSavedStateHandle", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final AddAddressesInvoicesFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(AddAddressesInvoicesFragmentArgs.class.getClassLoader());
            if (bundle.containsKey("accountAddress")) {
                if (!Parcelable.class.isAssignableFrom(AccountAddress.class) && !Serializable.class.isAssignableFrom(AccountAddress.class)) {
                    throw new UnsupportedOperationException(AccountAddress.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                return new AddAddressesInvoicesFragmentArgs((AccountAddress) bundle.get("accountAddress"));
            }
            throw new IllegalArgumentException("Required argument \"accountAddress\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        public final AddAddressesInvoicesFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.contains("accountAddress")) {
                if (!Parcelable.class.isAssignableFrom(AccountAddress.class) && !Serializable.class.isAssignableFrom(AccountAddress.class)) {
                    throw new UnsupportedOperationException(AccountAddress.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                return new AddAddressesInvoicesFragmentArgs((AccountAddress) savedStateHandle.get("accountAddress"));
            }
            throw new IllegalArgumentException("Required argument \"accountAddress\" is missing and does not have an android:defaultValue");
        }
    }
}
