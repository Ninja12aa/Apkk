package com.easytrip.user.ui.fragments.home.termsandconditions;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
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
import com.easytrip.user.R;
import com.easytrip.user.cases.account.AccountViewModel;
import com.easytrip.user.cases.account.AccountViewModelFactory;
import com.easytrip.user.cases.logout.LogoutViewModel;
import com.easytrip.user.cases.logout.LogoutViewModelFactory;
import com.easytrip.user.cases.removeDevice.RemoveDeviceViewModel;
import com.easytrip.user.cases.removeDevice.RemoveDeviceViewModelFactory;
import com.easytrip.user.cases.updatetermsandconditions.UpdateTermsAndConditionsFormState;
import com.easytrip.user.cases.updatetermsandconditions.UpdateTermsAndConditionsViewModel;
import com.easytrip.user.cases.updatetermsandconditions.UpdateTermsAndConditionsViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.core.models.AccountResponse;
import com.easytrip.user.core.models.LogoutResponse;
import com.easytrip.user.core.models.removeDevice.RemoveDeviceResponse;
import com.easytrip.user.core.models.updatetermsandconditions.UpdateTermsAndConditionsResponse;
import com.easytrip.user.core.util.CustomClickSpan;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentTermsAndContidionsUpdatedBinding;
import com.easytrip.user.ui.activities.HomeActivity;
import com.easytrip.user.ui.activities.OnboardingActivity;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareInternalUtility;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.huawei.location.lite.common.util.PermissionUtil;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: TermsAndContidionsUpdatedFragment.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0006\u0010&\u001a\u00020 J\b\u0010'\u001a\u00020 H\u0002J\b\u0010(\u001a\u00020 H\u0002J\u001a\u0010)\u001a\u0004\u0018\u00010%2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010%J\u0012\u0010-\u001a\u00020 2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00100\u001a\u00020 2\b\u00101\u001a\u0004\u0018\u000102H\u0016J&\u00103\u001a\u0004\u0018\u00010/2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00108\u001a\u00020 H\u0016J\b\u00109\u001a\u00020 H\u0016J\u001a\u0010:\u001a\u00020 2\u0006\u0010;\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u000102H\u0016J \u0010<\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020%H\u0002J\u0018\u0010<\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010@\u001a\u00020AH\u0002J\b\u0010B\u001a\u00020 H\u0002J\u0010\u0010C\u001a\u00020 2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010G\u001a\u00020 H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001c\u0010\u001d¨\u0006H"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/termsandconditions/TermsAndContidionsUpdatedFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Landroid/view/View$OnClickListener;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentTermsAndContidionsUpdatedBinding;", "accountData", "Lcom/easytrip/user/core/models/AccountData;", "accountViewModel", "Lcom/easytrip/user/cases/account/AccountViewModel;", "getAccountViewModel", "()Lcom/easytrip/user/cases/account/AccountViewModel;", "accountViewModel$delegate", "Lkotlin/Lazy;", "attachmentDownloadCompleteReceive", "Landroid/content/BroadcastReceiver;", "logoutViewModel", "Lcom/easytrip/user/cases/logout/LogoutViewModel;", "getLogoutViewModel", "()Lcom/easytrip/user/cases/logout/LogoutViewModel;", "logoutViewModel$delegate", "removeDeviceViewModel", "Lcom/easytrip/user/cases/removeDevice/RemoveDeviceViewModel;", "getRemoveDeviceViewModel", "()Lcom/easytrip/user/cases/removeDevice/RemoveDeviceViewModel;", "removeDeviceViewModel$delegate", "updateTermsAndConditionsViewModel", "Lcom/easytrip/user/cases/updatetermsandconditions/UpdateTermsAndConditionsViewModel;", "getUpdateTermsAndConditionsViewModel", "()Lcom/easytrip/user/cases/updatetermsandconditions/UpdateTermsAndConditionsViewModel;", "updateTermsAndConditionsViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorTerms", "createClickSpan", "Lcom/easytrip/user/core/util/CustomClickSpan;", "action", "", "downloadDocument", "endLoadingBehavior", "endLoadingBehaviorTerms", "getAppNameFromPkgName", "context", "Landroid/content/Context;", "Packagename", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onStart", "onStop", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "openDownloadedAttachment", "attachmentUri", "Landroid/net/Uri;", "attachmentMimeType", "downloadId", "", "setBugsnagCredentials", "validateDataInScreen", "accountIndividual", "", "validateDownloadContract", "validatePermissions", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TermsAndContidionsUpdatedFragment extends BaseFragment implements View.OnClickListener {
    private FragmentTermsAndContidionsUpdatedBinding _binding;
    private AccountData accountData;

    /* renamed from: accountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy accountViewModel;
    private BroadcastReceiver attachmentDownloadCompleteReceive;

    /* renamed from: logoutViewModel$delegate, reason: from kotlin metadata */
    private final Lazy logoutViewModel;

    /* renamed from: removeDeviceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy removeDeviceViewModel;

    /* renamed from: updateTermsAndConditionsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy updateTermsAndConditionsViewModel;

    private final AccountViewModel getAccountViewModel() {
        return (AccountViewModel) this.accountViewModel.getValue();
    }

    private final UpdateTermsAndConditionsViewModel getUpdateTermsAndConditionsViewModel() {
        return (UpdateTermsAndConditionsViewModel) this.updateTermsAndConditionsViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoveDeviceViewModel getRemoveDeviceViewModel() {
        return (RemoveDeviceViewModel) this.removeDeviceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LogoutViewModel getLogoutViewModel() {
        return (LogoutViewModel) this.logoutViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Términos y condiciones actualizados");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_terms_and_contidions_updated, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = (FragmentTermsAndContidionsUpdatedBinding) inflate;
        this._binding = fragmentTermsAndContidionsUpdatedBinding;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        return fragmentTermsAndContidionsUpdatedBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getAccountViewModel().getAccount();
        getUpdateTermsAndConditionsViewModel().getUpdateTermsAndConditionsForm().observe(getViewLifecycleOwner(), new TermsAndContidionsUpdatedFragment$sam$androidx_lifecycle_Observer$0(new Function1<UpdateTermsAndConditionsFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateTermsAndConditionsFormState updateTermsAndConditionsFormState) {
                invoke2(updateTermsAndConditionsFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UpdateTermsAndConditionsFormState updateTermsAndConditionsFormState) {
                FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding;
                fragmentTermsAndContidionsUpdatedBinding = TermsAndContidionsUpdatedFragment.this._binding;
                if (fragmentTermsAndContidionsUpdatedBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentTermsAndContidionsUpdatedBinding = null;
                }
                fragmentTermsAndContidionsUpdatedBinding.btnContinue.setEnabled(updateTermsAndConditionsFormState.isDataValid());
            }
        }));
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = this._binding;
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding2 = null;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment = this;
        fragmentTermsAndContidionsUpdatedBinding.tvLogout.setOnClickListener(termsAndContidionsUpdatedFragment);
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding3 = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding3 = null;
        }
        fragmentTermsAndContidionsUpdatedBinding3.btnContinue.setOnClickListener(termsAndContidionsUpdatedFragment);
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding4 = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentTermsAndContidionsUpdatedBinding2 = fragmentTermsAndContidionsUpdatedBinding4;
        }
        fragmentTermsAndContidionsUpdatedBinding2.cbAcceptTermsAndConditions.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                TermsAndContidionsUpdatedFragment.onViewCreated$lambda$1(TermsAndContidionsUpdatedFragment.this, compoundButton, z);
            }
        });
        getAccountViewModel().getAccountResource().observe(getViewLifecycleOwner(), new TermsAndContidionsUpdatedFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AccountResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$onViewCreated$3

            /* compiled from: TermsAndContidionsUpdatedFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends AccountResponse>> event) {
                invoke2((Event<Resource<AccountResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<AccountResponse>> event) {
                AccountData accountData;
                Resource<AccountResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment2 = TermsAndContidionsUpdatedFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        termsAndContidionsUpdatedFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        termsAndContidionsUpdatedFragment2.endLoadingBehavior();
                        termsAndContidionsUpdatedFragment2.showError(termsAndContidionsUpdatedFragment2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    termsAndContidionsUpdatedFragment2.endLoadingBehavior();
                    AccountResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        AccountData data2 = data.getData();
                        Intrinsics.checkNotNull(data2);
                        termsAndContidionsUpdatedFragment2.accountData = data2;
                        accountData = termsAndContidionsUpdatedFragment2.accountData;
                        if (accountData == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("accountData");
                            accountData = null;
                        }
                        termsAndContidionsUpdatedFragment2.validateDataInScreen(accountData.getIndividual());
                    }
                }
            }
        }));
        getRemoveDeviceViewModel().getRemoveDeviceResource().observe(getViewLifecycleOwner(), new TermsAndContidionsUpdatedFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends RemoveDeviceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$onViewCreated$4

            /* compiled from: TermsAndContidionsUpdatedFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends RemoveDeviceResponse>> event) {
                invoke2((Event<Resource<RemoveDeviceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<RemoveDeviceResponse>> event) {
                LogoutViewModel logoutViewModel;
                Resource<RemoveDeviceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment2 = TermsAndContidionsUpdatedFragment.this;
                    if (WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()] != 1) {
                        logoutViewModel = termsAndContidionsUpdatedFragment2.getLogoutViewModel();
                        logoutViewModel.logout();
                    }
                }
            }
        }));
        getLogoutViewModel().getLogoutResource().observe(getViewLifecycleOwner(), new TermsAndContidionsUpdatedFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends LogoutResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$onViewCreated$5

            /* compiled from: TermsAndContidionsUpdatedFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends LogoutResponse>> event) {
                invoke2((Event<Resource<LogoutResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<LogoutResponse>> event) {
                Resource<LogoutResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment2 = TermsAndContidionsUpdatedFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 2) {
                        termsAndContidionsUpdatedFragment2.showError(termsAndContidionsUpdatedFragment2.getErrorMessageFromResource(contentIfNotHandled));
                    } else if (i == 3 && contentIfNotHandled.getData() != null) {
                        termsAndContidionsUpdatedFragment2.setBugsnagCredentials();
                        termsAndContidionsUpdatedFragment2.startActivity(new Intent(termsAndContidionsUpdatedFragment2.requireContext(), (Class<?>) OnboardingActivity.class));
                        termsAndContidionsUpdatedFragment2.requireActivity().finish();
                    }
                }
            }
        }));
        getUpdateTermsAndConditionsViewModel().getUpdateTermsAndConditionsResource().observe(getViewLifecycleOwner(), new TermsAndContidionsUpdatedFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends UpdateTermsAndConditionsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$onViewCreated$6

            /* compiled from: TermsAndContidionsUpdatedFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends UpdateTermsAndConditionsResponse>> event) {
                invoke2((Event<Resource<UpdateTermsAndConditionsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<UpdateTermsAndConditionsResponse>> event) {
                FragmentActivity activity;
                Resource<UpdateTermsAndConditionsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment2 = TermsAndContidionsUpdatedFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        termsAndContidionsUpdatedFragment2.beginLoadingBehaviorTerms();
                        return;
                    }
                    if (i == 2) {
                        termsAndContidionsUpdatedFragment2.endLoadingBehaviorTerms();
                        termsAndContidionsUpdatedFragment2.showError(termsAndContidionsUpdatedFragment2.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        termsAndContidionsUpdatedFragment2.endLoadingBehaviorTerms();
                        if (contentIfNotHandled.getData() == null || (activity = termsAndContidionsUpdatedFragment2.getActivity()) == null) {
                            return;
                        }
                        activity.finish();
                        activity.startActivity(new Intent(termsAndContidionsUpdatedFragment2.requireContext(), (Class<?>) HomeActivity.class));
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(TermsAndContidionsUpdatedFragment this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            this$0.getUpdateTermsAndConditionsViewModel().setAcceptTemrsAndConditions("1");
        } else {
            this$0.getUpdateTermsAndConditionsViewModel().setAcceptTemrsAndConditions(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateDataInScreen(boolean accountIndividual) {
        SpannedString spannedString;
        if (accountIndividual) {
            CharSequence text = getText(R.string.terminosYCondicionesSpannedTextIndividual);
            Intrinsics.checkNotNull(text, "null cannot be cast to non-null type android.text.SpannedString");
            spannedString = (SpannedString) text;
        } else {
            CharSequence text2 = getText(R.string.terminosYCondicionesSpannedTextCorporate);
            Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type android.text.SpannedString");
            spannedString = (SpannedString) text2;
        }
        Annotation[] annotationArr = (Annotation[]) spannedString.getSpans(0, spannedString.length(), Annotation.class);
        SpannableString spannableString = new SpannableString(spannedString);
        Intrinsics.checkNotNull(annotationArr);
        for (Annotation annotation : annotationArr) {
            if (Intrinsics.areEqual(annotation.getKey(), "action")) {
                String value = annotation.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                spannableString.setSpan(createClickSpan(value), spannedString.getSpanStart(annotation), spannedString.getSpanEnd(annotation), 33);
            }
        }
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = this._binding;
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding2 = null;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        fragmentTermsAndContidionsUpdatedBinding.tvTermsAndConditionsUserIndividual.setText(spannableString);
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding3 = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding3 = null;
        }
        fragmentTermsAndContidionsUpdatedBinding3.tvTermsAndConditionsUserIndividual.setMovementMethod(LinkMovementMethod.getInstance());
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding4 = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentTermsAndContidionsUpdatedBinding2 = fragmentTermsAndContidionsUpdatedBinding4;
        }
        fragmentTermsAndContidionsUpdatedBinding2.tvTermsAndConditionsUserIndividual.setHighlightColor(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        Intrinsics.checkNotNull(p0);
        int id = p0.getId();
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = this._binding;
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding2 = null;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        if (id == fragmentTermsAndContidionsUpdatedBinding.tvLogout.getId()) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            ExtensionFunctionsKt.showConfirmDialogWithTitleLogout(activity, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$onClick$1$1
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
                    RemoveDeviceViewModel removeDeviceViewModel;
                    removeDeviceViewModel = TermsAndContidionsUpdatedFragment.this.getRemoveDeviceViewModel();
                    removeDeviceViewModel.removeDevice();
                }
            });
            return;
        }
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding3 = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentTermsAndContidionsUpdatedBinding2 = fragmentTermsAndContidionsUpdatedBinding3;
        }
        if (id == fragmentTermsAndContidionsUpdatedBinding2.btnContinue.getId()) {
            getUpdateTermsAndConditionsViewModel().updateTermsAndConditions();
        }
    }

    private final CustomClickSpan createClickSpan(String action) {
        switch (action.hashCode()) {
            case -1895165346:
                if (action.equals("advicePrivacityIndividual")) {
                    return new CustomClickSpan(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$createClickSpan$2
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
                            EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
                            Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                            companion.openNavegador("https://easytrip.com.mx/privacy", requireContext);
                        }
                    }, true);
                }
                break;
            case -1178334208:
                if (action.equals("advicePrivacityCorporate")) {
                    return new CustomClickSpan(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$createClickSpan$5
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
                            EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
                            Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                            companion.openNavegador("https://easytrip.com.mx/privacy", requireContext);
                        }
                    }, true);
                }
                break;
            case 21150935:
                if (action.equals("termsServiceCorporate")) {
                    return new CustomClickSpan(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$createClickSpan$4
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
                            EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
                            Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                            companion.openNavegador(Constants.TERMS_URL, requireContext);
                        }
                    }, true);
                }
                break;
            case 240885321:
                if (action.equals("contractServicesIndividual")) {
                    return new CustomClickSpan(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$createClickSpan$3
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
                            AccountData accountData;
                            TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment = TermsAndContidionsUpdatedFragment.this;
                            accountData = termsAndContidionsUpdatedFragment.accountData;
                            if (accountData == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("accountData");
                                accountData = null;
                            }
                            termsAndContidionsUpdatedFragment.validateDownloadContract(accountData);
                        }
                    }, true);
                }
                break;
            case 929135719:
                if (action.equals("termsServiceIndividual")) {
                    return new CustomClickSpan(new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$createClickSpan$1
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
                            EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
                            Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                            companion.openNavegador(Constants.TERMS_URL, requireContext);
                        }
                    }, true);
                }
                break;
        }
        throw new NotImplementedError("action " + action + " not implemented");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateDownloadContract(AccountData accountData) {
        if (accountData.getIndividual()) {
            String string = getString(R.string.download_contrato);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showConfirmTitleDialog(string, "Tu contrato fue aceptado el día \n " + accountData.getContractAcceptedAt(), new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$validateDownloadContract$1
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
                    TermsAndContidionsUpdatedFragment.this.validatePermissions();
                }
            });
            return;
        }
        String string2 = getString(R.string.download_contrato);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        showConfirmDialog(string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$validateDownloadContract$2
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
                TermsAndContidionsUpdatedFragment.this.validatePermissions();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBugsnagCredentials() {
        Bugsnag.setUser(null, "logged Out", "logged Out");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        fragmentTermsAndContidionsUpdatedBinding.clContainerParent.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        fragmentTermsAndContidionsUpdatedBinding.clContainerParent.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorTerms() {
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = this._binding;
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding2 = null;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        fragmentTermsAndContidionsUpdatedBinding.btnContinue.setVisibility(0);
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding3 = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentTermsAndContidionsUpdatedBinding2 = fragmentTermsAndContidionsUpdatedBinding3;
        }
        fragmentTermsAndContidionsUpdatedBinding2.loader.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorTerms() {
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding = this._binding;
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding2 = null;
        if (fragmentTermsAndContidionsUpdatedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentTermsAndContidionsUpdatedBinding = null;
        }
        fragmentTermsAndContidionsUpdatedBinding.btnContinue.setVisibility(4);
        FragmentTermsAndContidionsUpdatedBinding fragmentTermsAndContidionsUpdatedBinding3 = this._binding;
        if (fragmentTermsAndContidionsUpdatedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentTermsAndContidionsUpdatedBinding2 = fragmentTermsAndContidionsUpdatedBinding3;
        }
        fragmentTermsAndContidionsUpdatedBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validatePermissions() {
        if (ContextCompat.checkSelfPermission(requireContext(), PermissionUtil.WRITE_EXTERNAL_PERMISSION) != 0) {
            requestPermissions(new String[]{PermissionUtil.WRITE_EXTERNAL_PERMISSION}, 1);
        } else {
            downloadDocument();
        }
    }

    public final void downloadDocument() {
        ApplicationInfo applicationInfo;
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(Constants.URL_DOWNLOAD_DOCUMENT));
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        request.addRequestHeader("Authorization", "Bearer " + new TokenManager(requireContext).getTokenAuthenticated());
        Context requireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
        Context context = getContext();
        request.setTitle(getAppNameFromPkgName(requireContext2, (context == null || (applicationInfo = context.getApplicationInfo()) == null) ? null : applicationInfo.packageName));
        request.setDescription(getString(R.string.downloading));
        request.setNotificationVisibility(1);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, getString(R.string.eastytrip_contract));
        Object systemService = requireActivity().getSystemService("download");
        DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
        if (downloadManager != null) {
            downloadManager.enqueue(request);
        }
    }

    public final String getAppNameFromPkgName(Context context, String Packagename) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNull(Packagename);
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(Packagename, 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfo);
            Intrinsics.checkNotNull(applicationLabel, "null cannot be cast to non-null type kotlin.String");
            return (String) applicationLabel;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openDownloadedAttachment(Context context, long downloadId) {
        Object systemService = context.getSystemService("download");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(downloadId);
        Cursor query2 = ((DownloadManager) systemService).query(query);
        Intrinsics.checkNotNullExpressionValue(query2, "query(...)");
        if (query2.moveToFirst()) {
            int i = query2.getInt(query2.getColumnIndex("status"));
            String string = query2.getString(query2.getColumnIndex("local_uri"));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = query2.getString(query2.getColumnIndex("media_type"));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (i == 8) {
                Uri parse = Uri.parse(string);
                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                openDownloadedAttachment(context, parse, string2);
            }
        }
        query2.close();
    }

    private final void openDownloadedAttachment(Context context, Uri attachmentUri, String attachmentMimeType) {
        if (attachmentUri == null || !Intrinsics.areEqual(ShareInternalUtility.STAGING_PARAM, attachmentUri.getScheme())) {
            return;
        }
        FileProvider.getUriForFile(requireActivity(), "com.easytrip.user.provider", new File(attachmentUri.getPath()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT >= 33) {
            Context context = getContext();
            if (context != null) {
                context.registerReceiver(this.attachmentDownloadCompleteReceive, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
                return;
            }
            return;
        }
        Context context2 = getContext();
        if (context2 != null) {
            context2.registerReceiver(this.attachmentDownloadCompleteReceive, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Context context = getContext();
        if (context != null) {
            context.unregisterReceiver(this.attachmentDownloadCompleteReceive);
        }
    }

    public TermsAndContidionsUpdatedFragment() {
        final TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$accountViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$2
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
        this.accountViewModel = FragmentViewModelLazyKt.createViewModelLazy(termsAndContidionsUpdatedFragment, Reflection.getOrCreateKotlinClass(AccountViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$updateTermsAndConditionsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new UpdateTermsAndConditionsViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.updateTermsAndConditionsViewModel = FragmentViewModelLazyKt.createViewModelLazy(termsAndContidionsUpdatedFragment, Reflection.getOrCreateKotlinClass(UpdateTermsAndConditionsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$removeDeviceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new RemoveDeviceViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.removeDeviceViewModel = FragmentViewModelLazyKt.createViewModelLazy(termsAndContidionsUpdatedFragment, Reflection.getOrCreateKotlinClass(RemoveDeviceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$logoutViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = TermsAndContidionsUpdatedFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new LogoutViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function09 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.logoutViewModel = FragmentViewModelLazyKt.createViewModelLazy(termsAndContidionsUpdatedFragment, Reflection.getOrCreateKotlinClass(LogoutViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$special$$inlined$viewModels$default$19
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function010 = Function0.this;
                if (function010 != null && (creationExtras = (CreationExtras) function010.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy4);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function08);
        this.attachmentDownloadCompleteReceive = new BroadcastReceiver() { // from class: com.easytrip.user.ui.fragments.home.termsandconditions.TermsAndContidionsUpdatedFragment$attachmentDownloadCompleteReceive$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("android.intent.action.DOWNLOAD_COMPLETE", intent.getAction())) {
                    long longExtra = intent.getLongExtra("extra_download_id", 0L);
                    try {
                        TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment2 = TermsAndContidionsUpdatedFragment.this;
                        Context requireContext = termsAndContidionsUpdatedFragment2.requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        termsAndContidionsUpdatedFragment2.openDownloadedAttachment(requireContext, longExtra);
                    } catch (Exception unused) {
                        TermsAndContidionsUpdatedFragment termsAndContidionsUpdatedFragment3 = TermsAndContidionsUpdatedFragment.this;
                        String string = termsAndContidionsUpdatedFragment3.getString(R.string.cant_download_contract);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        termsAndContidionsUpdatedFragment3.showError(string);
                    }
                }
            }
        };
    }
}
