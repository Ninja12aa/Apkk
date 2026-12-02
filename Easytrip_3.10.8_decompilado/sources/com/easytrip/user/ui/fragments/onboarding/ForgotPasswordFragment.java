package com.easytrip.user.ui.fragments.onboarding;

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
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.easytrip.user.R;
import com.easytrip.user.cases.resetPassword.ResetPasswordFormState;
import com.easytrip.user.cases.resetPassword.ResetPasswordViewModel;
import com.easytrip.user.cases.resetPassword.ResetPasswordViewModelFactory;
import com.easytrip.user.core.models.ResetPasswordResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentForgotPasswordBinding;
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

/* compiled from: ForgotPasswordFragment.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001a\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/ui/fragments/onboarding/ForgotPasswordFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentForgotPasswordBinding;", "resetPasswordViewModel", "Lcom/easytrip/user/cases/resetPassword/ResetPasswordViewModel;", "getResetPasswordViewModel", "()Lcom/easytrip/user/cases/resetPassword/ResetPasswordViewModel;", "resetPasswordViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "reSizeImageView", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ForgotPasswordFragment extends BaseFragment {
    private FragmentForgotPasswordBinding _binding;

    /* renamed from: resetPasswordViewModel$delegate, reason: from kotlin metadata */
    private final Lazy resetPasswordViewModel;

    public ForgotPasswordFragment() {
        final ForgotPasswordFragment forgotPasswordFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$resetPasswordViewModel$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new ResetPasswordViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$special$$inlined$viewModels$default$2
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
        this.resetPasswordViewModel = FragmentViewModelLazyKt.createViewModelLazy(forgotPasswordFragment, Reflection.getOrCreateKotlinClass(ResetPasswordViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$special$$inlined$viewModels$default$4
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
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        } : function0);
    }

    private final ResetPasswordViewModel getResetPasswordViewModel() {
        return (ResetPasswordViewModel) this.resetPasswordViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Onboarding");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_forgot_password, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding = (FragmentForgotPasswordBinding) inflate;
        this._binding = fragmentForgotPasswordBinding;
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding2 = null;
        if (fragmentForgotPasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentForgotPasswordBinding = null;
        }
        fragmentForgotPasswordBinding.setLifecycleOwner(this);
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding3 = this._binding;
        if (fragmentForgotPasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentForgotPasswordBinding3 = null;
        }
        fragmentForgotPasswordBinding3.setViewModel(getResetPasswordViewModel());
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding4 = this._binding;
        if (fragmentForgotPasswordBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentForgotPasswordBinding2 = fragmentForgotPasswordBinding4;
        }
        View root = fragmentForgotPasswordBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getResetPasswordViewModel().getResetPasswordForm().observe(getViewLifecycleOwner(), new ForgotPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1<ResetPasswordFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResetPasswordFormState resetPasswordFormState) {
                invoke2(resetPasswordFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ResetPasswordFormState resetPasswordFormState) {
                FragmentForgotPasswordBinding fragmentForgotPasswordBinding;
                FragmentForgotPasswordBinding fragmentForgotPasswordBinding2;
                fragmentForgotPasswordBinding = ForgotPasswordFragment.this._binding;
                FragmentForgotPasswordBinding fragmentForgotPasswordBinding3 = null;
                if (fragmentForgotPasswordBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentForgotPasswordBinding = null;
                }
                fragmentForgotPasswordBinding.btnContinue.setEnabled(resetPasswordFormState.isDataValid());
                if (resetPasswordFormState.getEmailError() != null) {
                    fragmentForgotPasswordBinding2 = ForgotPasswordFragment.this._binding;
                    if (fragmentForgotPasswordBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentForgotPasswordBinding3 = fragmentForgotPasswordBinding2;
                    }
                    fragmentForgotPasswordBinding3.accountInput.setError(ForgotPasswordFragment.this.getString(resetPasswordFormState.getEmailError().intValue()));
                }
            }
        }));
        getResetPasswordViewModel().getResetPasswordResource().observe(getViewLifecycleOwner(), new ForgotPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends ResetPasswordResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$onViewCreated$2

            /* compiled from: ForgotPasswordFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends ResetPasswordResponse>> event) {
                invoke2((Event<Resource<ResetPasswordResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<ResetPasswordResponse>> event) {
                Resource<ResetPasswordResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ForgotPasswordFragment forgotPasswordFragment = ForgotPasswordFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        forgotPasswordFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        forgotPasswordFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getData() != null) {
                            String string = forgotPasswordFragment.getString(R.string.message_forgot_password);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            forgotPasswordFragment.showSuccess(string);
                            FragmentKt.findNavController(forgotPasswordFragment).popBackStack();
                            return;
                        }
                        return;
                    }
                    forgotPasswordFragment.endLoadingBehavior();
                    String msg = contentIfNotHandled.getMsg();
                    if (msg == null || msg.length() == 0) {
                        String string2 = forgotPasswordFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        forgotPasswordFragment.showError(string2);
                        return;
                    }
                    forgotPasswordFragment.showError(contentIfNotHandled.getMsg());
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding = this._binding;
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding2 = null;
        if (fragmentForgotPasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentForgotPasswordBinding = null;
        }
        fragmentForgotPasswordBinding.loader.setVisibility(8);
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding3 = this._binding;
        if (fragmentForgotPasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentForgotPasswordBinding3 = null;
        }
        fragmentForgotPasswordBinding3.btnContinue.setEnabled(true);
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding4 = this._binding;
        if (fragmentForgotPasswordBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentForgotPasswordBinding2 = fragmentForgotPasswordBinding4;
        }
        fragmentForgotPasswordBinding2.btnContinue.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding = this._binding;
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding2 = null;
        if (fragmentForgotPasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentForgotPasswordBinding = null;
        }
        fragmentForgotPasswordBinding.btnContinue.setEnabled(false);
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding3 = this._binding;
        if (fragmentForgotPasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentForgotPasswordBinding3 = null;
        }
        fragmentForgotPasswordBinding3.btnContinue.setVisibility(4);
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding4 = this._binding;
        if (fragmentForgotPasswordBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentForgotPasswordBinding2 = fragmentForgotPasswordBinding4;
        }
        fragmentForgotPasswordBinding2.loader.setVisibility(0);
    }

    private final void initView() {
        reSizeImageView();
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding = this._binding;
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding2 = null;
        if (fragmentForgotPasswordBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentForgotPasswordBinding = null;
        }
        fragmentForgotPasswordBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPasswordFragment.initView$lambda$1(ForgotPasswordFragment.this, view);
            }
        });
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding3 = this._binding;
        if (fragmentForgotPasswordBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentForgotPasswordBinding2 = fragmentForgotPasswordBinding3;
        }
        fragmentForgotPasswordBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.ForgotPasswordFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPasswordFragment.initView$lambda$2(ForgotPasswordFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(ForgotPasswordFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getResetPasswordViewModel().resetPassword();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(ForgotPasswordFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    private final void reSizeImageView() {
        FragmentForgotPasswordBinding fragmentForgotPasswordBinding = null;
        try {
            RequestBuilder error = Glide.with(this).asBitmap().load(Integer.valueOf(R.drawable.header_login)).dontAnimate().override(562, 210).error(R.drawable.ic_image_info);
            FragmentForgotPasswordBinding fragmentForgotPasswordBinding2 = this._binding;
            if (fragmentForgotPasswordBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentForgotPasswordBinding2 = null;
            }
            error.into(fragmentForgotPasswordBinding2.imgHeader);
        } catch (Exception unused) {
            RequestBuilder dontAnimate = Glide.with(this).load(Integer.valueOf(R.drawable.ic_image_info)).dontAnimate();
            FragmentForgotPasswordBinding fragmentForgotPasswordBinding3 = this._binding;
            if (fragmentForgotPasswordBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentForgotPasswordBinding = fragmentForgotPasswordBinding3;
            }
            dontAnimate.into(fragmentForgotPasswordBinding.imgHeader);
        }
    }
}
