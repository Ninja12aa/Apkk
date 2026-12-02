package com.easytrip.user.ui.fragments.home.myHistoryBilling;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.easytrip.user.cases.billingInvoices.BillingInvoicesViewModel;
import com.easytrip.user.cases.billingInvoices.BillingInvoicesViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.appnotices.AppNoticesData;
import com.easytrip.user.core.models.appnotices.AppNoticesResponse;
import com.easytrip.user.core.models.billingInvoices.AccountInvoice;
import com.easytrip.user.core.models.billingInvoices.BillingInvoicesData;
import com.easytrip.user.core.models.billingInvoices.BillingInvoicesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentMyHistoryBillingBinding;
import com.easytrip.user.ui.adapter.BillingInvoicesListAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: MyHistoryBillingFragment.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J$\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010)\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013¨\u0006*"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/MyHistoryBillingFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyHistoryBillingBinding;", "appNoticesViewModel", "Lcom/easytrip/user/cases/appnotices/AppNoticesViewModel;", "getAppNoticesViewModel", "()Lcom/easytrip/user/cases/appnotices/AppNoticesViewModel;", "appNoticesViewModel$delegate", "Lkotlin/Lazy;", "billingInvoicesListAdapter", "Lcom/easytrip/user/ui/adapter/BillingInvoicesListAdapter;", "getBillingInvoicesListAdapter", "()Lcom/easytrip/user/ui/adapter/BillingInvoicesListAdapter;", "billingInvoicesListAdapter$delegate", "billingInvoicesViewModel", "Lcom/easytrip/user/cases/billingInvoices/BillingInvoicesViewModel;", "getBillingInvoicesViewModel", "()Lcom/easytrip/user/cases/billingInvoices/BillingInvoicesViewModel;", "billingInvoicesViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "firstDayOfMonth", "Ljava/util/Date;", "date", "firstDayOfMonthPass", "initView", "billingInvoicesData", "Lcom/easytrip/user/core/models/billingInvoices/BillingInvoicesData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setInitialQueryMyTrips", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyHistoryBillingFragment extends BaseFragment {
    private FragmentMyHistoryBillingBinding _binding;

    /* renamed from: appNoticesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy appNoticesViewModel;

    /* renamed from: billingInvoicesListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy billingInvoicesListAdapter = LazyKt.lazy(new Function0<BillingInvoicesListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$billingInvoicesListAdapter$2
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final BillingInvoicesListAdapter invoke() {
            Context requireContext = MyHistoryBillingFragment.this.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            return new BillingInvoicesListAdapter(requireContext);
        }
    });

    /* renamed from: billingInvoicesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billingInvoicesViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingInvoicesViewModel getBillingInvoicesViewModel() {
        return (BillingInvoicesViewModel) this.billingInvoicesViewModel.getValue();
    }

    private final BillingInvoicesListAdapter getBillingInvoicesListAdapter() {
        return (BillingInvoicesListAdapter) this.billingInvoicesListAdapter.getValue();
    }

    private final AppNoticesViewModel getAppNoticesViewModel() {
        return (AppNoticesViewModel) this.appNoticesViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_my_history_billing, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding = (FragmentMyHistoryBillingBinding) inflate;
        this._binding = fragmentMyHistoryBillingBinding;
        if (fragmentMyHistoryBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding = null;
        }
        View root = fragmentMyHistoryBillingBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setInitialQueryMyTrips();
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding = this._binding;
        if (fragmentMyHistoryBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding = null;
        }
        fragmentMyHistoryBillingBinding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$$ExternalSyntheticLambda3
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MyHistoryBillingFragment.onViewCreated$lambda$0(MyHistoryBillingFragment.this);
            }
        });
        getAppNoticesViewModel().getAppNotices();
        getAppNoticesViewModel().getAppNoticesResource().observe(getViewLifecycleOwner(), new MyHistoryBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AppNoticesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$onViewCreated$2

            /* compiled from: MyHistoryBillingFragment.kt */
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
                FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding2;
                BillingInvoicesViewModel billingInvoicesViewModel;
                FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding3;
                FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding4;
                Resource<AppNoticesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyHistoryBillingFragment myHistoryBillingFragment = MyHistoryBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myHistoryBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myHistoryBillingFragment.endLoadingBehavior();
                        myHistoryBillingFragment.showError(myHistoryBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    myHistoryBillingFragment.endLoadingBehavior();
                    AppNoticesResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null) {
                        return;
                    }
                    FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding5 = null;
                    if (data.getBillingInvoices().get(0).length() > 0) {
                        fragmentMyHistoryBillingBinding3 = myHistoryBillingFragment._binding;
                        if (fragmentMyHistoryBillingBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentMyHistoryBillingBinding3 = null;
                        }
                        fragmentMyHistoryBillingBinding3.clContainerNotice.setVisibility(0);
                        fragmentMyHistoryBillingBinding4 = myHistoryBillingFragment._binding;
                        if (fragmentMyHistoryBillingBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentMyHistoryBillingBinding5 = fragmentMyHistoryBillingBinding4;
                        }
                        fragmentMyHistoryBillingBinding5.tvNotice.setText(data.getBillingInvoices().get(0));
                    } else {
                        fragmentMyHistoryBillingBinding2 = myHistoryBillingFragment._binding;
                        if (fragmentMyHistoryBillingBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentMyHistoryBillingBinding5 = fragmentMyHistoryBillingBinding2;
                        }
                        fragmentMyHistoryBillingBinding5.clContainerNotice.setVisibility(8);
                    }
                    billingInvoicesViewModel = myHistoryBillingFragment.getBillingInvoicesViewModel();
                    billingInvoicesViewModel.getBillingInvoices();
                }
            }
        }));
        getBillingInvoicesViewModel().getBillingInvoicesResource().observe(getViewLifecycleOwner(), new MyHistoryBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillingInvoicesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$onViewCreated$3

            /* compiled from: MyHistoryBillingFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BillingInvoicesResponse>> event) {
                invoke2((Event<Resource<BillingInvoicesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BillingInvoicesResponse>> event) {
                Resource<BillingInvoicesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyHistoryBillingFragment myHistoryBillingFragment = MyHistoryBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myHistoryBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myHistoryBillingFragment.endLoadingBehavior();
                        myHistoryBillingFragment.showError(myHistoryBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        myHistoryBillingFragment.endLoadingBehavior();
                        BillingInvoicesResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            myHistoryBillingFragment.initView(data.getData());
                        }
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(MyHistoryBillingFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAppNoticesViewModel().getAppNotices();
    }

    private final void setInitialQueryMyTrips() {
        Calendar calendar = Calendar.getInstance();
        if (getBillingInvoicesViewModel().getFrom() == null) {
            getBillingInvoicesViewModel().setFrom(new Date(calendar.getTimeInMillis() - 2592000000L).getTime());
            getBillingInvoicesViewModel().setLastMonthActive(true);
        }
        if (getBillingInvoicesViewModel().getTo() == null) {
            getBillingInvoicesViewModel().setTo(calendar.getTimeInMillis());
            getBillingInvoicesViewModel().setLastMonthActive(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding = this._binding;
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding2 = null;
        if (fragmentMyHistoryBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding = null;
        }
        fragmentMyHistoryBillingBinding.swipeRefreshLayout.setRefreshing(true);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding3 = this._binding;
        if (fragmentMyHistoryBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding3 = null;
        }
        fragmentMyHistoryBillingBinding3.rvBillingInvoices.setEnabled(false);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding4 = this._binding;
        if (fragmentMyHistoryBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding4 = null;
        }
        fragmentMyHistoryBillingBinding4.rvBillingInvoices.setVisibility(8);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding5 = this._binding;
        if (fragmentMyHistoryBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding5 = null;
        }
        fragmentMyHistoryBillingBinding5.btnFilterBilling.setVisibility(4);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding6 = this._binding;
        if (fragmentMyHistoryBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding6 = null;
        }
        fragmentMyHistoryBillingBinding6.btnFilterBilling.setEnabled(false);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding7 = this._binding;
        if (fragmentMyHistoryBillingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding7 = null;
        }
        fragmentMyHistoryBillingBinding7.btnGoBillingData.setVisibility(4);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding8 = this._binding;
        if (fragmentMyHistoryBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding8 = null;
        }
        fragmentMyHistoryBillingBinding8.btnGoBillingData.setEnabled(false);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding9 = this._binding;
        if (fragmentMyHistoryBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding9 = null;
        }
        fragmentMyHistoryBillingBinding9.cardBillingConfig.setVisibility(4);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding10 = this._binding;
        if (fragmentMyHistoryBillingBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding10 = null;
        }
        fragmentMyHistoryBillingBinding10.cardBillingConfig.setEnabled(false);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding11 = this._binding;
        if (fragmentMyHistoryBillingBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding11 = null;
        }
        fragmentMyHistoryBillingBinding11.txtNoBillingInvoices.setVisibility(8);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding12 = this._binding;
        if (fragmentMyHistoryBillingBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyHistoryBillingBinding2 = fragmentMyHistoryBillingBinding12;
        }
        fragmentMyHistoryBillingBinding2.clContainerNotice.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding = this._binding;
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding2 = null;
        if (fragmentMyHistoryBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding = null;
        }
        fragmentMyHistoryBillingBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding3 = this._binding;
        if (fragmentMyHistoryBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding3 = null;
        }
        fragmentMyHistoryBillingBinding3.rvBillingInvoices.setEnabled(true);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding4 = this._binding;
        if (fragmentMyHistoryBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding4 = null;
        }
        fragmentMyHistoryBillingBinding4.rvBillingInvoices.setVisibility(0);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding5 = this._binding;
        if (fragmentMyHistoryBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding5 = null;
        }
        fragmentMyHistoryBillingBinding5.btnFilterBilling.setVisibility(0);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding6 = this._binding;
        if (fragmentMyHistoryBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding6 = null;
        }
        fragmentMyHistoryBillingBinding6.btnFilterBilling.setEnabled(true);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding7 = this._binding;
        if (fragmentMyHistoryBillingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding7 = null;
        }
        fragmentMyHistoryBillingBinding7.btnGoBillingData.setVisibility(0);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding8 = this._binding;
        if (fragmentMyHistoryBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding8 = null;
        }
        fragmentMyHistoryBillingBinding8.btnGoBillingData.setEnabled(true);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding9 = this._binding;
        if (fragmentMyHistoryBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding9 = null;
        }
        fragmentMyHistoryBillingBinding9.cardBillingConfig.setVisibility(0);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding10 = this._binding;
        if (fragmentMyHistoryBillingBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding10 = null;
        }
        fragmentMyHistoryBillingBinding10.cardBillingConfig.setEnabled(true);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding11 = this._binding;
        if (fragmentMyHistoryBillingBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding11 = null;
        }
        fragmentMyHistoryBillingBinding11.txtNoBillingInvoices.setVisibility(8);
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding12 = this._binding;
        if (fragmentMyHistoryBillingBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyHistoryBillingBinding2 = fragmentMyHistoryBillingBinding12;
        }
        fragmentMyHistoryBillingBinding2.clContainerNotice.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(BillingInvoicesData billingInvoicesData) {
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding = this._binding;
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding2 = null;
        if (fragmentMyHistoryBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding = null;
        }
        fragmentMyHistoryBillingBinding.btnFilterBilling.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyHistoryBillingFragment.initView$lambda$1(MyHistoryBillingFragment.this, view);
            }
        });
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding3 = this._binding;
        if (fragmentMyHistoryBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding3 = null;
        }
        fragmentMyHistoryBillingBinding3.btnGoBillingData.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyHistoryBillingFragment.initView$lambda$2(MyHistoryBillingFragment.this, view);
            }
        });
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding4 = this._binding;
        if (fragmentMyHistoryBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding4 = null;
        }
        fragmentMyHistoryBillingBinding4.cardBillingConfig.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyHistoryBillingFragment.initView$lambda$3(MyHistoryBillingFragment.this, view);
            }
        });
        List<AccountInvoice> accountInvoiceList = billingInvoicesData.getAccountInvoiceList();
        if (accountInvoiceList != null && !accountInvoiceList.isEmpty()) {
            FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding5 = this._binding;
            if (fragmentMyHistoryBillingBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyHistoryBillingBinding2 = fragmentMyHistoryBillingBinding5;
            }
            fragmentMyHistoryBillingBinding2.rvBillingInvoices.setAdapter(getBillingInvoicesListAdapter());
            getBillingInvoicesListAdapter().submitList(billingInvoicesData.getAccountInvoiceList());
            getBillingInvoicesListAdapter().setOnClickItemListener(new Function1<AccountInvoice, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$initView$4
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AccountInvoice accountInvoice) {
                    invoke2(accountInvoice);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(AccountInvoice accountInvoice) {
                    Intrinsics.checkNotNullParameter(accountInvoice, "accountInvoice");
                    MyHistoryBillingFragment.this.safeNav(MyHistoryBillingFragmentDirections.INSTANCE.actionNavMyBillingHistoryToBillDetailFragment(accountInvoice));
                }
            });
            return;
        }
        if (getBillingInvoicesViewModel().getLastMonthActive()) {
            FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding6 = this._binding;
            if (fragmentMyHistoryBillingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyHistoryBillingBinding6 = null;
            }
            fragmentMyHistoryBillingBinding6.txtNoBillingInvoices.setText(getString(R.string.no_billing_invoices_registered));
            FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding7 = this._binding;
            if (fragmentMyHistoryBillingBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyHistoryBillingBinding2 = fragmentMyHistoryBillingBinding7;
            }
            fragmentMyHistoryBillingBinding2.txtNoBillingInvoices.setVisibility(0);
            return;
        }
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding8 = this._binding;
        if (fragmentMyHistoryBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyHistoryBillingBinding8 = null;
        }
        fragmentMyHistoryBillingBinding8.txtNoBillingInvoices.setText(getString(R.string.no_billing_invoices_registered));
        FragmentMyHistoryBillingBinding fragmentMyHistoryBillingBinding9 = this._binding;
        if (fragmentMyHistoryBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyHistoryBillingBinding2 = fragmentMyHistoryBillingBinding9;
        }
        fragmentMyHistoryBillingBinding2.txtNoBillingInvoices.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(MyHistoryBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyHistoryBillingFragmentDirections.INSTANCE.actionNavMyBillingHistoryToFilterBilling());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(MyHistoryBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyHistoryBillingFragmentDirections.INSTANCE.actionNavMyBillingHistoryToAddressesInvoicesFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(MyHistoryBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyHistoryBillingFragmentDirections.INSTANCE.actionNavMyBillingHistoryToConfigAutomaticBillingFragment());
    }

    private final Date firstDayOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(5, 1);
        return calendar.getTime();
    }

    private final Date firstDayOfMonthPass(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(5, 1);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public MyHistoryBillingFragment() {
        final MyHistoryBillingFragment myHistoryBillingFragment = this;
        final Function0 function0 = null;
        this.billingInvoicesViewModel = FragmentViewModelLazyKt.createViewModelLazy(myHistoryBillingFragment, Reflection.getOrCreateKotlinClass(BillingInvoicesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? myHistoryBillingFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$billingInvoicesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyHistoryBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillingInvoicesViewModelFactory(requireContext);
            }
        });
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$appNoticesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyHistoryBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AppNoticesViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.appNoticesViewModel = FragmentViewModelLazyKt.createViewModelLazy(myHistoryBillingFragment, Reflection.getOrCreateKotlinClass(AppNoticesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.MyHistoryBillingFragment$special$$inlined$viewModels$default$4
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
    }
}
