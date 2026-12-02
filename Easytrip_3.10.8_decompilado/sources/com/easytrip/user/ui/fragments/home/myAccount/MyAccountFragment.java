package com.easytrip.user.ui.fragments.home.myAccount;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.easytrip.user.R;
import com.easytrip.user.cases.account.AccountViewModel;
import com.easytrip.user.cases.account.AccountViewModelFactory;
import com.easytrip.user.core.Constants;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.core.models.AccountResponse;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentMyAccountBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareInternalUtility;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import java.io.File;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: MyAccountFragment.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J-\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&2\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120(2\u0006\u0010)\u001a\u00020*H\u0016¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u000eH\u0016J\b\u0010-\u001a\u00020\u000eH\u0016J\u001a\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J \u00100\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0012H\u0002J\u0018\u00100\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00104\u001a\u000205H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/MyAccountFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyAccountBinding;", "accountViewModel", "Lcom/easytrip/user/cases/account/AccountViewModel;", "getAccountViewModel", "()Lcom/easytrip/user/cases/account/AccountViewModel;", "accountViewModel$delegate", "Lkotlin/Lazy;", "attachmentDownloadCompleteReceive", "Landroid/content/BroadcastReceiver;", "beginLoadingBehavior", "", "downloadDocument", "endLoadingBehavior", "getAppNameFromPkgName", "", "context", "Landroid/content/Context;", "Packagename", "initView", "accountData", "Lcom/easytrip/user/core/models/AccountData;", "intentToGoNotificationsSettings", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onStart", "onStop", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "openDownloadedAttachment", "attachmentUri", "Landroid/net/Uri;", "attachmentMimeType", "downloadId", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyAccountFragment extends BaseFragment {
    private FragmentMyAccountBinding _binding;

    /* renamed from: accountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy accountViewModel;
    private BroadcastReceiver attachmentDownloadCompleteReceive = new BroadcastReceiver() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$attachmentDownloadCompleteReceive$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual("android.intent.action.DOWNLOAD_COMPLETE", intent.getAction())) {
                long longExtra = intent.getLongExtra("extra_download_id", 0L);
                try {
                    MyAccountFragment myAccountFragment = MyAccountFragment.this;
                    Context requireContext = myAccountFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    myAccountFragment.openDownloadedAttachment(requireContext, longExtra);
                } catch (Exception unused) {
                    MyAccountFragment myAccountFragment2 = MyAccountFragment.this;
                    String string = myAccountFragment2.getString(R.string.cant_download_contract);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    myAccountFragment2.showError(string);
                }
            }
        }
    };

    private final AccountViewModel getAccountViewModel() {
        return (AccountViewModel) this.accountViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "Mi cuenta");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_my_account, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentMyAccountBinding fragmentMyAccountBinding = (FragmentMyAccountBinding) inflate;
        this._binding = fragmentMyAccountBinding;
        if (fragmentMyAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding = null;
        }
        return fragmentMyAccountBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentMyAccountBinding fragmentMyAccountBinding = this._binding;
        FragmentMyAccountBinding fragmentMyAccountBinding2 = null;
        if (fragmentMyAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding = null;
        }
        fragmentMyAccountBinding.btnAdresses.setBackgroundResource(R.drawable.background_custom_special_color);
        FragmentMyAccountBinding fragmentMyAccountBinding3 = this._binding;
        if (fragmentMyAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding3 = null;
        }
        fragmentMyAccountBinding3.btnPaymentMethods.setBackgroundResource(R.drawable.background_custom_special_color);
        FragmentMyAccountBinding fragmentMyAccountBinding4 = this._binding;
        if (fragmentMyAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding4 = null;
        }
        fragmentMyAccountBinding4.btnAdressesInvoices.setBackgroundResource(R.drawable.background_custom_special_color);
        FragmentMyAccountBinding fragmentMyAccountBinding5 = this._binding;
        if (fragmentMyAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding5 = null;
        }
        fragmentMyAccountBinding5.btnContract.setBackgroundResource(R.drawable.background_custom_special_color);
        FragmentMyAccountBinding fragmentMyAccountBinding6 = this._binding;
        if (fragmentMyAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyAccountBinding2 = fragmentMyAccountBinding6;
        }
        fragmentMyAccountBinding2.btnActiveNotifications.setBackgroundResource(R.drawable.background_custom_special_color);
        getAccountViewModel().getAccount();
        getAccountViewModel().getAccountData().observe(getViewLifecycleOwner(), new MyAccountFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<AccountData, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountData accountData) {
                invoke2(accountData);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AccountData accountData) {
                MyAccountFragment myAccountFragment = MyAccountFragment.this;
                Intrinsics.checkNotNull(accountData);
                myAccountFragment.initView(accountData);
            }
        }));
        getAccountViewModel().getAccountResource().observe(getViewLifecycleOwner(), new MyAccountFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AccountResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$onViewCreated$2

            /* compiled from: MyAccountFragment.kt */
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
                Resource<AccountResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyAccountFragment myAccountFragment = MyAccountFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myAccountFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myAccountFragment.endLoadingBehavior();
                        myAccountFragment.showError(myAccountFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        myAccountFragment.endLoadingBehavior();
                        contentIfNotHandled.getData();
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentMyAccountBinding fragmentMyAccountBinding = this._binding;
        FragmentMyAccountBinding fragmentMyAccountBinding2 = null;
        if (fragmentMyAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding = null;
        }
        fragmentMyAccountBinding.loader.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding3 = this._binding;
        if (fragmentMyAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding3 = null;
        }
        fragmentMyAccountBinding3.txtForenameSurnameValue.setVisibility(4);
        FragmentMyAccountBinding fragmentMyAccountBinding4 = this._binding;
        if (fragmentMyAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding4 = null;
        }
        fragmentMyAccountBinding4.txtEmailValue.setVisibility(4);
        FragmentMyAccountBinding fragmentMyAccountBinding5 = this._binding;
        if (fragmentMyAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding5 = null;
        }
        fragmentMyAccountBinding5.txtPhoneValue.setVisibility(4);
        FragmentMyAccountBinding fragmentMyAccountBinding6 = this._binding;
        if (fragmentMyAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding6 = null;
        }
        fragmentMyAccountBinding6.btnEditInformation.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding7 = this._binding;
        if (fragmentMyAccountBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding7 = null;
        }
        fragmentMyAccountBinding7.btnChangePassword.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding8 = this._binding;
        if (fragmentMyAccountBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding8 = null;
        }
        fragmentMyAccountBinding8.btnContract.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding9 = this._binding;
        if (fragmentMyAccountBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding9 = null;
        }
        fragmentMyAccountBinding9.btnAdresses.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding10 = this._binding;
        if (fragmentMyAccountBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding10 = null;
        }
        fragmentMyAccountBinding10.btnPaymentMethods.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding11 = this._binding;
        if (fragmentMyAccountBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding11 = null;
        }
        fragmentMyAccountBinding11.btnAdressesInvoices.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding12 = this._binding;
        if (fragmentMyAccountBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding12 = null;
        }
        fragmentMyAccountBinding12.imgEditInformation.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding13 = this._binding;
        if (fragmentMyAccountBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding13 = null;
        }
        fragmentMyAccountBinding13.imgChangePassword.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding14 = this._binding;
        if (fragmentMyAccountBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyAccountBinding2 = fragmentMyAccountBinding14;
        }
        fragmentMyAccountBinding2.btnActiveNotifications.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentMyAccountBinding fragmentMyAccountBinding = this._binding;
        FragmentMyAccountBinding fragmentMyAccountBinding2 = null;
        if (fragmentMyAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding = null;
        }
        fragmentMyAccountBinding.loader.setVisibility(8);
        FragmentMyAccountBinding fragmentMyAccountBinding3 = this._binding;
        if (fragmentMyAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding3 = null;
        }
        fragmentMyAccountBinding3.txtForenameSurnameValue.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding4 = this._binding;
        if (fragmentMyAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding4 = null;
        }
        fragmentMyAccountBinding4.txtEmailValue.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding5 = this._binding;
        if (fragmentMyAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding5 = null;
        }
        fragmentMyAccountBinding5.txtPhoneValue.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding6 = this._binding;
        if (fragmentMyAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding6 = null;
        }
        fragmentMyAccountBinding6.btnEditInformation.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding7 = this._binding;
        if (fragmentMyAccountBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding7 = null;
        }
        fragmentMyAccountBinding7.btnChangePassword.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding8 = this._binding;
        if (fragmentMyAccountBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding8 = null;
        }
        fragmentMyAccountBinding8.btnContract.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding9 = this._binding;
        if (fragmentMyAccountBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding9 = null;
        }
        fragmentMyAccountBinding9.btnAdresses.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding10 = this._binding;
        if (fragmentMyAccountBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding10 = null;
        }
        fragmentMyAccountBinding10.btnPaymentMethods.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding11 = this._binding;
        if (fragmentMyAccountBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding11 = null;
        }
        fragmentMyAccountBinding11.btnAdressesInvoices.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding12 = this._binding;
        if (fragmentMyAccountBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding12 = null;
        }
        fragmentMyAccountBinding12.imgEditInformation.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding13 = this._binding;
        if (fragmentMyAccountBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding13 = null;
        }
        fragmentMyAccountBinding13.imgChangePassword.setVisibility(0);
        FragmentMyAccountBinding fragmentMyAccountBinding14 = this._binding;
        if (fragmentMyAccountBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyAccountBinding2 = fragmentMyAccountBinding14;
        }
        fragmentMyAccountBinding2.btnActiveNotifications.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(final AccountData accountData) {
        String str;
        FragmentMyAccountBinding fragmentMyAccountBinding = this._binding;
        FragmentMyAccountBinding fragmentMyAccountBinding2 = null;
        if (fragmentMyAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding = null;
        }
        TextView textView = fragmentMyAccountBinding.txtForenameSurnameValue;
        if (accountData.getIndividual()) {
            str = getString(R.string.print_forename_surname, accountData.getForename(), accountData.getSurname());
        } else {
            String designation = accountData.getDesignation();
            if (designation == null) {
                designation = "";
            }
            str = designation;
        }
        textView.setText(str);
        FragmentMyAccountBinding fragmentMyAccountBinding3 = this._binding;
        if (fragmentMyAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding3 = null;
        }
        fragmentMyAccountBinding3.txtEmailValue.setText(accountData.getEmail());
        FragmentMyAccountBinding fragmentMyAccountBinding4 = this._binding;
        if (fragmentMyAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding4 = null;
        }
        fragmentMyAccountBinding4.txtPhoneValue.setText(accountData.getPhone());
        FragmentMyAccountBinding fragmentMyAccountBinding5 = this._binding;
        if (fragmentMyAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding5 = null;
        }
        fragmentMyAccountBinding5.btnEditInformation.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$1(AccountData.this, this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding6 = this._binding;
        if (fragmentMyAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding6 = null;
        }
        fragmentMyAccountBinding6.imgEditInformation.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$2(AccountData.this, this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding7 = this._binding;
        if (fragmentMyAccountBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding7 = null;
        }
        fragmentMyAccountBinding7.btnChangePassword.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$3(MyAccountFragment.this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding8 = this._binding;
        if (fragmentMyAccountBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding8 = null;
        }
        fragmentMyAccountBinding8.imgChangePassword.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$4(MyAccountFragment.this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding9 = this._binding;
        if (fragmentMyAccountBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding9 = null;
        }
        fragmentMyAccountBinding9.btnAdresses.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$5(MyAccountFragment.this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding10 = this._binding;
        if (fragmentMyAccountBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding10 = null;
        }
        fragmentMyAccountBinding10.btnPaymentMethods.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$6(MyAccountFragment.this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding11 = this._binding;
        if (fragmentMyAccountBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding11 = null;
        }
        fragmentMyAccountBinding11.btnAdressesInvoices.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$7(MyAccountFragment.this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding12 = this._binding;
        if (fragmentMyAccountBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyAccountBinding12 = null;
        }
        fragmentMyAccountBinding12.btnContract.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$8(AccountData.this, this, view);
            }
        });
        FragmentMyAccountBinding fragmentMyAccountBinding13 = this._binding;
        if (fragmentMyAccountBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyAccountBinding2 = fragmentMyAccountBinding13;
        }
        fragmentMyAccountBinding2.btnActiveNotifications.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyAccountFragment.initView$lambda$9(MyAccountFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(AccountData accountData, MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(accountData, "$accountData");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (accountData.getIndividual()) {
            this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToEditAccountFragment(accountData));
        } else {
            this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToEditCorporateAccountFragment(accountData));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(AccountData accountData, MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(accountData, "$accountData");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (accountData.getIndividual()) {
            this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToEditAccountFragment(accountData));
        } else {
            this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToEditCorporateAccountFragment(accountData));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToChangePasswordFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToChangePasswordFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToAddressesFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToDeletePaymentsMethodsFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(MyAccountFragmentDirections.INSTANCE.actionNavAccountToAddressesInvoicesFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(AccountData accountData, final MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(accountData, "$accountData");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (accountData.getIndividual()) {
            String string = this$0.getString(R.string.download_contrato);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this$0.showConfirmTitleDialog(string, "Tu contrato fue aceptado el día \n " + EasytripUtils.INSTANCE.convertStringToStringDifferentFormat(accountData.getContractAcceptedAt()), new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$initView$8$1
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
                    MyAccountFragment.this.downloadDocument();
                }
            });
            return;
        }
        String string2 = this$0.getString(R.string.download_contrato);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this$0.showConfirmDialog(string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$initView$8$2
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
                MyAccountFragment.this.downloadDocument();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$9(MyAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startActivity(this$0.intentToGoNotificationsSettings());
    }

    private final Intent intentToGoNotificationsSettings() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", requireContext().getPackageName());
        } else {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", requireContext().getPackageName());
            intent.putExtra("app_uid", requireContext().getApplicationInfo().uid);
        }
        return intent;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            if ((grantResults.length == 0) || grantResults[0] != 0) {
                return;
            }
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
        if (attachmentUri != null) {
            if (Intrinsics.areEqual(ShareInternalUtility.STAGING_PARAM, attachmentUri.getScheme())) {
                attachmentUri = FileProvider.getUriForFile(requireActivity(), "com.easytrip.user.provider", new File(attachmentUri.getPath()));
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(attachmentUri, attachmentMimeType);
            intent.setFlags(1);
            try {
                context.startActivity(intent);
                FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
                Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
                ParametersBuilder parametersBuilder = new ParametersBuilder();
                parametersBuilder.param("contract_was_downloaded", "Se descargó un contrato");
                firebaseAnalytics.logEvent("contract_was_downloaded", parametersBuilder.getZza());
            } catch (ActivityNotFoundException unused) {
                String string = getString(R.string.cant_download_contract);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showError(string);
            }
        }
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

    public MyAccountFragment() {
        final MyAccountFragment myAccountFragment = this;
        final Function0 function0 = null;
        this.accountViewModel = FragmentViewModelLazyKt.createViewModelLazy(myAccountFragment, Reflection.getOrCreateKotlinClass(AccountViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? myAccountFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.MyAccountFragment$accountViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyAccountFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AccountViewModelFactory(new TokenManager(requireContext));
            }
        });
    }
}
