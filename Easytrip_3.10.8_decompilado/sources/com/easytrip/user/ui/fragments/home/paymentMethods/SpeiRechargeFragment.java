package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.easytrip.user.R;
import com.easytrip.user.cases.speiRecharges.SpeiRechargeFormState;
import com.easytrip.user.cases.speiRecharges.SpeiRechargeViewModel;
import com.easytrip.user.cases.speiRecharges.SpeiRechargeViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.models.speiRecharges.PaymentIntentObject;
import com.easytrip.user.core.models.speiRecharges.SpeiRechargeData;
import com.easytrip.user.core.models.speiRecharges.SpeiRechargeResponse;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentSpeiRechargeBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.interfaces.IListenerCancelRechargeSpei;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* compiled from: SpeiRechargeFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J$\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u000eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006$"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/SpeiRechargeFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerCancelRechargeSpei;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentSpeiRechargeBinding;", "speiRechargeViewModel", "Lcom/easytrip/user/cases/speiRecharges/SpeiRechargeViewModel;", "getSpeiRechargeViewModel", "()Lcom/easytrip/user/cases/speiRecharges/SpeiRechargeViewModel;", "speiRechargeViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "cancelPreviousRechargeAndStartNew", "endLoadingBehavior", "keepRecharge", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "showAlertForCancelRecharge", "showAlertWithData", "paymentIntent", "Lcom/easytrip/user/core/models/speiRecharges/PaymentIntentObject;", "showAlertWithDataWhenUserHaveMoneyInSpei", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SpeiRechargeFragment extends BaseFragment implements View.OnClickListener, IListenerCancelRechargeSpei {
    private FragmentSpeiRechargeBinding _binding;

    /* renamed from: speiRechargeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy speiRechargeViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final SpeiRechargeViewModel getSpeiRechargeViewModel() {
        return (SpeiRechargeViewModel) this.speiRechargeViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_spei_recharge, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = (FragmentSpeiRechargeBinding) inflate;
        this._binding = fragmentSpeiRechargeBinding;
        if (fragmentSpeiRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding = null;
        }
        View root = fragmentSpeiRechargeBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = this._binding;
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding2 = null;
        if (fragmentSpeiRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding = null;
        }
        fragmentSpeiRechargeBinding.setLifecycleOwner(this);
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding3 = this._binding;
        if (fragmentSpeiRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding3 = null;
        }
        fragmentSpeiRechargeBinding3.setViewModel(getSpeiRechargeViewModel());
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding4 = this._binding;
        if (fragmentSpeiRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding4 = null;
        }
        SpeiRechargeFragment speiRechargeFragment = this;
        fragmentSpeiRechargeBinding4.btnBack.setOnClickListener(speiRechargeFragment);
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding5 = this._binding;
        if (fragmentSpeiRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding5 = null;
        }
        fragmentSpeiRechargeBinding5.btnContinue.setOnClickListener(speiRechargeFragment);
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding6 = this._binding;
        if (fragmentSpeiRechargeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSpeiRechargeBinding2 = fragmentSpeiRechargeBinding6;
        }
        fragmentSpeiRechargeBinding2.tvCheckSpei.setOnClickListener(speiRechargeFragment);
        getSpeiRechargeViewModel().getSpeiRechargeForm().observe(getViewLifecycleOwner(), new SpeiRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<SpeiRechargeFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SpeiRechargeFormState speiRechargeFormState) {
                invoke2(speiRechargeFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SpeiRechargeFormState speiRechargeFormState) {
                FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding7;
                FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding8;
                fragmentSpeiRechargeBinding7 = SpeiRechargeFragment.this._binding;
                FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding9 = null;
                if (fragmentSpeiRechargeBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentSpeiRechargeBinding7 = null;
                }
                fragmentSpeiRechargeBinding7.btnContinue.setEnabled(speiRechargeFormState.isDataValid());
                if (speiRechargeFormState.getAmountError() != null) {
                    fragmentSpeiRechargeBinding8 = SpeiRechargeFragment.this._binding;
                    if (fragmentSpeiRechargeBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentSpeiRechargeBinding9 = fragmentSpeiRechargeBinding8;
                    }
                    fragmentSpeiRechargeBinding9.rechargeInput.setError(SpeiRechargeFragment.this.getString(speiRechargeFormState.getAmountError().intValue()));
                }
            }
        }));
        getSpeiRechargeViewModel().getSpeiRecharge().observe(getViewLifecycleOwner(), new SpeiRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends SpeiRechargeResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$onViewCreated$2

            /* compiled from: SpeiRechargeFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends SpeiRechargeResponse>> event) {
                invoke2((Event<Resource<SpeiRechargeResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<SpeiRechargeResponse>> event) {
                PaymentIntentObject paymentIntent;
                Resource<SpeiRechargeResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    SpeiRechargeFragment speiRechargeFragment2 = SpeiRechargeFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        speiRechargeFragment2.beginLoadingBehavior();
                        return;
                    }
                    String str = null;
                    if (i == 2) {
                        speiRechargeFragment2.endLoadingBehavior();
                        String errorMessageFromResource = speiRechargeFragment2.getErrorMessageFromResource(contentIfNotHandled);
                        String string = speiRechargeFragment2.requireContext().getString(R.string.alreadyWaitingForBankTransfer);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        if (StringsKt.contains$default((CharSequence) errorMessageFromResource, (CharSequence) string, false, 2, (Object) null)) {
                            speiRechargeFragment2.showAlertForCancelRecharge();
                            return;
                        } else {
                            speiRechargeFragment2.showError(speiRechargeFragment2.getErrorMessageFromResource(contentIfNotHandled));
                            return;
                        }
                    }
                    if (i != 3) {
                        return;
                    }
                    speiRechargeFragment2.endLoadingBehavior();
                    SpeiRechargeResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        SpeiRechargeData data2 = data.getData();
                        if (data2 != null && (paymentIntent = data2.getPaymentIntent()) != null) {
                            str = paymentIntent.getStatus();
                        }
                        if (Intrinsics.areEqual(str, "succeeded")) {
                            speiRechargeFragment2.showAlertWithDataWhenUserHaveMoneyInSpei();
                            return;
                        }
                        SpeiRechargeData data3 = data.getData();
                        Intrinsics.checkNotNull(data3);
                        speiRechargeFragment2.showAlertWithData(data3.getPaymentIntent());
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAlertForCancelRecharge() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(Constants.AMOUNT_SPEI, Integer.valueOf(Integer.parseInt(getSpeiRechargeViewModel().getAmount())));
        SpeiCancelRechargeDialogFragment speiCancelRechargeDialogFragment = new SpeiCancelRechargeDialogFragment(this);
        speiCancelRechargeDialogFragment.setArguments(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            speiCancelRechargeDialogFragment.show(activity.getSupportFragmentManager(), "speiCancelRechargeDialogFragment");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding2 = this._binding;
        if (fragmentSpeiRechargeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding2 = null;
        }
        int id = fragmentSpeiRechargeBinding2.btnContinue.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding3 = this._binding;
            if (fragmentSpeiRechargeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentSpeiRechargeBinding = fragmentSpeiRechargeBinding3;
            }
            if (fragmentSpeiRechargeBinding.switchEasytrip.isChecked()) {
                String string = getString(R.string.alert_confirm_dialog);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(R.string.alert_easytrip_spei_recharge, ExtensionFunctionsKt.convertToMoneyFormat(getSpeiRechargeViewModel().getAmount()));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                showConfirmTitleDialogButtons(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$onClick$1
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
                        SpeiRechargeViewModel speiRechargeViewModel;
                        SpeiRechargeViewModel speiRechargeViewModel2;
                        speiRechargeViewModel = SpeiRechargeFragment.this.getSpeiRechargeViewModel();
                        speiRechargeViewModel.setReqCancelPreviousBK(false);
                        speiRechargeViewModel2 = SpeiRechargeFragment.this.getSpeiRechargeViewModel();
                        speiRechargeViewModel2.speiRecharge();
                    }
                });
                return;
            }
            String string3 = getString(R.string.message_switch_easytrip_recharge_spei);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            showError(string3);
            return;
        }
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding4 = this._binding;
        if (fragmentSpeiRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding4 = null;
        }
        int id2 = fragmentSpeiRechargeBinding4.btnBack.getId();
        if (valueOf != null && valueOf.intValue() == id2) {
            FragmentKt.findNavController(this).popBackStack();
            return;
        }
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding5 = this._binding;
        if (fragmentSpeiRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSpeiRechargeBinding = fragmentSpeiRechargeBinding5;
        }
        int id3 = fragmentSpeiRechargeBinding.tvCheckSpei.getId();
        if (valueOf != null && valueOf.intValue() == id3) {
            EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            companion.openNavegador(Constants.SPEI_LINK_BANXICO, requireContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAlertWithData(PaymentIntentObject paymentIntent) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(Constants.OBJECT_SPEI, paymentIntent);
        SpeiDialogFragment speiDialogFragment = new SpeiDialogFragment();
        speiDialogFragment.setArguments(bundle);
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = this._binding;
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding2 = null;
        if (fragmentSpeiRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding = null;
        }
        fragmentSpeiRechargeBinding.rechargeInput.setText("");
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding3 = this._binding;
        if (fragmentSpeiRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding3 = null;
        }
        fragmentSpeiRechargeBinding3.rechargeInput.clearFocus();
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding4 = this._binding;
        if (fragmentSpeiRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSpeiRechargeBinding2 = fragmentSpeiRechargeBinding4;
        }
        fragmentSpeiRechargeBinding2.switchEasytrip.setChecked(false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            speiDialogFragment.show(activity.getSupportFragmentManager(), "speiFragmentDialog");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAlertWithDataWhenUserHaveMoneyInSpei() {
        SpeiHaveMoneyRechargeDialogFragment speiHaveMoneyRechargeDialogFragment = new SpeiHaveMoneyRechargeDialogFragment(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            speiHaveMoneyRechargeDialogFragment.show(activity.getSupportFragmentManager(), "speiUserHaveMoneyRechargeDialogFragment");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = this._binding;
        if (fragmentSpeiRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding = null;
        }
        fragmentSpeiRechargeBinding.btnContinue.setEnabled(false);
        fragmentSpeiRechargeBinding.btnContinue.setVisibility(4);
        fragmentSpeiRechargeBinding.btnBack.setEnabled(false);
        fragmentSpeiRechargeBinding.btnBack.setVisibility(4);
        fragmentSpeiRechargeBinding.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = this._binding;
        if (fragmentSpeiRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding = null;
        }
        fragmentSpeiRechargeBinding.loader.setVisibility(8);
        fragmentSpeiRechargeBinding.btnContinue.setEnabled(true);
        fragmentSpeiRechargeBinding.btnContinue.setVisibility(0);
        fragmentSpeiRechargeBinding.btnBack.setEnabled(true);
        fragmentSpeiRechargeBinding.btnBack.setVisibility(0);
    }

    @Override // com.easytrip.user.ui.fragments.home.interfaces.IListenerCancelRechargeSpei
    public void keepRecharge() {
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = this._binding;
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding2 = null;
        if (fragmentSpeiRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding = null;
        }
        fragmentSpeiRechargeBinding.rechargeInput.setText("");
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding3 = this._binding;
        if (fragmentSpeiRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding3 = null;
        }
        fragmentSpeiRechargeBinding3.rechargeInput.clearFocus();
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding4 = this._binding;
        if (fragmentSpeiRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentSpeiRechargeBinding2 = fragmentSpeiRechargeBinding4;
        }
        fragmentSpeiRechargeBinding2.switchEasytrip.setChecked(false);
    }

    @Override // com.easytrip.user.ui.fragments.home.interfaces.IListenerCancelRechargeSpei
    public void cancelPreviousRechargeAndStartNew() {
        FragmentSpeiRechargeBinding fragmentSpeiRechargeBinding = this._binding;
        if (fragmentSpeiRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentSpeiRechargeBinding = null;
        }
        if (fragmentSpeiRechargeBinding.switchEasytrip.isChecked()) {
            getSpeiRechargeViewModel().setReqCancelPreviousBK(true);
            getSpeiRechargeViewModel().speiRecharge();
        } else {
            String string = getString(R.string.message_switch_easytrip_recharge_spei);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showError(string);
        }
    }

    public SpeiRechargeFragment() {
        final SpeiRechargeFragment speiRechargeFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$speiRechargeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = SpeiRechargeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                Context requireContext2 = SpeiRechargeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                return new SpeiRechargeViewModelFactory(requireContext, new ReviewAppManager(requireContext2));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$special$$inlined$viewModels$default$2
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
        this.speiRechargeViewModel = FragmentViewModelLazyKt.createViewModelLazy(speiRechargeFragment, Reflection.getOrCreateKotlinClass(SpeiRechargeViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.paymentMethods.SpeiRechargeFragment$special$$inlined$viewModels$default$4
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
