package com.easytrip.user.ui.fragments.onboarding;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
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
import com.bugsnag.android.Bugsnag;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.easytrip.user.R;
import com.easytrip.user.cases.gettokengoogle.GetTokenGoogleViewModel;
import com.easytrip.user.cases.gettokengoogle.GetTokenGoogleViewModelFactory;
import com.easytrip.user.cases.login.LoginFormState;
import com.easytrip.user.cases.login.LoginViewModel;
import com.easytrip.user.cases.login.LoginViewModelFactory;
import com.easytrip.user.cases.loginfacebook.LoginFacebookViewModel;
import com.easytrip.user.cases.loginfacebook.LoginFacebookViewModelFactory;
import com.easytrip.user.cases.registerDevice.RegisterDeviceViewModel;
import com.easytrip.user.cases.registerDevice.RegisterDeviceViewModelFactory;
import com.easytrip.user.cases.registerfacebook.RegisterFacebookViewModel;
import com.easytrip.user.cases.registerfacebook.RegisterFacebookViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.LoginResponse;
import com.easytrip.user.core.models.Profile;
import com.easytrip.user.core.models.gettokengoogle.GetTokenGoogleResponse;
import com.easytrip.user.core.models.loginsocialfacebook.DataObjectLoginFacebook;
import com.easytrip.user.core.models.loginsocialfacebook.LoginResponseFacebook;
import com.easytrip.user.core.models.registerDevice.RegisterDeviceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentLoginBinding;
import com.easytrip.user.ui.activities.HomeActivity;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.facebook.login.widget.LoginButton;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: LoginFragment.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\b\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020&H\u0002J\b\u0010*\u001a\u00020&H\u0002J\b\u0010+\u001a\u00020&H\u0002J\u0016\u0010,\u001a\u00020&2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\b\u00100\u001a\u00020&H\u0002J\"\u00101\u001a\u00020&2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u00107\u001a\u00020&2\b\u00108\u001a\u0004\u0018\u000109H\u0016J$\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u001a\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020;2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\b\u0010B\u001a\u00020&H\u0002J\u0010\u0010C\u001a\u00020&2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u00020&H\u0002J\u0010\u0010J\u001a\u00020&2\u0006\u0010K\u001a\u00020LH\u0002J\u0010\u0010M\u001a\u00020&2\u0006\u0010N\u001a\u00020HH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b\"\u0010#¨\u0006O"}, d2 = {"Lcom/easytrip/user/ui/fragments/onboarding/LoginFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentLoginBinding;", "callbackManager", "Lcom/facebook/CallbackManager;", "getTokenGoogleViewModel", "Lcom/easytrip/user/cases/gettokengoogle/GetTokenGoogleViewModel;", "getGetTokenGoogleViewModel", "()Lcom/easytrip/user/cases/gettokengoogle/GetTokenGoogleViewModel;", "getTokenGoogleViewModel$delegate", "Lkotlin/Lazy;", "loginFacebookViewModel", "Lcom/easytrip/user/cases/loginfacebook/LoginFacebookViewModel;", "getLoginFacebookViewModel", "()Lcom/easytrip/user/cases/loginfacebook/LoginFacebookViewModel;", "loginFacebookViewModel$delegate", "loginViewModel", "Lcom/easytrip/user/cases/login/LoginViewModel;", "getLoginViewModel", "()Lcom/easytrip/user/cases/login/LoginViewModel;", "loginViewModel$delegate", "mGoogleSignInClient", "Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "mGoogleSignInOptions", "Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;", "registerDeViewModel", "Lcom/easytrip/user/cases/registerDevice/RegisterDeviceViewModel;", "getRegisterDeViewModel", "()Lcom/easytrip/user/cases/registerDevice/RegisterDeviceViewModel;", "registerDeViewModel$delegate", "registerFacebookViewModel", "Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookViewModel;", "getRegisterFacebookViewModel", "()Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookViewModel;", "registerFacebookViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorFacebook", "beginLoadingBehaviorGoogle", "endLoadingBehavior", "endLoadingBehaviorFacebook", "endLoadingBehaviorGoogle", "handleSignInResult", "completedTask", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "initView", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "reSizeImageView", "setBugsnagCredentials", "loginResponse", "Lcom/easytrip/user/core/models/LoginResponse;", "setBugsnagFacebookCredentials", "loginResponseFacebook", "Lcom/easytrip/user/core/models/loginsocialfacebook/LoginResponseFacebook;", "signIn", "startLoginWithTokenGoogle", "tokenGoogleResponse", "Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleResponse;", "validationForSocialLogin", "loginFacebookResponse", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginFragment extends BaseFragment {
    private FragmentLoginBinding _binding;
    private CallbackManager callbackManager;

    /* renamed from: getTokenGoogleViewModel$delegate, reason: from kotlin metadata */
    private final Lazy getTokenGoogleViewModel;

    /* renamed from: loginFacebookViewModel$delegate, reason: from kotlin metadata */
    private final Lazy loginFacebookViewModel;

    /* renamed from: loginViewModel$delegate, reason: from kotlin metadata */
    private final Lazy loginViewModel;
    private GoogleSignInClient mGoogleSignInClient;
    private GoogleSignInOptions mGoogleSignInOptions;

    /* renamed from: registerDeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy registerDeViewModel;

    /* renamed from: registerFacebookViewModel$delegate, reason: from kotlin metadata */
    private final Lazy registerFacebookViewModel;

    private final LoginViewModel getLoginViewModel() {
        return (LoginViewModel) this.loginViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RegisterDeviceViewModel getRegisterDeViewModel() {
        return (RegisterDeviceViewModel) this.registerDeViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoginFacebookViewModel getLoginFacebookViewModel() {
        return (LoginFacebookViewModel) this.loginFacebookViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RegisterFacebookViewModel getRegisterFacebookViewModel() {
        return (RegisterFacebookViewModel) this.registerFacebookViewModel.getValue();
    }

    private final GetTokenGoogleViewModel getGetTokenGoogleViewModel() {
        return (GetTokenGoogleViewModel) this.getTokenGoogleViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Iniciar Sesión");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_login, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentLoginBinding fragmentLoginBinding = (FragmentLoginBinding) inflate;
        this._binding = fragmentLoginBinding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.setLifecycleOwner(getViewLifecycleOwner());
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding3 = null;
        }
        fragmentLoginBinding3.setViewModel(getLoginViewModel());
        FragmentLoginBinding fragmentLoginBinding4 = this._binding;
        if (fragmentLoginBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding4;
        }
        View root = fragmentLoginBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        GoogleSignInOptions build = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().requestIdToken(getString(R.string.token_google_web)).requestServerAuthCode(getString(R.string.token_google_web), true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        this.mGoogleSignInOptions = build;
        FragmentActivity requireActivity = requireActivity();
        GoogleSignInOptions googleSignInOptions = this.mGoogleSignInOptions;
        CallbackManager callbackManager = null;
        if (googleSignInOptions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGoogleSignInOptions");
            googleSignInOptions = null;
        }
        GoogleSignInClient client = GoogleSignIn.getClient((Activity) requireActivity, googleSignInOptions);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        this.mGoogleSignInClient = client;
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.signInButtonGoogle.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LoginFragment.onViewCreated$lambda$1(LoginFragment.this, view2);
            }
        });
        this.callbackManager = CallbackManager.Factory.create();
        FragmentLoginBinding fragmentLoginBinding2 = this._binding;
        if (fragmentLoginBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding2 = null;
        }
        fragmentLoginBinding2.loginButton.setFragment(this);
        LoginManager.INSTANCE.getInstance().logOut();
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding3 = null;
        }
        fragmentLoginBinding3.loginButton.setPermissions(CollectionsKt.listOf((Object[]) new String[]{"public_profile", "email"}));
        FragmentLoginBinding fragmentLoginBinding4 = this._binding;
        if (fragmentLoginBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding4 = null;
        }
        LoginButton loginButton = fragmentLoginBinding4.loginButton;
        CallbackManager callbackManager2 = this.callbackManager;
        if (callbackManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackManager");
        } else {
            callbackManager = callbackManager2;
        }
        loginButton.registerCallback(callbackManager, new FacebookCallback<LoginResult>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$onViewCreated$2
            @Override // com.facebook.FacebookCallback
            public void onCancel() {
            }

            @Override // com.facebook.FacebookCallback
            public void onSuccess(LoginResult result) {
                LoginFacebookViewModel loginFacebookViewModel;
                LoginFacebookViewModel loginFacebookViewModel2;
                LoginFacebookViewModel loginFacebookViewModel3;
                LoginFacebookViewModel loginFacebookViewModel4;
                RegisterFacebookViewModel registerFacebookViewModel;
                LoginFacebookViewModel loginFacebookViewModel5;
                LoginFacebookViewModel loginFacebookViewModel6;
                Intrinsics.checkNotNullParameter(result, "result");
                LoginManager.INSTANCE.getInstance().logOut();
                loginFacebookViewModel = LoginFragment.this.getLoginFacebookViewModel();
                loginFacebookViewModel.setLoginWithWho("facebook");
                loginFacebookViewModel2 = LoginFragment.this.getLoginFacebookViewModel();
                loginFacebookViewModel2.setProvider("facebook");
                loginFacebookViewModel3 = LoginFragment.this.getLoginFacebookViewModel();
                loginFacebookViewModel3.setProviderId(result.getAccessToken().getUserId());
                loginFacebookViewModel4 = LoginFragment.this.getLoginFacebookViewModel();
                loginFacebookViewModel4.setTokenFacebook(result.getAccessToken().getToken());
                registerFacebookViewModel = LoginFragment.this.getRegisterFacebookViewModel();
                loginFacebookViewModel5 = LoginFragment.this.getLoginFacebookViewModel();
                registerFacebookViewModel.setSocialId(loginFacebookViewModel5.getProviderId());
                loginFacebookViewModel6 = LoginFragment.this.getLoginFacebookViewModel();
                loginFacebookViewModel6.loginFacebook();
            }

            @Override // com.facebook.FacebookCallback
            public void onError(FacebookException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                LoginFragment loginFragment = LoginFragment.this;
                String string = loginFragment.getString(R.string.message_error_login_facebook);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                loginFragment.showError(string);
            }
        });
        getLoginViewModel().getLoginForm().observe(getViewLifecycleOwner(), new LoginFragment$sam$androidx_lifecycle_Observer$0(new Function1<LoginFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$onViewCreated$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoginFormState loginFormState) {
                invoke2(loginFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LoginFormState loginFormState) {
                FragmentLoginBinding fragmentLoginBinding5;
                FragmentLoginBinding fragmentLoginBinding6;
                FragmentLoginBinding fragmentLoginBinding7;
                fragmentLoginBinding5 = LoginFragment.this._binding;
                FragmentLoginBinding fragmentLoginBinding8 = null;
                if (fragmentLoginBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentLoginBinding5 = null;
                }
                fragmentLoginBinding5.btnContinue.setEnabled(loginFormState.isDataValid());
                if (loginFormState.getEmailError() != null) {
                    fragmentLoginBinding7 = LoginFragment.this._binding;
                    if (fragmentLoginBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentLoginBinding8 = fragmentLoginBinding7;
                    }
                    fragmentLoginBinding8.accountInput.setError(LoginFragment.this.getString(loginFormState.getEmailError().intValue()));
                    return;
                }
                if (loginFormState.getPasswordError() != null) {
                    fragmentLoginBinding6 = LoginFragment.this._binding;
                    if (fragmentLoginBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentLoginBinding8 = fragmentLoginBinding6;
                    }
                    fragmentLoginBinding8.passwordInput.setError(LoginFragment.this.getString(loginFormState.getPasswordError().intValue()));
                }
            }
        }));
        getLoginViewModel().getLoginResource().observe(getViewLifecycleOwner(), new LoginFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends LoginResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$onViewCreated$4

            /* compiled from: LoginFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends LoginResponse>> event) {
                invoke2((Event<Resource<LoginResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<LoginResponse>> event) {
                LoginResponse data;
                RegisterDeviceViewModel registerDeViewModel;
                Resource<LoginResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    LoginFragment loginFragment = LoginFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        loginFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i != 2) {
                        if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                            registerDeViewModel = loginFragment.getRegisterDeViewModel();
                            registerDeViewModel.registerDevice();
                            loginFragment.setBugsnagCredentials(data);
                            return;
                        }
                        return;
                    }
                    loginFragment.endLoadingBehavior();
                    String msg = contentIfNotHandled.getMsg();
                    if (msg == null || msg.length() == 0) {
                        String string = loginFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        loginFragment.showError(string);
                        return;
                    }
                    loginFragment.showError(contentIfNotHandled.getMsg());
                }
            }
        }));
        getGetTokenGoogleViewModel().getGetTokenGoogleResource().observe(getViewLifecycleOwner(), new LoginFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends GetTokenGoogleResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$onViewCreated$5

            /* compiled from: LoginFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends GetTokenGoogleResponse>> event) {
                invoke2((Event<Resource<GetTokenGoogleResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<GetTokenGoogleResponse>> event) {
                GetTokenGoogleResponse data;
                Resource<GetTokenGoogleResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    LoginFragment loginFragment = LoginFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        loginFragment.beginLoadingBehaviorGoogle();
                        return;
                    }
                    if (i != 2) {
                        if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                            loginFragment.startLoginWithTokenGoogle(data);
                            return;
                        }
                        return;
                    }
                    loginFragment.endLoadingBehaviorGoogle();
                    String msg = contentIfNotHandled.getMsg();
                    if (msg == null || msg.length() == 0) {
                        String string = loginFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        loginFragment.showError(string);
                        return;
                    }
                    loginFragment.showError(contentIfNotHandled.getMsg());
                }
            }
        }));
        getLoginFacebookViewModel().getLoginFacebookResource().observe(getViewLifecycleOwner(), new LoginFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends LoginResponseFacebook>>, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$onViewCreated$6

            /* compiled from: LoginFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends LoginResponseFacebook>> event) {
                invoke2((Event<Resource<LoginResponseFacebook>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<LoginResponseFacebook>> event) {
                LoginFacebookViewModel loginFacebookViewModel;
                LoginFacebookViewModel loginFacebookViewModel2;
                LoginResponseFacebook data;
                Resource<LoginResponseFacebook> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    LoginFragment loginFragment = LoginFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        loginFacebookViewModel = loginFragment.getLoginFacebookViewModel();
                        String loginWithWho = loginFacebookViewModel.getLoginWithWho();
                        if (Intrinsics.areEqual(loginWithWho, "facebook")) {
                            loginFragment.beginLoadingBehaviorFacebook();
                            return;
                        } else if (Intrinsics.areEqual(loginWithWho, "google")) {
                            loginFragment.beginLoadingBehaviorGoogle();
                            return;
                        } else {
                            loginFragment.beginLoadingBehavior();
                            return;
                        }
                    }
                    if (i != 2) {
                        if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                            loginFragment.validationForSocialLogin(data);
                            return;
                        }
                        return;
                    }
                    loginFacebookViewModel2 = loginFragment.getLoginFacebookViewModel();
                    String loginWithWho2 = loginFacebookViewModel2.getLoginWithWho();
                    if (Intrinsics.areEqual(loginWithWho2, "facebook")) {
                        loginFragment.endLoadingBehaviorFacebook();
                    } else if (Intrinsics.areEqual(loginWithWho2, "google")) {
                        loginFragment.endLoadingBehaviorGoogle();
                    } else {
                        loginFragment.endLoadingBehavior();
                    }
                    String msg = contentIfNotHandled.getMsg();
                    if (msg == null || msg.length() == 0) {
                        String string = loginFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        loginFragment.showError(string);
                        return;
                    }
                    loginFragment.showError(contentIfNotHandled.getMsg());
                }
            }
        }));
        getRegisterDeViewModel().getRegisterDeviceResource().observe(getViewLifecycleOwner(), new LoginFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RegisterDeviceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$onViewCreated$7

            /* compiled from: LoginFragment.kt */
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
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RegisterDeviceResponse>> event) {
                invoke2((Event<Resource<RegisterDeviceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RegisterDeviceResponse>> event) {
                Resource<RegisterDeviceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    LoginFragment loginFragment = LoginFragment.this;
                    if (WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()] != 1) {
                        loginFragment.endLoadingBehavior();
                        loginFragment.endLoadingBehaviorFacebook();
                        loginFragment.endLoadingBehaviorGoogle();
                        FirebaseAnalytics.getInstance(loginFragment.requireContext()).logEvent(FirebaseAnalytics.Event.LOGIN, null);
                        loginFragment.startActivity(new Intent(loginFragment.requireContext(), (Class<?>) HomeActivity.class));
                        loginFragment.requireActivity().finish();
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(LoginFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.signIn();
    }

    private final void signIn() {
        GoogleSignInClient googleSignInClient = this.mGoogleSignInClient;
        if (googleSignInClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGoogleSignInClient");
            googleSignInClient = null;
        }
        Intent signInIntent = googleSignInClient.getSignInIntent();
        Intrinsics.checkNotNullExpressionValue(signInIntent, "getSignInIntent(...)");
        startActivityForResult(signInIntent, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validationForSocialLogin(LoginResponseFacebook loginFacebookResponse) {
        if (loginFacebookResponse.getData() == null) {
            String loginWithWho = getLoginFacebookViewModel().getLoginWithWho();
            if (Intrinsics.areEqual(loginWithWho, "facebook")) {
                endLoadingBehaviorFacebook();
            } else if (Intrinsics.areEqual(loginWithWho, "google")) {
                endLoadingBehaviorGoogle();
            } else {
                endLoadingBehavior();
            }
            String string = getString(R.string.alert_easytrip_register_success_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String message = loginFacebookResponse.getMessage();
            if (message == null) {
                message = "";
            }
            showConfirmTitleDialogOneAction(string, message, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$validationForSocialLogin$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (loginFacebookResponse.getData().getUser() == null) {
            String loginWithWho2 = getLoginFacebookViewModel().getLoginWithWho();
            if (Intrinsics.areEqual(loginWithWho2, "facebook")) {
                endLoadingBehaviorFacebook();
            } else if (Intrinsics.areEqual(loginWithWho2, "google")) {
                endLoadingBehaviorGoogle();
            } else {
                endLoadingBehavior();
            }
            String email = loginFacebookResponse.getData().getEmail();
            if (email != null) {
                getRegisterFacebookViewModel().setEmail(email);
            }
            String string2 = getString(R.string.message_error_complete_data_facebook);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            showSuccess(string2);
            safeNav(LoginFragmentDirections.INSTANCE.actionLoginFragmentToRegisterSocialFragment());
            return;
        }
        getRegisterDeViewModel().registerDevice();
        setBugsnagFacebookCredentials(loginFacebookResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.btnContinue.setEnabled(true);
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding3 = null;
        }
        fragmentLoginBinding3.btnContinue.setVisibility(0);
        FragmentLoginBinding fragmentLoginBinding4 = this._binding;
        if (fragmentLoginBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding4;
        }
        fragmentLoginBinding2.loader.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.btnContinue.setEnabled(false);
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding3 = null;
        }
        fragmentLoginBinding3.btnContinue.setVisibility(4);
        FragmentLoginBinding fragmentLoginBinding4 = this._binding;
        if (fragmentLoginBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding4;
        }
        fragmentLoginBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorFacebook() {
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.loginButton.setVisibility(0);
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding3;
        }
        fragmentLoginBinding2.loaderFacebook.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorFacebook() {
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.loginButton.setVisibility(4);
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding3;
        }
        fragmentLoginBinding2.loaderFacebook.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorGoogle() {
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.signInButtonGoogle.setVisibility(0);
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding3;
        }
        fragmentLoginBinding2.loaderGoogle.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorGoogle() {
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.signInButtonGoogle.setVisibility(4);
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding3;
        }
        fragmentLoginBinding2.loaderGoogle.setVisibility(0);
    }

    private final void initView() {
        reSizeImageView();
        FragmentLoginBinding fragmentLoginBinding = this._binding;
        FragmentLoginBinding fragmentLoginBinding2 = null;
        if (fragmentLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding = null;
        }
        fragmentLoginBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.initView$lambda$3(LoginFragment.this, view);
            }
        });
        FragmentLoginBinding fragmentLoginBinding3 = this._binding;
        if (fragmentLoginBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLoginBinding3 = null;
        }
        fragmentLoginBinding3.btnForgotNip.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.initView$lambda$4(LoginFragment.this, view);
            }
        });
        FragmentLoginBinding fragmentLoginBinding4 = this._binding;
        if (fragmentLoginBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLoginBinding2 = fragmentLoginBinding4;
        }
        fragmentLoginBinding2.btnRegister.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginFragment.initView$lambda$5(LoginFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(LoginFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getLoginViewModel().login();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(LoginFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(LoginFragmentDirections.INSTANCE.actionLoginFragmentToForgotPasswordFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(LoginFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(LoginFragmentDirections.INSTANCE.actionLoginFragmentToAccountTypeFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBugsnagCredentials(LoginResponse loginResponse) {
        String forename;
        Profile data = loginResponse.getData();
        String str = null;
        String valueOf = String.valueOf(data != null ? Long.valueOf(data.getId()) : null);
        Profile data2 = loginResponse.getData();
        String email = data2 != null ? data2.getEmail() : null;
        Profile data3 = loginResponse.getData();
        if (data3 == null || (forename = data3.getForename()) == null) {
            Profile data4 = loginResponse.getData();
            if (data4 != null) {
                str = data4.getDesignation();
            }
        } else {
            str = forename;
        }
        Bugsnag.setUser(valueOf, email, str);
    }

    private final void setBugsnagFacebookCredentials(LoginResponseFacebook loginResponseFacebook) {
        com.easytrip.user.core.models.loginsocialfacebook.Profile user;
        com.easytrip.user.core.models.loginsocialfacebook.Profile user2;
        String forename;
        com.easytrip.user.core.models.loginsocialfacebook.Profile user3;
        DataObjectLoginFacebook data = loginResponseFacebook.getData();
        String str = null;
        String valueOf = String.valueOf(data != null ? Long.valueOf(data.getId()) : null);
        DataObjectLoginFacebook data2 = loginResponseFacebook.getData();
        String email = (data2 == null || (user3 = data2.getUser()) == null) ? null : user3.getEmail();
        DataObjectLoginFacebook data3 = loginResponseFacebook.getData();
        if (data3 == null || (user2 = data3.getUser()) == null || (forename = user2.getForename()) == null) {
            DataObjectLoginFacebook data4 = loginResponseFacebook.getData();
            if (data4 != null && (user = data4.getUser()) != null) {
                str = user.getDesignation();
            }
        } else {
            str = forename;
        }
        Bugsnag.setUser(valueOf, email, str);
    }

    private final void reSizeImageView() {
        FragmentLoginBinding fragmentLoginBinding = null;
        try {
            RequestBuilder error = Glide.with(this).asBitmap().load(Integer.valueOf(R.drawable.header_login)).dontAnimate().override(562, 210).error(R.drawable.ic_image_info);
            FragmentLoginBinding fragmentLoginBinding2 = this._binding;
            if (fragmentLoginBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentLoginBinding2 = null;
            }
            error.into(fragmentLoginBinding2.imgHeader);
        } catch (Exception unused) {
            RequestBuilder dontAnimate = Glide.with(this).load(Integer.valueOf(R.drawable.ic_image_info)).dontAnimate();
            FragmentLoginBinding fragmentLoginBinding3 = this._binding;
            if (fragmentLoginBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentLoginBinding = fragmentLoginBinding3;
            }
            dontAnimate.into(fragmentLoginBinding.imgHeader);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        CallbackManager callbackManager = this.callbackManager;
        if (callbackManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackManager");
            callbackManager = null;
        }
        callbackManager.onActivityResult(requestCode, resultCode, data);
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 36) {
            Task<GoogleSignInAccount> signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(data);
            Intrinsics.checkNotNullExpressionValue(signedInAccountFromIntent, "getSignedInAccountFromIntent(...)");
            handleSignInResult(signedInAccountFromIntent);
        }
    }

    private final void handleSignInResult(Task<GoogleSignInAccount> completedTask) {
        try {
            GoogleSignInAccount result = completedTask.getResult(ApiException.class);
            getLoginFacebookViewModel().setLoginWithWho("google");
            getLoginFacebookViewModel().setProvider("google");
            LoginFacebookViewModel loginFacebookViewModel = getLoginFacebookViewModel();
            String id = result.getId();
            String str = "";
            if (id == null) {
                id = "";
            }
            loginFacebookViewModel.setProviderId(id);
            getRegisterFacebookViewModel().setSocialId(getLoginFacebookViewModel().getProviderId());
            GetTokenGoogleViewModel getTokenGoogleViewModel = getGetTokenGoogleViewModel();
            String serverAuthCode = result.getServerAuthCode();
            if (serverAuthCode != null) {
                str = serverAuthCode;
            }
            getTokenGoogleViewModel.setTokenServerAuth(str);
            getGetTokenGoogleViewModel().getTokenGoogle();
        } catch (ApiException e) {
            if (e.getStatus().getStatusCode() == 12501) {
                String string = getString(R.string.message_cancel_login_google);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showError(string);
            } else {
                String string2 = getString(R.string.message_error_login_google);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                showError(string2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLoginWithTokenGoogle(GetTokenGoogleResponse tokenGoogleResponse) {
        getLoginFacebookViewModel().setTokenFacebook(tokenGoogleResponse.getAccessToken());
        getLoginFacebookViewModel().loginFacebook();
    }

    public LoginFragment() {
        final LoginFragment loginFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$loginViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = LoginFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new LoginViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$2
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
        this.loginViewModel = FragmentViewModelLazyKt.createViewModelLazy(loginFragment, Reflection.getOrCreateKotlinClass(LoginViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$registerDeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = LoginFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new RegisterDeviceViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.registerDeViewModel = FragmentViewModelLazyKt.createViewModelLazy(loginFragment, Reflection.getOrCreateKotlinClass(RegisterDeviceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$loginFacebookViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = LoginFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new LoginFacebookViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.loginFacebookViewModel = FragmentViewModelLazyKt.createViewModelLazy(loginFragment, Reflection.getOrCreateKotlinClass(LoginFacebookViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$registerFacebookViewModel$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new RegisterFacebookViewModelFactory();
            }
        };
        this.registerFacebookViewModel = FragmentViewModelLazyKt.createViewModelLazy(loginFragment, Reflection.getOrCreateKotlinClass(RegisterFacebookViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function09 = Function0.this;
                return (function09 == null || (creationExtras = (CreationExtras) function09.invoke()) == null) ? loginFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, function08 == null ? new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
            }
        } : function08);
        Function0<ViewModelProvider.Factory> function09 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$getTokenGoogleViewModel$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return new GetTokenGoogleViewModelFactory();
            }
        };
        final Function0<Fragment> function010 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.getTokenGoogleViewModel = FragmentViewModelLazyKt.createViewModelLazy(loginFragment, Reflection.getOrCreateKotlinClass(GetTokenGoogleViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$19
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function011 = Function0.this;
                if (function011 != null && (creationExtras = (CreationExtras) function011.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy4);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function09 == null ? new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.onboarding.LoginFragment$special$$inlined$viewModels$default$20
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy4);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        } : function09);
    }
}
