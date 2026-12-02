package com.easytrip.user.ui.fragments.home.myBilling;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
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
import com.easytrip.user.cases.billingInvoices.BillingInvoicesViewModel;
import com.easytrip.user.cases.billingInvoices.BillingInvoicesViewModelFactory;
import com.easytrip.user.cases.operationsStatus.OperationsStatusViewModel;
import com.easytrip.user.cases.operationsStatus.OperationsStatusViewModelFactory;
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
import com.easytrip.user.core.models.operationsStatus.OperationsStatusResponse;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentMyBillingBinding;
import com.easytrip.user.ui.adapter.MyBillingListAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: MyBillingFragment.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020(H\u0002J\u001c\u0010)\u001a\u00020%2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0+H\u0002J\u0012\u0010,\u001a\u00020%2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J&\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u001a\u00107\u001a\u00020%2\u0006\u00108\u001a\u0002002\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0010\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020%H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b!\u0010\"¨\u0006="}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myBilling/MyBillingFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyBillingBinding;", "appNoticesViewModel", "Lcom/easytrip/user/cases/appnotices/AppNoticesViewModel;", "getAppNoticesViewModel", "()Lcom/easytrip/user/cases/appnotices/AppNoticesViewModel;", "appNoticesViewModel$delegate", "Lkotlin/Lazy;", "balanceViewModel", "Lcom/easytrip/user/cases/balance/BalanceViewModel;", "getBalanceViewModel", "()Lcom/easytrip/user/cases/balance/BalanceViewModel;", "balanceViewModel$delegate", "billingInvoicesViewModel", "Lcom/easytrip/user/cases/billingInvoices/BillingInvoicesViewModel;", "getBillingInvoicesViewModel", "()Lcom/easytrip/user/cases/billingInvoices/BillingInvoicesViewModel;", "billingInvoicesViewModel$delegate", "myBillingListAdapter", "Lcom/easytrip/user/ui/adapter/MyBillingListAdapter;", "getMyBillingListAdapter", "()Lcom/easytrip/user/ui/adapter/MyBillingListAdapter;", "myBillingListAdapter$delegate", "operationsStatusViewModel", "Lcom/easytrip/user/cases/operationsStatus/OperationsStatusViewModel;", "getOperationsStatusViewModel", "()Lcom/easytrip/user/cases/operationsStatus/OperationsStatusViewModel;", "operationsStatusViewModel$delegate", "rechargesViewModel", "Lcom/easytrip/user/cases/recharges/RechargesViewModel;", "getRechargesViewModel", "()Lcom/easytrip/user/cases/recharges/RechargesViewModel;", "rechargesViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "getCurrentMonth", "", "initSpinnerOperationsStatus", "operationsStatus", "", "initView", "rechargesData", "Lcom/easytrip/user/core/models/RechargesData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setDataForfilterListOfRecharges", "accountOperation", "Lcom/easytrip/user/core/models/AccountOperation;", "setInitialQueryMyTrips", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyBillingFragment extends BaseFragment {
    private FragmentMyBillingBinding _binding;

    /* renamed from: appNoticesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy appNoticesViewModel;

    /* renamed from: balanceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy balanceViewModel;

    /* renamed from: billingInvoicesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billingInvoicesViewModel;

    /* renamed from: myBillingListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy myBillingListAdapter = LazyKt.lazy(new Function0<MyBillingListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$myBillingListAdapter$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final MyBillingListAdapter invoke() {
            Context requireContext = MyBillingFragment.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            return new MyBillingListAdapter(requireContext);
        }
    });

    /* renamed from: operationsStatusViewModel$delegate, reason: from kotlin metadata */
    private final Lazy operationsStatusViewModel;

    /* renamed from: rechargesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy rechargesViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final RechargesViewModel getRechargesViewModel() {
        return (RechargesViewModel) this.rechargesViewModel.getValue();
    }

    private final MyBillingListAdapter getMyBillingListAdapter() {
        return (MyBillingListAdapter) this.myBillingListAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BalanceViewModel getBalanceViewModel() {
        return (BalanceViewModel) this.balanceViewModel.getValue();
    }

    private final AppNoticesViewModel getAppNoticesViewModel() {
        return (AppNoticesViewModel) this.appNoticesViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OperationsStatusViewModel getOperationsStatusViewModel() {
        return (OperationsStatusViewModel) this.operationsStatusViewModel.getValue();
    }

    private final BillingInvoicesViewModel getBillingInvoicesViewModel() {
        return (BillingInvoicesViewModel) this.billingInvoicesViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_my_billing, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentMyBillingBinding fragmentMyBillingBinding = (FragmentMyBillingBinding) inflate;
        this._binding = fragmentMyBillingBinding;
        if (fragmentMyBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding = null;
        }
        return fragmentMyBillingBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setInitialQueryMyTrips();
        FragmentMyBillingBinding fragmentMyBillingBinding = this._binding;
        if (fragmentMyBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding = null;
        }
        fragmentMyBillingBinding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$$ExternalSyntheticLambda2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MyBillingFragment.onViewCreated$lambda$0(MyBillingFragment.this);
            }
        });
        getAppNoticesViewModel().getAppNotices();
        getAppNoticesViewModel().getAppNoticesResource().observe(getViewLifecycleOwner(), new MyBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AppNoticesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$onViewCreated$2

            /* compiled from: MyBillingFragment.kt */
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
                FragmentMyBillingBinding fragmentMyBillingBinding2;
                OperationsStatusViewModel operationsStatusViewModel;
                FragmentMyBillingBinding fragmentMyBillingBinding3;
                FragmentMyBillingBinding fragmentMyBillingBinding4;
                Resource<AppNoticesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyBillingFragment myBillingFragment = MyBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myBillingFragment.endLoadingBehavior();
                        myBillingFragment.showError(myBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    myBillingFragment.endLoadingBehavior();
                    AppNoticesResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null) {
                        return;
                    }
                    FragmentMyBillingBinding fragmentMyBillingBinding5 = null;
                    if (data.getOperations().get(0).length() > 0) {
                        fragmentMyBillingBinding3 = myBillingFragment._binding;
                        if (fragmentMyBillingBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentMyBillingBinding3 = null;
                        }
                        fragmentMyBillingBinding3.clContainerNotice.setVisibility(0);
                        fragmentMyBillingBinding4 = myBillingFragment._binding;
                        if (fragmentMyBillingBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentMyBillingBinding5 = fragmentMyBillingBinding4;
                        }
                        fragmentMyBillingBinding5.tvNotice.setText(data.getOperations().get(0));
                    } else {
                        fragmentMyBillingBinding2 = myBillingFragment._binding;
                        if (fragmentMyBillingBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentMyBillingBinding5 = fragmentMyBillingBinding2;
                        }
                        fragmentMyBillingBinding5.clContainerNotice.setVisibility(8);
                    }
                    operationsStatusViewModel = myBillingFragment.getOperationsStatusViewModel();
                    operationsStatusViewModel.getOperationsStatus();
                }
            }
        }));
        getOperationsStatusViewModel().getOperationsStatusResource().observe(getViewLifecycleOwner(), new MyBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends OperationsStatusResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$onViewCreated$3

            /* compiled from: MyBillingFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends OperationsStatusResponse>> event) {
                invoke2((Event<Resource<OperationsStatusResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<OperationsStatusResponse>> event) {
                BalanceViewModel balanceViewModel;
                Resource<OperationsStatusResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyBillingFragment myBillingFragment = MyBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myBillingFragment.endLoadingBehavior();
                        myBillingFragment.showError(myBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        myBillingFragment.endLoadingBehavior();
                        OperationsStatusResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            myBillingFragment.initSpinnerOperationsStatus(data.getData());
                            balanceViewModel = myBillingFragment.getBalanceViewModel();
                            balanceViewModel.getBalance();
                        }
                    }
                }
            }
        }));
        getBalanceViewModel().getBalanceResource().observe(getViewLifecycleOwner(), new MyBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BalanceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$onViewCreated$4

            /* compiled from: MyBillingFragment.kt */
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
                FragmentMyBillingBinding fragmentMyBillingBinding2;
                Resource<BalanceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyBillingFragment myBillingFragment = MyBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myBillingFragment.endLoadingBehavior();
                        myBillingFragment.showError(myBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        BalanceData data2 = data.getData();
                        if (data2 != null) {
                            fragmentMyBillingBinding2 = myBillingFragment._binding;
                            if (fragmentMyBillingBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentMyBillingBinding2 = null;
                            }
                            TextView textView = fragmentMyBillingBinding2.currentlyCreditValue;
                            BalanceDataFormatted formattedBalance = data2.getFormattedBalance();
                            textView.setText(formattedBalance != null ? formattedBalance.getBalance() : null);
                        }
                        rechargesViewModel = myBillingFragment.getRechargesViewModel();
                        rechargesViewModel.getRecharges();
                    }
                }
            }
        }));
        getRechargesViewModel().getRechargesResource().observe(getViewLifecycleOwner(), new MyBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RechargesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$onViewCreated$5

            /* compiled from: MyBillingFragment.kt */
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
                    MyBillingFragment myBillingFragment = MyBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myBillingFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getCode() == 422) {
                            myBillingFragment.initView(null);
                            return;
                        } else {
                            myBillingFragment.showError(myBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                            return;
                        }
                    }
                    if (i != 3) {
                        return;
                    }
                    myBillingFragment.endLoadingBehavior();
                    RechargesResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null) {
                        return;
                    }
                    myBillingFragment.initView(data);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(MyBillingFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAppNoticesViewModel().getAppNotices();
    }

    private final void setInitialQueryMyTrips() {
        Calendar calendar = Calendar.getInstance();
        getRechargesViewModel().setFrom(null);
        getRechargesViewModel().setTo(null);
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
    public final void initSpinnerOperationsStatus(Map<String, String> operationsStatus) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(operationsStatus.values()));
        FragmentMyBillingBinding fragmentMyBillingBinding = this._binding;
        FragmentMyBillingBinding fragmentMyBillingBinding2 = null;
        if (fragmentMyBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding = null;
        }
        fragmentMyBillingBinding.operationsStatusAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentMyBillingBinding fragmentMyBillingBinding3 = this._binding;
        if (fragmentMyBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyBillingBinding2 = fragmentMyBillingBinding3;
        }
        fragmentMyBillingBinding2.operationsStatusAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                MyBillingFragment.initSpinnerOperationsStatus$lambda$1(MyBillingFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerOperationsStatus$lambda$1(MyBillingFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getRechargesViewModel().setOperationsStatus(this$0.getOperationsStatusViewModel().getOperationsStatusKeysList().get(i));
        this$0.getRechargesViewModel().getRecharges();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentMyBillingBinding fragmentMyBillingBinding = this._binding;
        FragmentMyBillingBinding fragmentMyBillingBinding2 = null;
        if (fragmentMyBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding = null;
        }
        fragmentMyBillingBinding.swipeRefreshLayout.setRefreshing(true);
        FragmentMyBillingBinding fragmentMyBillingBinding3 = this._binding;
        if (fragmentMyBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding3 = null;
        }
        fragmentMyBillingBinding3.rvPurchasesRecharges.setEnabled(false);
        FragmentMyBillingBinding fragmentMyBillingBinding4 = this._binding;
        if (fragmentMyBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding4 = null;
        }
        fragmentMyBillingBinding4.rvPurchasesRecharges.setVisibility(8);
        FragmentMyBillingBinding fragmentMyBillingBinding5 = this._binding;
        if (fragmentMyBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding5 = null;
        }
        fragmentMyBillingBinding5.btnGoBillingData.setVisibility(8);
        FragmentMyBillingBinding fragmentMyBillingBinding6 = this._binding;
        if (fragmentMyBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding6 = null;
        }
        fragmentMyBillingBinding6.cardBillingConfig.setVisibility(8);
        FragmentMyBillingBinding fragmentMyBillingBinding7 = this._binding;
        if (fragmentMyBillingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding7 = null;
        }
        fragmentMyBillingBinding7.tvNotRecharges.setVisibility(8);
        FragmentMyBillingBinding fragmentMyBillingBinding8 = this._binding;
        if (fragmentMyBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding8 = null;
        }
        fragmentMyBillingBinding8.cardCurrentBalance.setVisibility(8);
        FragmentMyBillingBinding fragmentMyBillingBinding9 = this._binding;
        if (fragmentMyBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding9 = null;
        }
        fragmentMyBillingBinding9.clContainerNotice.setVisibility(8);
        FragmentMyBillingBinding fragmentMyBillingBinding10 = this._binding;
        if (fragmentMyBillingBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyBillingBinding2 = fragmentMyBillingBinding10;
        }
        fragmentMyBillingBinding2.operationsStatusInputLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentMyBillingBinding fragmentMyBillingBinding = this._binding;
        FragmentMyBillingBinding fragmentMyBillingBinding2 = null;
        if (fragmentMyBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding = null;
        }
        fragmentMyBillingBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentMyBillingBinding fragmentMyBillingBinding3 = this._binding;
        if (fragmentMyBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding3 = null;
        }
        fragmentMyBillingBinding3.rvPurchasesRecharges.setEnabled(true);
        FragmentMyBillingBinding fragmentMyBillingBinding4 = this._binding;
        if (fragmentMyBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding4 = null;
        }
        fragmentMyBillingBinding4.rvPurchasesRecharges.setVisibility(0);
        FragmentMyBillingBinding fragmentMyBillingBinding5 = this._binding;
        if (fragmentMyBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding5 = null;
        }
        fragmentMyBillingBinding5.btnGoBillingData.setVisibility(0);
        FragmentMyBillingBinding fragmentMyBillingBinding6 = this._binding;
        if (fragmentMyBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding6 = null;
        }
        fragmentMyBillingBinding6.cardBillingConfig.setVisibility(0);
        FragmentMyBillingBinding fragmentMyBillingBinding7 = this._binding;
        if (fragmentMyBillingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding7 = null;
        }
        fragmentMyBillingBinding7.tvNotRecharges.setVisibility(8);
        FragmentMyBillingBinding fragmentMyBillingBinding8 = this._binding;
        if (fragmentMyBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding8 = null;
        }
        fragmentMyBillingBinding8.cardCurrentBalance.setVisibility(0);
        FragmentMyBillingBinding fragmentMyBillingBinding9 = this._binding;
        if (fragmentMyBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding9 = null;
        }
        fragmentMyBillingBinding9.clContainerNotice.setVisibility(0);
        FragmentMyBillingBinding fragmentMyBillingBinding10 = this._binding;
        if (fragmentMyBillingBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyBillingBinding2 = fragmentMyBillingBinding10;
        }
        fragmentMyBillingBinding2.operationsStatusInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(RechargesData rechargesData) {
        FragmentMyBillingBinding fragmentMyBillingBinding = this._binding;
        FragmentMyBillingBinding fragmentMyBillingBinding2 = null;
        FragmentMyBillingBinding fragmentMyBillingBinding3 = null;
        if (fragmentMyBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding = null;
        }
        fragmentMyBillingBinding.btnGoBillingData.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyBillingFragment.initView$lambda$2(MyBillingFragment.this, view);
            }
        });
        FragmentMyBillingBinding fragmentMyBillingBinding4 = this._binding;
        if (fragmentMyBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding4 = null;
        }
        fragmentMyBillingBinding4.cardBillingConfig.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyBillingFragment.initView$lambda$3(MyBillingFragment.this, view);
            }
        });
        List<AccountOperation> accountOperationList = rechargesData != null ? rechargesData.getAccountOperationList() : null;
        if (accountOperationList != null && !accountOperationList.isEmpty()) {
            FragmentMyBillingBinding fragmentMyBillingBinding5 = this._binding;
            if (fragmentMyBillingBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyBillingBinding5 = null;
            }
            fragmentMyBillingBinding5.rvPurchasesRecharges.setAdapter(getMyBillingListAdapter());
            MyBillingListAdapter myBillingListAdapter = getMyBillingListAdapter();
            List<AccountOperation> accountOperationList2 = rechargesData != null ? rechargesData.getAccountOperationList() : null;
            Intrinsics.checkNotNull(accountOperationList2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.easytrip.user.core.models.AccountOperation>");
            myBillingListAdapter.submitList(TypeIntrinsics.asMutableList(accountOperationList2));
            getMyBillingListAdapter().setOnClickItemListener(new Function1<AccountOperation, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$initView$3
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AccountOperation accountOperation) {
                    invoke2(accountOperation);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(AccountOperation accountOperation) {
                    Intrinsics.checkNotNullParameter(accountOperation, "accountOperation");
                    if (!Intrinsics.areEqual(accountOperation.getStatus(), "Paid")) {
                        MyBillingFragment.this.setDataForfilterListOfRecharges(accountOperation);
                        MyBillingFragment.this.safeNav(MyBillingFragmentDirections.INSTANCE.actionGlobalNavMyBillingHistory());
                    } else {
                        MyBillingFragment.this.safeNav(MyBillingFragmentDirections.INSTANCE.actionNavMyBillingToInvoicePurchasesRechargesFragment(accountOperation));
                    }
                }
            });
            return;
        }
        if (getRechargesViewModel().getLastMonthActive()) {
            FragmentMyBillingBinding fragmentMyBillingBinding6 = this._binding;
            if (fragmentMyBillingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyBillingBinding6 = null;
            }
            fragmentMyBillingBinding6.tvNotRecharges.setVisibility(0);
            FragmentMyBillingBinding fragmentMyBillingBinding7 = this._binding;
            if (fragmentMyBillingBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyBillingBinding3 = fragmentMyBillingBinding7;
            }
            fragmentMyBillingBinding3.tvNotRecharges.setText(getString(R.string.message_no_recharges_registered));
            return;
        }
        FragmentMyBillingBinding fragmentMyBillingBinding8 = this._binding;
        if (fragmentMyBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyBillingBinding8 = null;
        }
        fragmentMyBillingBinding8.tvNotRecharges.setVisibility(0);
        FragmentMyBillingBinding fragmentMyBillingBinding9 = this._binding;
        if (fragmentMyBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyBillingBinding2 = fragmentMyBillingBinding9;
        }
        fragmentMyBillingBinding2.tvNotRecharges.setText(getString(R.string.no_recharges_registered_period_selected));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(MyBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyBillingFragmentDirections.INSTANCE.actionNavMyBillingHistoryToAddressesInvoicesFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(MyBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyBillingFragmentDirections.INSTANCE.actionNavMyBillingHistoryToConfigAutomaticBillingFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDataForfilterListOfRecharges(AccountOperation accountOperation) {
        getBillingInvoicesViewModel().setFrom(EasytripUtils.INSTANCE.getMilliFromDate(accountOperation.getOperationTime()));
        getBillingInvoicesViewModel().setTo(EasytripUtils.INSTANCE.getMilliFromDate(accountOperation.getOperationTime()) + 2592000000L);
    }

    private final String getCurrentMonth() {
        String format = new SimpleDateFormat("MMMM", new Locale("es")).format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public MyBillingFragment() {
        final MyBillingFragment myBillingFragment = this;
        final Function0 function0 = null;
        this.rechargesViewModel = FragmentViewModelLazyKt.createViewModelLazy(myBillingFragment, Reflection.getOrCreateKotlinClass(RechargesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? myBillingFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$rechargesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new RechargesViewModelFactory(new TokenManager(requireContext));
            }
        });
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$balanceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BalanceViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.balanceViewModel = FragmentViewModelLazyKt.createViewModelLazy(myBillingFragment, Reflection.getOrCreateKotlinClass(BalanceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$appNoticesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AppNoticesViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.appNoticesViewModel = FragmentViewModelLazyKt.createViewModelLazy(myBillingFragment, Reflection.getOrCreateKotlinClass(AppNoticesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$operationsStatusViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new OperationsStatusViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.operationsStatusViewModel = FragmentViewModelLazyKt.createViewModelLazy(myBillingFragment, Reflection.getOrCreateKotlinClass(OperationsStatusViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$viewModels$default$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function08 = Function0.this;
                if (function08 != null && (creationExtras = (CreationExtras) function08.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy3);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function06);
        this.billingInvoicesViewModel = FragmentViewModelLazyKt.createViewModelLazy(myBillingFragment, Reflection.getOrCreateKotlinClass(BillingInvoicesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$special$$inlined$activityViewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function08 = Function0.this;
                return (function08 == null || (creationExtras = (CreationExtras) function08.invoke()) == null) ? myBillingFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myBilling.MyBillingFragment$billingInvoicesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillingInvoicesViewModelFactory(requireContext);
            }
        });
    }
}
