package com.easytrip.user.ui.fragments.home;

import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: HomeFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/HomeFragmentDirections;", "", "()V", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HomeFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: HomeFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0004¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/HomeFragmentDirections$Companion;", "", "()V", "actionGlobalNavMyBillingHistory", "Landroidx/navigation/NavDirections;", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "actionNavHomeToActiveInitialBalanceFragment", "actionNavHomeToMyRoute", "actionNavHomeToNavAccount", "actionNavHomeToNavCustomerService", "actionNavHomeToNavPurchasesRecharges", "actionNavHomeToNavTags", "actionNavHomeToNavTrips", "actionNavHomeToNotificationsFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionNavHomeToNavTags() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_nav_tags);
        }

        public final NavDirections actionNavHomeToNavPurchasesRecharges() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_nav_purchases_recharges);
        }

        public final NavDirections actionNavHomeToNavTrips() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_nav_trips);
        }

        public final NavDirections actionNavHomeToNavAccount() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_nav_account);
        }

        public final NavDirections actionNavHomeToNavCustomerService() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_nav_customer_service);
        }

        public final NavDirections actionNavHomeToActiveInitialBalanceFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_activeInitialBalanceFragment);
        }

        public final NavDirections actionNavHomeToNotificationsFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_notificationsFragment);
        }

        public final NavDirections actionNavHomeToMyRoute() {
            return new ActionOnlyNavDirections(R.id.action_nav_home_to_my_route);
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

    private HomeFragmentDirections() {
    }
}
