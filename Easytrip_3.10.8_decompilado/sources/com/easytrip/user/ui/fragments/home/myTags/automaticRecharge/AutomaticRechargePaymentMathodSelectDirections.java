package com.easytrip.user.ui.fragments.home.myTags.automaticRecharge;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeRequest;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutomaticRechargePaymentMathodSelectDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargePaymentMathodSelectDirections;", "", "()V", "ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment", "ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AutomaticRechargePaymentMathodSelectDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: AutomaticRechargePaymentMathodSelectDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargePaymentMathodSelectDirections$ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment;", "Landroidx/navigation/NavDirections;", "automaticRechargeRequest", "Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;", "(Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;)V", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "getAutomaticRechargeRequest", "()Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment implements NavDirections {
        private final int actionId;
        private final AutomaticRechargeRequest automaticRechargeRequest;

        public static /* synthetic */ ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment copy$default(ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment actionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment, AutomaticRechargeRequest automaticRechargeRequest, int i, Object obj) {
            if ((i & 1) != 0) {
                automaticRechargeRequest = actionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment.automaticRechargeRequest;
            }
            return actionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment.copy(automaticRechargeRequest);
        }

        /* renamed from: component1, reason: from getter */
        public final AutomaticRechargeRequest getAutomaticRechargeRequest() {
            return this.automaticRechargeRequest;
        }

        public final ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment copy(AutomaticRechargeRequest automaticRechargeRequest) {
            Intrinsics.checkNotNullParameter(automaticRechargeRequest, "automaticRechargeRequest");
            return new ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment(automaticRechargeRequest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment) && Intrinsics.areEqual(this.automaticRechargeRequest, ((ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment) other).automaticRechargeRequest);
        }

        public int hashCode() {
            return this.automaticRechargeRequest.hashCode();
        }

        public String toString() {
            return "ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment(automaticRechargeRequest=" + this.automaticRechargeRequest + ")";
        }

        public ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment(AutomaticRechargeRequest automaticRechargeRequest) {
            Intrinsics.checkNotNullParameter(automaticRechargeRequest, "automaticRechargeRequest");
            this.automaticRechargeRequest = automaticRechargeRequest;
            this.actionId = R.id.action_automaticRechargePaymentMathodSelect_to_automaticRechargeConfigFragment;
        }

        public final AutomaticRechargeRequest getAutomaticRechargeRequest() {
            return this.automaticRechargeRequest;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(AutomaticRechargeRequest.class)) {
                Object obj = this.automaticRechargeRequest;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("automaticRechargeRequest", (Parcelable) obj);
            } else if (Serializable.class.isAssignableFrom(AutomaticRechargeRequest.class)) {
                AutomaticRechargeRequest automaticRechargeRequest = this.automaticRechargeRequest;
                Intrinsics.checkNotNull(automaticRechargeRequest, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("automaticRechargeRequest", automaticRechargeRequest);
            } else {
                throw new UnsupportedOperationException(AutomaticRechargeRequest.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    private AutomaticRechargePaymentMathodSelectDirections() {
    }

    /* compiled from: AutomaticRechargePaymentMathodSelectDirections.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargePaymentMathodSelectDirections$ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment;", "Landroidx/navigation/NavDirections;", "linkPayPal", "", "(Ljava/lang/String;)V", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "getLinkPayPal", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment implements NavDirections {
        private final int actionId;
        private final String linkPayPal;

        public static /* synthetic */ ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment copy$default(ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment actionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = actionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment.linkPayPal;
            }
            return actionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLinkPayPal() {
            return this.linkPayPal;
        }

        public final ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment copy(String linkPayPal) {
            Intrinsics.checkNotNullParameter(linkPayPal, "linkPayPal");
            return new ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment(linkPayPal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment) && Intrinsics.areEqual(this.linkPayPal, ((ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment) other).linkPayPal);
        }

        public int hashCode() {
            return this.linkPayPal.hashCode();
        }

        public String toString() {
            return "ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment(linkPayPal=" + this.linkPayPal + ")";
        }

        public ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment(String linkPayPal) {
            Intrinsics.checkNotNullParameter(linkPayPal, "linkPayPal");
            this.linkPayPal = linkPayPal;
            this.actionId = R.id.action_automaticRechargePaymentMathodSelect_to_webviewPayPalFragment;
        }

        public final String getLinkPayPal() {
            return this.linkPayPal;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            bundle.putString("linkPayPal", this.linkPayPal);
            return bundle;
        }
    }

    /* compiled from: AutomaticRechargePaymentMathodSelectDirections.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargePaymentMathodSelectDirections$Companion;", "", "()V", "actionAutomaticRechargePaymentMathodSelectToAddNewCardFragment", "Landroidx/navigation/NavDirections;", "actionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment", "automaticRechargeRequest", "Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;", "actionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment", "linkPayPal", "", "actionGlobalNavMyBillingHistory", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment(AutomaticRechargeRequest automaticRechargeRequest) {
            Intrinsics.checkNotNullParameter(automaticRechargeRequest, "automaticRechargeRequest");
            return new ActionAutomaticRechargePaymentMathodSelectToAutomaticRechargeConfigFragment(automaticRechargeRequest);
        }

        public final NavDirections actionAutomaticRechargePaymentMathodSelectToAddNewCardFragment() {
            return new ActionOnlyNavDirections(R.id.action_automaticRechargePaymentMathodSelect_to_addNewCardFragment);
        }

        public final NavDirections actionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment(String linkPayPal) {
            Intrinsics.checkNotNullParameter(linkPayPal, "linkPayPal");
            return new ActionAutomaticRechargePaymentMathodSelectToWebviewPayPalFragment(linkPayPal);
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
