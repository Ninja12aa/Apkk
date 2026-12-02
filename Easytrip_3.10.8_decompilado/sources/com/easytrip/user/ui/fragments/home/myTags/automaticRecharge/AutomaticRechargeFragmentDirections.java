package com.easytrip.user.ui.fragments.home.myTags.automaticRecharge;

import android.os.Bundle;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.onesignal.notifications.internal.common.NotificationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutomaticRechargeFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeFragmentDirections;", "", "()V", "ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AutomaticRechargeFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: AutomaticRechargeFragmentDirections.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeFragmentDirections$ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect;", "Landroidx/navigation/NavDirections;", "rechargeType", "", "(Ljava/lang/String;)V", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "getRechargeType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect implements NavDirections {
        private final int actionId;
        private final String rechargeType;

        public static /* synthetic */ ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect copy$default(ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect actionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = actionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect.rechargeType;
            }
            return actionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getRechargeType() {
            return this.rechargeType;
        }

        public final ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect copy(String rechargeType) {
            Intrinsics.checkNotNullParameter(rechargeType, "rechargeType");
            return new ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect(rechargeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect) && Intrinsics.areEqual(this.rechargeType, ((ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect) other).rechargeType);
        }

        public int hashCode() {
            return this.rechargeType.hashCode();
        }

        public String toString() {
            return "ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect(rechargeType=" + this.rechargeType + ")";
        }

        public ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect(String rechargeType) {
            Intrinsics.checkNotNullParameter(rechargeType, "rechargeType");
            this.rechargeType = rechargeType;
            this.actionId = R.id.action_automaticRechargeFragment_to_automaticRechargePaymentMathodSelect;
        }

        public final String getRechargeType() {
            return this.rechargeType;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString("rechargeType", this.rechargeType);
            return bundle;
        }
    }

    private AutomaticRechargeFragmentDirections() {
    }

    /* compiled from: AutomaticRechargeFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeFragmentDirections$Companion;", "", "()V", "actionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect", "Landroidx/navigation/NavDirections;", "rechargeType", "", "actionGlobalNavMyBillingHistory", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect(String rechargeType) {
            Intrinsics.checkNotNullParameter(rechargeType, "rechargeType");
            return new ActionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect(rechargeType);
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
