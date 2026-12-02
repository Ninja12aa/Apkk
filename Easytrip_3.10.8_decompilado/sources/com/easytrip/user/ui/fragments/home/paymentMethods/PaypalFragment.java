package com.easytrip.user.ui.fragments.home.paymentMethods;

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
import androidx.navigation.fragment.FragmentKt;
import com.easytrip.user.R;
import com.easytrip.user.cases.paypalRecharges.CheckBillingAgreementViewModel;
import com.easytrip.user.cases.paypalRecharges.CheckBillingAgreementViewModelFactory;
import com.easytrip.user.cases.paypalRecharges.CloseBillingAgreementViewModel;
import com.easytrip.user.cases.paypalRecharges.CloseBillingAgreementViewModelFactory;
import com.easytrip.user.cases.paypalRecharges.PaypalRechargeFormState;
import com.easytrip.user.cases.paypalRecharges.PaypalRechargeViewModel;
import com.easytrip.user.cases.paypalRecharges.PaypalRechargeViewModelFactory;
import com.easytrip.user.cases.paypalRecharges.PerformBillingAgreementViewModel;
import com.easytrip.user.cases.paypalRecharges.PerformBillingAgreementViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.paypalRecharges.CheckBillingAgreementData;
import com.easytrip.user.core.models.paypalRecharges.CheckBillingAgreementResponse;
import com.easytrip.user.core.models.paypalRecharges.CloseBillingAgreementResponse;
import com.easytrip.user.core.models.paypalRecharges.PaypalRechargeResponse;
import com.easytrip.user.core.models.paypalRecharges.PerformBillingAgreementData;
import com.easytrip.user.core.models.paypalRecharges.PerformBillingAgreementResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentPaypalBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragmentDirections;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: PaypalFragment.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\b\u0010#\u001a\u00020\u001eH\u0002J\b\u0010$\u001a\u00020\u001eH\u0002J\u0012\u0010%\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0012\u0010(\u001a\u00020\u001e2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J$\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u001a\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u000207H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/PaypalFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentPaypalBinding;", "checkBilllingAgreementViewModel", "Lcom/easytrip/user/cases/paypalRecharges/CheckBillingAgreementViewModel;", "getCheckBilllingAgreementViewModel", "()Lcom/easytrip/user/cases/paypalRecharges/CheckBillingAgreementViewModel;", "checkBilllingAgreementViewModel$delegate", "Lkotlin/Lazy;", "closeBilllingAgreementViewModel", "Lcom/easytrip/user/cases/paypalRecharges/CloseBillingAgreementViewModel;", "getCloseBilllingAgreementViewModel", "()Lcom/easytrip/user/cases/paypalRecharges/CloseBillingAgreementViewModel;", "closeBilllingAgreementViewModel$delegate", "paypalRechargeViewModel", "Lcom/easytrip/user/cases/paypalRecharges/PaypalRechargeViewModel;", "getPaypalRechargeViewModel", "()Lcom/easytrip/user/cases/paypalRecharges/PaypalRechargeViewModel;", "paypalRechargeViewModel$delegate", "performBilllingAgreementViewModel", "Lcom/easytrip/user/cases/paypalRecharges/PerformBillingAgreementViewModel;", "getPerformBilllingAgreementViewModel", "()Lcom/easytrip/user/cases/paypalRecharges/PerformBillingAgreementViewModel;", "performBilllingAgreementViewModel$delegate", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "beginLoadingBehaviorCheckBillingAgreement", "", "beginLoadingBehaviorPerformBillingAgreement", "beginLoadingBehaviorStartPayment", "endLoadingBehaviorCheckBillingAgreementFalse", "endLoadingBehaviorCheckBillingAgreementTrue", "endLoadingBehaviorPerformBillingAgreement", "endLoadingBehaviorStartPayment", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "startWebViewWithPayPalLink", "performBillingAgreementResponse", "Lcom/easytrip/user/core/models/paypalRecharges/PerformBillingAgreementResponse;", "validateForIfTheUserHavePayPal", "checkBillingAgreementResponse", "Lcom/easytrip/user/core/models/paypalRecharges/CheckBillingAgreementResponse;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaypalFragment extends BaseFragment implements View.OnClickListener {
    private FragmentPaypalBinding _binding;

    /* renamed from: checkBilllingAgreementViewModel$delegate, reason: from kotlin metadata */
    private final Lazy checkBilllingAgreementViewModel;

    /* renamed from: closeBilllingAgreementViewModel$delegate, reason: from kotlin metadata */
    private final Lazy closeBilllingAgreementViewModel;

    /* renamed from: paypalRechargeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy paypalRechargeViewModel;

    /* renamed from: performBilllingAgreementViewModel$delegate, reason: from kotlin metadata */
    private final Lazy performBilllingAgreementViewModel;
    private ReviewAppManager reviewAppManager;

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckBillingAgreementViewModel getCheckBilllingAgreementViewModel() {
        return (CheckBillingAgreementViewModel) this.checkBilllingAgreementViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaypalRechargeViewModel getPaypalRechargeViewModel() {
        return (PaypalRechargeViewModel) this.paypalRechargeViewModel.getValue();
    }

    private final PerformBillingAgreementViewModel getPerformBilllingAgreementViewModel() {
        return (PerformBillingAgreementViewModel) this.performBilllingAgreementViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CloseBillingAgreementViewModel getCloseBilllingAgreementViewModel() {
        return (CloseBillingAgreementViewModel) this.closeBilllingAgreementViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Recargar un tag por paypal");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_paypal, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentPaypalBinding fragmentPaypalBinding = (FragmentPaypalBinding) inflate;
        this._binding = fragmentPaypalBinding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.setLifecycleOwner(this);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.setViewModel(getPaypalRechargeViewModel());
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding4;
        }
        View root = fragmentPaypalBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PaypalRechargeViewModel paypalRechargeViewModel = getPaypalRechargeViewModel();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        paypalRechargeViewModel.setPaypalClientMetadataId(new TokenManager(requireContext).getValueStringByKey(Constants.KEY_VALUE_ID_MAGNES));
        Context requireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
        this.reviewAppManager = new ReviewAppManager(requireContext2);
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        PaypalFragment paypalFragment = this;
        fragmentPaypalBinding.btnBack.setOnClickListener(paypalFragment);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.btnContinue.setOnClickListener(paypalFragment);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding4 = null;
        }
        fragmentPaypalBinding4.btn200.setOnClickListener(paypalFragment);
        FragmentPaypalBinding fragmentPaypalBinding5 = this._binding;
        if (fragmentPaypalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding5 = null;
        }
        fragmentPaypalBinding5.btn400.setOnClickListener(paypalFragment);
        FragmentPaypalBinding fragmentPaypalBinding6 = this._binding;
        if (fragmentPaypalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding6 = null;
        }
        fragmentPaypalBinding6.btn600.setOnClickListener(paypalFragment);
        FragmentPaypalBinding fragmentPaypalBinding7 = this._binding;
        if (fragmentPaypalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding7 = null;
        }
        fragmentPaypalBinding7.btn800.setOnClickListener(paypalFragment);
        FragmentPaypalBinding fragmentPaypalBinding8 = this._binding;
        if (fragmentPaypalBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding8 = null;
        }
        fragmentPaypalBinding8.btn1000.setOnClickListener(paypalFragment);
        FragmentPaypalBinding fragmentPaypalBinding9 = this._binding;
        if (fragmentPaypalBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding9;
        }
        fragmentPaypalBinding2.labelDesvincularPaypal.setOnClickListener(paypalFragment);
        getPaypalRechargeViewModel().getPaypalRechargeForm().observe(getViewLifecycleOwner(), new PaypalFragment$sam$androidx_lifecycle_Observer$0(new Function1<PaypalRechargeFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PaypalRechargeFormState paypalRechargeFormState) {
                invoke2(paypalRechargeFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PaypalRechargeFormState paypalRechargeFormState) {
                FragmentPaypalBinding fragmentPaypalBinding10;
                FragmentPaypalBinding fragmentPaypalBinding11;
                fragmentPaypalBinding10 = PaypalFragment.this._binding;
                FragmentPaypalBinding fragmentPaypalBinding12 = null;
                if (fragmentPaypalBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentPaypalBinding10 = null;
                }
                fragmentPaypalBinding10.btnContinue.setEnabled(paypalRechargeFormState.isDataValid());
                if (paypalRechargeFormState.getAmountError() != null) {
                    fragmentPaypalBinding11 = PaypalFragment.this._binding;
                    if (fragmentPaypalBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentPaypalBinding12 = fragmentPaypalBinding11;
                    }
                    fragmentPaypalBinding12.rechargeInput.setError(PaypalFragment.this.getString(paypalRechargeFormState.getAmountError().intValue()));
                }
            }
        }));
        getCheckBilllingAgreementViewModel().checkBillingAgreement();
        getCheckBilllingAgreementViewModel().getCheckBillingAgreement().observe(getViewLifecycleOwner(), new PaypalFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CheckBillingAgreementResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$onViewCreated$2

            /* compiled from: PaypalFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CheckBillingAgreementResponse>> event) {
                invoke2((Event<Resource<CheckBillingAgreementResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CheckBillingAgreementResponse>> event) {
                Resource<CheckBillingAgreementResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PaypalFragment paypalFragment2 = PaypalFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        paypalFragment2.beginLoadingBehaviorCheckBillingAgreement();
                        return;
                    }
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        ExtensionFunctionsKt.hideKeyboard(paypalFragment2);
                        CheckBillingAgreementResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            paypalFragment2.validateForIfTheUserHavePayPal(data);
                            return;
                        }
                        return;
                    }
                    paypalFragment2.endLoadingBehaviorCheckBillingAgreementFalse();
                    if (contentIfNotHandled.getCode() == 422) {
                        String msg = contentIfNotHandled.getMsg();
                        if (msg == null) {
                            msg = paypalFragment2.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                        }
                        paypalFragment2.showSoftError(msg);
                        return;
                    }
                    paypalFragment2.showError(paypalFragment2.getErrorMessageFromResource(contentIfNotHandled));
                }
            }
        }));
        getPaypalRechargeViewModel().getPaypalRecharge().observe(getViewLifecycleOwner(), new PaypalFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends PaypalRechargeResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$onViewCreated$3

            /* compiled from: PaypalFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends PaypalRechargeResponse>> event) {
                invoke2((Event<Resource<PaypalRechargeResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<PaypalRechargeResponse>> event) {
                Resource<PaypalRechargeResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PaypalFragment paypalFragment2 = PaypalFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        paypalFragment2.beginLoadingBehaviorStartPayment();
                        return;
                    }
                    if (i == 2) {
                        paypalFragment2.endLoadingBehaviorStartPayment();
                        if (contentIfNotHandled.getCode() == 422) {
                            String msg = contentIfNotHandled.getMsg();
                            if (msg == null) {
                                msg = paypalFragment2.getString(R.string.error_request);
                                Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                            }
                            paypalFragment2.showSoftError(msg);
                            return;
                        }
                        paypalFragment2.showError(paypalFragment2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    ExtensionFunctionsKt.hideKeyboard(paypalFragment2);
                    PaypalRechargeResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        paypalFragment2.endLoadingBehaviorStartPayment();
                        String message = data.getMessage();
                        if (message == null) {
                            message = paypalFragment2.getString(R.string.message_success_recharge);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        paypalFragment2.showSuccess(message);
                        paypalFragment2.safeNav(PaypalFragmentDirections.INSTANCE.actionPayPalFragmentToNavHome());
                    }
                }
            }
        }));
        getPerformBilllingAgreementViewModel().getPerformBillingAgreement().observe(getViewLifecycleOwner(), new PaypalFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends PerformBillingAgreementResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$onViewCreated$4

            /* compiled from: PaypalFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends PerformBillingAgreementResponse>> event) {
                invoke2((Event<Resource<PerformBillingAgreementResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<PerformBillingAgreementResponse>> event) {
                Resource<PerformBillingAgreementResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PaypalFragment paypalFragment2 = PaypalFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        paypalFragment2.beginLoadingBehaviorPerformBillingAgreement();
                        return;
                    }
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        ExtensionFunctionsKt.hideKeyboard(paypalFragment2);
                        PerformBillingAgreementResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            paypalFragment2.endLoadingBehaviorPerformBillingAgreement();
                            paypalFragment2.startWebViewWithPayPalLink(data);
                            return;
                        }
                        return;
                    }
                    paypalFragment2.endLoadingBehaviorPerformBillingAgreement();
                    if (contentIfNotHandled.getCode() == 422) {
                        String msg = contentIfNotHandled.getMsg();
                        if (msg == null) {
                            msg = paypalFragment2.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                        }
                        paypalFragment2.showSoftError(msg);
                        return;
                    }
                    paypalFragment2.showError(paypalFragment2.getErrorMessageFromResource(contentIfNotHandled));
                }
            }
        }));
        getCloseBilllingAgreementViewModel().getCloseBillingAgreement().observe(getViewLifecycleOwner(), new PaypalFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CloseBillingAgreementResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$onViewCreated$5

            /* compiled from: PaypalFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CloseBillingAgreementResponse>> event) {
                invoke2((Event<Resource<CloseBillingAgreementResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CloseBillingAgreementResponse>> event) {
                CheckBillingAgreementViewModel checkBilllingAgreementViewModel;
                Resource<CloseBillingAgreementResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    PaypalFragment paypalFragment2 = PaypalFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        paypalFragment2.beginLoadingBehaviorCheckBillingAgreement();
                        return;
                    }
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        ExtensionFunctionsKt.hideKeyboard(paypalFragment2);
                        if (contentIfNotHandled.getData() != null) {
                            checkBilllingAgreementViewModel = paypalFragment2.getCheckBilllingAgreementViewModel();
                            checkBilllingAgreementViewModel.checkBillingAgreement();
                            return;
                        }
                        return;
                    }
                    paypalFragment2.endLoadingBehaviorCheckBillingAgreementFalse();
                    if (contentIfNotHandled.getCode() == 422) {
                        String msg = contentIfNotHandled.getMsg();
                        if (msg == null) {
                            msg = paypalFragment2.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                        }
                        paypalFragment2.showSoftError(msg);
                        return;
                    }
                    paypalFragment2.showError(paypalFragment2.getErrorMessageFromResource(contentIfNotHandled));
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateForIfTheUserHavePayPal(CheckBillingAgreementResponse checkBillingAgreementResponse) {
        CheckBillingAgreementViewModel checkBilllingAgreementViewModel = getCheckBilllingAgreementViewModel();
        CheckBillingAgreementData data = checkBillingAgreementResponse.getData();
        checkBilllingAgreementViewModel.setHasBillingAgreement(data != null ? data.getHasBillingAgreement() : false);
        CheckBillingAgreementData data2 = checkBillingAgreementResponse.getData();
        Boolean valueOf = data2 != null ? Boolean.valueOf(data2.getHasBillingAgreement()) : null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.booleanValue()) {
            endLoadingBehaviorCheckBillingAgreementTrue();
        } else {
            endLoadingBehaviorCheckBillingAgreementFalse();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startWebViewWithPayPalLink(PerformBillingAgreementResponse performBillingAgreementResponse) {
        String str;
        PaypalFragmentDirections.Companion companion = PaypalFragmentDirections.INSTANCE;
        PerformBillingAgreementData data = performBillingAgreementResponse.getData();
        if (data == null || (str = data.getLink()) == null) {
            str = "";
        }
        safeNav(companion.actionPaypalFragmentToWebviewPayPalFragment(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorCheckBillingAgreement() {
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.tvLabelSelectAmount.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.clContainerMontoOptionsOne.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding4 = null;
        }
        fragmentPaypalBinding4.clContainerMontoOptionsTwo.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding5 = this._binding;
        if (fragmentPaypalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding5 = null;
        }
        fragmentPaypalBinding5.rechargeInputLayout.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding6 = this._binding;
        if (fragmentPaypalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding6 = null;
        }
        fragmentPaypalBinding6.switchEasytrip.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding7 = this._binding;
        if (fragmentPaypalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding7 = null;
        }
        fragmentPaypalBinding7.acceptTermsConditionLabel.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding8 = this._binding;
        if (fragmentPaypalBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding8 = null;
        }
        fragmentPaypalBinding8.labelImportantRecharge.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding9 = this._binding;
        if (fragmentPaypalBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding9 = null;
        }
        fragmentPaypalBinding9.btnContinue.setVisibility(4);
        FragmentPaypalBinding fragmentPaypalBinding10 = this._binding;
        if (fragmentPaypalBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding10 = null;
        }
        fragmentPaypalBinding10.btnBack.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding11 = this._binding;
        if (fragmentPaypalBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding11 = null;
        }
        fragmentPaypalBinding11.labelDesvincularPaypal.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding12 = this._binding;
        if (fragmentPaypalBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding12;
        }
        fragmentPaypalBinding2.loader.setVisibility(0);
    }

    private final void endLoadingBehaviorCheckBillingAgreementTrue() {
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.tvLabelSelectAmount.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.clContainerMontoOptionsOne.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding4 = null;
        }
        fragmentPaypalBinding4.clContainerMontoOptionsTwo.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding5 = this._binding;
        if (fragmentPaypalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding5 = null;
        }
        fragmentPaypalBinding5.rechargeInputLayout.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding6 = this._binding;
        if (fragmentPaypalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding6 = null;
        }
        fragmentPaypalBinding6.switchEasytrip.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding7 = this._binding;
        if (fragmentPaypalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding7 = null;
        }
        fragmentPaypalBinding7.acceptTermsConditionLabel.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding8 = this._binding;
        if (fragmentPaypalBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding8 = null;
        }
        fragmentPaypalBinding8.labelImportantRecharge.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding9 = this._binding;
        if (fragmentPaypalBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding9 = null;
        }
        fragmentPaypalBinding9.btnContinue.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding10 = this._binding;
        if (fragmentPaypalBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding10 = null;
        }
        fragmentPaypalBinding10.btnBack.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding11 = this._binding;
        if (fragmentPaypalBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding11 = null;
        }
        fragmentPaypalBinding11.labelDesvincularPaypal.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding12 = this._binding;
        if (fragmentPaypalBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding12 = null;
        }
        fragmentPaypalBinding12.btnContinue.setEnabled(false);
        FragmentPaypalBinding fragmentPaypalBinding13 = this._binding;
        if (fragmentPaypalBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding13;
        }
        fragmentPaypalBinding2.loader.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorCheckBillingAgreementFalse() {
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.tvLabelSelectAmount.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.clContainerMontoOptionsOne.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding4 = null;
        }
        fragmentPaypalBinding4.clContainerMontoOptionsTwo.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding5 = this._binding;
        if (fragmentPaypalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding5 = null;
        }
        fragmentPaypalBinding5.rechargeInputLayout.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding6 = this._binding;
        if (fragmentPaypalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding6 = null;
        }
        fragmentPaypalBinding6.switchEasytrip.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding7 = this._binding;
        if (fragmentPaypalBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding7 = null;
        }
        fragmentPaypalBinding7.acceptTermsConditionLabel.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding8 = this._binding;
        if (fragmentPaypalBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding8 = null;
        }
        fragmentPaypalBinding8.labelImportantRecharge.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding9 = this._binding;
        if (fragmentPaypalBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding9 = null;
        }
        fragmentPaypalBinding9.btnContinue.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding10 = this._binding;
        if (fragmentPaypalBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding10 = null;
        }
        fragmentPaypalBinding10.btnBack.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding11 = this._binding;
        if (fragmentPaypalBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding11 = null;
        }
        fragmentPaypalBinding11.labelDesvincularPaypal.setVisibility(8);
        FragmentPaypalBinding fragmentPaypalBinding12 = this._binding;
        if (fragmentPaypalBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding12 = null;
        }
        fragmentPaypalBinding12.btnContinue.setEnabled(true);
        FragmentPaypalBinding fragmentPaypalBinding13 = this._binding;
        if (fragmentPaypalBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding13;
        }
        fragmentPaypalBinding2.loader.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorStartPayment() {
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.btnContinue.setVisibility(4);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.btnBack.setVisibility(4);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding4 = null;
        }
        fragmentPaypalBinding4.labelDesvincularPaypal.setVisibility(4);
        FragmentPaypalBinding fragmentPaypalBinding5 = this._binding;
        if (fragmentPaypalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding5;
        }
        fragmentPaypalBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorStartPayment() {
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.btnContinue.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.btnBack.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding4 = null;
        }
        fragmentPaypalBinding4.labelDesvincularPaypal.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding5 = this._binding;
        if (fragmentPaypalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding5;
        }
        fragmentPaypalBinding2.loader.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorPerformBillingAgreement() {
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.btnContinue.setVisibility(4);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.btnBack.setVisibility(4);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding4;
        }
        fragmentPaypalBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorPerformBillingAgreement() {
        FragmentPaypalBinding fragmentPaypalBinding = this._binding;
        FragmentPaypalBinding fragmentPaypalBinding2 = null;
        if (fragmentPaypalBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding = null;
        }
        fragmentPaypalBinding.btnContinue.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        fragmentPaypalBinding3.btnBack.setVisibility(0);
        FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
        if (fragmentPaypalBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentPaypalBinding2 = fragmentPaypalBinding4;
        }
        fragmentPaypalBinding2.loader.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentPaypalBinding fragmentPaypalBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentPaypalBinding fragmentPaypalBinding2 = this._binding;
        if (fragmentPaypalBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding2 = null;
        }
        int id = fragmentPaypalBinding2.btnBack.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            FragmentKt.findNavController(this).popBackStack();
            return;
        }
        FragmentPaypalBinding fragmentPaypalBinding3 = this._binding;
        if (fragmentPaypalBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding3 = null;
        }
        int id2 = fragmentPaypalBinding3.btnContinue.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            if (getCheckBilllingAgreementViewModel().getHasBillingAgreement()) {
                FragmentPaypalBinding fragmentPaypalBinding4 = this._binding;
                if (fragmentPaypalBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentPaypalBinding = fragmentPaypalBinding4;
                }
                if (fragmentPaypalBinding.switchEasytrip.isChecked()) {
                    String string = getString(R.string.alert_easytrip_recharge_paypal, ExtensionFunctionsKt.convertToMoneyFormat(getPaypalRechargeViewModel().getAmount()));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    showConfirmDialog(string, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$onClick$1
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
                            FragmentPaypalBinding fragmentPaypalBinding5;
                            PaypalRechargeViewModel paypalRechargeViewModel;
                            ExtensionFunctionsKt.hideKeyboard(PaypalFragment.this);
                            fragmentPaypalBinding5 = PaypalFragment.this._binding;
                            if (fragmentPaypalBinding5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentPaypalBinding5 = null;
                            }
                            fragmentPaypalBinding5.rechargeInput.clearFocus();
                            paypalRechargeViewModel = PaypalFragment.this.getPaypalRechargeViewModel();
                            paypalRechargeViewModel.paypalRecharge();
                        }
                    });
                    return;
                } else {
                    String string2 = getString(R.string.message_switch_easytrip_recharge);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    showError(string2);
                    return;
                }
            }
            getPerformBilllingAgreementViewModel().checkBillingAgreement();
            return;
        }
        FragmentPaypalBinding fragmentPaypalBinding5 = this._binding;
        if (fragmentPaypalBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding5 = null;
        }
        int id3 = fragmentPaypalBinding5.labelDesvincularPaypal.getId();
        if (valueOf != null && valueOf.intValue() == id3) {
            String string3 = getString(R.string.alert_easytrip_desvincular_account_paypal);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            showConfirmDialog(string3, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$onClick$2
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
                    CloseBillingAgreementViewModel closeBilllingAgreementViewModel;
                    closeBilllingAgreementViewModel = PaypalFragment.this.getCloseBilllingAgreementViewModel();
                    closeBilllingAgreementViewModel.closeBillingAgreement();
                }
            });
            return;
        }
        FragmentPaypalBinding fragmentPaypalBinding6 = this._binding;
        if (fragmentPaypalBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding6 = null;
        }
        int id4 = fragmentPaypalBinding6.btn200.getId();
        if (valueOf != null && valueOf.intValue() == id4) {
            FragmentPaypalBinding fragmentPaypalBinding7 = this._binding;
            if (fragmentPaypalBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentPaypalBinding7 = null;
            }
            fragmentPaypalBinding7.rechargeInput.setText(ValuesRecharge.VALUE_200.getValue());
            FragmentPaypalBinding fragmentPaypalBinding8 = this._binding;
            if (fragmentPaypalBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentPaypalBinding = fragmentPaypalBinding8;
            }
            fragmentPaypalBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_200.getValue().length());
            return;
        }
        FragmentPaypalBinding fragmentPaypalBinding9 = this._binding;
        if (fragmentPaypalBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding9 = null;
        }
        int id5 = fragmentPaypalBinding9.btn400.getId();
        if (valueOf != null && valueOf.intValue() == id5) {
            FragmentPaypalBinding fragmentPaypalBinding10 = this._binding;
            if (fragmentPaypalBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentPaypalBinding10 = null;
            }
            fragmentPaypalBinding10.rechargeInput.setText(ValuesRecharge.VALUE_400.getValue());
            FragmentPaypalBinding fragmentPaypalBinding11 = this._binding;
            if (fragmentPaypalBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentPaypalBinding = fragmentPaypalBinding11;
            }
            fragmentPaypalBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_400.getValue().length());
            return;
        }
        FragmentPaypalBinding fragmentPaypalBinding12 = this._binding;
        if (fragmentPaypalBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding12 = null;
        }
        int id6 = fragmentPaypalBinding12.btn600.getId();
        if (valueOf != null && valueOf.intValue() == id6) {
            FragmentPaypalBinding fragmentPaypalBinding13 = this._binding;
            if (fragmentPaypalBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentPaypalBinding13 = null;
            }
            fragmentPaypalBinding13.rechargeInput.setText(ValuesRecharge.VALUE_600.getValue());
            FragmentPaypalBinding fragmentPaypalBinding14 = this._binding;
            if (fragmentPaypalBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentPaypalBinding = fragmentPaypalBinding14;
            }
            fragmentPaypalBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_600.getValue().length());
            return;
        }
        FragmentPaypalBinding fragmentPaypalBinding15 = this._binding;
        if (fragmentPaypalBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding15 = null;
        }
        int id7 = fragmentPaypalBinding15.btn800.getId();
        if (valueOf != null && valueOf.intValue() == id7) {
            FragmentPaypalBinding fragmentPaypalBinding16 = this._binding;
            if (fragmentPaypalBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentPaypalBinding16 = null;
            }
            fragmentPaypalBinding16.rechargeInput.setText(ValuesRecharge.VALUE_800.getValue());
            FragmentPaypalBinding fragmentPaypalBinding17 = this._binding;
            if (fragmentPaypalBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentPaypalBinding = fragmentPaypalBinding17;
            }
            fragmentPaypalBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_800.getValue().length());
            return;
        }
        FragmentPaypalBinding fragmentPaypalBinding18 = this._binding;
        if (fragmentPaypalBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentPaypalBinding18 = null;
        }
        int id8 = fragmentPaypalBinding18.btn1000.getId();
        if (valueOf != null && valueOf.intValue() == id8) {
            FragmentPaypalBinding fragmentPaypalBinding19 = this._binding;
            if (fragmentPaypalBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentPaypalBinding19 = null;
            }
            fragmentPaypalBinding19.rechargeInput.setText(ValuesRecharge.VALUE_1000.getValue());
            FragmentPaypalBinding fragmentPaypalBinding20 = this._binding;
            if (fragmentPaypalBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentPaypalBinding = fragmentPaypalBinding20;
            }
            fragmentPaypalBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_1000.getValue().length());
        }
    }

    public PaypalFragment() {
        final PaypalFragment paypalFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$checkBilllingAgreementViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PaypalFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CheckBillingAgreementViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$2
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
        this.checkBilllingAgreementViewModel = FragmentViewModelLazyKt.createViewModelLazy(paypalFragment, Reflection.getOrCreateKotlinClass(CheckBillingAgreementViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$paypalRechargeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PaypalFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                Context requireContext2 = PaypalFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                return new PaypalRechargeViewModelFactory(requireContext, new ReviewAppManager(requireContext2));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.paypalRechargeViewModel = FragmentViewModelLazyKt.createViewModelLazy(paypalFragment, Reflection.getOrCreateKotlinClass(PaypalRechargeViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$performBilllingAgreementViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PaypalFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new PerformBillingAgreementViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.performBilllingAgreementViewModel = FragmentViewModelLazyKt.createViewModelLazy(paypalFragment, Reflection.getOrCreateKotlinClass(PerformBillingAgreementViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$closeBilllingAgreementViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = PaypalFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CloseBillingAgreementViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function09 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.closeBilllingAgreementViewModel = FragmentViewModelLazyKt.createViewModelLazy(paypalFragment, Reflection.getOrCreateKotlinClass(CloseBillingAgreementViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.PaypalFragment$special$$inlined$viewModels$default$19
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function010 = Function0.this;
                if (function010 != null && (creationExtras = (CreationExtras) function010.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy4);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function08);
    }
}
