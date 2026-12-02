package com.easytrip.user.ui.fragments.onboarding;

import android.content.Intent;
import android.net.Uri;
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
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.easytrip.user.R;
import com.easytrip.user.cases.register.RegisterFormState;
import com.easytrip.user.cases.register.RegisterViewModel;
import com.easytrip.user.cases.register.RegisterViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.models.RegisterResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentRegisterBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner;
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions;
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: RegisterFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J$\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/easytrip/user/ui/fragments/onboarding/RegisterFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentRegisterBinding;", "registerViewModel", "Lcom/easytrip/user/cases/register/RegisterViewModel;", "getRegisterViewModel", "()Lcom/easytrip/user/cases/register/RegisterViewModel;", "registerViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "reSizeImageView", "startCameraGoogle", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RegisterFragment extends BaseFragment implements View.OnClickListener {
    private FragmentRegisterBinding _binding;

    /* renamed from: registerViewModel$delegate, reason: from kotlin metadata */
    private final Lazy registerViewModel;

    public RegisterFragment() {
        final RegisterFragment registerFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$registerViewModel$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new RegisterViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$special$$inlined$viewModels$default$2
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
        this.registerViewModel = FragmentViewModelLazyKt.createViewModelLazy(registerFragment, Reflection.getOrCreateKotlinClass(RegisterViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$special$$inlined$viewModels$default$4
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
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$special$$inlined$viewModels$default$5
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

    private final RegisterViewModel getRegisterViewModel() {
        return (RegisterViewModel) this.registerViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Register");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_register, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentRegisterBinding fragmentRegisterBinding = (FragmentRegisterBinding) inflate;
        this._binding = fragmentRegisterBinding;
        FragmentRegisterBinding fragmentRegisterBinding2 = null;
        if (fragmentRegisterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding = null;
        }
        fragmentRegisterBinding.setLifecycleOwner(this);
        FragmentRegisterBinding fragmentRegisterBinding3 = this._binding;
        if (fragmentRegisterBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding3 = null;
        }
        fragmentRegisterBinding3.setViewModel(getRegisterViewModel());
        FragmentRegisterBinding fragmentRegisterBinding4 = this._binding;
        if (fragmentRegisterBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterBinding2 = fragmentRegisterBinding4;
        }
        View root = fragmentRegisterBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getRegisterViewModel().getRegisterForm().observe(getViewLifecycleOwner(), new RegisterFragment$sam$androidx_lifecycle_Observer$0(new Function1<RegisterFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RegisterFormState registerFormState) {
                invoke2(registerFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RegisterFormState registerFormState) {
                FragmentRegisterBinding fragmentRegisterBinding;
                FragmentRegisterBinding fragmentRegisterBinding2;
                FragmentRegisterBinding fragmentRegisterBinding3;
                FragmentRegisterBinding fragmentRegisterBinding4;
                FragmentRegisterBinding fragmentRegisterBinding5;
                fragmentRegisterBinding = RegisterFragment.this._binding;
                FragmentRegisterBinding fragmentRegisterBinding6 = null;
                if (fragmentRegisterBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentRegisterBinding = null;
                }
                fragmentRegisterBinding.btnContinue.setEnabled(registerFormState.isDataValid());
                if (registerFormState.getEmailError() != null) {
                    fragmentRegisterBinding5 = RegisterFragment.this._binding;
                    if (fragmentRegisterBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentRegisterBinding6 = fragmentRegisterBinding5;
                    }
                    fragmentRegisterBinding6.accountInput.setError(RegisterFragment.this.getString(registerFormState.getEmailError().intValue()));
                    return;
                }
                if (registerFormState.getPhoneError() != null) {
                    fragmentRegisterBinding4 = RegisterFragment.this._binding;
                    if (fragmentRegisterBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentRegisterBinding6 = fragmentRegisterBinding4;
                    }
                    fragmentRegisterBinding6.telInput.setError(RegisterFragment.this.getString(registerFormState.getPhoneError().intValue()));
                    return;
                }
                if (registerFormState.getPasswordError() != null) {
                    fragmentRegisterBinding3 = RegisterFragment.this._binding;
                    if (fragmentRegisterBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentRegisterBinding6 = fragmentRegisterBinding3;
                    }
                    fragmentRegisterBinding6.passwordInput.setError(RegisterFragment.this.getString(registerFormState.getPasswordError().intValue()));
                    return;
                }
                if (registerFormState.getPasswordConfirmationError() != null) {
                    fragmentRegisterBinding2 = RegisterFragment.this._binding;
                    if (fragmentRegisterBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentRegisterBinding6 = fragmentRegisterBinding2;
                    }
                    fragmentRegisterBinding6.passwordConfirmInput.setError(RegisterFragment.this.getString(registerFormState.getPasswordConfirmationError().intValue()));
                }
            }
        }));
        getRegisterViewModel().getRegisterResource().observe(getViewLifecycleOwner(), new RegisterFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RegisterResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$onViewCreated$2

            /* compiled from: RegisterFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RegisterResponse>> event) {
                invoke2((Event<Resource<RegisterResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RegisterResponse>> event) {
                Resource<RegisterResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    final RegisterFragment registerFragment = RegisterFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        registerFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        registerFragment.endLoadingBehavior();
                        String msg = contentIfNotHandled.getMsg();
                        if (msg == null || msg.length() == 0) {
                            String string = registerFragment.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            registerFragment.showError(string);
                            return;
                        }
                        registerFragment.showError(contentIfNotHandled.getMsg());
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    registerFragment.endLoadingBehavior();
                    if (contentIfNotHandled.getData() != null) {
                        String string2 = registerFragment.getString(R.string.alert_easytrip_register_success_title);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = registerFragment.getString(R.string.alert_easytrip_register_success_message);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        registerFragment.showConfirmTitleDialogOneAction(string2, string3, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$onViewCreated$2$1$1$1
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
                                RegisterFragment.this.safeNav(RegisterFragmentDirections.INSTANCE.actionRegisterFragmentToLoginFragment());
                                FirebaseAnalytics.getInstance(RegisterFragment.this.requireContext()).logEvent(FirebaseAnalytics.Event.SIGN_UP, null);
                            }
                        });
                    }
                }
            }
        }));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentRegisterBinding fragmentRegisterBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentRegisterBinding fragmentRegisterBinding2 = this._binding;
        if (fragmentRegisterBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterBinding = fragmentRegisterBinding2;
        }
        int id = fragmentRegisterBinding.ivCaptureBarCode.getId();
        if (valueOf != null && valueOf.intValue() == id) {
            startCameraGoogle();
        }
    }

    private final void startCameraGoogle() {
        GmsBarcodeScannerOptions build = new GmsBarcodeScannerOptions.Builder().setBarcodeFormats(1, new int[0]).enableAutoZoom().build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        GmsBarcodeScanner client = GmsBarcodeScanning.getClient(requireContext(), build);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        Task<Barcode> startScan = client.startScan();
        final Function1<Barcode, Unit> function1 = new Function1<Barcode, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$startCameraGoogle$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Barcode barcode) {
                invoke2(barcode);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Barcode barcode) {
                FragmentRegisterBinding fragmentRegisterBinding;
                fragmentRegisterBinding = RegisterFragment.this._binding;
                if (fragmentRegisterBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentRegisterBinding = null;
                }
                fragmentRegisterBinding.tagInput.setText(barcode.getDisplayValue());
            }
        };
        startScan.addOnSuccessListener(new OnSuccessListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                RegisterFragment.startCameraGoogle$lambda$1(Function1.this, obj);
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                RegisterFragment.startCameraGoogle$lambda$2(RegisterFragment.this);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                RegisterFragment.startCameraGoogle$lambda$3(RegisterFragment.this, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$2(RegisterFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.message_error_bar_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showError(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$3(RegisterFragment this$0, Exception e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e, "e");
        String string = this$0.getString(R.string.message_error_bar_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showError(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentRegisterBinding fragmentRegisterBinding = this._binding;
        FragmentRegisterBinding fragmentRegisterBinding2 = null;
        if (fragmentRegisterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding = null;
        }
        fragmentRegisterBinding.loader.setVisibility(8);
        FragmentRegisterBinding fragmentRegisterBinding3 = this._binding;
        if (fragmentRegisterBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding3 = null;
        }
        fragmentRegisterBinding3.btnContinue.setEnabled(true);
        FragmentRegisterBinding fragmentRegisterBinding4 = this._binding;
        if (fragmentRegisterBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterBinding2 = fragmentRegisterBinding4;
        }
        fragmentRegisterBinding2.btnContinue.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentRegisterBinding fragmentRegisterBinding = this._binding;
        FragmentRegisterBinding fragmentRegisterBinding2 = null;
        if (fragmentRegisterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding = null;
        }
        fragmentRegisterBinding.btnContinue.setEnabled(false);
        FragmentRegisterBinding fragmentRegisterBinding3 = this._binding;
        if (fragmentRegisterBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding3 = null;
        }
        fragmentRegisterBinding3.btnContinue.setVisibility(4);
        FragmentRegisterBinding fragmentRegisterBinding4 = this._binding;
        if (fragmentRegisterBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterBinding2 = fragmentRegisterBinding4;
        }
        fragmentRegisterBinding2.loader.setVisibility(0);
    }

    private final void initView() {
        reSizeImageView();
        FragmentRegisterBinding fragmentRegisterBinding = this._binding;
        FragmentRegisterBinding fragmentRegisterBinding2 = null;
        if (fragmentRegisterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding = null;
        }
        fragmentRegisterBinding.ivCaptureBarCode.setOnClickListener(this);
        FragmentRegisterBinding fragmentRegisterBinding3 = this._binding;
        if (fragmentRegisterBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding3 = null;
        }
        fragmentRegisterBinding3.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterFragment.initView$lambda$4(RegisterFragment.this, view);
            }
        });
        FragmentRegisterBinding fragmentRegisterBinding4 = this._binding;
        if (fragmentRegisterBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding4 = null;
        }
        fragmentRegisterBinding4.helpTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterFragment.initView$lambda$5(RegisterFragment.this, view);
            }
        });
        FragmentRegisterBinding fragmentRegisterBinding5 = this._binding;
        if (fragmentRegisterBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding5 = null;
        }
        fragmentRegisterBinding5.acceptTermsConditionLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterFragment.initView$lambda$6(RegisterFragment.this, view);
            }
        });
        FragmentRegisterBinding fragmentRegisterBinding6 = this._binding;
        if (fragmentRegisterBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterBinding2 = fragmentRegisterBinding6;
        }
        fragmentRegisterBinding2.acceptPrivacyLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterFragment.initView$lambda$7(RegisterFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(RegisterFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RegisterViewModel registerViewModel = this$0.getRegisterViewModel();
        FragmentRegisterBinding fragmentRegisterBinding = this$0._binding;
        if (fragmentRegisterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterBinding = null;
        }
        registerViewModel.setAccept(fragmentRegisterBinding.switchTermsConditions.isChecked());
        this$0.getRegisterViewModel().register();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(RegisterFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTagNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(RegisterFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Constants.TERMS_URL)));
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(RegisterFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://easytrip.com.mx/privacy")));
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    private final void reSizeImageView() {
        FragmentRegisterBinding fragmentRegisterBinding = null;
        try {
            RequestBuilder error = Glide.with(this).asBitmap().load(Integer.valueOf(R.drawable.header_login)).dontAnimate().override(562, 210).error(R.drawable.ic_image_info);
            FragmentRegisterBinding fragmentRegisterBinding2 = this._binding;
            if (fragmentRegisterBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentRegisterBinding2 = null;
            }
            error.into(fragmentRegisterBinding2.imgHeader);
        } catch (Exception unused) {
            RequestBuilder dontAnimate = Glide.with(this).load(Integer.valueOf(R.drawable.ic_image_info)).dontAnimate();
            FragmentRegisterBinding fragmentRegisterBinding3 = this._binding;
            if (fragmentRegisterBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentRegisterBinding = fragmentRegisterBinding3;
            }
            dontAnimate.into(fragmentRegisterBinding.imgHeader);
        }
    }
}
