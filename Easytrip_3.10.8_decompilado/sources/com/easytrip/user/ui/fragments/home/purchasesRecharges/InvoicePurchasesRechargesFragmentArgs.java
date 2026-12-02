package com.easytrip.user.ui.fragments.home.purchasesRecharges;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.easytrip.user.core.models.AccountOperation;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvoicePurchasesRechargesFragmentArgs.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/purchasesRecharges/InvoicePurchasesRechargesFragmentArgs;", "Landroidx/navigation/NavArgs;", "accountOperation", "Lcom/easytrip/user/core/models/AccountOperation;", "(Lcom/easytrip/user/core/models/AccountOperation;)V", "getAccountOperation", "()Lcom/easytrip/user/core/models/AccountOperation;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toSavedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toString", "", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class InvoicePurchasesRechargesFragmentArgs implements NavArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountOperation accountOperation;

    public static /* synthetic */ InvoicePurchasesRechargesFragmentArgs copy$default(InvoicePurchasesRechargesFragmentArgs invoicePurchasesRechargesFragmentArgs, AccountOperation accountOperation, int i, Object obj) {
        if ((i & 1) != 0) {
            accountOperation = invoicePurchasesRechargesFragmentArgs.accountOperation;
        }
        return invoicePurchasesRechargesFragmentArgs.copy(accountOperation);
    }

    @JvmStatic
    public static final InvoicePurchasesRechargesFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    public static final InvoicePurchasesRechargesFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        return INSTANCE.fromSavedStateHandle(savedStateHandle);
    }

    /* renamed from: component1, reason: from getter */
    public final AccountOperation getAccountOperation() {
        return this.accountOperation;
    }

    public final InvoicePurchasesRechargesFragmentArgs copy(AccountOperation accountOperation) {
        Intrinsics.checkNotNullParameter(accountOperation, "accountOperation");
        return new InvoicePurchasesRechargesFragmentArgs(accountOperation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InvoicePurchasesRechargesFragmentArgs) && Intrinsics.areEqual(this.accountOperation, ((InvoicePurchasesRechargesFragmentArgs) other).accountOperation);
    }

    public int hashCode() {
        return this.accountOperation.hashCode();
    }

    public String toString() {
        return "InvoicePurchasesRechargesFragmentArgs(accountOperation=" + this.accountOperation + ")";
    }

    public InvoicePurchasesRechargesFragmentArgs(AccountOperation accountOperation) {
        Intrinsics.checkNotNullParameter(accountOperation, "accountOperation");
        this.accountOperation = accountOperation;
    }

    public final AccountOperation getAccountOperation() {
        return this.accountOperation;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (Parcelable.class.isAssignableFrom(AccountOperation.class)) {
            Object obj = this.accountOperation;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
            bundle.putParcelable("accountOperation", (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(AccountOperation.class)) {
            AccountOperation accountOperation = this.accountOperation;
            Intrinsics.checkNotNull(accountOperation, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable("accountOperation", accountOperation);
        } else {
            throw new UnsupportedOperationException(AccountOperation.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return bundle;
    }

    public final SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (Parcelable.class.isAssignableFrom(AccountOperation.class)) {
            Object obj = this.accountOperation;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
            savedStateHandle.set("accountOperation", (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(AccountOperation.class)) {
            AccountOperation accountOperation = this.accountOperation;
            Intrinsics.checkNotNull(accountOperation, "null cannot be cast to non-null type java.io.Serializable");
            savedStateHandle.set("accountOperation", accountOperation);
        } else {
            throw new UnsupportedOperationException(AccountOperation.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return savedStateHandle;
    }

    /* compiled from: InvoicePurchasesRechargesFragmentArgs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/purchasesRecharges/InvoicePurchasesRechargesFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/easytrip/user/ui/fragments/home/purchasesRecharges/InvoicePurchasesRechargesFragmentArgs;", "bundle", "Landroid/os/Bundle;", "fromSavedStateHandle", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final InvoicePurchasesRechargesFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(InvoicePurchasesRechargesFragmentArgs.class.getClassLoader());
            if (bundle.containsKey("accountOperation")) {
                if (Parcelable.class.isAssignableFrom(AccountOperation.class) || Serializable.class.isAssignableFrom(AccountOperation.class)) {
                    AccountOperation accountOperation = (AccountOperation) bundle.get("accountOperation");
                    if (accountOperation == null) {
                        throw new IllegalArgumentException("Argument \"accountOperation\" is marked as non-null but was passed a null value.");
                    }
                    return new InvoicePurchasesRechargesFragmentArgs(accountOperation);
                }
                throw new UnsupportedOperationException(AccountOperation.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            throw new IllegalArgumentException("Required argument \"accountOperation\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        public final InvoicePurchasesRechargesFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.contains("accountOperation")) {
                if (Parcelable.class.isAssignableFrom(AccountOperation.class) || Serializable.class.isAssignableFrom(AccountOperation.class)) {
                    AccountOperation accountOperation = (AccountOperation) savedStateHandle.get("accountOperation");
                    if (accountOperation == null) {
                        throw new IllegalArgumentException("Argument \"accountOperation\" is marked as non-null but was passed a null value");
                    }
                    return new InvoicePurchasesRechargesFragmentArgs(accountOperation);
                }
                throw new UnsupportedOperationException(AccountOperation.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            throw new IllegalArgumentException("Required argument \"accountOperation\" is missing and does not have an android:defaultValue");
        }
    }
}
