package com.easytrip.user.ui.fragments.home.mytrips;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.mytrips.AccountPassage;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyTripsFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/mytrips/MyTripsFragmentDirections;", "", "()V", "ActionNavTripsToSingleMyTripsFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyTripsFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MyTripsFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/mytrips/MyTripsFragmentDirections$ActionNavTripsToSingleMyTripsFragment;", "Landroidx/navigation/NavDirections;", "accountPassage", "Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "(Lcom/easytrip/user/core/models/mytrips/AccountPassage;)V", "getAccountPassage", "()Lcom/easytrip/user/core/models/mytrips/AccountPassage;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavTripsToSingleMyTripsFragment implements NavDirections {
        private final AccountPassage accountPassage;
        private final int actionId;

        public static /* synthetic */ ActionNavTripsToSingleMyTripsFragment copy$default(ActionNavTripsToSingleMyTripsFragment actionNavTripsToSingleMyTripsFragment, AccountPassage accountPassage, int i, Object obj) {
            if ((i & 1) != 0) {
                accountPassage = actionNavTripsToSingleMyTripsFragment.accountPassage;
            }
            return actionNavTripsToSingleMyTripsFragment.copy(accountPassage);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountPassage getAccountPassage() {
            return this.accountPassage;
        }

        public final ActionNavTripsToSingleMyTripsFragment copy(AccountPassage accountPassage) {
            Intrinsics.checkNotNullParameter(accountPassage, "accountPassage");
            return new ActionNavTripsToSingleMyTripsFragment(accountPassage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavTripsToSingleMyTripsFragment) && Intrinsics.areEqual(this.accountPassage, ((ActionNavTripsToSingleMyTripsFragment) other).accountPassage);
        }

        public int hashCode() {
            return this.accountPassage.hashCode();
        }

        public String toString() {
            return "ActionNavTripsToSingleMyTripsFragment(accountPassage=" + this.accountPassage + ")";
        }

        public ActionNavTripsToSingleMyTripsFragment(AccountPassage accountPassage) {
            Intrinsics.checkNotNullParameter(accountPassage, "accountPassage");
            this.accountPassage = accountPassage;
            this.actionId = R.id.action_nav_trips_to_singleMyTripsFragment;
        }

        public final AccountPassage getAccountPassage() {
            return this.accountPassage;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (Parcelable.class.isAssignableFrom(AccountPassage.class)) {
                Object obj = this.accountPassage;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
                bundle.putParcelable("accountPassage", (Parcelable) obj);
            } else if (Serializable.class.isAssignableFrom(AccountPassage.class)) {
                AccountPassage accountPassage = this.accountPassage;
                Intrinsics.checkNotNull(accountPassage, "null cannot be cast to non-null type java.io.Serializable");
                bundle.putSerializable("accountPassage", accountPassage);
            } else {
                throw new UnsupportedOperationException(AccountPassage.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            return bundle;
        }
    }

    private MyTripsFragmentDirections() {
    }

    /* compiled from: MyTripsFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/mytrips/MyTripsFragmentDirections$Companion;", "", "()V", "actionGlobalNavMyBillingHistory", "Landroidx/navigation/NavDirections;", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "actionNavTripsToFilterTripFragment", "actionNavTripsToSingleMyTripsFragment", "accountPassage", "Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionNavTripsToSingleMyTripsFragment(AccountPassage accountPassage) {
            Intrinsics.checkNotNullParameter(accountPassage, "accountPassage");
            return new ActionNavTripsToSingleMyTripsFragment(accountPassage);
        }

        public final NavDirections actionNavTripsToFilterTripFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_trips_to_filterTripFragment);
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
