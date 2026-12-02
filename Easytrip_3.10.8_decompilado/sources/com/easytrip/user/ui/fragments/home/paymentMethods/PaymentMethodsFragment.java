package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.easytrip.user.cases.deleteRechargeAutomaticRecharge.DeleteAutomaticRechargeViewModel;
import com.easytrip.user.cases.deleteRechargeAutomaticRecharge.DeleteAutomaticRechargeViewModelFactory;
import com.easytrip.user.cases.rechargeStatus.RechargeStatusViewModel;
import com.easytrip.user.cases.rechargeStatus.RechargeStatusViewModelFactory;
import com.easytrip.user.cases.recharges.GetPointsOfSaleViewModel;
import com.easytrip.user.cases.recharges.GetPointsOfSaleViewModelFactory;
import com.easytrip.user.core.models.deleteAutomaticRecharge.DeleteAutomaticRechargeResponse;
import com.easytrip.user.core.models.rechargeStatus.FormattedRechargeStatus;
import com.easytrip.user.core.models.rechargeStatus.RechargeStatusData;
import com.easytrip.user.core.models.rechargeStatus.RechargeStatusResponse;
import com.easytrip.user.core.models.recharges.PointsOfRechargeObject;
import com.easytrip.user.core.models.recharges.PointsOfSaleResponse;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentPaymentMethodsBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.utils.alert.AlertDialogFragment;
import com.easytrip.user.ui.utils.alert.IListeneAlertDialog;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import lib.android.paypal.com.magnessdk.g;

/* compiled from: PaymentMethodsFragment.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J$\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002J\u0010\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020*H\u0002J\b\u0010.\u001a\u00020\u0018H\u0002J\b\u0010/\u001a\u00020\u0018H\u0002J\u0010\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u000202H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015¨\u00063"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/PaymentMethodsFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Lcom/easytrip/user/ui/utils/alert/IListeneAlertDialog;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentPaymentMethodsBinding;", "deleteAutomaticRechargeViewModel", "Lcom/easytrip/user/cases/deleteRechargeAutomaticRecharge/DeleteAutomaticRechargeViewModel;", "getDeleteAutomaticRechargeViewModel", "()Lcom/easytrip/user/cases/deleteRechargeAutomaticRecharge/DeleteAutomaticRechargeViewModel;", "deleteAutomaticRechargeViewModel$delegate", "Lkotlin/Lazy;", "getPointsOfSaleViewModel", "Lcom/easytrip/user/cases/recharges/GetPointsOfSaleViewModel;", "getGetPointsOfSaleViewModel", "()Lcom/easytrip/user/cases/recharges/GetPointsOfSaleViewModel;", "getPointsOfSaleViewModel$delegate", "rechargeStatusViewModel", "Lcom/easytrip/user/cases/rechargeStatus/RechargeStatusViewModel;", "getRechargeStatusViewModel", "()Lcom/easytrip/user/cases/rechargeStatus/RechargeStatusViewModel;", "rechargeStatusViewModel$delegate", "actionForButtonAccept", "", "actionForButtonCancel", "beginLoadingBehaviorRechargeConfig", "endLoadingBehaviorRechargeConfig", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "selectedDayWeekly", "", "day", "selectedPeriod", TypedValues.CycleType.S_WAVE_PERIOD, "showAlertCustomize", "showInitRechargeConfigCard", "showRechargeConfigCardFilled", "rechargeStatusData", "Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodsFragment extends BaseFragment implements IListeneAlertDialog, View.OnClickListener {
    private FragmentPaymentMethodsBinding _binding;

    /* renamed from: deleteAutomaticRechargeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy deleteAutomaticRechargeViewModel;

    /* renamed from: getPointsOfSaleViewModel$delegate, reason: from kotlin metadata */
    private final Lazy getPointsOfSaleViewModel;

    /* renamed from: rechargeStatusViewModel$delegate, reason: from kotlin metadata */
    private final Lazy rechargeStatusViewModel;

    @Override // com.easytrip.user.ui.utils.alert.IListeneAlertDialog
    public void actionForButtonCancel() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RechargeStatusViewModel getRechargeStatusViewModel() {
        return (RechargeStatusViewModel) this.rechargeStatusViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeleteAutomaticRechargeViewModel getDeleteAutomaticRechargeViewModel() {
        return (DeleteAutomaticRechargeViewModel) this.deleteAutomaticRechargeViewModel.getValue();
    }

    private final GetPointsOfSaleViewModel getGetPointsOfSaleViewModel() {
        return (GetPointsOfSaleViewModel) this.getPointsOfSaleViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Recargas");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_payment_methods, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding = (FragmentPaymentMethodsBinding) inflate;
        this._binding = fragmentPaymentMethodsBinding;
        if (fragmentPaymentMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding = null;
        }
        View root = fragmentPaymentMethodsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding = this._binding;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding2 = null;
        if (fragmentPaymentMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding = null;
        }
        PaymentMethodsFragment paymentMethodsFragment = this;
        fragmentPaymentMethodsBinding.creditCardCard.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding3 = this._binding;
        if (fragmentPaymentMethodsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding3 = null;
        }
        fragmentPaymentMethodsBinding3.oxxoCard.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding4 = this._binding;
        if (fragmentPaymentMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding4 = null;
        }
        fragmentPaymentMethodsBinding4.speiCard.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding5 = this._binding;
        if (fragmentPaymentMethodsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding5 = null;
        }
        fragmentPaymentMethodsBinding5.rechargeConfigButton.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding6 = this._binding;
        if (fragmentPaymentMethodsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding6 = null;
        }
        fragmentPaymentMethodsBinding6.paypalCard.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding7 = this._binding;
        if (fragmentPaymentMethodsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding7 = null;
        }
        fragmentPaymentMethodsBinding7.spinCard.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding8 = this._binding;
        if (fragmentPaymentMethodsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding8 = null;
        }
        fragmentPaymentMethodsBinding8.sixCard.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding9 = this._binding;
        if (fragmentPaymentMethodsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding9 = null;
        }
        fragmentPaymentMethodsBinding9.goMart.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding10 = this._binding;
        if (fragmentPaymentMethodsBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding10 = null;
        }
        fragmentPaymentMethodsBinding10.unoDosTresCard.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding11 = this._binding;
        if (fragmentPaymentMethodsBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding11 = null;
        }
        fragmentPaymentMethodsBinding11.sysTienda.setOnClickListener(paymentMethodsFragment);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding12 = this._binding;
        if (fragmentPaymentMethodsBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaymentMethodsBinding2 = fragmentPaymentMethodsBinding12;
        }
        fragmentPaymentMethodsBinding2.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$$ExternalSyntheticLambda1
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                PaymentMethodsFragment.onViewCreated$lambda$1(PaymentMethodsFragment.this);
            }
        });
        getGetPointsOfSaleViewModel().gePointsOfSale();
        getGetPointsOfSaleViewModel().getGetPointsOfSaleResource().observe(getViewLifecycleOwner(), new PaymentMethodsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends PointsOfSaleResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$onViewCreated$2

            /* compiled from: PaymentMethodsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends PointsOfSaleResponse>> event) {
                invoke2((Event<Resource<PointsOfSaleResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<PointsOfSaleResponse>> event) {
                RechargeStatusViewModel rechargeStatusViewModel;
                Resource<PointsOfSaleResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PaymentMethodsFragment paymentMethodsFragment2 = PaymentMethodsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        paymentMethodsFragment2.beginLoadingBehaviorRechargeConfig();
                        return;
                    }
                    if (i == 2) {
                        paymentMethodsFragment2.endLoadingBehaviorRechargeConfig();
                        paymentMethodsFragment2.showError(paymentMethodsFragment2.getErrorMessageFromResource(contentIfNotHandled));
                    } else if (i == 3 && contentIfNotHandled.getData() != null) {
                        rechargeStatusViewModel = paymentMethodsFragment2.getRechargeStatusViewModel();
                        rechargeStatusViewModel.getRechargeStatus();
                    }
                }
            }
        }));
        getRechargeStatusViewModel().getRechargeStatus();
        getRechargeStatusViewModel().getRechargeStatusResource().observe(getViewLifecycleOwner(), new PaymentMethodsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RechargeStatusResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$onViewCreated$3

            /* compiled from: PaymentMethodsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RechargeStatusResponse>> event) {
                invoke2((Event<Resource<RechargeStatusResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RechargeStatusResponse>> event) {
                Resource<RechargeStatusResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PaymentMethodsFragment paymentMethodsFragment2 = PaymentMethodsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        paymentMethodsFragment2.beginLoadingBehaviorRechargeConfig();
                        return;
                    }
                    if (i == 2) {
                        paymentMethodsFragment2.endLoadingBehaviorRechargeConfig();
                        paymentMethodsFragment2.showError(paymentMethodsFragment2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    paymentMethodsFragment2.endLoadingBehaviorRechargeConfig();
                    RechargeStatusResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        RechargeStatusData data2 = data.getData();
                        if ((data2 != null ? data2.getFormatted() : null) == null || data.getData().getTrans() == null) {
                            paymentMethodsFragment2.showInitRechargeConfigCard();
                        } else {
                            paymentMethodsFragment2.showRechargeConfigCardFilled(data.getData());
                        }
                    }
                }
            }
        }));
        getDeleteAutomaticRechargeViewModel().getDeleteautomaticRechargeResource().observe(getViewLifecycleOwner(), new PaymentMethodsFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DeleteAutomaticRechargeResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$onViewCreated$4

            /* compiled from: PaymentMethodsFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends DeleteAutomaticRechargeResponse>> event) {
                invoke2((Event<Resource<DeleteAutomaticRechargeResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<DeleteAutomaticRechargeResponse>> event) {
                RechargeStatusViewModel rechargeStatusViewModel;
                Resource<DeleteAutomaticRechargeResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PaymentMethodsFragment paymentMethodsFragment2 = PaymentMethodsFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        paymentMethodsFragment2.beginLoadingBehaviorRechargeConfig();
                        return;
                    }
                    if (i == 2) {
                        paymentMethodsFragment2.endLoadingBehaviorRechargeConfig();
                        paymentMethodsFragment2.showError(paymentMethodsFragment2.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        paymentMethodsFragment2.endLoadingBehaviorRechargeConfig();
                        if (contentIfNotHandled.getData() != null) {
                            String string = paymentMethodsFragment2.getString(R.string.message_success_delete_automatic_recharge);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            paymentMethodsFragment2.showSuccess(string);
                            rechargeStatusViewModel = paymentMethodsFragment2.getRechargeStatusViewModel();
                            rechargeStatusViewModel.getRechargeStatus();
                        }
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(PaymentMethodsFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getGetPointsOfSaleViewModel().gePointsOfSale();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        PointsOfRechargeObject pointsOfRechargeObject;
        String link;
        String link2;
        String link3;
        String link4;
        String link5;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding2 = this._binding;
        if (fragmentPaymentMethodsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding2 = null;
        }
        int id = fragmentPaymentMethodsBinding2.creditCardCard.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            safeNav(PaymentMethodsFragmentDirections.INSTANCE.actionPaymentMethodsFragmentToMyCardsFragment());
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding3 = this._binding;
        if (fragmentPaymentMethodsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding3 = null;
        }
        int id2 = fragmentPaymentMethodsBinding3.oxxoCard.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            String string = getString(R.string.advice);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.advice_payment_oxxo_store);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            showConfirmTitleDialogOneAction(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$onClick$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding4 = this._binding;
        if (fragmentPaymentMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding4 = null;
        }
        int id3 = fragmentPaymentMethodsBinding4.speiCard.getId();
        if (valueOf != null && valueOf.intValue() == id3) {
            showAlertCustomize();
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding5 = this._binding;
        if (fragmentPaymentMethodsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding5 = null;
        }
        int id4 = fragmentPaymentMethodsBinding5.rechargeConfigButton.getId();
        if (valueOf != null && valueOf.intValue() == id4) {
            safeNav(PaymentMethodsFragmentDirections.INSTANCE.actionNavTagsToAutomaticRechargeFragment(null));
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding6 = this._binding;
        if (fragmentPaymentMethodsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding6 = null;
        }
        int id5 = fragmentPaymentMethodsBinding6.paypalCard.getId();
        if (valueOf != null && valueOf.intValue() == id5) {
            safeNav(PaymentMethodsFragmentDirections.INSTANCE.actionPaymentMethodsFragmentToPaypalFragment());
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding7 = this._binding;
        if (fragmentPaymentMethodsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding7 = null;
        }
        int id6 = fragmentPaymentMethodsBinding7.spinCard.getId();
        if (valueOf != null && valueOf.intValue() == id6) {
            PointsOfRechargeObject pointsOfRechargeObject2 = getGetPointsOfSaleViewModel().getPointsOfRechargeMap().get("spin");
            if (pointsOfRechargeObject2 == null || (link5 = pointsOfRechargeObject2.getLink()) == null) {
                return;
            }
            EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            companion.openNavegador(link5, requireContext);
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding8 = this._binding;
        if (fragmentPaymentMethodsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding8 = null;
        }
        int id7 = fragmentPaymentMethodsBinding8.sixCard.getId();
        if (valueOf != null && valueOf.intValue() == id7) {
            PointsOfRechargeObject pointsOfRechargeObject3 = getGetPointsOfSaleViewModel().getPointsOfRechargeMap().get("six");
            if (pointsOfRechargeObject3 == null || (link4 = pointsOfRechargeObject3.getLink()) == null) {
                return;
            }
            EasytripUtils.Companion companion2 = EasytripUtils.INSTANCE;
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            companion2.openNavegador(link4, requireContext2);
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding9 = this._binding;
        if (fragmentPaymentMethodsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding9 = null;
        }
        int id8 = fragmentPaymentMethodsBinding9.goMart.getId();
        if (valueOf != null && valueOf.intValue() == id8) {
            PointsOfRechargeObject pointsOfRechargeObject4 = getGetPointsOfSaleViewModel().getPointsOfRechargeMap().get("gomart");
            if (pointsOfRechargeObject4 == null || (link3 = pointsOfRechargeObject4.getLink()) == null) {
                return;
            }
            EasytripUtils.Companion companion3 = EasytripUtils.INSTANCE;
            Context requireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext3, "requireContext(...)");
            companion3.openNavegador(link3, requireContext3);
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding10 = this._binding;
        if (fragmentPaymentMethodsBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding10 = null;
        }
        int id9 = fragmentPaymentMethodsBinding10.unoDosTresCard.getId();
        if (valueOf != null && valueOf.intValue() == id9) {
            PointsOfRechargeObject pointsOfRechargeObject5 = getGetPointsOfSaleViewModel().getPointsOfRechargeMap().get("undostres");
            if (pointsOfRechargeObject5 == null || (link2 = pointsOfRechargeObject5.getLink()) == null) {
                return;
            }
            EasytripUtils.Companion companion4 = EasytripUtils.INSTANCE;
            Context requireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext4, "requireContext(...)");
            companion4.openNavegador(link2, requireContext4);
            return;
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding11 = this._binding;
        if (fragmentPaymentMethodsBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaymentMethodsBinding = fragmentPaymentMethodsBinding11;
        }
        int id10 = fragmentPaymentMethodsBinding.sysTienda.getId();
        if (valueOf == null || valueOf.intValue() != id10 || (pointsOfRechargeObject = getGetPointsOfSaleViewModel().getPointsOfRechargeMap().get("systienda")) == null || (link = pointsOfRechargeObject.getLink()) == null) {
            return;
        }
        EasytripUtils.Companion companion5 = EasytripUtils.INSTANCE;
        Context requireContext5 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext5, "requireContext(...)");
        companion5.openNavegador(link, requireContext5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInitRechargeConfigCard() {
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding = this._binding;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding2 = null;
        if (fragmentPaymentMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding = null;
        }
        fragmentPaymentMethodsBinding.rechargeConfigInfoCard.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding3 = this._binding;
        if (fragmentPaymentMethodsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding3 = null;
        }
        fragmentPaymentMethodsBinding3.rechargeEditConfigCard.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding4 = this._binding;
        if (fragmentPaymentMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaymentMethodsBinding2 = fragmentPaymentMethodsBinding4;
        }
        fragmentPaymentMethodsBinding2.tooltipRechargeConfigInfo.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentMethodsFragment.showInitRechargeConfigCard$lambda$7(PaymentMethodsFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showInitRechargeConfigCard$lambda$7(PaymentMethodsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTooltipRechargeConfigInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void showRechargeConfigCardFilled(final RechargeStatusData rechargeStatusData) {
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding;
        String rechargeDay;
        String rechargeDay2;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding2 = this._binding;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding3 = null;
        if (fragmentPaymentMethodsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding2 = null;
        }
        fragmentPaymentMethodsBinding2.rechargeEditConfigCard.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding4 = this._binding;
        if (fragmentPaymentMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding4 = null;
        }
        fragmentPaymentMethodsBinding4.rechargeConfigInfoCard.setVisibility(8);
        String rechargeType = rechargeStatusData.getRechargeType();
        if (rechargeType != null) {
            int hashCode = rechargeType.hashCode();
            if (hashCode != 2080) {
                if (hashCode != 2097) {
                    if (hashCode == 2098 && rechargeType.equals("AS")) {
                        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding5 = this._binding;
                        if (fragmentPaymentMethodsBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPaymentMethodsBinding5 = null;
                        }
                        fragmentPaymentMethodsBinding5.txtMinBalanceLabel.setVisibility(0);
                        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding6 = this._binding;
                        if (fragmentPaymentMethodsBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPaymentMethodsBinding6 = null;
                        }
                        fragmentPaymentMethodsBinding6.txtMinBalanceValue.setVisibility(0);
                        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding7 = this._binding;
                        if (fragmentPaymentMethodsBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPaymentMethodsBinding7 = null;
                        }
                        TextView textView = fragmentPaymentMethodsBinding7.txtMinBalanceValue;
                        FormattedRechargeStatus formatted = rechargeStatusData.getFormatted();
                        textView.setText(formatted != null ? formatted.getMinBalance() : null);
                        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding8 = this._binding;
                        if (fragmentPaymentMethodsBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPaymentMethodsBinding8 = null;
                        }
                        fragmentPaymentMethodsBinding8.txtRechargePeriodLabel.setVisibility(8);
                        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding9 = this._binding;
                        if (fragmentPaymentMethodsBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPaymentMethodsBinding9 = null;
                        }
                        fragmentPaymentMethodsBinding9.txtRechargePeriodValue.setVisibility(8);
                        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding10 = this._binding;
                        if (fragmentPaymentMethodsBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPaymentMethodsBinding10 = null;
                        }
                        fragmentPaymentMethodsBinding10.txtRechargeDayLabel.setVisibility(8);
                        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding11 = this._binding;
                        if (fragmentPaymentMethodsBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentPaymentMethodsBinding11 = null;
                        }
                        fragmentPaymentMethodsBinding11.txtRechargeDayValue.setVisibility(8);
                    }
                } else if (rechargeType.equals("AR")) {
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding12 = this._binding;
                    if (fragmentPaymentMethodsBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding12 = null;
                    }
                    fragmentPaymentMethodsBinding12.txtRechargePeriodLabel.setVisibility(0);
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding13 = this._binding;
                    if (fragmentPaymentMethodsBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding13 = null;
                    }
                    fragmentPaymentMethodsBinding13.txtRechargePeriodValue.setVisibility(0);
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding14 = this._binding;
                    if (fragmentPaymentMethodsBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding14 = null;
                    }
                    TextView textView2 = fragmentPaymentMethodsBinding14.txtRechargePeriodValue;
                    String rechargePeriod = rechargeStatusData.getRechargePeriod();
                    if (rechargePeriod == null) {
                        rechargePeriod = "";
                    }
                    textView2.setText(selectedPeriod(rechargePeriod));
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding15 = this._binding;
                    if (fragmentPaymentMethodsBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding15 = null;
                    }
                    fragmentPaymentMethodsBinding15.txtRechargeDayLabel.setVisibility(0);
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding16 = this._binding;
                    if (fragmentPaymentMethodsBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding16 = null;
                    }
                    fragmentPaymentMethodsBinding16.txtRechargeDayValue.setVisibility(0);
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding17 = this._binding;
                    if (fragmentPaymentMethodsBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding17 = null;
                    }
                    TextView textView3 = fragmentPaymentMethodsBinding17.txtRechargeDayValue;
                    if (Intrinsics.areEqual(rechargeStatusData.getRechargePeriod(), "M") || Intrinsics.areEqual(rechargeStatusData.getRechargePeriod(), "m")) {
                        rechargeDay2 = rechargeStatusData.getRechargeDay();
                    } else {
                        String rechargeDay3 = rechargeStatusData.getRechargeDay();
                        rechargeDay2 = selectedDayWeekly(rechargeDay3 != null ? rechargeDay3 : "");
                    }
                    textView3.setText(rechargeDay2);
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding18 = this._binding;
                    if (fragmentPaymentMethodsBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding18 = null;
                    }
                    fragmentPaymentMethodsBinding18.txtMinBalanceLabel.setVisibility(8);
                    FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding19 = this._binding;
                    if (fragmentPaymentMethodsBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentPaymentMethodsBinding19 = null;
                    }
                    fragmentPaymentMethodsBinding19.txtMinBalanceValue.setVisibility(8);
                }
            } else if (rechargeType.equals("AA")) {
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding20 = this._binding;
                if (fragmentPaymentMethodsBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding20 = null;
                }
                fragmentPaymentMethodsBinding20.txtRechargePeriodLabel.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding21 = this._binding;
                if (fragmentPaymentMethodsBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding21 = null;
                }
                fragmentPaymentMethodsBinding21.txtRechargePeriodValue.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding22 = this._binding;
                if (fragmentPaymentMethodsBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding22 = null;
                }
                TextView textView4 = fragmentPaymentMethodsBinding22.txtRechargePeriodValue;
                String rechargePeriod2 = rechargeStatusData.getRechargePeriod();
                if (rechargePeriod2 == null) {
                    rechargePeriod2 = "";
                }
                textView4.setText(selectedPeriod(rechargePeriod2));
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding23 = this._binding;
                if (fragmentPaymentMethodsBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding23 = null;
                }
                fragmentPaymentMethodsBinding23.txtRechargeDayLabel.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding24 = this._binding;
                if (fragmentPaymentMethodsBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding24 = null;
                }
                fragmentPaymentMethodsBinding24.txtRechargeDayValue.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding25 = this._binding;
                if (fragmentPaymentMethodsBinding25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding25 = null;
                }
                TextView textView5 = fragmentPaymentMethodsBinding25.txtRechargeDayValue;
                if (Intrinsics.areEqual(rechargeStatusData.getRechargePeriod(), "M") || Intrinsics.areEqual(rechargeStatusData.getRechargePeriod(), "m")) {
                    rechargeDay = rechargeStatusData.getRechargeDay();
                } else {
                    String rechargeDay4 = rechargeStatusData.getRechargeDay();
                    rechargeDay = selectedDayWeekly(rechargeDay4 != null ? rechargeDay4 : "");
                }
                textView5.setText(rechargeDay);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding26 = this._binding;
                if (fragmentPaymentMethodsBinding26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding26 = null;
                }
                fragmentPaymentMethodsBinding26.txtMinBalanceLabel.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding27 = this._binding;
                if (fragmentPaymentMethodsBinding27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding27 = null;
                }
                fragmentPaymentMethodsBinding27.txtMinBalanceValue.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding28 = this._binding;
                if (fragmentPaymentMethodsBinding28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding28 = null;
                }
                TextView textView6 = fragmentPaymentMethodsBinding28.txtMinBalanceValue;
                FormattedRechargeStatus formatted2 = rechargeStatusData.getFormatted();
                textView6.setText(formatted2 != null ? formatted2.getMinBalance() : null);
            }
            if (rechargeStatusData.getFormatted() == null) {
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding29 = this._binding;
                if (fragmentPaymentMethodsBinding29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding29 = null;
                }
                fragmentPaymentMethodsBinding29.txtAmountLabel.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding30 = this._binding;
                if (fragmentPaymentMethodsBinding30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding30 = null;
                }
                fragmentPaymentMethodsBinding30.txtAmountValue.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding31 = this._binding;
                if (fragmentPaymentMethodsBinding31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding31 = null;
                }
                fragmentPaymentMethodsBinding31.txtAmountValue.setText(rechargeStatusData.getFormatted().getAmount());
            } else {
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding32 = this._binding;
                if (fragmentPaymentMethodsBinding32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding32 = null;
                }
                fragmentPaymentMethodsBinding32.txtAmountLabel.setVisibility(8);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding33 = this._binding;
                if (fragmentPaymentMethodsBinding33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding33 = null;
                }
                fragmentPaymentMethodsBinding33.txtAmountValue.setVisibility(8);
            }
            if (rechargeStatusData.getTrans() == null) {
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding34 = this._binding;
                if (fragmentPaymentMethodsBinding34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding34 = null;
                }
                fragmentPaymentMethodsBinding34.txtRechargeTypeLabel.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding35 = this._binding;
                if (fragmentPaymentMethodsBinding35 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding35 = null;
                }
                fragmentPaymentMethodsBinding35.txtRechargeTypeValue.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding36 = this._binding;
                if (fragmentPaymentMethodsBinding36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding36 = null;
                }
                fragmentPaymentMethodsBinding36.txtRechargeTypeValue.setText(rechargeStatusData.getTrans().getRechargeType());
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding37 = this._binding;
                if (fragmentPaymentMethodsBinding37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding37 = null;
                }
                fragmentPaymentMethodsBinding37.txtPaymentMetodLabel.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding38 = this._binding;
                if (fragmentPaymentMethodsBinding38 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding38 = null;
                }
                fragmentPaymentMethodsBinding38.txtPaymentMetodValue.setVisibility(0);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding39 = this._binding;
                if (fragmentPaymentMethodsBinding39 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding39 = null;
                }
                fragmentPaymentMethodsBinding39.txtPaymentMetodValue.setText(rechargeStatusData.getTrans().getPaymentType());
            } else {
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding40 = this._binding;
                if (fragmentPaymentMethodsBinding40 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding40 = null;
                }
                fragmentPaymentMethodsBinding40.txtRechargeTypeLabel.setVisibility(8);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding41 = this._binding;
                if (fragmentPaymentMethodsBinding41 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding41 = null;
                }
                fragmentPaymentMethodsBinding41.txtRechargeTypeValue.setVisibility(8);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding42 = this._binding;
                if (fragmentPaymentMethodsBinding42 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding42 = null;
                }
                fragmentPaymentMethodsBinding42.txtPaymentMetodLabel.setVisibility(8);
                FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding43 = this._binding;
                if (fragmentPaymentMethodsBinding43 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaymentMethodsBinding43 = null;
                }
                fragmentPaymentMethodsBinding43.txtPaymentMetodValue.setVisibility(8);
            }
            fragmentPaymentMethodsBinding = this._binding;
            if (fragmentPaymentMethodsBinding != null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentPaymentMethodsBinding3 = fragmentPaymentMethodsBinding;
            }
            fragmentPaymentMethodsBinding3.rechargeEditConfigButtonMenu.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PaymentMethodsFragment.showRechargeConfigCardFilled$lambda$8(PaymentMethodsFragment.this, rechargeStatusData, view);
                }
            });
        }
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding44 = this._binding;
        if (fragmentPaymentMethodsBinding44 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding44 = null;
        }
        fragmentPaymentMethodsBinding44.txtMinBalanceLabel.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding45 = this._binding;
        if (fragmentPaymentMethodsBinding45 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding45 = null;
        }
        fragmentPaymentMethodsBinding45.txtMinBalanceValue.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding46 = this._binding;
        if (fragmentPaymentMethodsBinding46 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding46 = null;
        }
        fragmentPaymentMethodsBinding46.txtRechargePeriodLabel.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding47 = this._binding;
        if (fragmentPaymentMethodsBinding47 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding47 = null;
        }
        fragmentPaymentMethodsBinding47.txtRechargePeriodValue.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding48 = this._binding;
        if (fragmentPaymentMethodsBinding48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding48 = null;
        }
        fragmentPaymentMethodsBinding48.txtRechargeDayLabel.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding49 = this._binding;
        if (fragmentPaymentMethodsBinding49 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding49 = null;
        }
        fragmentPaymentMethodsBinding49.txtRechargeDayValue.setVisibility(8);
        if (rechargeStatusData.getFormatted() == null) {
        }
        if (rechargeStatusData.getTrans() == null) {
        }
        fragmentPaymentMethodsBinding = this._binding;
        if (fragmentPaymentMethodsBinding != null) {
        }
        fragmentPaymentMethodsBinding3.rechargeEditConfigButtonMenu.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentMethodsFragment.showRechargeConfigCardFilled$lambda$8(PaymentMethodsFragment.this, rechargeStatusData, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRechargeConfigCardFilled$lambda$8(final PaymentMethodsFragment this$0, final RechargeStatusData rechargeStatusData, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(rechargeStatusData, "$rechargeStatusData");
        this$0.showBottomSheetRechargeConfigMenu(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$showRechargeConfigCardFilled$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentMethodsFragment.this.safeNav(PaymentMethodsFragmentDirections.INSTANCE.actionNavTagsToAutomaticRechargeFragment(rechargeStatusData));
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$showRechargeConfigCardFilled$1$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PaymentMethodsFragment paymentMethodsFragment = PaymentMethodsFragment.this;
                String string = paymentMethodsFragment.getString(R.string.message_alert_title_cancel_automatic_recharge);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = PaymentMethodsFragment.this.getString(R.string.message_alert_message_cancel_automatic_recharge);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                final PaymentMethodsFragment paymentMethodsFragment2 = PaymentMethodsFragment.this;
                paymentMethodsFragment.showConfirmTitleDialogCancel(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$showRechargeConfigCardFilled$1$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        DeleteAutomaticRechargeViewModel deleteAutomaticRechargeViewModel;
                        deleteAutomaticRechargeViewModel = PaymentMethodsFragment.this.getDeleteAutomaticRechargeViewModel();
                        deleteAutomaticRechargeViewModel.deleteAutomaticRecharge();
                    }
                });
            }
        });
    }

    private final void showAlertCustomize() {
        String string = getString(R.string.advice);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.message_spei);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        AlertDialogFragment alertDialogFragment = new AlertDialogFragment(string, string2, "Continuar", "Cancelar", false, this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            alertDialogFragment.show(activity.getSupportFragmentManager(), "alertDialogFragment");
        }
    }

    @Override // com.easytrip.user.ui.utils.alert.IListeneAlertDialog
    public void actionForButtonAccept() {
        safeNav(PaymentMethodsFragmentDirections.INSTANCE.actionPaymentMethodsFragmentToSpeiRechargeFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorRechargeConfig() {
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding = this._binding;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding2 = null;
        if (fragmentPaymentMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding = null;
        }
        fragmentPaymentMethodsBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding3 = this._binding;
        if (fragmentPaymentMethodsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding3 = null;
        }
        fragmentPaymentMethodsBinding3.clContainerNewMethodsPayment.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding4 = this._binding;
        if (fragmentPaymentMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding4 = null;
        }
        fragmentPaymentMethodsBinding4.clContainerNewTwoMethodsPayment.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding5 = this._binding;
        if (fragmentPaymentMethodsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding5 = null;
        }
        fragmentPaymentMethodsBinding5.txtLabelExternRecharges.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding6 = this._binding;
        if (fragmentPaymentMethodsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding6 = null;
        }
        fragmentPaymentMethodsBinding6.clContainerPaymentsExternos.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding7 = this._binding;
        if (fragmentPaymentMethodsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding7 = null;
        }
        fragmentPaymentMethodsBinding7.clContainerPaymentsExternosDos.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding8 = this._binding;
        if (fragmentPaymentMethodsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding8 = null;
        }
        fragmentPaymentMethodsBinding8.clContainerPaymentsExternosTres.setVisibility(0);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding9 = this._binding;
        if (fragmentPaymentMethodsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaymentMethodsBinding2 = fragmentPaymentMethodsBinding9;
        }
        fragmentPaymentMethodsBinding2.txtTitle.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorRechargeConfig() {
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding = this._binding;
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding2 = null;
        if (fragmentPaymentMethodsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding = null;
        }
        fragmentPaymentMethodsBinding.swipeRefreshLayout.setRefreshing(true);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding3 = this._binding;
        if (fragmentPaymentMethodsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding3 = null;
        }
        fragmentPaymentMethodsBinding3.rechargeEditConfigCard.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding4 = this._binding;
        if (fragmentPaymentMethodsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding4 = null;
        }
        fragmentPaymentMethodsBinding4.rechargeConfigInfoCard.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding5 = this._binding;
        if (fragmentPaymentMethodsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding5 = null;
        }
        fragmentPaymentMethodsBinding5.clContainerNewMethodsPayment.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding6 = this._binding;
        if (fragmentPaymentMethodsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding6 = null;
        }
        fragmentPaymentMethodsBinding6.clContainerNewTwoMethodsPayment.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding7 = this._binding;
        if (fragmentPaymentMethodsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding7 = null;
        }
        fragmentPaymentMethodsBinding7.txtLabelExternRecharges.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding8 = this._binding;
        if (fragmentPaymentMethodsBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding8 = null;
        }
        fragmentPaymentMethodsBinding8.clContainerPaymentsExternos.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding9 = this._binding;
        if (fragmentPaymentMethodsBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding9 = null;
        }
        fragmentPaymentMethodsBinding9.clContainerPaymentsExternosDos.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding10 = this._binding;
        if (fragmentPaymentMethodsBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaymentMethodsBinding10 = null;
        }
        fragmentPaymentMethodsBinding10.clContainerPaymentsExternosTres.setVisibility(8);
        FragmentPaymentMethodsBinding fragmentPaymentMethodsBinding11 = this._binding;
        if (fragmentPaymentMethodsBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaymentMethodsBinding2 = fragmentPaymentMethodsBinding11;
        }
        fragmentPaymentMethodsBinding2.txtTitle.setVisibility(8);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    private final String selectedDayWeekly(String day) {
        switch (day.hashCode()) {
            case 1537:
                if (day.equals(HiAnalyticsConstant.KeyAndValue.NUMBER_01)) {
                    String string = getString(R.string.spinner_monday);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                String string2 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 1538:
                if (day.equals("02")) {
                    String string3 = getString(R.string.spinner_tuesday);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    return string3;
                }
                String string22 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                return string22;
            case 1539:
                if (day.equals("03")) {
                    String string4 = getString(R.string.spinner_wednesday);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    return string4;
                }
                String string222 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string222, "getString(...)");
                return string222;
            case 1540:
                if (day.equals("04")) {
                    String string5 = getString(R.string.spinner_thursday);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    return string5;
                }
                String string2222 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string2222, "getString(...)");
                return string2222;
            case 1541:
                if (day.equals("05")) {
                    String string6 = getString(R.string.spinner_friday);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    return string6;
                }
                String string22222 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string22222, "getString(...)");
                return string22222;
            case 1542:
                if (day.equals("06")) {
                    String string7 = getString(R.string.spinner_saturday);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    return string7;
                }
                String string222222 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string222222, "getString(...)");
                return string222222;
            case 1543:
                if (day.equals("07")) {
                    String string8 = getString(R.string.spinner_sunday);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    return string8;
                }
                String string2222222 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string2222222, "getString(...)");
                return string2222222;
            default:
                String string22222222 = getString(R.string.spinner_monday);
                Intrinsics.checkNotNullExpressionValue(string22222222, "getString(...)");
                return string22222222;
        }
    }

    private final String selectedPeriod(String period) {
        int hashCode = period.hashCode();
        if (hashCode != 77) {
            if (hashCode != 83) {
                if (hashCode != 109) {
                    if (hashCode == 115 && period.equals(g.q1)) {
                        String string = getString(R.string.spinner_weekly);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        return string;
                    }
                } else if (period.equals("m")) {
                    String string2 = getString(R.string.spinner_monthly);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    return string2;
                }
            } else if (period.equals(ExifInterface.LATITUDE_SOUTH)) {
                String string3 = getString(R.string.spinner_weekly);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        } else if (period.equals("M")) {
            String string4 = getString(R.string.spinner_monthly);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        String string5 = getString(R.string.spinner_weekly);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    public PaymentMethodsFragment() {
        final PaymentMethodsFragment paymentMethodsFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$rechargeStatusViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PaymentMethodsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new RechargeStatusViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        final Function0 function03 = null;
        this.rechargeStatusViewModel = FragmentViewModelLazyKt.createViewModelLazy(paymentMethodsFragment, Reflection.getOrCreateKotlinClass(RechargeStatusViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$4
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
        }, function0);
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$deleteAutomaticRechargeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PaymentMethodsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DeleteAutomaticRechargeViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.deleteAutomaticRechargeViewModel = FragmentViewModelLazyKt.createViewModelLazy(paymentMethodsFragment, Reflection.getOrCreateKotlinClass(DeleteAutomaticRechargeViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$getPointsOfSaleViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PaymentMethodsFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new GetPointsOfSaleViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.getPointsOfSaleViewModel = FragmentViewModelLazyKt.createViewModelLazy(paymentMethodsFragment, Reflection.getOrCreateKotlinClass(GetPointsOfSaleViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaymentMethodsFragment$special$$inlined$viewModels$default$14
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
    }
}
