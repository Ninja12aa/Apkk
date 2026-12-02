package com.easytrip.user.ui.fragments.home;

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
import com.easytrip.user.cases.activeInitialBalance.ActiveInitialBalanceFormState;
import com.easytrip.user.cases.activeInitialBalance.ActiveInitialBalanceViewModel;
import com.easytrip.user.cases.activeInitialBalance.ActiveInitialBalanceViewModelFactory;
import com.easytrip.user.core.models.activeInitialBalance.ActiveInitialBalanceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentActiveInitialBalanceBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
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

/* compiled from: ActiveInitialBalanceFragment.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/ActiveInitialBalanceFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentActiveInitialBalanceBinding;", "viewModelActiveInitialBalance", "Lcom/easytrip/user/cases/activeInitialBalance/ActiveInitialBalanceViewModel;", "getViewModelActiveInitialBalance", "()Lcom/easytrip/user/cases/activeInitialBalance/ActiveInitialBalanceViewModel;", "viewModelActiveInitialBalance$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ActiveInitialBalanceFragment extends BaseFragment {
    private FragmentActiveInitialBalanceBinding _binding;

    /* renamed from: viewModelActiveInitialBalance$delegate, reason: from kotlin metadata */
    private final Lazy viewModelActiveInitialBalance;

    private final ActiveInitialBalanceViewModel getViewModelActiveInitialBalance() {
        return (ActiveInitialBalanceViewModel) this.viewModelActiveInitialBalance.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_active_initial_balance, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding = (FragmentActiveInitialBalanceBinding) inflate;
        this._binding = fragmentActiveInitialBalanceBinding;
        if (fragmentActiveInitialBalanceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding = null;
        }
        View root = fragmentActiveInitialBalanceBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getViewModelActiveInitialBalance().getActiveBalanceForm().observe(getViewLifecycleOwner(), new ActiveInitialBalanceFragment$sam$androidx_lifecycle_Observer$0(new Function1<ActiveInitialBalanceFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActiveInitialBalanceFormState activeInitialBalanceFormState) {
                invoke2(activeInitialBalanceFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ActiveInitialBalanceFormState activeInitialBalanceFormState) {
                FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding;
                FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding2;
                FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding3;
                fragmentActiveInitialBalanceBinding = ActiveInitialBalanceFragment.this._binding;
                FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding4 = null;
                if (fragmentActiveInitialBalanceBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentActiveInitialBalanceBinding = null;
                }
                fragmentActiveInitialBalanceBinding.btnContinue.setEnabled(activeInitialBalanceFormState.isDataValid());
                if (activeInitialBalanceFormState.getShopifyEmailError() != null) {
                    fragmentActiveInitialBalanceBinding3 = ActiveInitialBalanceFragment.this._binding;
                    if (fragmentActiveInitialBalanceBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentActiveInitialBalanceBinding4 = fragmentActiveInitialBalanceBinding3;
                    }
                    fragmentActiveInitialBalanceBinding4.accountInput.setError(ActiveInitialBalanceFragment.this.getString(activeInitialBalanceFormState.getShopifyEmailError().intValue()));
                    return;
                }
                if (activeInitialBalanceFormState.getShopifyOrderError() != null) {
                    fragmentActiveInitialBalanceBinding2 = ActiveInitialBalanceFragment.this._binding;
                    if (fragmentActiveInitialBalanceBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentActiveInitialBalanceBinding4 = fragmentActiveInitialBalanceBinding2;
                    }
                    fragmentActiveInitialBalanceBinding4.orderNumberInput.setError(ActiveInitialBalanceFragment.this.getString(activeInitialBalanceFormState.getShopifyOrderError().intValue()));
                }
            }
        }));
        getViewModelActiveInitialBalance().getActiveBalanceResource().observe(getViewLifecycleOwner(), new ActiveInitialBalanceFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends ActiveInitialBalanceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$onViewCreated$2

            /* compiled from: ActiveInitialBalanceFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends ActiveInitialBalanceResponse>> event) {
                invoke2((Event<Resource<ActiveInitialBalanceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<ActiveInitialBalanceResponse>> event) {
                Resource<ActiveInitialBalanceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ActiveInitialBalanceFragment activeInitialBalanceFragment = ActiveInitialBalanceFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        activeInitialBalanceFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        activeInitialBalanceFragment.endLoadingBehavior();
                        activeInitialBalanceFragment.showError(activeInitialBalanceFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        activeInitialBalanceFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getData() != null) {
                            String string = activeInitialBalanceFragment.getString(R.string.message_balance_actived_success);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            activeInitialBalanceFragment.showSuccess(string);
                            FragmentKt.findNavController(activeInitialBalanceFragment).popBackStack();
                        }
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding = this._binding;
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding2 = null;
        if (fragmentActiveInitialBalanceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding = null;
        }
        fragmentActiveInitialBalanceBinding.loader.setVisibility(8);
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding3 = this._binding;
        if (fragmentActiveInitialBalanceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding3 = null;
        }
        fragmentActiveInitialBalanceBinding3.btnContinue.setEnabled(true);
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding4 = this._binding;
        if (fragmentActiveInitialBalanceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveInitialBalanceBinding2 = fragmentActiveInitialBalanceBinding4;
        }
        fragmentActiveInitialBalanceBinding2.btnContinue.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding = this._binding;
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding2 = null;
        if (fragmentActiveInitialBalanceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding = null;
        }
        fragmentActiveInitialBalanceBinding.btnContinue.setEnabled(false);
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding3 = this._binding;
        if (fragmentActiveInitialBalanceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding3 = null;
        }
        fragmentActiveInitialBalanceBinding3.btnContinue.setVisibility(4);
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding4 = this._binding;
        if (fragmentActiveInitialBalanceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveInitialBalanceBinding2 = fragmentActiveInitialBalanceBinding4;
        }
        fragmentActiveInitialBalanceBinding2.loader.setVisibility(0);
    }

    private final void initView() {
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding = this._binding;
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding2 = null;
        if (fragmentActiveInitialBalanceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding = null;
        }
        fragmentActiveInitialBalanceBinding.setLifecycleOwner(this);
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding3 = this._binding;
        if (fragmentActiveInitialBalanceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding3 = null;
        }
        fragmentActiveInitialBalanceBinding3.setViewModel(getViewModelActiveInitialBalance());
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding4 = this._binding;
        if (fragmentActiveInitialBalanceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentActiveInitialBalanceBinding4 = null;
        }
        fragmentActiveInitialBalanceBinding4.tooltipOrderNumber.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActiveInitialBalanceFragment.initView$lambda$0(ActiveInitialBalanceFragment.this, view);
            }
        });
        FragmentActiveInitialBalanceBinding fragmentActiveInitialBalanceBinding5 = this._binding;
        if (fragmentActiveInitialBalanceBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentActiveInitialBalanceBinding2 = fragmentActiveInitialBalanceBinding5;
        }
        fragmentActiveInitialBalanceBinding2.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActiveInitialBalanceFragment.initView$lambda$1(ActiveInitialBalanceFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(ActiveInitialBalanceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTooltipOrderNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(ActiveInitialBalanceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getViewModelActiveInitialBalance().activeBalance();
    }

    public ActiveInitialBalanceFragment() {
        final ActiveInitialBalanceFragment activeInitialBalanceFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$viewModelActiveInitialBalance$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ActiveInitialBalanceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new ActiveInitialBalanceViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$special$$inlined$viewModels$default$2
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
        this.viewModelActiveInitialBalance = FragmentViewModelLazyKt.createViewModelLazy(activeInitialBalanceFragment, Reflection.getOrCreateKotlinClass(ActiveInitialBalanceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.ActiveInitialBalanceFragment$special$$inlined$viewModels$default$4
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
