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
import com.easytrip.user.cases.oxxoRecharges.OxxoRechargeFormState;
import com.easytrip.user.cases.oxxoRecharges.OxxoRechargeViewModel;
import com.easytrip.user.cases.oxxoRecharges.OxxoRechargeViewModelFactory;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.models.oxxoRecharges.OxxoRechargeData;
import com.easytrip.user.core.models.oxxoRecharges.OxxoRechargeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentOxxoRechargeBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.stripe.android.PaymentConfiguration;
import com.stripe.android.model.ConfirmPaymentIntentParams;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.model.PaymentMethodCreateParams;
import com.stripe.android.payments.paymentlauncher.PaymentLauncher;
import com.stripe.android.payments.paymentlauncher.PaymentResult;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: OxxoRechargeFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0012\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"H\u0002J\u001a\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/OxxoRechargeFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentOxxoRechargeBinding;", "oxxoRechargeViewModel", "Lcom/easytrip/user/cases/oxxoRecharges/OxxoRechargeViewModel;", "getOxxoRechargeViewModel", "()Lcom/easytrip/user/cases/oxxoRecharges/OxxoRechargeViewModel;", "oxxoRechargeViewModel$delegate", "Lkotlin/Lazy;", "paymentLauncher", "Lcom/stripe/android/payments/paymentlauncher/PaymentLauncher;", "beginLoadingBehavior", "", "endLoadingBehavior", "getPaymentMethodCreateParams", "Lcom/stripe/android/model/PaymentMethodCreateParams;", "email", "", "name", "initPaymentLauncher", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onPaymentResult", "paymentResult", "Lcom/stripe/android/payments/paymentlauncher/PaymentResult;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "startCheckout", "oxxoRechargeData", "Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeData;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OxxoRechargeFragment extends BaseFragment {
    private FragmentOxxoRechargeBinding _binding;

    /* renamed from: oxxoRechargeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy oxxoRechargeViewModel;
    private PaymentLauncher paymentLauncher;

    /* JADX INFO: Access modifiers changed from: private */
    public final OxxoRechargeViewModel getOxxoRechargeViewModel() {
        return (OxxoRechargeViewModel) this.oxxoRechargeViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initPaymentLauncher();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_oxxo_recharge, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding = (FragmentOxxoRechargeBinding) inflate;
        this._binding = fragmentOxxoRechargeBinding;
        if (fragmentOxxoRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentOxxoRechargeBinding = null;
        }
        return fragmentOxxoRechargeBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getOxxoRechargeViewModel().getOxxoRechargeForm().observe(getViewLifecycleOwner(), new OxxoRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<OxxoRechargeFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OxxoRechargeFormState oxxoRechargeFormState) {
                invoke2(oxxoRechargeFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(OxxoRechargeFormState oxxoRechargeFormState) {
                FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding;
                FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding2;
                fragmentOxxoRechargeBinding = OxxoRechargeFragment.this._binding;
                FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding3 = null;
                if (fragmentOxxoRechargeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentOxxoRechargeBinding = null;
                }
                fragmentOxxoRechargeBinding.btnContinue.setEnabled(oxxoRechargeFormState.isDataValid());
                if (oxxoRechargeFormState.getAmountError() != null) {
                    fragmentOxxoRechargeBinding2 = OxxoRechargeFragment.this._binding;
                    if (fragmentOxxoRechargeBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentOxxoRechargeBinding3 = fragmentOxxoRechargeBinding2;
                    }
                    fragmentOxxoRechargeBinding3.rechargeInput.setError(OxxoRechargeFragment.this.getString(oxxoRechargeFormState.getAmountError().intValue()));
                }
            }
        }));
        getOxxoRechargeViewModel().getOxxoRecharge().observe(getViewLifecycleOwner(), new OxxoRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends OxxoRechargeResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$onViewCreated$2

            /* compiled from: OxxoRechargeFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends OxxoRechargeResponse>> event) {
                invoke2((Event<Resource<OxxoRechargeResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<OxxoRechargeResponse>> event) {
                OxxoRechargeResponse data;
                Resource<OxxoRechargeResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    OxxoRechargeFragment oxxoRechargeFragment = OxxoRechargeFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        oxxoRechargeFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        oxxoRechargeFragment.endLoadingBehavior();
                        oxxoRechargeFragment.showError(oxxoRechargeFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        OxxoRechargeData data2 = data.getData();
                        String clientSecret = data2 != null ? data2.getClientSecret() : null;
                        if (clientSecret == null || clientSecret.length() == 0) {
                            oxxoRechargeFragment.endLoadingBehavior();
                            String string = oxxoRechargeFragment.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            oxxoRechargeFragment.showError(string);
                            return;
                        }
                        OxxoRechargeData data3 = data.getData();
                        Intrinsics.checkNotNull(data3);
                        oxxoRechargeFragment.startCheckout(data3);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding = this._binding;
        if (fragmentOxxoRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentOxxoRechargeBinding = null;
        }
        fragmentOxxoRechargeBinding.loader.setVisibility(8);
        fragmentOxxoRechargeBinding.btnContinue.setEnabled(true);
        fragmentOxxoRechargeBinding.btnContinue.setVisibility(0);
        fragmentOxxoRechargeBinding.btnBack.setEnabled(true);
        fragmentOxxoRechargeBinding.btnBack.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding = this._binding;
        if (fragmentOxxoRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentOxxoRechargeBinding = null;
        }
        fragmentOxxoRechargeBinding.btnContinue.setEnabled(false);
        fragmentOxxoRechargeBinding.btnContinue.setVisibility(4);
        fragmentOxxoRechargeBinding.btnBack.setEnabled(false);
        fragmentOxxoRechargeBinding.btnBack.setVisibility(4);
        fragmentOxxoRechargeBinding.loader.setVisibility(0);
    }

    private final void initView() {
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding = this._binding;
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding2 = null;
        if (fragmentOxxoRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentOxxoRechargeBinding = null;
        }
        fragmentOxxoRechargeBinding.setLifecycleOwner(this);
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding3 = this._binding;
        if (fragmentOxxoRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentOxxoRechargeBinding3 = null;
        }
        fragmentOxxoRechargeBinding3.setViewModel(getOxxoRechargeViewModel());
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding4 = this._binding;
        if (fragmentOxxoRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentOxxoRechargeBinding4 = null;
        }
        fragmentOxxoRechargeBinding4.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OxxoRechargeFragment.initView$lambda$2(OxxoRechargeFragment.this, view);
            }
        });
        FragmentOxxoRechargeBinding fragmentOxxoRechargeBinding5 = this._binding;
        if (fragmentOxxoRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentOxxoRechargeBinding2 = fragmentOxxoRechargeBinding5;
        }
        fragmentOxxoRechargeBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OxxoRechargeFragment.initView$lambda$3(OxxoRechargeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(final OxxoRechargeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.alert_confirm_dialog);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this$0.getString(R.string.alert_easytrip_oxxo_recharge, ExtensionFunctionsKt.convertToMoneyFormat(this$0.getOxxoRechargeViewModel().getAmount()));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this$0.showConfirmTitleDialogButtons(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$initView$1$1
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
                OxxoRechargeViewModel oxxoRechargeViewModel;
                oxxoRechargeViewModel = OxxoRechargeFragment.this.getOxxoRechargeViewModel();
                oxxoRechargeViewModel.oxxoRecharge();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(OxxoRechargeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCheckout(OxxoRechargeData oxxoRechargeData) {
        ConfirmPaymentIntentParams.Companion companion = ConfirmPaymentIntentParams.INSTANCE;
        String email = oxxoRechargeData.getEmail();
        if (email == null) {
            email = "";
        }
        String name = oxxoRechargeData.getName();
        if (name == null) {
            name = "";
        }
        PaymentMethodCreateParams paymentMethodCreateParams = getPaymentMethodCreateParams(email, name);
        String clientSecret = oxxoRechargeData.getClientSecret();
        ConfirmPaymentIntentParams createWithPaymentMethodCreateParams$default = ConfirmPaymentIntentParams.Companion.createWithPaymentMethodCreateParams$default(companion, paymentMethodCreateParams, clientSecret != null ? clientSecret : "", null, null, null, null, null, null, 252, null);
        PaymentLauncher paymentLauncher = this.paymentLauncher;
        if (paymentLauncher != null) {
            Intrinsics.checkNotNull(paymentLauncher);
            paymentLauncher.confirm(createWithPaymentMethodCreateParams$default);
        } else {
            String string = getString(R.string.oxxo_recharge_problem);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPaymentResult(PaymentResult paymentResult) {
        if (paymentResult instanceof PaymentResult.Completed) {
            endLoadingBehavior();
            String string = getString(R.string.alert_oxxo_recharge_success_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.alert_oxxo_recharge_success_label);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = getString(R.string.alert_oxxo_recharge_success_button);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            showConfirmTitleDialogInfo(string, string2, string3);
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
            ParametersBuilder parametersBuilder = new ParametersBuilder();
            parametersBuilder.param("recharges_oxxo", "Se hizo una recarga en oxxo");
            parametersBuilder.param(FirebaseAnalytics.Param.CURRENCY, "MXN");
            parametersBuilder.param("value", ExtensionFunctionsKt.convertToMoneyFormat(getOxxoRechargeViewModel().getAmount()));
            firebaseAnalytics.logEvent("recharges_oxxo", parametersBuilder.getZza());
            FirebaseAnalytics firebaseAnalytics2 = FirebaseAnalytics.getInstance(requireContext());
            Intrinsics.checkNotNullExpressionValue(firebaseAnalytics2, "getInstance(...)");
            ParametersBuilder parametersBuilder2 = new ParametersBuilder();
            parametersBuilder2.param(FirebaseAnalytics.Param.CURRENCY, "MXN");
            parametersBuilder2.param("value", ExtensionFunctionsKt.convertToMoneyFormat(getOxxoRechargeViewModel().getAmount()));
            firebaseAnalytics2.logEvent(FirebaseAnalytics.Event.ADD_PAYMENT_INFO, parametersBuilder2.getZza());
            safeNav(OxxoRechargeFragmentDirections.INSTANCE.actionOxxoRechargeFragmentToNavHome());
            return;
        }
        if (paymentResult instanceof PaymentResult.Canceled) {
            endLoadingBehavior();
            String string4 = getString(R.string.oxxo_recharge_cancelled);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            showError(string4);
            return;
        }
        if (paymentResult instanceof PaymentResult.Failed) {
            endLoadingBehavior();
            String string5 = getString(R.string.oxxo_recharge_failed);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            showError(string5);
        }
    }

    private final PaymentMethodCreateParams getPaymentMethodCreateParams(String email, String name) {
        return PaymentMethodCreateParams.Companion.createOxxo$default(PaymentMethodCreateParams.INSTANCE, new PaymentMethod.BillingDetails(null, email, name, null, 9, null), null, 2, null);
    }

    private final void initPaymentLauncher() {
        PaymentConfiguration.Companion companion = PaymentConfiguration.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        PaymentConfiguration companion2 = companion.getInstance(requireContext);
        this.paymentLauncher = PaymentLauncher.INSTANCE.create(this, companion2.getPublishableKey(), companion2.getStripeAccountId(), new OxxoRechargeFragment$initPaymentLauncher$1(this));
    }

    public OxxoRechargeFragment() {
        final OxxoRechargeFragment oxxoRechargeFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$oxxoRechargeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = OxxoRechargeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new OxxoRechargeViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$special$$inlined$viewModels$default$2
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
        this.oxxoRechargeViewModel = FragmentViewModelLazyKt.createViewModelLazy(oxxoRechargeFragment, Reflection.getOrCreateKotlinClass(OxxoRechargeViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.OxxoRechargeFragment$special$$inlined$viewModels$default$4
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
    }
}
