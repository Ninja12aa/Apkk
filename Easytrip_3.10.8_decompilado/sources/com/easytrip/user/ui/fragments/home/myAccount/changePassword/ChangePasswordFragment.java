package com.easytrip.user.ui.fragments.home.myAccount.changePassword;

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
import com.easytrip.user.cases.changePassword.ChangePasswordFormState;
import com.easytrip.user.cases.changePassword.ChangePasswordViewModel;
import com.easytrip.user.cases.changePassword.ChangePasswordViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.ChangePasswordResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentChangePasswordBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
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

/* compiled from: ChangePasswordFragment.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/changePassword/ChangePasswordFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentChangePasswordBinding;", "changePasswordViewModel", "Lcom/easytrip/user/cases/changePassword/ChangePasswordViewModel;", "getChangePasswordViewModel", "()Lcom/easytrip/user/cases/changePassword/ChangePasswordViewModel;", "changePasswordViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ChangePasswordFragment extends BaseFragment {
    private FragmentChangePasswordBinding _binding;

    /* renamed from: changePasswordViewModel$delegate, reason: from kotlin metadata */
    private final Lazy changePasswordViewModel;

    private final ChangePasswordViewModel getChangePasswordViewModel() {
        return (ChangePasswordViewModel) this.changePasswordViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Actualizar contraseña");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_change_password, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentChangePasswordBinding fragmentChangePasswordBinding = (FragmentChangePasswordBinding) inflate;
        this._binding = fragmentChangePasswordBinding;
        FragmentChangePasswordBinding fragmentChangePasswordBinding2 = null;
        if (fragmentChangePasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding = null;
        }
        fragmentChangePasswordBinding.setLifecycleOwner(this);
        FragmentChangePasswordBinding fragmentChangePasswordBinding3 = this._binding;
        if (fragmentChangePasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding3 = null;
        }
        fragmentChangePasswordBinding3.setViewModel(getChangePasswordViewModel());
        FragmentChangePasswordBinding fragmentChangePasswordBinding4 = this._binding;
        if (fragmentChangePasswordBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentChangePasswordBinding2 = fragmentChangePasswordBinding4;
        }
        return fragmentChangePasswordBinding2.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getChangePasswordViewModel().getChangePasswordForm().observe(getViewLifecycleOwner(), new ChangePasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1<ChangePasswordFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChangePasswordFormState changePasswordFormState) {
                invoke2(changePasswordFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ChangePasswordFormState changePasswordFormState) {
                FragmentChangePasswordBinding fragmentChangePasswordBinding;
                FragmentChangePasswordBinding fragmentChangePasswordBinding2;
                FragmentChangePasswordBinding fragmentChangePasswordBinding3;
                FragmentChangePasswordBinding fragmentChangePasswordBinding4;
                fragmentChangePasswordBinding = ChangePasswordFragment.this._binding;
                FragmentChangePasswordBinding fragmentChangePasswordBinding5 = null;
                if (fragmentChangePasswordBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentChangePasswordBinding = null;
                }
                fragmentChangePasswordBinding.btnContinue.setEnabled(changePasswordFormState.isDataValid());
                if (changePasswordFormState.getCurrentPasswordError() != null) {
                    fragmentChangePasswordBinding4 = ChangePasswordFragment.this._binding;
                    if (fragmentChangePasswordBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentChangePasswordBinding5 = fragmentChangePasswordBinding4;
                    }
                    fragmentChangePasswordBinding5.currentPasswordInput.setError(ChangePasswordFragment.this.getString(changePasswordFormState.getCurrentPasswordError().intValue()));
                    return;
                }
                if (changePasswordFormState.getNewPasswordError() != null) {
                    fragmentChangePasswordBinding3 = ChangePasswordFragment.this._binding;
                    if (fragmentChangePasswordBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentChangePasswordBinding5 = fragmentChangePasswordBinding3;
                    }
                    fragmentChangePasswordBinding5.newPasswordInput.setError(ChangePasswordFragment.this.getString(changePasswordFormState.getNewPasswordError().intValue()));
                    return;
                }
                if (changePasswordFormState.getNewPasswordConfirmationError() != null) {
                    fragmentChangePasswordBinding2 = ChangePasswordFragment.this._binding;
                    if (fragmentChangePasswordBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentChangePasswordBinding5 = fragmentChangePasswordBinding2;
                    }
                    fragmentChangePasswordBinding5.newPasswordConfirmationInput.setError(ChangePasswordFragment.this.getString(changePasswordFormState.getNewPasswordConfirmationError().intValue()));
                }
            }
        }));
        getChangePasswordViewModel().getChangePasswordResource().observe(getViewLifecycleOwner(), new ChangePasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends ChangePasswordResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$onViewCreated$2

            /* compiled from: ChangePasswordFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends ChangePasswordResponse>> event) {
                invoke2((Event<Resource<ChangePasswordResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<ChangePasswordResponse>> event) {
                Resource<ChangePasswordResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ChangePasswordFragment changePasswordFragment = ChangePasswordFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        changePasswordFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        changePasswordFragment.endLoadingBehavior();
                        changePasswordFragment.showError(changePasswordFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    changePasswordFragment.endLoadingBehavior();
                    if (contentIfNotHandled.getData() != null) {
                        String string = changePasswordFragment.getString(R.string.message_update_password_success);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        changePasswordFragment.showSuccess(string);
                        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(changePasswordFragment.requireContext());
                        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                        ParametersBuilder parametersBuilder = new ParametersBuilder();
                        parametersBuilder.param("password_was_changed", "Se actualizó Password");
                        firebaseAnalytics.logEvent("password_was_changed", parametersBuilder.getZza());
                        FragmentKt.findNavController(changePasswordFragment).popBackStack();
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentChangePasswordBinding fragmentChangePasswordBinding = this._binding;
        FragmentChangePasswordBinding fragmentChangePasswordBinding2 = null;
        if (fragmentChangePasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding = null;
        }
        fragmentChangePasswordBinding.loader.setVisibility(8);
        FragmentChangePasswordBinding fragmentChangePasswordBinding3 = this._binding;
        if (fragmentChangePasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding3 = null;
        }
        fragmentChangePasswordBinding3.btnContinue.setVisibility(0);
        FragmentChangePasswordBinding fragmentChangePasswordBinding4 = this._binding;
        if (fragmentChangePasswordBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding4 = null;
        }
        fragmentChangePasswordBinding4.btnContinue.setEnabled(true);
        FragmentChangePasswordBinding fragmentChangePasswordBinding5 = this._binding;
        if (fragmentChangePasswordBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding5 = null;
        }
        fragmentChangePasswordBinding5.btnBack.setVisibility(0);
        FragmentChangePasswordBinding fragmentChangePasswordBinding6 = this._binding;
        if (fragmentChangePasswordBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentChangePasswordBinding2 = fragmentChangePasswordBinding6;
        }
        fragmentChangePasswordBinding2.btnBack.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentChangePasswordBinding fragmentChangePasswordBinding = this._binding;
        FragmentChangePasswordBinding fragmentChangePasswordBinding2 = null;
        if (fragmentChangePasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding = null;
        }
        fragmentChangePasswordBinding.btnContinue.setVisibility(4);
        FragmentChangePasswordBinding fragmentChangePasswordBinding3 = this._binding;
        if (fragmentChangePasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding3 = null;
        }
        fragmentChangePasswordBinding3.btnContinue.setEnabled(false);
        FragmentChangePasswordBinding fragmentChangePasswordBinding4 = this._binding;
        if (fragmentChangePasswordBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding4 = null;
        }
        fragmentChangePasswordBinding4.btnBack.setVisibility(4);
        FragmentChangePasswordBinding fragmentChangePasswordBinding5 = this._binding;
        if (fragmentChangePasswordBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding5 = null;
        }
        fragmentChangePasswordBinding5.btnBack.setEnabled(false);
        FragmentChangePasswordBinding fragmentChangePasswordBinding6 = this._binding;
        if (fragmentChangePasswordBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentChangePasswordBinding2 = fragmentChangePasswordBinding6;
        }
        fragmentChangePasswordBinding2.loader.setVisibility(0);
    }

    private final void initView() {
        FragmentChangePasswordBinding fragmentChangePasswordBinding = this._binding;
        FragmentChangePasswordBinding fragmentChangePasswordBinding2 = null;
        if (fragmentChangePasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentChangePasswordBinding = null;
        }
        fragmentChangePasswordBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangePasswordFragment.initView$lambda$1(ChangePasswordFragment.this, view);
            }
        });
        FragmentChangePasswordBinding fragmentChangePasswordBinding3 = this._binding;
        if (fragmentChangePasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentChangePasswordBinding2 = fragmentChangePasswordBinding3;
        }
        fragmentChangePasswordBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangePasswordFragment.initView$lambda$2(ChangePasswordFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(ChangePasswordFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getChangePasswordViewModel().changePassword();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(ChangePasswordFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    public ChangePasswordFragment() {
        final ChangePasswordFragment changePasswordFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$changePasswordViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ChangePasswordFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new ChangePasswordViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$special$$inlined$viewModels$default$2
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
        this.changePasswordViewModel = FragmentViewModelLazyKt.createViewModelLazy(changePasswordFragment, Reflection.getOrCreateKotlinClass(ChangePasswordViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.changePassword.ChangePasswordFragment$special$$inlined$viewModels$default$4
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
