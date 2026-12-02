package com.easytrip.user.ui.fragments.home.myTags;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.easytrip.user.MobileNavigationDirections;
import com.easytrip.user.R;
import com.easytrip.user.core.models.tags.AccountTagList;
import com.onesignal.notifications.internal.common.NotificationConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyTagsFragmentDirections.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/MyTagsFragmentDirections;", "", "()V", "ActionNavTagsToCancelTagFragment", "ActionNavTagsToEditTagFragment", "ActionNavTagsToLimitConsumptionFragment", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyTagsFragmentDirections {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MyTagsFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/MyTagsFragmentDirections$ActionNavTagsToEditTagFragment;", "Landroidx/navigation/NavDirections;", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "(Lcom/easytrip/user/core/models/tags/AccountTagList;)V", "getAccountTagList", "()Lcom/easytrip/user/core/models/tags/AccountTagList;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavTagsToEditTagFragment implements NavDirections {
        private final AccountTagList accountTagList;
        private final int actionId;

        public static /* synthetic */ ActionNavTagsToEditTagFragment copy$default(ActionNavTagsToEditTagFragment actionNavTagsToEditTagFragment, AccountTagList accountTagList, int i, Object obj) {
            if ((i & 1) != 0) {
                accountTagList = actionNavTagsToEditTagFragment.accountTagList;
            }
            return actionNavTagsToEditTagFragment.copy(accountTagList);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountTagList getAccountTagList() {
            return this.accountTagList;
        }

        public final ActionNavTagsToEditTagFragment copy(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            return new ActionNavTagsToEditTagFragment(accountTagList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavTagsToEditTagFragment) && Intrinsics.areEqual(this.accountTagList, ((ActionNavTagsToEditTagFragment) other).accountTagList);
        }

        public int hashCode() {
            return this.accountTagList.hashCode();
        }

        public String toString() {
            return "ActionNavTagsToEditTagFragment(accountTagList=" + this.accountTagList + ")";
        }

        public ActionNavTagsToEditTagFragment(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            this.accountTagList = accountTagList;
            this.actionId = R.id.action_nav_tags_to_editTagFragment;
        }

        public final AccountTagList getAccountTagList() {
            return this.accountTagList;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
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
    }

    private MyTagsFragmentDirections() {
    }

    /* compiled from: MyTagsFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/MyTagsFragmentDirections$ActionNavTagsToCancelTagFragment;", "Landroidx/navigation/NavDirections;", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "(Lcom/easytrip/user/core/models/tags/AccountTagList;)V", "getAccountTagList", "()Lcom/easytrip/user/core/models/tags/AccountTagList;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavTagsToCancelTagFragment implements NavDirections {
        private final AccountTagList accountTagList;
        private final int actionId;

        public static /* synthetic */ ActionNavTagsToCancelTagFragment copy$default(ActionNavTagsToCancelTagFragment actionNavTagsToCancelTagFragment, AccountTagList accountTagList, int i, Object obj) {
            if ((i & 1) != 0) {
                accountTagList = actionNavTagsToCancelTagFragment.accountTagList;
            }
            return actionNavTagsToCancelTagFragment.copy(accountTagList);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountTagList getAccountTagList() {
            return this.accountTagList;
        }

        public final ActionNavTagsToCancelTagFragment copy(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            return new ActionNavTagsToCancelTagFragment(accountTagList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavTagsToCancelTagFragment) && Intrinsics.areEqual(this.accountTagList, ((ActionNavTagsToCancelTagFragment) other).accountTagList);
        }

        public int hashCode() {
            return this.accountTagList.hashCode();
        }

        public String toString() {
            return "ActionNavTagsToCancelTagFragment(accountTagList=" + this.accountTagList + ")";
        }

        public ActionNavTagsToCancelTagFragment(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            this.accountTagList = accountTagList;
            this.actionId = R.id.action_nav_tags_to_cancelTagFragment;
        }

        public final AccountTagList getAccountTagList() {
            return this.accountTagList;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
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
    }

    /* compiled from: MyTagsFragmentDirections.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/MyTagsFragmentDirections$ActionNavTagsToLimitConsumptionFragment;", "Landroidx/navigation/NavDirections;", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "(Lcom/easytrip/user/core/models/tags/AccountTagList;)V", "getAccountTagList", "()Lcom/easytrip/user/core/models/tags/AccountTagList;", NotificationConstants.GENERATE_NOTIFICATION_BUNDLE_KEY_ACTION_ID, "", "getActionId", "()I", "arguments", "Landroid/os/Bundle;", "getArguments", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    private static final /* data */ class ActionNavTagsToLimitConsumptionFragment implements NavDirections {
        private final AccountTagList accountTagList;
        private final int actionId;

        public static /* synthetic */ ActionNavTagsToLimitConsumptionFragment copy$default(ActionNavTagsToLimitConsumptionFragment actionNavTagsToLimitConsumptionFragment, AccountTagList accountTagList, int i, Object obj) {
            if ((i & 1) != 0) {
                accountTagList = actionNavTagsToLimitConsumptionFragment.accountTagList;
            }
            return actionNavTagsToLimitConsumptionFragment.copy(accountTagList);
        }

        /* renamed from: component1, reason: from getter */
        public final AccountTagList getAccountTagList() {
            return this.accountTagList;
        }

        public final ActionNavTagsToLimitConsumptionFragment copy(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            return new ActionNavTagsToLimitConsumptionFragment(accountTagList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActionNavTagsToLimitConsumptionFragment) && Intrinsics.areEqual(this.accountTagList, ((ActionNavTagsToLimitConsumptionFragment) other).accountTagList);
        }

        public int hashCode() {
            return this.accountTagList.hashCode();
        }

        public String toString() {
            return "ActionNavTagsToLimitConsumptionFragment(accountTagList=" + this.accountTagList + ")";
        }

        public ActionNavTagsToLimitConsumptionFragment(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            this.accountTagList = accountTagList;
            this.actionId = R.id.action_nav_tags_to_limitConsumptionFragment;
        }

        public final AccountTagList getAccountTagList() {
            return this.accountTagList;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return this.actionId;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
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
    }

    /* compiled from: MyTagsFragmentDirections.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t¨\u0006\r"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/MyTagsFragmentDirections$Companion;", "", "()V", "actionGlobalNavMyBillingHistory", "Landroidx/navigation/NavDirections;", "actionGlobalNavToPaymentMethodsFragment", "actionGlobalToActiveNewTagFragment", "actionNavTagsToCancelTagFragment", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "actionNavTagsToEditTagFragment", "actionNavTagsToFilterMyTagsFragment", "actionNavTagsToLimitConsumptionFragment", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavDirections actionNavTagsToEditTagFragment(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            return new ActionNavTagsToEditTagFragment(accountTagList);
        }

        public final NavDirections actionNavTagsToCancelTagFragment(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            return new ActionNavTagsToCancelTagFragment(accountTagList);
        }

        public final NavDirections actionNavTagsToLimitConsumptionFragment(AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            return new ActionNavTagsToLimitConsumptionFragment(accountTagList);
        }

        public final NavDirections actionNavTagsToFilterMyTagsFragment() {
            return new ActionOnlyNavDirections(R.id.action_nav_tags_to_filterMyTagsFragment);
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
