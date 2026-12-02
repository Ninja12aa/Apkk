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
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.easytrip.user.R;
import com.easytrip.user.cases.registerfacebook.RegisterFacebookFormState;
import com.easytrip.user.cases.registerfacebook.RegisterFacebookViewModel;
import com.easytrip.user.cases.registerfacebook.RegisterFacebookViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.models.RegisterResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentRegisterSocialBinding;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: RegisterSocialFragment.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\u0012\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J$\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001d\u001a\u00020\rH\u0002J\b\u0010\u001e\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/easytrip/user/ui/fragments/onboarding/RegisterSocialFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentRegisterSocialBinding;", "registerFacebookViewModel", "Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookViewModel;", "getRegisterFacebookViewModel", "()Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookViewModel;", "registerFacebookViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initView", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "reSizeImageView", "startCameraGoogle", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RegisterSocialFragment extends BaseFragment implements View.OnClickListener {
    private FragmentRegisterSocialBinding _binding;

    /* renamed from: registerFacebookViewModel$delegate, reason: from kotlin metadata */
    private final Lazy registerFacebookViewModel;

    public RegisterSocialFragment() {
        final RegisterSocialFragment registerSocialFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$registerFacebookViewModel$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new RegisterFacebookViewModelFactory();
            }
        };
        final Function0 function02 = null;
        this.registerFacebookViewModel = FragmentViewModelLazyKt.createViewModelLazy(registerSocialFragment, Reflection.getOrCreateKotlinClass(RegisterFacebookViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function03 = Function0.this;
                return (function03 == null || (creationExtras = (CreationExtras) function03.invoke()) == null) ? registerSocialFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, function0 == null ? new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            }
        } : function0);
    }

    private final RegisterFacebookViewModel getRegisterFacebookViewModel() {
        return (RegisterFacebookViewModel) this.registerFacebookViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Register Social");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_register_social, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding = (FragmentRegisterSocialBinding) inflate;
        this._binding = fragmentRegisterSocialBinding;
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding2 = null;
        if (fragmentRegisterSocialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding = null;
        }
        fragmentRegisterSocialBinding.setLifecycleOwner(this);
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding3 = this._binding;
        if (fragmentRegisterSocialBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding3 = null;
        }
        fragmentRegisterSocialBinding3.setViewModel(getRegisterFacebookViewModel());
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding4 = this._binding;
        if (fragmentRegisterSocialBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterSocialBinding2 = fragmentRegisterSocialBinding4;
        }
        View root = fragmentRegisterSocialBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getRegisterFacebookViewModel().getRegisterFacebookForm().observe(getViewLifecycleOwner(), new RegisterSocialFragment$sam$androidx_lifecycle_Observer$0(new Function1<RegisterFacebookFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RegisterFacebookFormState registerFacebookFormState) {
                invoke2(registerFacebookFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RegisterFacebookFormState registerFacebookFormState) {
                FragmentRegisterSocialBinding fragmentRegisterSocialBinding;
                FragmentRegisterSocialBinding fragmentRegisterSocialBinding2;
                FragmentRegisterSocialBinding fragmentRegisterSocialBinding3;
                fragmentRegisterSocialBinding = RegisterSocialFragment.this._binding;
                FragmentRegisterSocialBinding fragmentRegisterSocialBinding4 = null;
                if (fragmentRegisterSocialBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentRegisterSocialBinding = null;
                }
                fragmentRegisterSocialBinding.btnContinue.setEnabled(registerFacebookFormState.isDataValid());
                if (registerFacebookFormState.getEmailError() != null) {
                    fragmentRegisterSocialBinding3 = RegisterSocialFragment.this._binding;
                    if (fragmentRegisterSocialBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentRegisterSocialBinding4 = fragmentRegisterSocialBinding3;
                    }
                    fragmentRegisterSocialBinding4.accountInput.setError(RegisterSocialFragment.this.getString(registerFacebookFormState.getEmailError().intValue()));
                    return;
                }
                if (registerFacebookFormState.getPhoneError() != null) {
                    fragmentRegisterSocialBinding2 = RegisterSocialFragment.this._binding;
                    if (fragmentRegisterSocialBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentRegisterSocialBinding4 = fragmentRegisterSocialBinding2;
                    }
                    fragmentRegisterSocialBinding4.telInput.setError(RegisterSocialFragment.this.getString(registerFacebookFormState.getPhoneError().intValue()));
                }
            }
        }));
        getRegisterFacebookViewModel().getRegisterFacebookResource().observe(getViewLifecycleOwner(), new RegisterSocialFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RegisterResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$onViewCreated$2

            /* compiled from: RegisterSocialFragment.kt */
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
                    final RegisterSocialFragment registerSocialFragment = RegisterSocialFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        registerSocialFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        registerSocialFragment.endLoadingBehavior();
                        String msg = contentIfNotHandled.getMsg();
                        if (msg == null || msg.length() == 0) {
                            String string = registerSocialFragment.getString(R.string.error_request);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            registerSocialFragment.showError(string);
                            return;
                        }
                        registerSocialFragment.showError(contentIfNotHandled.getMsg());
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    registerSocialFragment.endLoadingBehavior();
                    if (contentIfNotHandled.getData() != null) {
                        String string2 = registerSocialFragment.getString(R.string.alert_easytrip_register_success_title);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = registerSocialFragment.getString(R.string.alert_easytrip_register_success_message);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        registerSocialFragment.showConfirmTitleDialogOneAction(string2, string3, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$onViewCreated$2$1$1$1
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
                                RegisterSocialFragment.this.safeNav(RegisterSocialFragmentDirections.INSTANCE.actionRegisterSocialFragmentToLoginFragment());
                                FirebaseAnalytics.getInstance(RegisterSocialFragment.this.requireContext()).logEvent(FirebaseAnalytics.Event.SIGN_UP, null);
                            }
                        });
                    }
                }
            }
        }));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding = null;
        Integer valueOf = p0 != null ? Integer.valueOf(p0.getId()) : null;
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding2 = this._binding;
        if (fragmentRegisterSocialBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterSocialBinding = fragmentRegisterSocialBinding2;
        }
        int id = fragmentRegisterSocialBinding.ivCaptureBarCode.getId();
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
        final Function1<Barcode, Unit> function1 = new Function1<Barcode, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$startCameraGoogle$1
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
                FragmentRegisterSocialBinding fragmentRegisterSocialBinding;
                fragmentRegisterSocialBinding = RegisterSocialFragment.this._binding;
                if (fragmentRegisterSocialBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentRegisterSocialBinding = null;
                }
                fragmentRegisterSocialBinding.tagInput.setText(barcode.getDisplayValue());
            }
        };
        startScan.addOnSuccessListener(new OnSuccessListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                RegisterSocialFragment.startCameraGoogle$lambda$1(Function1.this, obj);
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                RegisterSocialFragment.startCameraGoogle$lambda$2(RegisterSocialFragment.this);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$$ExternalSyntheticLambda6
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                RegisterSocialFragment.startCameraGoogle$lambda$3(RegisterSocialFragment.this, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$2(RegisterSocialFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.message_error_bar_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showError(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCameraGoogle$lambda$3(RegisterSocialFragment this$0, Exception e) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(e, "e");
        String string = this$0.getString(R.string.message_error_bar_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showError(string);
    }

    private final void initView() {
        String email = getRegisterFacebookViewModel().getEmail();
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding = null;
        if (email != null && email.length() != 0) {
            FragmentRegisterSocialBinding fragmentRegisterSocialBinding2 = this._binding;
            if (fragmentRegisterSocialBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentRegisterSocialBinding2 = null;
            }
            fragmentRegisterSocialBinding2.accountInput.setText(getRegisterFacebookViewModel().getEmail());
        }
        reSizeImageView();
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding3 = this._binding;
        if (fragmentRegisterSocialBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding3 = null;
        }
        fragmentRegisterSocialBinding3.ivCaptureBarCode.setOnClickListener(this);
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding4 = this._binding;
        if (fragmentRegisterSocialBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding4 = null;
        }
        fragmentRegisterSocialBinding4.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterSocialFragment.initView$lambda$4(RegisterSocialFragment.this, view);
            }
        });
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding5 = this._binding;
        if (fragmentRegisterSocialBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding5 = null;
        }
        fragmentRegisterSocialBinding5.helpTag.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterSocialFragment.initView$lambda$5(RegisterSocialFragment.this, view);
            }
        });
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding6 = this._binding;
        if (fragmentRegisterSocialBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding6 = null;
        }
        fragmentRegisterSocialBinding6.acceptTermsConditionLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterSocialFragment.initView$lambda$6(RegisterSocialFragment.this, view);
            }
        });
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding7 = this._binding;
        if (fragmentRegisterSocialBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterSocialBinding = fragmentRegisterSocialBinding7;
        }
        fragmentRegisterSocialBinding.acceptPrivacyLabel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.RegisterSocialFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RegisterSocialFragment.initView$lambda$7(RegisterSocialFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(RegisterSocialFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RegisterFacebookViewModel registerFacebookViewModel = this$0.getRegisterFacebookViewModel();
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding = this$0._binding;
        if (fragmentRegisterSocialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding = null;
        }
        registerFacebookViewModel.setAccept(fragmentRegisterSocialBinding.switchTermsConditions.isChecked());
        this$0.getRegisterFacebookViewModel().registerFacebook();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(RegisterSocialFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTagNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(RegisterSocialFragment this$0, View view) {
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
    public static final void initView$lambda$7(RegisterSocialFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://easytrip.com.mx/privacy")));
        } catch (Exception unused) {
            String string = this$0.getString(R.string.error_request);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showError(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding = this._binding;
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding2 = null;
        if (fragmentRegisterSocialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding = null;
        }
        fragmentRegisterSocialBinding.loader.setVisibility(8);
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding3 = this._binding;
        if (fragmentRegisterSocialBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding3 = null;
        }
        fragmentRegisterSocialBinding3.btnContinue.setEnabled(true);
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding4 = this._binding;
        if (fragmentRegisterSocialBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterSocialBinding2 = fragmentRegisterSocialBinding4;
        }
        fragmentRegisterSocialBinding2.btnContinue.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding = this._binding;
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding2 = null;
        if (fragmentRegisterSocialBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding = null;
        }
        fragmentRegisterSocialBinding.btnContinue.setEnabled(false);
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding3 = this._binding;
        if (fragmentRegisterSocialBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentRegisterSocialBinding3 = null;
        }
        fragmentRegisterSocialBinding3.btnContinue.setVisibility(4);
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding4 = this._binding;
        if (fragmentRegisterSocialBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentRegisterSocialBinding2 = fragmentRegisterSocialBinding4;
        }
        fragmentRegisterSocialBinding2.loader.setVisibility(0);
    }

    private final void reSizeImageView() {
        FragmentRegisterSocialBinding fragmentRegisterSocialBinding = null;
        try {
            RequestBuilder error = Glide.with(this).asBitmap().load(Integer.valueOf(R.drawable.header_login)).dontAnimate().override(562, 210).error(R.drawable.ic_image_info);
            FragmentRegisterSocialBinding fragmentRegisterSocialBinding2 = this._binding;
            if (fragmentRegisterSocialBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentRegisterSocialBinding2 = null;
            }
            error.into(fragmentRegisterSocialBinding2.imgHeader);
        } catch (Exception unused) {
            RequestBuilder dontAnimate = Glide.with(this).load(Integer.valueOf(R.drawable.ic_image_info)).dontAnimate();
            FragmentRegisterSocialBinding fragmentRegisterSocialBinding3 = this._binding;
            if (fragmentRegisterSocialBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentRegisterSocialBinding = fragmentRegisterSocialBinding3;
            }
            dontAnimate.into(fragmentRegisterSocialBinding.imgHeader);
        }
    }
}
