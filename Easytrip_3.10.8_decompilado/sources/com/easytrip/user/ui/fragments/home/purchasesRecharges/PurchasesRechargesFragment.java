package com.easytrip.user.ui.fragments.home.purchasesRecharges;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.easytrip.user.cases.appnotices.AppNoticesViewModel;
import com.easytrip.user.cases.appnotices.AppNoticesViewModelFactory;
import com.easytrip.user.cases.balance.BalanceViewModel;
import com.easytrip.user.cases.balance.BalanceViewModelFactory;
import com.easytrip.user.cases.recharges.RechargesViewModel;
import com.easytrip.user.cases.recharges.RechargesViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountOperation;
import com.easytrip.user.core.models.RechargesData;
import com.easytrip.user.core.models.RechargesResponse;
import com.easytrip.user.core.models.appnotices.AppNoticesData;
import com.easytrip.user.core.models.appnotices.AppNoticesResponse;
import com.easytrip.user.core.models.balance.BalanceData;
import com.easytrip.user.core.models.balance.BalanceDataFormatted;
import com.easytrip.user.core.models.balance.BalanceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentPurchasesRechargesBinding;
import com.easytrip.user.ui.adapter.RechargesListAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: PurchasesRechargesFragment.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u001a\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010,\u001a\u00020\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018¨\u0006-"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/purchasesRecharges/PurchasesRechargesFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentPurchasesRechargesBinding;", "appNoticesViewModel", "Lcom/easytrip/user/cases/appnotices/AppNoticesViewModel;", "getAppNoticesViewModel", "()Lcom/easytrip/user/cases/appnotices/AppNoticesViewModel;", "appNoticesViewModel$delegate", "Lkotlin/Lazy;", "balanceViewModel", "Lcom/easytrip/user/cases/balance/BalanceViewModel;", "getBalanceViewModel", "()Lcom/easytrip/user/cases/balance/BalanceViewModel;", "balanceViewModel$delegate", "rechargesListAdapter", "Lcom/easytrip/user/ui/adapter/RechargesListAdapter;", "getRechargesListAdapter", "()Lcom/easytrip/user/ui/adapter/RechargesListAdapter;", "rechargesListAdapter$delegate", "rechargesViewModel", "Lcom/easytrip/user/cases/recharges/RechargesViewModel;", "getRechargesViewModel", "()Lcom/easytrip/user/cases/recharges/RechargesViewModel;", "rechargesViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "getCurrentMonth", "", "initView", "rechargesData", "Lcom/easytrip/user/core/models/RechargesData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setInitialQueryMyTrips", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PurchasesRechargesFragment extends BaseFragment {
    private FragmentPurchasesRechargesBinding _binding;

    /* renamed from: appNoticesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy appNoticesViewModel;

    /* renamed from: balanceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy balanceViewModel;

    /* renamed from: rechargesListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy rechargesListAdapter = LazyKt.lazy(new Function0<RechargesListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$rechargesListAdapter$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final RechargesListAdapter invoke() {
            Context requireContext = PurchasesRechargesFragment.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            return new RechargesListAdapter(requireContext);
        }
    });

    /* renamed from: rechargesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy rechargesViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final RechargesViewModel getRechargesViewModel() {
        return (RechargesViewModel) this.rechargesViewModel.getValue();
    }

    private final RechargesListAdapter getRechargesListAdapter() {
        return (RechargesListAdapter) this.rechargesListAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BalanceViewModel getBalanceViewModel() {
        return (BalanceViewModel) this.balanceViewModel.getValue();
    }

    private final AppNoticesViewModel getAppNoticesViewModel() {
        return (AppNoticesViewModel) this.appNoticesViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_purchases_recharges, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding = (FragmentPurchasesRechargesBinding) inflate;
        this._binding = fragmentPurchasesRechargesBinding;
        if (fragmentPurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding = null;
        }
        return fragmentPurchasesRechargesBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setInitialQueryMyTrips();
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding = this._binding;
        if (fragmentPurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding = null;
        }
        fragmentPurchasesRechargesBinding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                PurchasesRechargesFragment.onViewCreated$lambda$0(PurchasesRechargesFragment.this);
            }
        });
        getAppNoticesViewModel().getAppNotices();
        getAppNoticesViewModel().getAppNoticesResource().observe(getViewLifecycleOwner(), new PurchasesRechargesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AppNoticesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$onViewCreated$2

            /* compiled from: PurchasesRechargesFragment.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Status.values().length];
                    try {
                        iArr[Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Status.SUCCESS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends AppNoticesResponse>> event) {
                invoke2((Event<Resource<AppNoticesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<AppNoticesResponse>> event) {
                AppNoticesData data;
                FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding2;
                BalanceViewModel balanceViewModel;
                FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding3;
                FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding4;
                Resource<AppNoticesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PurchasesRechargesFragment purchasesRechargesFragment = PurchasesRechargesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        purchasesRechargesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        purchasesRechargesFragment.endLoadingBehavior();
                        purchasesRechargesFragment.showError(purchasesRechargesFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    purchasesRechargesFragment.endLoadingBehavior();
                    AppNoticesResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null) {
                        return;
                    }
                    FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding5 = null;
                    if (data.getOperations().get(0).length() > 0) {
                        fragmentPurchasesRechargesBinding3 = purchasesRechargesFragment._binding;
                        if (fragmentPurchasesRechargesBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPurchasesRechargesBinding3 = null;
                        }
                        fragmentPurchasesRechargesBinding3.clContainerNotice.setVisibility(0);
                        fragmentPurchasesRechargesBinding4 = purchasesRechargesFragment._binding;
                        if (fragmentPurchasesRechargesBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentPurchasesRechargesBinding5 = fragmentPurchasesRechargesBinding4;
                        }
                        fragmentPurchasesRechargesBinding5.tvNotice.setText(data.getOperations().get(0));
                    } else {
                        fragmentPurchasesRechargesBinding2 = purchasesRechargesFragment._binding;
                        if (fragmentPurchasesRechargesBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentPurchasesRechargesBinding5 = fragmentPurchasesRechargesBinding2;
                        }
                        fragmentPurchasesRechargesBinding5.clContainerNotice.setVisibility(8);
                    }
                    balanceViewModel = purchasesRechargesFragment.getBalanceViewModel();
                    balanceViewModel.getBalance();
                }
            }
        }));
        getBalanceViewModel().getBalanceResource().observe(getViewLifecycleOwner(), new PurchasesRechargesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BalanceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$onViewCreated$3

            /* compiled from: PurchasesRechargesFragment.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Status.values().length];
                    try {
                        iArr[Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Status.SUCCESS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BalanceResponse>> event) {
                invoke2((Event<Resource<BalanceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BalanceResponse>> event) {
                BalanceResponse data;
                RechargesViewModel rechargesViewModel;
                FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding2;
                Resource<BalanceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PurchasesRechargesFragment purchasesRechargesFragment = PurchasesRechargesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        purchasesRechargesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        purchasesRechargesFragment.endLoadingBehavior();
                        purchasesRechargesFragment.showError(purchasesRechargesFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        BalanceData data2 = data.getData();
                        if (data2 != null) {
                            fragmentPurchasesRechargesBinding2 = purchasesRechargesFragment._binding;
                            if (fragmentPurchasesRechargesBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentPurchasesRechargesBinding2 = null;
                            }
                            TextView textView = fragmentPurchasesRechargesBinding2.currentlyCreditValue;
                            BalanceDataFormatted formattedBalance = data2.getFormattedBalance();
                            textView.setText(formattedBalance != null ? formattedBalance.getBalance() : null);
                        }
                        rechargesViewModel = purchasesRechargesFragment.getRechargesViewModel();
                        rechargesViewModel.getRecharges();
                    }
                }
            }
        }));
        getRechargesViewModel().getRechargesResource().observe(getViewLifecycleOwner(), new PurchasesRechargesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RechargesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$onViewCreated$4

            /* compiled from: PurchasesRechargesFragment.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Status.values().length];
                    try {
                        iArr[Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Status.SUCCESS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RechargesResponse>> event) {
                invoke2((Event<Resource<RechargesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RechargesResponse>> event) {
                RechargesData data;
                Resource<RechargesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PurchasesRechargesFragment purchasesRechargesFragment = PurchasesRechargesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        purchasesRechargesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        purchasesRechargesFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getCode() == 422) {
                            purchasesRechargesFragment.initView(null);
                            return;
                        } else {
                            purchasesRechargesFragment.showError(purchasesRechargesFragment.getErrorMessageFromResource(contentIfNotHandled));
                            return;
                        }
                    }
                    if (i != 3) {
                        return;
                    }
                    purchasesRechargesFragment.endLoadingBehavior();
                    RechargesResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null) {
                        return;
                    }
                    purchasesRechargesFragment.initView(data);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(PurchasesRechargesFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAppNoticesViewModel().getAppNotices();
    }

    private final void setInitialQueryMyTrips() {
        Calendar calendar = Calendar.getInstance();
        if (getRechargesViewModel().getFrom() == null) {
            getRechargesViewModel().setFrom(Long.valueOf(new Date(calendar.getTimeInMillis() - 2592000000L).getTime()));
            getRechargesViewModel().setLastMonthActive(true);
        }
        if (getRechargesViewModel().getTo() == null) {
            getRechargesViewModel().setTo(Long.valueOf(calendar.getTimeInMillis()));
            getRechargesViewModel().setLastMonthActive(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding = this._binding;
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding2 = null;
        if (fragmentPurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding = null;
        }
        fragmentPurchasesRechargesBinding.swipeRefreshLayout.setRefreshing(true);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding3 = this._binding;
        if (fragmentPurchasesRechargesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding3 = null;
        }
        fragmentPurchasesRechargesBinding3.rvPurchasesRecharges.setEnabled(false);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding4 = this._binding;
        if (fragmentPurchasesRechargesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding4 = null;
        }
        fragmentPurchasesRechargesBinding4.rvPurchasesRecharges.setVisibility(8);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding5 = this._binding;
        if (fragmentPurchasesRechargesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding5 = null;
        }
        fragmentPurchasesRechargesBinding5.btnFilterPurchasesRecharges.setVisibility(4);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding6 = this._binding;
        if (fragmentPurchasesRechargesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding6 = null;
        }
        fragmentPurchasesRechargesBinding6.btnFilterPurchasesRecharges.setEnabled(false);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding7 = this._binding;
        if (fragmentPurchasesRechargesBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding7 = null;
        }
        fragmentPurchasesRechargesBinding7.tvNotRecharges.setVisibility(8);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding8 = this._binding;
        if (fragmentPurchasesRechargesBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding8 = null;
        }
        fragmentPurchasesRechargesBinding8.cardCurrentBalance.setVisibility(8);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding9 = this._binding;
        if (fragmentPurchasesRechargesBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPurchasesRechargesBinding2 = fragmentPurchasesRechargesBinding9;
        }
        fragmentPurchasesRechargesBinding2.clContainerNotice.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding = this._binding;
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding2 = null;
        if (fragmentPurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding = null;
        }
        fragmentPurchasesRechargesBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding3 = this._binding;
        if (fragmentPurchasesRechargesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding3 = null;
        }
        fragmentPurchasesRechargesBinding3.rvPurchasesRecharges.setEnabled(true);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding4 = this._binding;
        if (fragmentPurchasesRechargesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding4 = null;
        }
        fragmentPurchasesRechargesBinding4.rvPurchasesRecharges.setVisibility(0);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding5 = this._binding;
        if (fragmentPurchasesRechargesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding5 = null;
        }
        fragmentPurchasesRechargesBinding5.btnFilterPurchasesRecharges.setVisibility(0);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding6 = this._binding;
        if (fragmentPurchasesRechargesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding6 = null;
        }
        fragmentPurchasesRechargesBinding6.btnFilterPurchasesRecharges.setEnabled(true);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding7 = this._binding;
        if (fragmentPurchasesRechargesBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding7 = null;
        }
        fragmentPurchasesRechargesBinding7.tvNotRecharges.setVisibility(8);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding8 = this._binding;
        if (fragmentPurchasesRechargesBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding8 = null;
        }
        fragmentPurchasesRechargesBinding8.cardCurrentBalance.setVisibility(0);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding9 = this._binding;
        if (fragmentPurchasesRechargesBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPurchasesRechargesBinding2 = fragmentPurchasesRechargesBinding9;
        }
        fragmentPurchasesRechargesBinding2.clContainerNotice.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(RechargesData rechargesData) {
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding = this._binding;
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding2 = null;
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding3 = null;
        if (fragmentPurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding = null;
        }
        fragmentPurchasesRechargesBinding.btnFilterPurchasesRecharges.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PurchasesRechargesFragment.initView$lambda$1(PurchasesRechargesFragment.this, view);
            }
        });
        List<AccountOperation> accountOperationList = rechargesData != null ? rechargesData.getAccountOperationList() : null;
        if (accountOperationList != null && !accountOperationList.isEmpty()) {
            FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding4 = this._binding;
            if (fragmentPurchasesRechargesBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentPurchasesRechargesBinding4 = null;
            }
            fragmentPurchasesRechargesBinding4.rvPurchasesRecharges.setAdapter(getRechargesListAdapter());
            RechargesListAdapter rechargesListAdapter = getRechargesListAdapter();
            List<AccountOperation> accountOperationList2 = rechargesData != null ? rechargesData.getAccountOperationList() : null;
            Intrinsics.checkNotNull(accountOperationList2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.easytrip.user.core.models.AccountOperation>");
            rechargesListAdapter.submitList(TypeIntrinsics.asMutableList(accountOperationList2));
            return;
        }
        if (getRechargesViewModel().getLastMonthActive()) {
            FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding5 = this._binding;
            if (fragmentPurchasesRechargesBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentPurchasesRechargesBinding5 = null;
            }
            fragmentPurchasesRechargesBinding5.tvNotRecharges.setVisibility(0);
            FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding6 = this._binding;
            if (fragmentPurchasesRechargesBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentPurchasesRechargesBinding3 = fragmentPurchasesRechargesBinding6;
            }
            fragmentPurchasesRechargesBinding3.tvNotRecharges.setText(getString(R.string.message_no_recharges_registered));
            return;
        }
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding7 = this._binding;
        if (fragmentPurchasesRechargesBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPurchasesRechargesBinding7 = null;
        }
        fragmentPurchasesRechargesBinding7.tvNotRecharges.setVisibility(0);
        FragmentPurchasesRechargesBinding fragmentPurchasesRechargesBinding8 = this._binding;
        if (fragmentPurchasesRechargesBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPurchasesRechargesBinding2 = fragmentPurchasesRechargesBinding8;
        }
        fragmentPurchasesRechargesBinding2.tvNotRecharges.setText(getString(R.string.no_recharges_registered_period_selected));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(PurchasesRechargesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(PurchasesRechargesFragmentDirections.INSTANCE.actionNavPurchasesRechargesToFilterPurchasesRechargesFragment());
    }

    private final String getCurrentMonth() {
        String format = new SimpleDateFormat("MMMM", new Locale("es")).format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public PurchasesRechargesFragment() {
        final PurchasesRechargesFragment purchasesRechargesFragment = this;
        final Function0 function0 = null;
        this.rechargesViewModel = FragmentViewModelLazyKt.createViewModelLazy(purchasesRechargesFragment, Reflection.getOrCreateKotlinClass(RechargesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? purchasesRechargesFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$rechargesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PurchasesRechargesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new RechargesViewModelFactory(new TokenManager(requireContext));
            }
        });
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$balanceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PurchasesRechargesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BalanceViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.balanceViewModel = FragmentViewModelLazyKt.createViewModelLazy(purchasesRechargesFragment, Reflection.getOrCreateKotlinClass(BalanceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(Lazy.this);
                return m3794viewModels$lambda1.getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function04 = Function0.this;
                if (function04 != null && (creationExtras = (CreationExtras) function04.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function02);
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$appNoticesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PurchasesRechargesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AppNoticesViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.appNoticesViewModel = FragmentViewModelLazyKt.createViewModelLazy(purchasesRechargesFragment, Reflection.getOrCreateKotlinClass(AppNoticesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$8
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(Lazy.this);
                return m3794viewModels$lambda1.getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.PurchasesRechargesFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function06 = Function0.this;
                if (function06 != null && (creationExtras = (CreationExtras) function06.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy2);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function04);
    }
}
