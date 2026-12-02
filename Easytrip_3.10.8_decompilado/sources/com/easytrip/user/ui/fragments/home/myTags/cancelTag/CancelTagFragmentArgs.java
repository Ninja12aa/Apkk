package com.easytrip.user.ui.fragments.home.myTags.cancelTag;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.easytrip.user.core.models.tags.AccountTagList;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelTagFragmentArgs.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/cancelTag/CancelTagFragmentArgs;", "Landroidx/navigation/NavArgs;", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "(Lcom/easytrip/user/core/models/tags/AccountTagList;)V", "getAccountTagList", "()Lcom/easytrip/user/core/models/tags/AccountTagList;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toSavedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toString", "", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CancelTagFragmentArgs implements NavArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountTagList accountTagList;

    public static /* synthetic */ CancelTagFragmentArgs copy$default(CancelTagFragmentArgs cancelTagFragmentArgs, AccountTagList accountTagList, int i, Object obj) {
        if ((i & 1) != 0) {
            accountTagList = cancelTagFragmentArgs.accountTagList;
        }
        return cancelTagFragmentArgs.copy(accountTagList);
    }

    @JvmStatic
    public static final CancelTagFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    public static final CancelTagFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        return INSTANCE.fromSavedStateHandle(savedStateHandle);
    }

    /* renamed from: component1, reason: from getter */
    public final AccountTagList getAccountTagList() {
        return this.accountTagList;
    }

    public final CancelTagFragmentArgs copy(AccountTagList accountTagList) {
        Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
        return new CancelTagFragmentArgs(accountTagList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CancelTagFragmentArgs) && Intrinsics.areEqual(this.accountTagList, ((CancelTagFragmentArgs) other).accountTagList);
    }

    public int hashCode() {
        return this.accountTagList.hashCode();
    }

    public String toString() {
        return "CancelTagFragmentArgs(accountTagList=" + this.accountTagList + ")";
    }

    public CancelTagFragmentArgs(AccountTagList accountTagList) {
        Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
        this.accountTagList = accountTagList;
    }

    public final AccountTagList getAccountTagList() {
        return this.accountTagList;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (Parcelable.class.isAssignableFrom(AccountTagList.class)) {
            Object obj = this.accountTagList;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
            bundle.putParcelable("accountTagList", (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(AccountTagList.class)) {
            AccountTagList accountTagList = this.accountTagList;
            Intrinsics.checkNotNull(accountTagList, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable("accountTagList", accountTagList);
        } else {
            throw new UnsupportedOperationException(AccountTagList.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return bundle;
    }

    public final SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (Parcelable.class.isAssignableFrom(AccountTagList.class)) {
            Object obj = this.accountTagList;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
            savedStateHandle.set("accountTagList", (Parcelable) obj);
        } else if (Serializable.class.isAssignableFrom(AccountTagList.class)) {
            AccountTagList accountTagList = this.accountTagList;
            Intrinsics.checkNotNull(accountTagList, "null cannot be cast to non-null type java.io.Serializable");
            savedStateHandle.set("accountTagList", accountTagList);
        } else {
            throw new UnsupportedOperationException(AccountTagList.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return savedStateHandle;
    }

    /* compiled from: CancelTagFragmentArgs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/cancelTag/CancelTagFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/easytrip/user/ui/fragments/home/myTags/cancelTag/CancelTagFragmentArgs;", "bundle", "Landroid/os/Bundle;", "fromSavedStateHandle", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CancelTagFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(CancelTagFragmentArgs.class.getClassLoader());
            if (bundle.containsKey("accountTagList")) {
                if (Parcelable.class.isAssignableFrom(AccountTagList.class) || Serializable.class.isAssignableFrom(AccountTagList.class)) {
                    AccountTagList accountTagList = (AccountTagList) bundle.get("accountTagList");
                    if (accountTagList == null) {
                        throw new IllegalArgumentException("Argument \"accountTagList\" is marked as non-null but was passed a null value.");
                    }
                    return new CancelTagFragmentArgs(accountTagList);
                }
                throw new UnsupportedOperationException(AccountTagList.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            throw new IllegalArgumentException("Required argument \"accountTagList\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        public final CancelTagFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.contains("accountTagList")) {
                if (Parcelable.class.isAssignableFrom(AccountTagList.class) || Serializable.class.isAssignableFrom(AccountTagList.class)) {
                    AccountTagList accountTagList = (AccountTagList) savedStateHandle.get("accountTagList");
                    if (accountTagList == null) {
                        throw new IllegalArgumentException("Argument \"accountTagList\" is marked as non-null but was passed a null value");
                    }
                    return new CancelTagFragmentArgs(accountTagList);
                }
                throw new UnsupportedOperationException(AccountTagList.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            throw new IllegalArgumentException("Required argument \"accountTagList\" is missing and does not have an android:defaultValue");
        }
    }
}
