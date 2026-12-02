package com.easytrip.user.ui.fragments.home.myTags.automaticRecharge;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.easytrip.user.R;
import com.easytrip.user.cases.automaticRecharge.AutomaticRechargeViewModel;
import com.easytrip.user.cases.automaticRecharge.AutomaticRechargeViewModelFactory;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeRequest;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentAutomaticRechargeConfigBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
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

/* compiled from: AutomaticRechargeConfigFragment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\u0012\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J&\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\u001a\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J2\u0010$\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0&H\u0002J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020+H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006."}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeConfigFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAutomaticRechargeConfigBinding;", "automaticRechargeRequest", "Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeRequest;", "automaticRechargeViewModel", "Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeViewModel;", "getAutomaticRechargeViewModel", "()Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeViewModel;", "automaticRechargeViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initSpinnerMonthly", "initSpinnerPeriod", "initSpinnerWeekly", "initView", "initViewModel", "initViewRechargeMinBalance", "initViewRechargeRecurring", "initViewRechargeRecurringMinBalance", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "selectRechargeType", "initRecurringRecharge", "Lkotlin/Function0;", "initRecurringRechargeBalanceMin", "initRechargeBalanceMin", "setRechargePeriod", "rechargePeriod", "", "setWeekDayInViewModel", "weekDay", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AutomaticRechargeConfigFragment extends BaseFragment {
    private FragmentAutomaticRechargeConfigBinding _binding;
    private AutomaticRechargeRequest automaticRechargeRequest;

    /* renamed from: automaticRechargeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy automaticRechargeViewModel;

    private final AutomaticRechargeViewModel getAutomaticRechargeViewModel() {
        return (AutomaticRechargeViewModel) this.automaticRechargeViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.automaticRechargeRequest = (AutomaticRechargeRequest) requireArguments().get("automaticRechargeRequest");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_automatic_recharge_config, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = (FragmentAutomaticRechargeConfigBinding) inflate;
        this._binding = fragmentAutomaticRechargeConfigBinding;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        return fragmentAutomaticRechargeConfigBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViewModel();
        initView();
        getAutomaticRechargeViewModel().getAutomaticRechargeResource().observe(getViewLifecycleOwner(), new AutomaticRechargeConfigFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AutomaticRechargeResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$onViewCreated$1

            /* compiled from: AutomaticRechargeConfigFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends AutomaticRechargeResponse>> event) {
                invoke2((Event<Resource<AutomaticRechargeResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<AutomaticRechargeResponse>> event) {
                Resource<AutomaticRechargeResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AutomaticRechargeConfigFragment automaticRechargeConfigFragment = AutomaticRechargeConfigFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        automaticRechargeConfigFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        automaticRechargeConfigFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getCode() == 422) {
                            String string = automaticRechargeConfigFragment.getString(R.string.message_config_automatic_recharge_minimum);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            automaticRechargeConfigFragment.showError(string);
                            return;
                        }
                        automaticRechargeConfigFragment.showError(automaticRechargeConfigFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    automaticRechargeConfigFragment.endLoadingBehavior();
                    AutomaticRechargeResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        String message = data.getMessage();
                        if (message == null) {
                            message = automaticRechargeConfigFragment.getString(R.string.message_success_automatic_recharge);
                            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                        }
                        automaticRechargeConfigFragment.showSuccess(message);
                        automaticRechargeConfigFragment.safeNav(AutomaticRechargeConfigFragmentDirections.INSTANCE.actionAutomaticRechargeConfigFragmentToPaymentMethods());
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.loader.setVisibility(8);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.btnContinue.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.btnContinue.setEnabled(true);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding5 = null;
        }
        fragmentAutomaticRechargeConfigBinding5.btnBack.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding6 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding6;
        }
        fragmentAutomaticRechargeConfigBinding2.btnBack.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.btnContinue.setVisibility(4);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.btnContinue.setEnabled(false);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.btnBack.setVisibility(4);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding5 = null;
        }
        fragmentAutomaticRechargeConfigBinding5.btnBack.setEnabled(false);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding6 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding6;
        }
        fragmentAutomaticRechargeConfigBinding2.loader.setVisibility(0);
    }

    private final void initViewModel() {
        String str;
        String cardID;
        if (this.automaticRechargeRequest != null) {
            AutomaticRechargeViewModel automaticRechargeViewModel = getAutomaticRechargeViewModel();
            AutomaticRechargeRequest automaticRechargeRequest = this.automaticRechargeRequest;
            String str2 = "";
            if (automaticRechargeRequest == null || (str = automaticRechargeRequest.getType()) == null) {
                str = "";
            }
            automaticRechargeViewModel.setType(str);
            AutomaticRechargeViewModel automaticRechargeViewModel2 = getAutomaticRechargeViewModel();
            AutomaticRechargeRequest automaticRechargeRequest2 = this.automaticRechargeRequest;
            if (automaticRechargeRequest2 != null && (cardID = automaticRechargeRequest2.getCardID()) != null) {
                str2 = cardID;
            }
            automaticRechargeViewModel2.setCardID(str2);
            return;
        }
        FragmentKt.findNavController(this).popBackStack();
    }

    private final void initView() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.setLifecycleOwner(this);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.setViewModel(getAutomaticRechargeViewModel());
        selectRechargeType(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$initView$1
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
                AutomaticRechargeConfigFragment.this.initViewRechargeRecurring();
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$initView$2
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
                AutomaticRechargeConfigFragment.this.initViewRechargeRecurringMinBalance();
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$initView$3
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
                AutomaticRechargeConfigFragment.this.initViewRechargeMinBalance();
            }
        });
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutomaticRechargeConfigFragment.initView$lambda$1(AutomaticRechargeConfigFragment.this, view);
            }
        });
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding5;
        }
        fragmentAutomaticRechargeConfigBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutomaticRechargeConfigFragment.initView$lambda$2(AutomaticRechargeConfigFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(AutomaticRechargeConfigFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAutomaticRechargeViewModel().automaticRecharge();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(AutomaticRechargeConfigFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initViewRechargeRecurring() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.rechargePeriodInputLayout.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.rechargeWeeklyPeriodInputLayout.setVisibility(8);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.minRechargeInputLayout.setVisibility(8);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding5;
        }
        fragmentAutomaticRechargeConfigBinding2.amountInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initViewRechargeRecurringMinBalance() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.rechargePeriodInputLayout.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.rechargeWeeklyPeriodInputLayout.setVisibility(8);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.minRechargeInputLayout.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding5;
        }
        fragmentAutomaticRechargeConfigBinding2.amountInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initViewRechargeMinBalance() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.rechargePeriodInputLayout.setVisibility(8);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.rechargeWeeklyPeriodInputLayout.setVisibility(8);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.minRechargeInputLayout.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding5;
        }
        fragmentAutomaticRechargeConfigBinding2.amountInputLayout.setVisibility(0);
    }

    private final void selectRechargeType(Function0<Unit> initRecurringRecharge, Function0<Unit> initRecurringRechargeBalanceMin, Function0<Unit> initRechargeBalanceMin) {
        String type = getAutomaticRechargeViewModel().getType();
        int hashCode = type.hashCode();
        if (hashCode != 2080) {
            if (hashCode != 2097) {
                if (hashCode == 2098 && type.equals("AS")) {
                    initRechargeBalanceMin.invoke();
                    return;
                }
            } else if (type.equals("AR")) {
                initRecurringRecharge.invoke();
                return;
            }
        } else if (type.equals("AA")) {
            initRecurringRechargeBalanceMin.invoke();
            return;
        }
        initRecurringRecharge.invoke();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        selectRechargeType(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$onResume$1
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
                AutomaticRechargeConfigFragment.this.initSpinnerPeriod();
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$onResume$2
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
                AutomaticRechargeConfigFragment.this.initSpinnerPeriod();
            }
        }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$onResume$3
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerPeriod() {
        String[] stringArray = getResources().getStringArray(R.array.options_recharges_periods);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, stringArray);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.rechargePeriodAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding3;
        }
        fragmentAutomaticRechargeConfigBinding2.rechargePeriodAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AutomaticRechargeConfigFragment.initSpinnerPeriod$lambda$3(AutomaticRechargeConfigFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerPeriod$lambda$3(AutomaticRechargeConfigFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setRechargePeriod(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    private final void setRechargePeriod(String rechargePeriod) {
        if (Intrinsics.areEqual(rechargePeriod, getString(R.string.spinner_weekly))) {
            getAutomaticRechargeViewModel().setPeriod(ExifInterface.LONGITUDE_WEST);
            initSpinnerWeekly();
        } else if (Intrinsics.areEqual(rechargePeriod, getString(R.string.spinner_monthly))) {
            getAutomaticRechargeViewModel().setPeriod("M");
            initSpinnerMonthly();
        } else {
            getAutomaticRechargeViewModel().setPeriod("");
        }
    }

    private final void initSpinnerWeekly() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.rechargeWeeklyPeriodInputLayout.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.rechargeWeeklyPeriodAutocompleteTextview.setHint(getString(R.string.recharge_preiod_weekly_placeholder));
        String[] stringArray = getResources().getStringArray(R.array.options_recharges_period_weekly);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, stringArray);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.rechargeWeeklyPeriodAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding5 = null;
        }
        fragmentAutomaticRechargeConfigBinding5.rechargeWeeklyPeriodAutocompleteTextview.setText((CharSequence) "", false);
        getAutomaticRechargeViewModel().setWeekDay("");
        getAutomaticRechargeViewModel().setMonthDay(null);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding6 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding6;
        }
        fragmentAutomaticRechargeConfigBinding2.rechargeWeeklyPeriodAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AutomaticRechargeConfigFragment.initSpinnerWeekly$lambda$4(AutomaticRechargeConfigFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerWeekly$lambda$4(AutomaticRechargeConfigFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setWeekDayInViewModel(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    private final void setWeekDayInViewModel(String weekDay) {
        if (Intrinsics.areEqual(weekDay, getString(R.string.spinner_monday))) {
            getAutomaticRechargeViewModel().setWeekDay(HiAnalyticsConstant.KeyAndValue.NUMBER_01);
            return;
        }
        if (Intrinsics.areEqual(weekDay, getString(R.string.spinner_tuesday))) {
            getAutomaticRechargeViewModel().setWeekDay("02");
            return;
        }
        if (Intrinsics.areEqual(weekDay, getString(R.string.spinner_wednesday))) {
            getAutomaticRechargeViewModel().setWeekDay("03");
            return;
        }
        if (Intrinsics.areEqual(weekDay, getString(R.string.spinner_thursday))) {
            getAutomaticRechargeViewModel().setWeekDay("04");
            return;
        }
        if (Intrinsics.areEqual(weekDay, getString(R.string.spinner_friday))) {
            getAutomaticRechargeViewModel().setWeekDay("05");
            return;
        }
        if (Intrinsics.areEqual(weekDay, getString(R.string.spinner_saturday))) {
            getAutomaticRechargeViewModel().setWeekDay("06");
        } else if (Intrinsics.areEqual(weekDay, getString(R.string.spinner_sunday))) {
            getAutomaticRechargeViewModel().setWeekDay("07");
        } else {
            getAutomaticRechargeViewModel().setWeekDay("");
        }
    }

    private final void initSpinnerMonthly() {
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding = this._binding;
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding2 = null;
        if (fragmentAutomaticRechargeConfigBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding = null;
        }
        fragmentAutomaticRechargeConfigBinding.rechargeWeeklyPeriodInputLayout.setVisibility(0);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding3 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding3 = null;
        }
        fragmentAutomaticRechargeConfigBinding3.rechargeWeeklyPeriodAutocompleteTextview.setHint(getString(R.string.recharge_period_monthly_placeholder));
        String[] stringArray = getResources().getStringArray(R.array.options_recharges_period_monthly);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, stringArray);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding4 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding4 = null;
        }
        fragmentAutomaticRechargeConfigBinding4.rechargeWeeklyPeriodAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding5 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeConfigBinding5 = null;
        }
        fragmentAutomaticRechargeConfigBinding5.rechargeWeeklyPeriodAutocompleteTextview.setText((CharSequence) "", false);
        getAutomaticRechargeViewModel().setMonthDay("");
        getAutomaticRechargeViewModel().setWeekDay(null);
        FragmentAutomaticRechargeConfigBinding fragmentAutomaticRechargeConfigBinding6 = this._binding;
        if (fragmentAutomaticRechargeConfigBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeConfigBinding2 = fragmentAutomaticRechargeConfigBinding6;
        }
        fragmentAutomaticRechargeConfigBinding2.rechargeWeeklyPeriodAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AutomaticRechargeConfigFragment.initSpinnerMonthly$lambda$5(AutomaticRechargeConfigFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerMonthly$lambda$5(AutomaticRechargeConfigFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAutomaticRechargeViewModel().setMonthDay(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    public AutomaticRechargeConfigFragment() {
        final AutomaticRechargeConfigFragment automaticRechargeConfigFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$automaticRechargeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AutomaticRechargeConfigFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AutomaticRechargeViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$special$$inlined$viewModels$default$2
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
        this.automaticRechargeViewModel = FragmentViewModelLazyKt.createViewModelLazy(automaticRechargeConfigFragment, Reflection.getOrCreateKotlinClass(AutomaticRechargeViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeConfigFragment$special$$inlined$viewModels$default$4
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
