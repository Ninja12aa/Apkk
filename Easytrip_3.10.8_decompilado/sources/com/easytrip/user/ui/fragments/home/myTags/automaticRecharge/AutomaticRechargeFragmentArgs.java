package com.easytrip.user.ui.fragments.home.myTags.automaticRecharge;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import com.easytrip.user.core.models.rechargeStatus.RechargeStatusData;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutomaticRechargeFragmentArgs.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeFragmentArgs;", "Landroidx/navigation/NavArgs;", "rechargeStatusData", "Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "(Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;)V", "getRechargeStatusData", "()Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toSavedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toString", "", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AutomaticRechargeFragmentArgs implements NavArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final RechargeStatusData rechargeStatusData;

    public static /* synthetic */ AutomaticRechargeFragmentArgs copy$default(AutomaticRechargeFragmentArgs automaticRechargeFragmentArgs, RechargeStatusData rechargeStatusData, int i, Object obj) {
        if ((i & 1) != 0) {
            rechargeStatusData = automaticRechargeFragmentArgs.rechargeStatusData;
        }
        return automaticRechargeFragmentArgs.copy(rechargeStatusData);
    }

    @JvmStatic
    public static final AutomaticRechargeFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    public static final AutomaticRechargeFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        return INSTANCE.fromSavedStateHandle(savedStateHandle);
    }

    /* renamed from: component1, reason: from getter */
    public final RechargeStatusData getRechargeStatusData() {
        return this.rechargeStatusData;
    }

    public final AutomaticRechargeFragmentArgs copy(RechargeStatusData rechargeStatusData) {
        return new AutomaticRechargeFragmentArgs(rechargeStatusData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AutomaticRechargeFragmentArgs) && Intrinsics.areEqual(this.rechargeStatusData, ((AutomaticRechargeFragmentArgs) other).rechargeStatusData);
    }

    public int hashCode() {
        RechargeStatusData rechargeStatusData = this.rechargeStatusData;
        if (rechargeStatusData == null) {
            return 0;
        }
        return rechargeStatusData.hashCode();
    }

    public String toString() {
        return "AutomaticRechargeFragmentArgs(rechargeStatusData=" + this.rechargeStatusData + ")";
    }

    public AutomaticRechargeFragmentArgs(RechargeStatusData rechargeStatusData) {
        this.rechargeStatusData = rechargeStatusData;
    }

    public final RechargeStatusData getRechargeStatusData() {
        return this.rechargeStatusData;
    }

    public final Bundle toBundle() {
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

    public final SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (Parcelable.class.isAssignableFrom(RechargeStatusData.class)) {
            savedStateHandle.set("rechargeStatusData", (Parcelable) this.rechargeStatusData);
        } else if (Serializable.class.isAssignableFrom(RechargeStatusData.class)) {
            savedStateHandle.set("rechargeStatusData", this.rechargeStatusData);
        } else {
            throw new UnsupportedOperationException(RechargeStatusData.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        return savedStateHandle;
    }

    /* compiled from: AutomaticRechargeFragmentArgs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeFragmentArgs;", "bundle", "Landroid/os/Bundle;", "fromSavedStateHandle", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final AutomaticRechargeFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(AutomaticRechargeFragmentArgs.class.getClassLoader());
            if (bundle.containsKey("rechargeStatusData")) {
                if (!Parcelable.class.isAssignableFrom(RechargeStatusData.class) && !Serializable.class.isAssignableFrom(RechargeStatusData.class)) {
                    throw new UnsupportedOperationException(RechargeStatusData.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                return new AutomaticRechargeFragmentArgs((RechargeStatusData) bundle.get("rechargeStatusData"));
            }
            throw new IllegalArgumentException("Required argument \"rechargeStatusData\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        public final AutomaticRechargeFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.contains("rechargeStatusData")) {
                if (!Parcelable.class.isAssignableFrom(RechargeStatusData.class) && !Serializable.class.isAssignableFrom(RechargeStatusData.class)) {
                    throw new UnsupportedOperationException(RechargeStatusData.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                return new AutomaticRechargeFragmentArgs((RechargeStatusData) savedStateHandle.get("rechargeStatusData"));
            }
            throw new IllegalArgumentException("Required argument \"rechargeStatusData\" is missing and does not have an android:defaultValue");
        }
    }
}
