package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.bugsnag.android.Bugsnag;
import com.bugsnag.android.Severity;
import com.easytrip.user.R;
import com.easytrip.user.cases.rechargeCard.RechargeCardFormState;
import com.easytrip.user.cases.rechargeCard.RechargeCardIntentViewModel;
import com.easytrip.user.cases.rechargeCard.RechargeCardIntentViewModelFactory;
import com.easytrip.user.cases.rechargeCardConfirmation.RechargeCardConfirmationViewModel;
import com.easytrip.user.cases.rechargeCardConfirmation.RechargeCardConfirmationViewModelFactory;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountCard;
import com.easytrip.user.core.models.PaymentIntentObject;
import com.easytrip.user.core.models.RechargeCardConfirmationResponse;
import com.easytrip.user.core.models.RechargeCardData;
import com.easytrip.user.core.models.RechargeCardResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentSingleRechargeBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.stripe.android.ApiResultCallback;
import com.stripe.android.PaymentConfiguration;
import com.stripe.android.PaymentIntentResult;
import com.stripe.android.Stripe;
import com.stripe.android.model.ConfirmPaymentIntentParams;
import com.stripe.android.model.PaymentIntent;
import com.stripe.android.model.PaymentMethodOptionsParams;
import com.stripe.android.model.StripeIntent;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: SingleRechargeFragment.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0002J!\u0010\u0019\u001a\u00020\u00182\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00180\u001b¢\u0006\u0002\b\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0018H\u0002J\b\u0010\"\u001a\u00020\u0018H\u0002J\"\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u0012\u0010)\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\u00020\u00182\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J$\u0010/\u001a\u00020+2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u001a\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/SingleRechargeFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentSingleRechargeBinding;", "accountCard", "Lcom/easytrip/user/core/models/AccountCard;", "rechargeCardConfirmationViewModel", "Lcom/easytrip/user/cases/rechargeCardConfirmation/RechargeCardConfirmationViewModel;", "getRechargeCardConfirmationViewModel", "()Lcom/easytrip/user/cases/rechargeCardConfirmation/RechargeCardConfirmationViewModel;", "rechargeCardConfirmationViewModel$delegate", "Lkotlin/Lazy;", "rechargeCardViewModel", "Lcom/easytrip/user/cases/rechargeCard/RechargeCardIntentViewModel;", "getRechargeCardViewModel", "()Lcom/easytrip/user/cases/rechargeCard/RechargeCardIntentViewModel;", "rechargeCardViewModel$delegate", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "stripe", "Lcom/stripe/android/Stripe;", "beginLoadingBehavior", "", "checkIfFragmentAttached", "operation", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ExtensionFunctionType;", "createPaymentMethod", "paymentIntentObject", "Lcom/easytrip/user/core/models/PaymentIntentObject;", "endLoadingBehavior", "initView", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SingleRechargeFragment extends BaseFragment implements View.OnClickListener {
    private FragmentSingleRechargeBinding _binding;
    private AccountCard accountCard;

    /* renamed from: rechargeCardConfirmationViewModel$delegate, reason: from kotlin metadata */
    private final Lazy rechargeCardConfirmationViewModel;

    /* renamed from: rechargeCardViewModel$delegate, reason: from kotlin metadata */
    private final Lazy rechargeCardViewModel;
    private ReviewAppManager reviewAppManager;
    private Stripe stripe;

    /* JADX INFO: Access modifiers changed from: private */
    public final RechargeCardIntentViewModel getRechargeCardViewModel() {
        return (RechargeCardIntentViewModel) this.rechargeCardViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RechargeCardConfirmationViewModel getRechargeCardConfirmationViewModel() {
        return (RechargeCardConfirmationViewModel) this.rechargeCardConfirmationViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object obj = requireArguments().get("accountCard");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.easytrip.user.core.models.AccountCard");
        this.accountCard = (AccountCard) obj;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Recargar un tag");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        FragmentActivity fragmentActivity = requireActivity;
        PaymentConfiguration.Companion companion = PaymentConfiguration.INSTANCE;
        FragmentActivity requireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity(...)");
        this.stripe = new Stripe((Context) fragmentActivity, companion.getInstance(requireActivity2).getPublishableKey(), (String) null, false, (Set) null, 28, (DefaultConstructorMarker) null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_single_recharge, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (FragmentSingleRechargeBinding) inflate;
        RechargeCardIntentViewModel rechargeCardViewModel = getRechargeCardViewModel();
        AccountCard accountCard = this.accountCard;
        if (accountCard == null || (str = accountCard.getCardID()) == null) {
            str = "";
        }
        rechargeCardViewModel.setCardId(str);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding = this._binding;
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding2 = null;
        if (fragmentSingleRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding = null;
        }
        fragmentSingleRechargeBinding.setLifecycleOwner(this);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding3 = this._binding;
        if (fragmentSingleRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding3 = null;
        }
        fragmentSingleRechargeBinding3.setViewModel(getRechargeCardViewModel());
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding4 = this._binding;
        if (fragmentSingleRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSingleRechargeBinding2 = fragmentSingleRechargeBinding4;
        }
        View root = fragmentSingleRechargeBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        this.reviewAppManager = new ReviewAppManager(requireContext);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding = this._binding;
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding2 = null;
        if (fragmentSingleRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding = null;
        }
        SingleRechargeFragment singleRechargeFragment = this;
        fragmentSingleRechargeBinding.btnBack.setOnClickListener(singleRechargeFragment);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding3 = this._binding;
        if (fragmentSingleRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding3 = null;
        }
        fragmentSingleRechargeBinding3.btnContinue.setOnClickListener(singleRechargeFragment);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding4 = this._binding;
        if (fragmentSingleRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding4 = null;
        }
        fragmentSingleRechargeBinding4.btn200.setOnClickListener(singleRechargeFragment);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding5 = this._binding;
        if (fragmentSingleRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding5 = null;
        }
        fragmentSingleRechargeBinding5.btn400.setOnClickListener(singleRechargeFragment);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding6 = this._binding;
        if (fragmentSingleRechargeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding6 = null;
        }
        fragmentSingleRechargeBinding6.btn600.setOnClickListener(singleRechargeFragment);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding7 = this._binding;
        if (fragmentSingleRechargeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding7 = null;
        }
        fragmentSingleRechargeBinding7.btn800.setOnClickListener(singleRechargeFragment);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding8 = this._binding;
        if (fragmentSingleRechargeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding8 = null;
        }
        fragmentSingleRechargeBinding8.btn1000.setOnClickListener(singleRechargeFragment);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding9 = this._binding;
        if (fragmentSingleRechargeBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSingleRechargeBinding2 = fragmentSingleRechargeBinding9;
        }
        fragmentSingleRechargeBinding2.switchCvvDinamico.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SingleRechargeFragment.onViewCreated$lambda$2(SingleRechargeFragment.this, compoundButton, z);
            }
        });
        initView();
        getRechargeCardViewModel().getRechargeCardForm().observe(getViewLifecycleOwner(), new SingleRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<RechargeCardFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onViewCreated$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RechargeCardFormState rechargeCardFormState) {
                invoke2(rechargeCardFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RechargeCardFormState rechargeCardFormState) {
                FragmentSingleRechargeBinding fragmentSingleRechargeBinding10;
                FragmentSingleRechargeBinding fragmentSingleRechargeBinding11;
                fragmentSingleRechargeBinding10 = SingleRechargeFragment.this._binding;
                FragmentSingleRechargeBinding fragmentSingleRechargeBinding12 = null;
                if (fragmentSingleRechargeBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentSingleRechargeBinding10 = null;
                }
                fragmentSingleRechargeBinding10.btnContinue.setEnabled(rechargeCardFormState.isDataValid());
                if (rechargeCardFormState.getAmountError() != null) {
                    fragmentSingleRechargeBinding11 = SingleRechargeFragment.this._binding;
                    if (fragmentSingleRechargeBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentSingleRechargeBinding12 = fragmentSingleRechargeBinding11;
                    }
                    fragmentSingleRechargeBinding12.rechargeInput.setError(SingleRechargeFragment.this.getString(rechargeCardFormState.getAmountError().intValue()));
                }
            }
        }));
        getRechargeCardViewModel().getRechargeCard().observe(getViewLifecycleOwner(), new SingleRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RechargeCardResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onViewCreated$3

            /* compiled from: SingleRechargeFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RechargeCardResponse>> event) {
                invoke2((Event<Resource<RechargeCardResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RechargeCardResponse>> event) {
                RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel;
                RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel2;
                RechargeCardIntentViewModel rechargeCardViewModel;
                RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel3;
                RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel4;
                RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel5;
                ReviewAppManager reviewAppManager;
                ReviewAppManager reviewAppManager2;
                Resource<RechargeCardResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    SingleRechargeFragment singleRechargeFragment2 = SingleRechargeFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        singleRechargeFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        singleRechargeFragment2.endLoadingBehavior();
                        if (contentIfNotHandled.getCode() == 422) {
                            String msg = contentIfNotHandled.getMsg();
                            if (msg == null) {
                                msg = singleRechargeFragment2.getString(R.string.error_request);
                                Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                            }
                            singleRechargeFragment2.showSoftError(msg);
                            return;
                        }
                        singleRechargeFragment2.showError(singleRechargeFragment2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    ExtensionFunctionsKt.hideKeyboard(singleRechargeFragment2);
                    RechargeCardResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        RechargeCardData data2 = data.getData();
                        if ((data2 != null ? data2.getPaymentIntent() : null) == null) {
                            singleRechargeFragment2.endLoadingBehavior();
                            String string = singleRechargeFragment2.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            singleRechargeFragment2.showError(string);
                            return;
                        }
                        if (Intrinsics.areEqual(data.getData().getPaymentIntent().getStatus(), "succeeded")) {
                            rechargeCardConfirmationViewModel = singleRechargeFragment2.getRechargeCardConfirmationViewModel();
                            String paymentMethod = data.getData().getPaymentIntent().getPaymentMethod();
                            if (paymentMethod == null) {
                                paymentMethod = "";
                            }
                            rechargeCardConfirmationViewModel.setCardId(paymentMethod);
                            rechargeCardConfirmationViewModel2 = singleRechargeFragment2.getRechargeCardConfirmationViewModel();
                            rechargeCardViewModel = singleRechargeFragment2.getRechargeCardViewModel();
                            rechargeCardConfirmationViewModel2.setAmount(rechargeCardViewModel.getAmount());
                            rechargeCardConfirmationViewModel3 = singleRechargeFragment2.getRechargeCardConfirmationViewModel();
                            String id = data.getData().getPaymentIntent().getId();
                            rechargeCardConfirmationViewModel3.setPaymentIntentId(id != null ? id : "");
                            rechargeCardConfirmationViewModel4 = singleRechargeFragment2.getRechargeCardConfirmationViewModel();
                            rechargeCardConfirmationViewModel4.setPaymentIntentStatus("succeeded");
                            rechargeCardConfirmationViewModel5 = singleRechargeFragment2.getRechargeCardConfirmationViewModel();
                            rechargeCardConfirmationViewModel5.rechargeCardConfirmation();
                            reviewAppManager = singleRechargeFragment2.reviewAppManager;
                            if (reviewAppManager != null) {
                                reviewAppManager2 = singleRechargeFragment2.reviewAppManager;
                                Intrinsics.checkNotNull(reviewAppManager2);
                                reviewAppManager2.persistCounteReview(1);
                                return;
                            }
                            return;
                        }
                        singleRechargeFragment2.createPaymentMethod(data.getData().getPaymentIntent());
                    }
                }
            }
        }));
        getRechargeCardConfirmationViewModel().getRechargeCardConfirmation().observe(getViewLifecycleOwner(), new SingleRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RechargeCardConfirmationResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onViewCreated$4

            /* compiled from: SingleRechargeFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RechargeCardConfirmationResponse>> event) {
                invoke2((Event<Resource<RechargeCardConfirmationResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RechargeCardConfirmationResponse>> event) {
                RechargeCardIntentViewModel rechargeCardViewModel;
                RechargeCardIntentViewModel rechargeCardViewModel2;
                Resource<RechargeCardConfirmationResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    SingleRechargeFragment singleRechargeFragment2 = SingleRechargeFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        singleRechargeFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        singleRechargeFragment2.endLoadingBehavior();
                        if (contentIfNotHandled.getCode() == 422) {
                            String msg = contentIfNotHandled.getMsg();
                            if (msg == null) {
                                msg = singleRechargeFragment2.getString(R.string.error_request);
                                Intrinsics.checkNotNullExpressionValue(msg, "getString(...)");
                            }
                            singleRechargeFragment2.showSoftError(msg);
                            return;
                        }
                        singleRechargeFragment2.showError(singleRechargeFragment2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    singleRechargeFragment2.endLoadingBehavior();
                    RechargeCardConfirmationResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        String message = data.getMessage();
                        if (message == null) {
                            message = singleRechargeFragment2.getString(R.string.message_success_recharge);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        singleRechargeFragment2.showSuccess(message);
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(singleRechargeFragment2.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("recharges_card_new", "Se hizo una recarga única con Tarjeta");
                        parametersBuilder.param(FirebaseAnalytics.Param.CURRENCY, "MXN");
                        rechargeCardViewModel = singleRechargeFragment2.getRechargeCardViewModel();
                        parametersBuilder.param("value", ExtensionFunctionsKt.convertToMoneyFormat(rechargeCardViewModel.getAmount()));
                        firebaseAnalytics.logEvent("recharges_card_new", parametersBuilder.getZza());
                        FirebaseAnalytics firebaseAnalytics2 = FirebaseAnalytics.getInstance(singleRechargeFragment2.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics2, "getInstance(...)");
                        ParametersBuilder parametersBuilder2 = new ParametersBuilder();
                        parametersBuilder2.param(FirebaseAnalytics.Param.CURRENCY, "MXN");
                        rechargeCardViewModel2 = singleRechargeFragment2.getRechargeCardViewModel();
                        parametersBuilder2.param("value", ExtensionFunctionsKt.convertToMoneyFormat(rechargeCardViewModel2.getAmount()));
                        firebaseAnalytics2.logEvent(FirebaseAnalytics.Event.ADD_PAYMENT_INFO, parametersBuilder2.getZza());
                        singleRechargeFragment2.safeNav(SingleRechargeFragmentDirections.INSTANCE.actionSingleRechargeFragmentToNavHome2());
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(SingleRechargeFragment this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding = null;
        if (z) {
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding2 = this$0._binding;
            if (fragmentSingleRechargeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSingleRechargeBinding = fragmentSingleRechargeBinding2;
            }
            fragmentSingleRechargeBinding.rechargeInputLayoutCvv.setVisibility(0);
            return;
        }
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding3 = this$0._binding;
        if (fragmentSingleRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSingleRechargeBinding = fragmentSingleRechargeBinding3;
        }
        fragmentSingleRechargeBinding.rechargeInputLayoutCvv.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding = this._binding;
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding2 = null;
        if (fragmentSingleRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding = null;
        }
        fragmentSingleRechargeBinding.loader.setVisibility(8);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding3 = this._binding;
        if (fragmentSingleRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding3 = null;
        }
        fragmentSingleRechargeBinding3.btnContinue.setEnabled(true);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding4 = this._binding;
        if (fragmentSingleRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding4 = null;
        }
        fragmentSingleRechargeBinding4.btnContinue.setVisibility(0);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding5 = this._binding;
        if (fragmentSingleRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding5 = null;
        }
        fragmentSingleRechargeBinding5.btnBack.setEnabled(true);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding6 = this._binding;
        if (fragmentSingleRechargeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSingleRechargeBinding2 = fragmentSingleRechargeBinding6;
        }
        fragmentSingleRechargeBinding2.btnBack.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding = this._binding;
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding2 = null;
        if (fragmentSingleRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding = null;
        }
        fragmentSingleRechargeBinding.btnContinue.setEnabled(false);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding3 = this._binding;
        if (fragmentSingleRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding3 = null;
        }
        fragmentSingleRechargeBinding3.btnContinue.setVisibility(4);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding4 = this._binding;
        if (fragmentSingleRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding4 = null;
        }
        fragmentSingleRechargeBinding4.btnBack.setEnabled(false);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding5 = this._binding;
        if (fragmentSingleRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding5 = null;
        }
        fragmentSingleRechargeBinding5.btnBack.setVisibility(4);
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding6 = this._binding;
        if (fragmentSingleRechargeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSingleRechargeBinding2 = fragmentSingleRechargeBinding6;
        }
        fragmentSingleRechargeBinding2.loader.setVisibility(0);
    }

    private final void initView() {
        String cardExpirationDate;
        String cardExpirationDate2;
        String str;
        String str2;
        String cardExpirationDate3;
        String cardExpirationDate4;
        String cardType;
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding = this._binding;
        if (fragmentSingleRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding = null;
        }
        ImageView imageView = fragmentSingleRechargeBinding.imageCardType;
        AccountCard accountCard = this.accountCard;
        String cardType2 = accountCard != null ? accountCard.getCardType() : null;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        imageView.setImageDrawable(ExtensionFunctionsKt.setCreditCardImage(cardType2, requireContext));
        TextView textView = fragmentSingleRechargeBinding.typeCard;
        AccountCard accountCard2 = this.accountCard;
        textView.setText((accountCard2 == null || (cardType = accountCard2.getCardType()) == null) ? null : ExtensionFunctionsKt.creditCardTitle(cardType));
        TextView textView2 = fragmentSingleRechargeBinding.expiredDate;
        AccountCard accountCard3 = this.accountCard;
        if (accountCard3 != null && (cardExpirationDate2 = accountCard3.getCardExpirationDate()) != null && cardExpirationDate2.length() == 6) {
            AccountCard accountCard4 = this.accountCard;
            if (accountCard4 == null || (cardExpirationDate4 = accountCard4.getCardExpirationDate()) == null) {
                str = null;
            } else {
                str = cardExpirationDate4.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
            AccountCard accountCard5 = this.accountCard;
            if (accountCard5 == null || (cardExpirationDate3 = accountCard5.getCardExpirationDate()) == null) {
                str2 = null;
            } else {
                str2 = cardExpirationDate3.substring(4, 6);
                Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
            }
            cardExpirationDate = str + "/" + str2;
        } else {
            AccountCard accountCard6 = this.accountCard;
            cardExpirationDate = accountCard6 != null ? accountCard6.getCardExpirationDate() : null;
        }
        textView2.setText(cardExpirationDate);
        TextView textView3 = fragmentSingleRechargeBinding.lastDigits;
        AccountCard accountCard7 = this.accountCard;
        textView3.setText(getString(R.string.print_last_digits, accountCard7 != null ? accountCard7.getCardLast4Digit() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createPaymentMethod(PaymentIntentObject paymentIntentObject) {
        PaymentMethodOptionsParams.Card card = new PaymentMethodOptionsParams.Card(getRechargeCardViewModel().getCvc(), null, null, 6, null);
        ConfirmPaymentIntentParams.Companion companion = ConfirmPaymentIntentParams.INSTANCE;
        String paymentMethod = paymentIntentObject.getPaymentMethod();
        Intrinsics.checkNotNull(paymentMethod);
        String clientSecret = paymentIntentObject.getClientSecret();
        Intrinsics.checkNotNull(clientSecret);
        ConfirmPaymentIntentParams createWithPaymentMethodId$default = ConfirmPaymentIntentParams.Companion.createWithPaymentMethodId$default(companion, paymentMethod, clientSecret, null, card, null, null, null, null, 244, null);
        Stripe stripe = this.stripe;
        if (stripe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stripe");
            stripe = null;
        }
        SingleRechargeFragment singleRechargeFragment = this;
        Stripe.confirmPayment$default(stripe, singleRechargeFragment, createWithPaymentMethodId$default, (String) null, 4, (Object) null);
        ExtensionFunctionsKt.hideKeyboard(singleRechargeFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(final int requestCode, int resultCode, final Intent data) {
        ExtensionFunctionsKt.hideKeyboard(this);
        checkIfFragmentAttached(new Function1<Context, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Context context) {
                invoke2(context);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Context checkIfFragmentAttached) {
                Stripe stripe;
                Intrinsics.checkNotNullParameter(checkIfFragmentAttached, "$this$checkIfFragmentAttached");
                stripe = SingleRechargeFragment.this.stripe;
                if (stripe == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stripe");
                    stripe = null;
                }
                stripe.onPaymentResult(requestCode, data, new AnonymousClass1(SingleRechargeFragment.this, checkIfFragmentAttached));
            }

            /* compiled from: SingleRechargeFragment.kt */
            @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0014\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/easytrip/user/ui/fragments/home/paymentMethods/SingleRechargeFragment$onActivityResult$1$1", "Lcom/stripe/android/ApiResultCallback;", "Lcom/stripe/android/PaymentIntentResult;", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSuccess", "result", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1, reason: invalid class name */
            /* loaded from: classes3.dex */
            public static final class AnonymousClass1 implements ApiResultCallback<PaymentIntentResult> {
                final /* synthetic */ Context $this_checkIfFragmentAttached;
                final /* synthetic */ SingleRechargeFragment this$0;

                AnonymousClass1(SingleRechargeFragment singleRechargeFragment, Context context) {
                    this.this$0 = singleRechargeFragment;
                    this.$this_checkIfFragmentAttached = context;
                }

                @Override // com.stripe.android.ApiResultCallback
                public void onSuccess(PaymentIntentResult result) {
                    RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel;
                    RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel2;
                    RechargeCardIntentViewModel rechargeCardViewModel;
                    RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel3;
                    RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel4;
                    RechargeCardConfirmationViewModel rechargeCardConfirmationViewModel5;
                    ReviewAppManager reviewAppManager;
                    ReviewAppManager reviewAppManager2;
                    String code;
                    Intrinsics.checkNotNullParameter(result, "result");
                    final PaymentIntent intent = result.getIntent();
                    StripeIntent.Status status = intent.getStatus();
                    String code2 = status != null ? status.getCode() : null;
                    if (code2 != null) {
                        int hashCode = code2.hashCode();
                        if (hashCode != -1345775125) {
                            if (hashCode != -123173735) {
                                if (hashCode == 945734241 && code2.equals("succeeded")) {
                                    rechargeCardConfirmationViewModel = this.this$0.getRechargeCardConfirmationViewModel();
                                    String paymentMethodId = intent.getPaymentMethodId();
                                    String str = "";
                                    if (paymentMethodId == null) {
                                        paymentMethodId = "";
                                    }
                                    rechargeCardConfirmationViewModel.setCardId(paymentMethodId);
                                    rechargeCardConfirmationViewModel2 = this.this$0.getRechargeCardConfirmationViewModel();
                                    rechargeCardViewModel = this.this$0.getRechargeCardViewModel();
                                    rechargeCardConfirmationViewModel2.setAmount(rechargeCardViewModel.getAmount());
                                    rechargeCardConfirmationViewModel3 = this.this$0.getRechargeCardConfirmationViewModel();
                                    String id = intent.getId();
                                    if (id == null) {
                                        id = "";
                                    }
                                    rechargeCardConfirmationViewModel3.setPaymentIntentId(id);
                                    rechargeCardConfirmationViewModel4 = this.this$0.getRechargeCardConfirmationViewModel();
                                    StripeIntent.Status status2 = intent.getStatus();
                                    if (status2 != null && (code = status2.getCode()) != null) {
                                        str = code;
                                    }
                                    rechargeCardConfirmationViewModel4.setPaymentIntentStatus(str);
                                    rechargeCardConfirmationViewModel5 = this.this$0.getRechargeCardConfirmationViewModel();
                                    rechargeCardConfirmationViewModel5.rechargeCardConfirmation();
                                    reviewAppManager = this.this$0.reviewAppManager;
                                    if (reviewAppManager != null) {
                                        reviewAppManager2 = this.this$0.reviewAppManager;
                                        Intrinsics.checkNotNull(reviewAppManager2);
                                        reviewAppManager2.persistCounteReview(1);
                                        return;
                                    }
                                    return;
                                }
                            } else if (code2.equals("canceled")) {
                                this.this$0.endLoadingBehavior();
                                SingleRechargeFragment singleRechargeFragment = this.this$0;
                                String string = this.$this_checkIfFragmentAttached.getString(R.string.error_request_recharge_card);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                singleRechargeFragment.showError(string);
                                return;
                            }
                        } else if (code2.equals("requires_payment_method")) {
                            this.this$0.endLoadingBehavior();
                            SingleRechargeFragment singleRechargeFragment2 = this.this$0;
                            String string2 = this.$this_checkIfFragmentAttached.getString(R.string.error_request_recharge_card);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            singleRechargeFragment2.showError(string2);
                            return;
                        }
                    }
                    this.this$0.endLoadingBehavior();
                    SingleRechargeFragment singleRechargeFragment3 = this.this$0;
                    String string3 = this.$this_checkIfFragmentAttached.getString(R.string.error_request);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    singleRechargeFragment3.showError(string3);
                    Bugsnag.notify(new Throwable(), 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0101: INVOKE 
                          (wrap:java.lang.Throwable:0x00f9: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:327) call: java.lang.Throwable.<init>():void type: CONSTRUCTOR)
                          (wrap:com.bugsnag.android.OnErrorCallback:0x00fe: CONSTRUCTOR (r6v1 'intent' com.stripe.android.model.PaymentIntent A[DONT_INLINE]) A[MD:(com.stripe.android.model.PaymentIntent):void (m), WRAPPED] call: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda0.<init>(com.stripe.android.model.PaymentIntent):void type: CONSTRUCTOR)
                         STATIC call: com.bugsnag.android.Bugsnag.notify(java.lang.Throwable, com.bugsnag.android.OnErrorCallback):void A[MD:(java.lang.Throwable, com.bugsnag.android.OnErrorCallback):void (m)] (LINE:327) in method: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1.1.onSuccess(com.stripe.android.PaymentIntentResult):void, file: classes3.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda0, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:781)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1117)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:884)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        this = this;
                        java.lang.String r0 = "result"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        com.stripe.android.model.PaymentIntent r6 = r6.getIntent()
                        com.stripe.android.model.StripeIntent$Status r0 = r6.getStatus()
                        if (r0 == 0) goto L15
                        java.lang.String r0 = r0.getCode()
                        goto L16
                    L15:
                        r0 = 0
                    L16:
                        java.lang.String r1 = "getString(...)"
                        if (r0 == 0) goto Le1
                        int r2 = r0.hashCode()
                        r3 = -1345775125(0xffffffffafc919eb, float:-3.6580103E-10)
                        r4 = 2132017679(0x7f14020f, float:1.9673643E38)
                        if (r2 == r3) goto Lc3
                        r3 = -123173735(0xfffffffff8a88499, float:-2.7343602E34)
                        if (r2 == r3) goto La6
                        r3 = 945734241(0x385ec261, float:5.3109954E-5)
                        if (r2 == r3) goto L32
                        goto Le1
                    L32:
                        java.lang.String r2 = "succeeded"
                        boolean r0 = r0.equals(r2)
                        if (r0 == 0) goto Le1
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r5.this$0
                        com.easytrip.user.cases.rechargeCardConfirmation.RechargeCardConfirmationViewModel r0 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getRechargeCardConfirmationViewModel(r0)
                        java.lang.String r1 = r6.getPaymentMethodId()
                        java.lang.String r2 = ""
                        if (r1 != 0) goto L4a
                        r1 = r2
                    L4a:
                        r0.setCardId(r1)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r5.this$0
                        com.easytrip.user.cases.rechargeCardConfirmation.RechargeCardConfirmationViewModel r0 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getRechargeCardConfirmationViewModel(r0)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r1 = r5.this$0
                        com.easytrip.user.cases.rechargeCard.RechargeCardIntentViewModel r1 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getRechargeCardViewModel(r1)
                        java.lang.String r1 = r1.getAmount()
                        r0.setAmount(r1)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r5.this$0
                        com.easytrip.user.cases.rechargeCardConfirmation.RechargeCardConfirmationViewModel r0 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getRechargeCardConfirmationViewModel(r0)
                        java.lang.String r1 = r6.getId()
                        if (r1 != 0) goto L6d
                        r1 = r2
                    L6d:
                        r0.setPaymentIntentId(r1)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r5.this$0
                        com.easytrip.user.cases.rechargeCardConfirmation.RechargeCardConfirmationViewModel r0 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getRechargeCardConfirmationViewModel(r0)
                        com.stripe.android.model.StripeIntent$Status r6 = r6.getStatus()
                        if (r6 == 0) goto L84
                        java.lang.String r6 = r6.getCode()
                        if (r6 != 0) goto L83
                        goto L84
                    L83:
                        r2 = r6
                    L84:
                        r0.setPaymentIntentStatus(r2)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r6 = r5.this$0
                        com.easytrip.user.cases.rechargeCardConfirmation.RechargeCardConfirmationViewModel r6 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getRechargeCardConfirmationViewModel(r6)
                        r6.rechargeCardConfirmation()
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r6 = r5.this$0
                        com.easytrip.user.core.data.ReviewAppManager r6 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getReviewAppManager$p(r6)
                        if (r6 == 0) goto L104
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r6 = r5.this$0
                        com.easytrip.user.core.data.ReviewAppManager r6 = com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$getReviewAppManager$p(r6)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                        r0 = 1
                        r6.persistCounteReview(r0)
                        goto L104
                    La6:
                        java.lang.String r2 = "canceled"
                        boolean r0 = r0.equals(r2)
                        if (r0 != 0) goto Laf
                        goto Le1
                    Laf:
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r6 = r5.this$0
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$endLoadingBehavior(r6)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r6 = r5.this$0
                        android.content.Context r0 = r5.$this_checkIfFragmentAttached
                        java.lang.String r0 = r0.getString(r4)
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                        r6.showError(r0)
                        goto L104
                    Lc3:
                        java.lang.String r2 = "requires_payment_method"
                        boolean r0 = r0.equals(r2)
                        if (r0 != 0) goto Lcd
                        goto Le1
                    Lcd:
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r6 = r5.this$0
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$endLoadingBehavior(r6)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r6 = r5.this$0
                        android.content.Context r0 = r5.$this_checkIfFragmentAttached
                        java.lang.String r0 = r0.getString(r4)
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                        r6.showError(r0)
                        goto L104
                    Le1:
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r5.this$0
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$endLoadingBehavior(r0)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r5.this$0
                        android.content.Context r2 = r5.$this_checkIfFragmentAttached
                        r3 = 2132017678(0x7f14020e, float:1.9673641E38)
                        java.lang.String r2 = r2.getString(r3)
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
                        r0.showError(r2)
                        java.lang.Throwable r0 = new java.lang.Throwable
                        r0.<init>()
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda0 r1 = new com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda0
                        r1.<init>(r6)
                        com.bugsnag.android.Bugsnag.notify(r0, r1)
                    L104:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1.AnonymousClass1.onSuccess(com.stripe.android.PaymentIntentResult):void");
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final boolean onSuccess$lambda$0(PaymentIntent paymentIntent, com.bugsnag.android.Event event) {
                    Intrinsics.checkNotNullParameter(paymentIntent, "$paymentIntent");
                    Intrinsics.checkNotNullParameter(event, "event");
                    Object status = paymentIntent.getStatus();
                    if (status == null) {
                        status = "Not succedeed";
                    }
                    event.addMetadata("Error Stripe", "Stripe status: ", status);
                    event.setSeverity(Severity.ERROR);
                    return true;
                }

                @Override // com.stripe.android.ApiResultCallback
                public void onError(final Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.this$0.endLoadingBehavior();
                    SingleRechargeFragment singleRechargeFragment = this.this$0;
                    String message = e.getMessage();
                    if (message == null) {
                        message = this.$this_checkIfFragmentAttached.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    }
                    singleRechargeFragment.showError(message);
                    Throwable th = new Throwable();
                    final Context context = this.$this_checkIfFragmentAttached;
                    Bugsnag.notify(th, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002f: INVOKE 
                          (r0v3 'th' java.lang.Throwable)
                          (wrap:com.bugsnag.android.OnErrorCallback:0x002c: CONSTRUCTOR (r4v0 'e' java.lang.Exception A[DONT_INLINE]), (r1v2 'context' android.content.Context A[DONT_INLINE]) A[MD:(java.lang.Exception, android.content.Context):void (m), WRAPPED] call: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda1.<init>(java.lang.Exception, android.content.Context):void type: CONSTRUCTOR)
                         STATIC call: com.bugsnag.android.Bugsnag.notify(java.lang.Throwable, com.bugsnag.android.OnErrorCallback):void A[MD:(java.lang.Throwable, com.bugsnag.android.OnErrorCallback):void (m)] in method: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1.1.onError(java.lang.Exception):void, file: classes3.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:781)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1117)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:884)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        this = this;
                        java.lang.String r0 = "e"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r3.this$0
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment.access$endLoadingBehavior(r0)
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment r0 = r3.this$0
                        java.lang.String r1 = r4.getMessage()
                        if (r1 != 0) goto L20
                        android.content.Context r1 = r3.$this_checkIfFragmentAttached
                        r2 = 2132017678(0x7f14020e, float:1.9673641E38)
                        java.lang.String r1 = r1.getString(r2)
                        java.lang.String r2 = "getString(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                    L20:
                        r0.showError(r1)
                        java.lang.Throwable r0 = new java.lang.Throwable
                        r0.<init>()
                        android.content.Context r1 = r3.$this_checkIfFragmentAttached
                        com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda1 r2 = new com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1$1$$ExternalSyntheticLambda1
                        r2.<init>(r4, r1)
                        com.bugsnag.android.Bugsnag.notify(r0, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onActivityResult$1.AnonymousClass1.onError(java.lang.Exception):void");
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final boolean onError$lambda$1(Exception e, Context this_checkIfFragmentAttached, com.bugsnag.android.Event event) {
                    Intrinsics.checkNotNullParameter(e, "$e");
                    Intrinsics.checkNotNullParameter(this_checkIfFragmentAttached, "$this_checkIfFragmentAttached");
                    Intrinsics.checkNotNullParameter(event, "event");
                    String message = e.getMessage();
                    if (message == null) {
                        message = this_checkIfFragmentAttached.getString(R.string.error_request_report_bugsnag);
                        Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    }
                    event.addMetadata("Exception Stripe", "Description exception: ", message);
                    event.setSeverity(Severity.ERROR);
                    return true;
                }
            }
        });
    }

    private final void checkIfFragmentAttached(Function1<? super Context, Unit> operation) {
        if (!isAdded() || getContext() == null) {
            return;
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        operation.invoke(requireContext);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding2 = this._binding;
        if (fragmentSingleRechargeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding2 = null;
        }
        int id = fragmentSingleRechargeBinding2.btnBack.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            FragmentKt.findNavController(this).popBackStack();
            return;
        }
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding3 = this._binding;
        if (fragmentSingleRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding3 = null;
        }
        int id2 = fragmentSingleRechargeBinding3.btnContinue.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding4 = this._binding;
            if (fragmentSingleRechargeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSingleRechargeBinding = fragmentSingleRechargeBinding4;
            }
            if (fragmentSingleRechargeBinding.switchEasytrip.isChecked()) {
                String string = getString(R.string.alert_easytrip_recharge, ExtensionFunctionsKt.convertToMoneyFormat(getRechargeCardViewModel().getAmount()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showConfirmDialog(string, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$onClick$1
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
                        FragmentSingleRechargeBinding fragmentSingleRechargeBinding5;
                        FragmentSingleRechargeBinding fragmentSingleRechargeBinding6;
                        RechargeCardIntentViewModel rechargeCardViewModel;
                        ExtensionFunctionsKt.hideKeyboard(SingleRechargeFragment.this);
                        fragmentSingleRechargeBinding5 = SingleRechargeFragment.this._binding;
                        FragmentSingleRechargeBinding fragmentSingleRechargeBinding7 = null;
                        if (fragmentSingleRechargeBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                            fragmentSingleRechargeBinding5 = null;
                        }
                        fragmentSingleRechargeBinding5.rechargeInput.clearFocus();
                        fragmentSingleRechargeBinding6 = SingleRechargeFragment.this._binding;
                        if (fragmentSingleRechargeBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentSingleRechargeBinding7 = fragmentSingleRechargeBinding6;
                        }
                        fragmentSingleRechargeBinding7.rechargeInputCvv.clearFocus();
                        rechargeCardViewModel = SingleRechargeFragment.this.getRechargeCardViewModel();
                        rechargeCardViewModel.rechargeCard();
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
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding5 = this._binding;
        if (fragmentSingleRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding5 = null;
        }
        int id3 = fragmentSingleRechargeBinding5.btn200.getId();
        if (valueOf != null && valueOf.intValue() == id3) {
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding6 = this._binding;
            if (fragmentSingleRechargeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleRechargeBinding6 = null;
            }
            fragmentSingleRechargeBinding6.rechargeInput.setText(ValuesRecharge.VALUE_200.getValue());
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding7 = this._binding;
            if (fragmentSingleRechargeBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSingleRechargeBinding = fragmentSingleRechargeBinding7;
            }
            fragmentSingleRechargeBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_200.getValue().length());
            return;
        }
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding8 = this._binding;
        if (fragmentSingleRechargeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding8 = null;
        }
        int id4 = fragmentSingleRechargeBinding8.btn400.getId();
        if (valueOf != null && valueOf.intValue() == id4) {
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding9 = this._binding;
            if (fragmentSingleRechargeBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleRechargeBinding9 = null;
            }
            fragmentSingleRechargeBinding9.rechargeInput.setText(ValuesRecharge.VALUE_400.getValue());
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding10 = this._binding;
            if (fragmentSingleRechargeBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSingleRechargeBinding = fragmentSingleRechargeBinding10;
            }
            fragmentSingleRechargeBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_400.getValue().length());
            return;
        }
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding11 = this._binding;
        if (fragmentSingleRechargeBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding11 = null;
        }
        int id5 = fragmentSingleRechargeBinding11.btn600.getId();
        if (valueOf != null && valueOf.intValue() == id5) {
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding12 = this._binding;
            if (fragmentSingleRechargeBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleRechargeBinding12 = null;
            }
            fragmentSingleRechargeBinding12.rechargeInput.setText(ValuesRecharge.VALUE_600.getValue());
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding13 = this._binding;
            if (fragmentSingleRechargeBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSingleRechargeBinding = fragmentSingleRechargeBinding13;
            }
            fragmentSingleRechargeBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_600.getValue().length());
            return;
        }
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding14 = this._binding;
        if (fragmentSingleRechargeBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding14 = null;
        }
        int id6 = fragmentSingleRechargeBinding14.btn800.getId();
        if (valueOf != null && valueOf.intValue() == id6) {
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding15 = this._binding;
            if (fragmentSingleRechargeBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleRechargeBinding15 = null;
            }
            fragmentSingleRechargeBinding15.rechargeInput.setText(ValuesRecharge.VALUE_800.getValue());
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding16 = this._binding;
            if (fragmentSingleRechargeBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSingleRechargeBinding = fragmentSingleRechargeBinding16;
            }
            fragmentSingleRechargeBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_800.getValue().length());
            return;
        }
        FragmentSingleRechargeBinding fragmentSingleRechargeBinding17 = this._binding;
        if (fragmentSingleRechargeBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSingleRechargeBinding17 = null;
        }
        int id7 = fragmentSingleRechargeBinding17.btn1000.getId();
        if (valueOf != null && valueOf.intValue() == id7) {
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding18 = this._binding;
            if (fragmentSingleRechargeBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentSingleRechargeBinding18 = null;
            }
            fragmentSingleRechargeBinding18.rechargeInput.setText(ValuesRecharge.VALUE_1000.getValue());
            FragmentSingleRechargeBinding fragmentSingleRechargeBinding19 = this._binding;
            if (fragmentSingleRechargeBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSingleRechargeBinding = fragmentSingleRechargeBinding19;
            }
            fragmentSingleRechargeBinding.rechargeInput.setSelection(ValuesRecharge.VALUE_1000.getValue().length());
        }
    }

    public SingleRechargeFragment() {
        final SingleRechargeFragment singleRechargeFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$rechargeCardViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = SingleRechargeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                TokenManager tokenManager = new TokenManager(requireContext);
                Context requireContext2 = SingleRechargeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                return new RechargeCardIntentViewModelFactory(tokenManager, new ReviewAppManager(requireContext2));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$2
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
        this.rechargeCardViewModel = FragmentViewModelLazyKt.createViewModelLazy(singleRechargeFragment, Reflection.getOrCreateKotlinClass(RechargeCardIntentViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$rechargeCardConfirmationViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = SingleRechargeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new RechargeCardConfirmationViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.rechargeCardConfirmationViewModel = FragmentViewModelLazyKt.createViewModelLazy(singleRechargeFragment, Reflection.getOrCreateKotlinClass(RechargeCardConfirmationViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SingleRechargeFragment$special$$inlined$viewModels$default$9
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
