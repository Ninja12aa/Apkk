package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.easytrip.user.core.models.AccountCard;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleRechargeFragmentArgs.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/SingleRechargeFragmentArgs;", "Landroidx/navigation/NavArgs;", "accountCard", "Lcom/easytrip/user/core/models/AccountCard;", "(Lcom/easytrip/user/core/models/AccountCard;)V", "getAccountCard", "()Lcom/easytrip/user/core/models/AccountCard;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toSavedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toString", "", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SingleRechargeFragmentArgs implements NavArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountCard accountCard;

    public static /* synthetic */ SingleRechargeFragmentArgs copy$default(SingleRechargeFragmentArgs singleRechargeFragmentArgs, AccountCard accountCard, int i, Object obj) {
        if ((i & 1) != 0) {
            accountCard = singleRechargeFragmentArgs.accountCard;
        }
        return singleRechargeFragmentArgs.copy(accountCard);
    }

    @JvmStatic
    public static final SingleRechargeFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    public static final SingleRechargeFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        return INSTANCE.fromSavedStateHandle(savedStateHandle);
    }

    /* renamed from: component1, reason: from getter */
    public final AccountCard getAccountCard() {
        return this.accountCard;
    }

    public final SingleRechargeFragmentArgs copy(AccountCard accountCard) {
        Intrinsics.checkNotNullParameter(accountCard, "accountCard");
        return new SingleRechargeFragmentArgs(accountCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SingleRechargeFragmentArgs) && Intrinsics.areEqual(this.accountCard, ((SingleRechargeFragmentArgs) other).accountCard);
    }

    public int hashCode() {
        return this.accountCard.hashCode();
    }

    public String toString() {
        return "SingleRechargeFragmentArgs(accountCard=" + this.accountCard + ")";
    }

    public SingleRechargeFragmentArgs(AccountCard accountCard) {
        Intrinsics.checkNotNullParameter(accountCard, "accountCard");
        this.accountCard = accountCard;
    }

    public final AccountCard getAccountCard() {
        return this.accountCard;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (Parcelable.class.isAssignableFrom(AccountCard.class)) {
            Object obj = this.accountCard;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
            bundle.putParcelable("accountCard", (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(AccountCard.class)) {
            AccountCard accountCard = this.accountCard;
            Intrinsics.checkNotNull(accountCard, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable("accountCard", accountCard);
        } else {
            throw new UnsupportedOperationException(AccountCard.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return bundle;
    }

    public final SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (Parcelable.class.isAssignableFrom(AccountCard.class)) {
            Object obj = this.accountCard;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
            savedStateHandle.set("accountCard", (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(AccountCard.class)) {
            AccountCard accountCard = this.accountCard;
            Intrinsics.checkNotNull(accountCard, "null cannot be cast to non-null type java.io.Serializable");
            savedStateHandle.set("accountCard", accountCard);
        } else {
            throw new UnsupportedOperationException(AccountCard.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return savedStateHandle;
    }

    /* compiled from: SingleRechargeFragmentArgs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/SingleRechargeFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/easytrip/user/ui/fragments/home/paymentMethods/SingleRechargeFragmentArgs;", "bundle", "Landroid/os/Bundle;", "fromSavedStateHandle", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SingleRechargeFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(SingleRechargeFragmentArgs.class.getClassLoader());
            if (bundle.containsKey("accountCard")) {
                if (Parcelable.class.isAssignableFrom(AccountCard.class) || Serializable.class.isAssignableFrom(AccountCard.class)) {
                    AccountCard accountCard = (AccountCard) bundle.get("accountCard");
                    if (accountCard == null) {
                        throw new IllegalArgumentException("Argument \"accountCard\" is marked as non-null but was passed a null value.");
                    }
                    return new SingleRechargeFragmentArgs(accountCard);
                }
                throw new UnsupportedOperationException(AccountCard.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            throw new IllegalArgumentException("Required argument \"accountCard\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        public final SingleRechargeFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.contains("accountCard")) {
                if (Parcelable.class.isAssignableFrom(AccountCard.class) || Serializable.class.isAssignableFrom(AccountCard.class)) {
                    AccountCard accountCard = (AccountCard) savedStateHandle.get("accountCard");
                    if (accountCard == null) {
                        throw new IllegalArgumentException("Argument \"accountCard\" is marked as non-null but was passed a null value");
                    }
                    return new SingleRechargeFragmentArgs(accountCard);
                }
                throw new UnsupportedOperationException(AccountCard.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            throw new IllegalArgumentException("Required argument \"accountCard\" is missing and does not have an android:defaultValue");
        }
    }
}
