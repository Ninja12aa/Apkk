package com.easytrip.user.ui.fragments.home.myHistoryBilling;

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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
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
import com.easytrip.user.cases.billCancel.CancelBillFormState;
import com.easytrip.user.cases.billCancel.CancelBillViewModel;
import com.easytrip.user.cases.billCancel.CancelBillViewModelFactory;
import com.easytrip.user.cases.downloadBillDetail.SelectDownloadBillDetailViewModel;
import com.easytrip.user.cases.invoicesCancelReasons.InvoicesCancelReasonsViewModel;
import com.easytrip.user.cases.invoicesCancelReasons.InvoicesCancelReasonsViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.billCancel.CancelBillResponse;
import com.easytrip.user.core.models.billingInvoices.AccountInvoice;
import com.easytrip.user.core.models.invoicesCancelReasons.InvoicesCancelReasonsResponse;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentBillDetailBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.share.internal.ShareInternalUtility;
import com.huawei.location.lite.common.util.PermissionUtil;
import java.io.File;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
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

/* compiled from: BillDetailFragment.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001aH\u0002J\b\u0010 \u001a\u00020\u001aH\u0002J\u001c\u0010!\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u001cH\u0002J\u001c\u0010%\u001a\u00020\u001a2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0'H\u0002J\b\u0010(\u001a\u00020\u001aH\u0002J\b\u0010)\u001a\u00020\u001aH\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\u0012\u0010+\u001a\u00020\u001a2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J&\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J-\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u0002062\u000e\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c082\u0006\u00109\u001a\u00020:H\u0016¢\u0006\u0002\u0010;J\b\u0010<\u001a\u00020\u001aH\u0016J\b\u0010=\u001a\u00020\u001aH\u0016J\b\u0010>\u001a\u00020\u001aH\u0016J\u001a\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020/2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J \u0010A\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u001cH\u0002J\u0018\u0010A\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\u0006\u0010E\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u00020\u001a2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010H\u001a\u00020\u001cH\u0002J\b\u0010I\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017¨\u0006J"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/BillDetailFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentBillDetailBinding;", "accountInvoice", "Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", "attachmentDownloadCompleteReceive", "Landroid/content/BroadcastReceiver;", "cancelBillViewModel", "Lcom/easytrip/user/cases/billCancel/CancelBillViewModel;", "getCancelBillViewModel", "()Lcom/easytrip/user/cases/billCancel/CancelBillViewModel;", "cancelBillViewModel$delegate", "Lkotlin/Lazy;", "invoicesCancelReasonsViewModel", "Lcom/easytrip/user/cases/invoicesCancelReasons/InvoicesCancelReasonsViewModel;", "getInvoicesCancelReasonsViewModel", "()Lcom/easytrip/user/cases/invoicesCancelReasons/InvoicesCancelReasonsViewModel;", "invoicesCancelReasonsViewModel$delegate", "selectDownloadBillDetailViewModel", "Lcom/easytrip/user/cases/downloadBillDetail/SelectDownloadBillDetailViewModel;", "getSelectDownloadBillDetailViewModel", "()Lcom/easytrip/user/cases/downloadBillDetail/SelectDownloadBillDetailViewModel;", "selectDownloadBillDetailViewModel$delegate", "beginLoadingBehavior", "", "convertToMoneyFormat", "", "double", "", "downloadDocument", "endLoadingBehavior", "getAppNameFromPkgName", "context", "Landroid/content/Context;", "Packagename", "initSpinnerInvoicesCancelReasons", "invoicesCancelReasonsData", "", "initView", "isBillCancelled", "nameFile", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "onStart", "onStop", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "openDownloadedAttachment", "attachmentUri", "Landroid/net/Uri;", "attachmentMimeType", "downloadId", "", "requestPermission", "urlToDownload", "validatePermissions", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillDetailFragment extends BaseFragment {
    private FragmentBillDetailBinding _binding;
    private AccountInvoice accountInvoice;
    private BroadcastReceiver attachmentDownloadCompleteReceive;

    /* renamed from: cancelBillViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cancelBillViewModel;

    /* renamed from: invoicesCancelReasonsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy invoicesCancelReasonsViewModel;

    /* renamed from: selectDownloadBillDetailViewModel$delegate, reason: from kotlin metadata */
    private final Lazy selectDownloadBillDetailViewModel;

    private final CancelBillViewModel getCancelBillViewModel() {
        return (CancelBillViewModel) this.cancelBillViewModel.getValue();
    }

    private final InvoicesCancelReasonsViewModel getInvoicesCancelReasonsViewModel() {
        return (InvoicesCancelReasonsViewModel) this.invoicesCancelReasonsViewModel.getValue();
    }

    private final SelectDownloadBillDetailViewModel getSelectDownloadBillDetailViewModel() {
        return (SelectDownloadBillDetailViewModel) this.selectDownloadBillDetailViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountInvoice = (AccountInvoice) requireArguments().get("accountInvoice");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_bill_detail, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentBillDetailBinding fragmentBillDetailBinding = (FragmentBillDetailBinding) inflate;
        this._binding = fragmentBillDetailBinding;
        if (fragmentBillDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding = null;
        }
        return fragmentBillDetailBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getCancelBillViewModel().getCancelBillFormStateResource().observe(getViewLifecycleOwner(), new BillDetailFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<CancelBillFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CancelBillFormState cancelBillFormState) {
                invoke2(cancelBillFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CancelBillFormState cancelBillFormState) {
                FragmentBillDetailBinding fragmentBillDetailBinding;
                fragmentBillDetailBinding = BillDetailFragment.this._binding;
                if (fragmentBillDetailBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentBillDetailBinding = null;
                }
                fragmentBillDetailBinding.btnCancel.setEnabled(cancelBillFormState.isDataValid());
            }
        }));
        getCancelBillViewModel().getCancelBillResource().observe(getViewLifecycleOwner(), new BillDetailFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CancelBillResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$onViewCreated$2

            /* compiled from: BillDetailFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CancelBillResponse>> event) {
                invoke2((Event<Resource<CancelBillResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CancelBillResponse>> event) {
                Resource<CancelBillResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    BillDetailFragment billDetailFragment = BillDetailFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        billDetailFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        billDetailFragment.isBillCancelled();
                        billDetailFragment.showError(billDetailFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    billDetailFragment.isBillCancelled();
                    if (contentIfNotHandled.getData() != null) {
                        FragmentKt.findNavController(billDetailFragment).popBackStack();
                        String string = billDetailFragment.getString(R.string.title_completed_bill_automatic);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = billDetailFragment.getString(R.string.message_completed_cancel_bill);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String string3 = billDetailFragment.getString(R.string.close_bill_automatic);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        billDetailFragment.showConfirmTitleDialogSucessBillAutomatic(string, string2, string3);
                    }
                }
            }
        }));
    }

    private final void initView() {
        String str;
        String invoiceTime;
        AccountInvoice accountInvoice = this.accountInvoice;
        if (accountInvoice != null) {
            getCancelBillViewModel().setId(String.valueOf(accountInvoice.getInvoiceID()));
            getSelectDownloadBillDetailViewModel().setBillID(String.valueOf(accountInvoice.getInvoiceID()));
        }
        FragmentBillDetailBinding fragmentBillDetailBinding = this._binding;
        FragmentBillDetailBinding fragmentBillDetailBinding2 = null;
        if (fragmentBillDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding = null;
        }
        fragmentBillDetailBinding.setLifecycleOwner(this);
        FragmentBillDetailBinding fragmentBillDetailBinding3 = this._binding;
        if (fragmentBillDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding3 = null;
        }
        fragmentBillDetailBinding3.setViewModel(getCancelBillViewModel());
        FragmentBillDetailBinding fragmentBillDetailBinding4 = this._binding;
        if (fragmentBillDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding4 = null;
        }
        TextView textView = fragmentBillDetailBinding4.txtValueId;
        AccountInvoice accountInvoice2 = this.accountInvoice;
        textView.setText(String.valueOf(accountInvoice2 != null ? Long.valueOf(accountInvoice2.getInvoiceID()) : null));
        FragmentBillDetailBinding fragmentBillDetailBinding5 = this._binding;
        if (fragmentBillDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding5 = null;
        }
        TextView textView2 = fragmentBillDetailBinding5.txtValueHour;
        EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
        AccountInvoice accountInvoice3 = this.accountInvoice;
        String str2 = "";
        if (accountInvoice3 == null || (str = accountInvoice3.getInvoiceTime()) == null) {
            str = "";
        }
        textView2.setText(companion.convertStringToHour(str));
        FragmentBillDetailBinding fragmentBillDetailBinding6 = this._binding;
        if (fragmentBillDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding6 = null;
        }
        TextView textView3 = fragmentBillDetailBinding6.txtValueDate;
        EasytripUtils.Companion companion2 = EasytripUtils.INSTANCE;
        AccountInvoice accountInvoice4 = this.accountInvoice;
        if (accountInvoice4 != null && (invoiceTime = accountInvoice4.getInvoiceTime()) != null) {
            str2 = invoiceTime;
        }
        textView3.setText(companion2.convertStringToDate(str2));
        FragmentBillDetailBinding fragmentBillDetailBinding7 = this._binding;
        if (fragmentBillDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding7 = null;
        }
        TextView textView4 = fragmentBillDetailBinding7.txtValueAmount;
        AccountInvoice accountInvoice5 = this.accountInvoice;
        textView4.setText(convertToMoneyFormat(accountInvoice5 != null ? accountInvoice5.getAmount() : 0.0d));
        FragmentBillDetailBinding fragmentBillDetailBinding8 = this._binding;
        if (fragmentBillDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding8 = null;
        }
        fragmentBillDetailBinding8.btnDownloadPdf.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillDetailFragment.initView$lambda$2(BillDetailFragment.this, view);
            }
        });
        FragmentBillDetailBinding fragmentBillDetailBinding9 = this._binding;
        if (fragmentBillDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding9 = null;
        }
        fragmentBillDetailBinding9.btnDownloadXml.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillDetailFragment.initView$lambda$3(BillDetailFragment.this, view);
            }
        });
        FragmentBillDetailBinding fragmentBillDetailBinding10 = this._binding;
        if (fragmentBillDetailBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentBillDetailBinding2 = fragmentBillDetailBinding10;
        }
        fragmentBillDetailBinding2.btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BillDetailFragment.initView$lambda$4(BillDetailFragment.this, view);
            }
        });
        isBillCancelled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(BillDetailFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getSelectDownloadBillDetailViewModel().setSelectedDoc2Download(0);
        this$0.validatePermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(BillDetailFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getSelectDownloadBillDetailViewModel().setSelectedDoc2Download(1);
        this$0.validatePermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(BillDetailFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getCancelBillViewModel().cancelBill();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void isBillCancelled() {
        FragmentBillDetailBinding fragmentBillDetailBinding = this._binding;
        FragmentBillDetailBinding fragmentBillDetailBinding2 = null;
        if (fragmentBillDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding = null;
        }
        fragmentBillDetailBinding.loader.setVisibility(8);
        FragmentBillDetailBinding fragmentBillDetailBinding3 = this._binding;
        if (fragmentBillDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding3 = null;
        }
        fragmentBillDetailBinding3.cardBillDetail.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding4 = this._binding;
        if (fragmentBillDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding4 = null;
        }
        fragmentBillDetailBinding4.cardBillDetail.setEnabled(true);
        FragmentBillDetailBinding fragmentBillDetailBinding5 = this._binding;
        if (fragmentBillDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding5 = null;
        }
        fragmentBillDetailBinding5.btnDownloadPdf.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding6 = this._binding;
        if (fragmentBillDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding6 = null;
        }
        fragmentBillDetailBinding6.btnDownloadXml.setVisibility(0);
        AccountInvoice accountInvoice = this.accountInvoice;
        if (Intrinsics.areEqual(accountInvoice != null ? accountInvoice.getStatus() : null, AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED)) {
            FragmentBillDetailBinding fragmentBillDetailBinding7 = this._binding;
            if (fragmentBillDetailBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentBillDetailBinding7 = null;
            }
            fragmentBillDetailBinding7.txtTitleLabel.setVisibility(8);
            FragmentBillDetailBinding fragmentBillDetailBinding8 = this._binding;
            if (fragmentBillDetailBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentBillDetailBinding8 = null;
            }
            fragmentBillDetailBinding8.reasonCancellationInputLayout.setVisibility(8);
            FragmentBillDetailBinding fragmentBillDetailBinding9 = this._binding;
            if (fragmentBillDetailBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentBillDetailBinding9 = null;
            }
            fragmentBillDetailBinding9.commentCancellationInputLayout.setVisibility(8);
            FragmentBillDetailBinding fragmentBillDetailBinding10 = this._binding;
            if (fragmentBillDetailBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentBillDetailBinding2 = fragmentBillDetailBinding10;
            }
            fragmentBillDetailBinding2.btnCancel.setVisibility(8);
            return;
        }
        FragmentBillDetailBinding fragmentBillDetailBinding11 = this._binding;
        if (fragmentBillDetailBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding11 = null;
        }
        fragmentBillDetailBinding11.txtTitleLabel.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding12 = this._binding;
        if (fragmentBillDetailBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding12 = null;
        }
        fragmentBillDetailBinding12.reasonCancellationInputLayout.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding13 = this._binding;
        if (fragmentBillDetailBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding13 = null;
        }
        fragmentBillDetailBinding13.commentCancellationInputLayout.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding14 = this._binding;
        if (fragmentBillDetailBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentBillDetailBinding2 = fragmentBillDetailBinding14;
        }
        fragmentBillDetailBinding2.btnCancel.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AccountInvoice accountInvoice = this.accountInvoice;
        if (!Intrinsics.areEqual(accountInvoice != null ? accountInvoice.getStatus() : null, AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED)) {
            getInvoicesCancelReasonsViewModel().getInvoicesCancelReasons();
        }
        getInvoicesCancelReasonsViewModel().getInvoicesCancelReasonsResource().observe(getViewLifecycleOwner(), new BillDetailFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends InvoicesCancelReasonsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$onResume$1

            /* compiled from: BillDetailFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends InvoicesCancelReasonsResponse>> event) {
                invoke2((Event<Resource<InvoicesCancelReasonsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<InvoicesCancelReasonsResponse>> event) {
                Map<String, String> data;
                Resource<InvoicesCancelReasonsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    BillDetailFragment billDetailFragment = BillDetailFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        billDetailFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        billDetailFragment.isBillCancelled();
                        billDetailFragment.showError(billDetailFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        billDetailFragment.isBillCancelled();
                        InvoicesCancelReasonsResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        billDetailFragment.initSpinnerInvoicesCancelReasons(data);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerInvoicesCancelReasons(final Map<String, String> invoicesCancelReasonsData) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toMutableList((Collection) invoicesCancelReasonsData.values()));
        FragmentBillDetailBinding fragmentBillDetailBinding = this._binding;
        FragmentBillDetailBinding fragmentBillDetailBinding2 = null;
        if (fragmentBillDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding = null;
        }
        fragmentBillDetailBinding.reasonCancellationAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentBillDetailBinding fragmentBillDetailBinding3 = this._binding;
        if (fragmentBillDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentBillDetailBinding2 = fragmentBillDetailBinding3;
        }
        fragmentBillDetailBinding2.reasonCancellationAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                BillDetailFragment.initSpinnerInvoicesCancelReasons$lambda$5(invoicesCancelReasonsData, this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerInvoicesCancelReasons$lambda$5(Map invoicesCancelReasonsData, BillDetailFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(invoicesCancelReasonsData, "$invoicesCancelReasonsData");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = (String) CollectionsKt.toMutableList((Collection) invoicesCancelReasonsData.keySet()).get(i);
        if (str != null) {
            this$0.getCancelBillViewModel().setReason(str);
        }
    }

    private final void endLoadingBehavior() {
        FragmentBillDetailBinding fragmentBillDetailBinding = this._binding;
        FragmentBillDetailBinding fragmentBillDetailBinding2 = null;
        if (fragmentBillDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding = null;
        }
        fragmentBillDetailBinding.loader.setVisibility(8);
        FragmentBillDetailBinding fragmentBillDetailBinding3 = this._binding;
        if (fragmentBillDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding3 = null;
        }
        fragmentBillDetailBinding3.cardBillDetail.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding4 = this._binding;
        if (fragmentBillDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding4 = null;
        }
        fragmentBillDetailBinding4.cardBillDetail.setEnabled(true);
        FragmentBillDetailBinding fragmentBillDetailBinding5 = this._binding;
        if (fragmentBillDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding5 = null;
        }
        fragmentBillDetailBinding5.btnDownloadPdf.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding6 = this._binding;
        if (fragmentBillDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding6 = null;
        }
        fragmentBillDetailBinding6.btnDownloadXml.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding7 = this._binding;
        if (fragmentBillDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding7 = null;
        }
        fragmentBillDetailBinding7.txtTitleLabel.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding8 = this._binding;
        if (fragmentBillDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding8 = null;
        }
        fragmentBillDetailBinding8.reasonCancellationInputLayout.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding9 = this._binding;
        if (fragmentBillDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding9 = null;
        }
        fragmentBillDetailBinding9.commentCancellationInputLayout.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding10 = this._binding;
        if (fragmentBillDetailBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentBillDetailBinding2 = fragmentBillDetailBinding10;
        }
        fragmentBillDetailBinding2.btnCancel.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentBillDetailBinding fragmentBillDetailBinding = this._binding;
        FragmentBillDetailBinding fragmentBillDetailBinding2 = null;
        if (fragmentBillDetailBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding = null;
        }
        fragmentBillDetailBinding.loader.setVisibility(0);
        FragmentBillDetailBinding fragmentBillDetailBinding3 = this._binding;
        if (fragmentBillDetailBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding3 = null;
        }
        fragmentBillDetailBinding3.cardBillDetail.setVisibility(4);
        FragmentBillDetailBinding fragmentBillDetailBinding4 = this._binding;
        if (fragmentBillDetailBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding4 = null;
        }
        fragmentBillDetailBinding4.cardBillDetail.setEnabled(false);
        FragmentBillDetailBinding fragmentBillDetailBinding5 = this._binding;
        if (fragmentBillDetailBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding5 = null;
        }
        fragmentBillDetailBinding5.btnDownloadPdf.setVisibility(8);
        FragmentBillDetailBinding fragmentBillDetailBinding6 = this._binding;
        if (fragmentBillDetailBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding6 = null;
        }
        fragmentBillDetailBinding6.btnDownloadXml.setVisibility(8);
        FragmentBillDetailBinding fragmentBillDetailBinding7 = this._binding;
        if (fragmentBillDetailBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding7 = null;
        }
        fragmentBillDetailBinding7.txtTitleLabel.setVisibility(8);
        FragmentBillDetailBinding fragmentBillDetailBinding8 = this._binding;
        if (fragmentBillDetailBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding8 = null;
        }
        fragmentBillDetailBinding8.reasonCancellationInputLayout.setVisibility(8);
        FragmentBillDetailBinding fragmentBillDetailBinding9 = this._binding;
        if (fragmentBillDetailBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentBillDetailBinding9 = null;
        }
        fragmentBillDetailBinding9.commentCancellationInputLayout.setVisibility(8);
        FragmentBillDetailBinding fragmentBillDetailBinding10 = this._binding;
        if (fragmentBillDetailBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentBillDetailBinding2 = fragmentBillDetailBinding10;
        }
        fragmentBillDetailBinding2.btnCancel.setVisibility(8);
    }

    private final String convertToMoneyFormat(double r4) {
        try {
            String format = NumberFormat.getCurrencyInstance(new Locale("es", "MX")).format(r4 / 100);
            Intrinsics.checkNotNull(format);
            return format;
        } catch (Exception unused) {
            return "$0.00";
        }
    }

    private final void validatePermissions() {
        if (ContextCompat.checkSelfPermission(requireContext(), PermissionUtil.WRITE_EXTERNAL_PERMISSION) != 0) {
            requestPermissions(new String[]{PermissionUtil.WRITE_EXTERNAL_PERMISSION}, 1);
        } else {
            downloadDocument();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            requestPermission(grantResults);
        }
    }

    private final void requestPermission(int[] grantResults) {
        if (grantResults[0] == 0 && ContextCompat.checkSelfPermission(requireContext(), PermissionUtil.WRITE_EXTERNAL_PERMISSION) == 0) {
            downloadDocument();
        }
    }

    private final void downloadDocument() {
        ApplicationInfo applicationInfo;
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(urlToDownload()));
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        request.addRequestHeader("Authorization", "Bearer " + new TokenManager(requireContext).getTokenAuthenticated());
        Context requireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
        Context context = getContext();
        request.setTitle(getAppNameFromPkgName(requireContext2, (context == null || (applicationInfo = context.getApplicationInfo()) == null) ? null : applicationInfo.packageName));
        request.setDescription(getString(R.string.downloading));
        request.setNotificationVisibility(1);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, nameFile());
        Toast.makeText(requireContext(), getString(R.string.downloading), 1).show();
        Object systemService = requireActivity().getSystemService("download");
        DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
        if (downloadManager != null) {
            downloadManager.enqueue(request);
        }
    }

    private final String urlToDownload() {
        if (getSelectDownloadBillDetailViewModel().getSelectedDoc2Download() == 0) {
            return getSelectDownloadBillDetailViewModel().getUrlDownloadPDF();
        }
        return getSelectDownloadBillDetailViewModel().getUrlDownloadXML();
    }

    private final String nameFile() {
        String string;
        if (getSelectDownloadBillDetailViewModel().getSelectedDoc2Download() == 0) {
            string = getString(R.string.eastytrip_name_billing_pdf, getSelectDownloadBillDetailViewModel().getBillID());
        } else {
            string = getString(R.string.eastytrip_name_billing_xml, getSelectDownloadBillDetailViewModel().getBillID());
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    private final String getAppNameFromPkgName(Context context, String Packagename) {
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
            String string2 = query2.getString(query2.getColumnIndex("media_type"));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (i == 8 && string != null) {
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
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(attachmentUri, attachmentMimeType);
                intent.setFlags(1);
                context.startActivity(intent);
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

    public BillDetailFragment() {
        final BillDetailFragment billDetailFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$cancelBillViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = BillDetailFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CancelBillViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$2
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
        this.cancelBillViewModel = FragmentViewModelLazyKt.createViewModelLazy(billDetailFragment, Reflection.getOrCreateKotlinClass(CancelBillViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$invoicesCancelReasonsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = BillDetailFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new InvoicesCancelReasonsViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.invoicesCancelReasonsViewModel = FragmentViewModelLazyKt.createViewModelLazy(billDetailFragment, Reflection.getOrCreateKotlinClass(InvoicesCancelReasonsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$9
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
        final Function0<Fragment> function06 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.selectDownloadBillDetailViewModel = FragmentViewModelLazyKt.createViewModelLazy(billDetailFragment, Reflection.getOrCreateKotlinClass(SelectDownloadBillDetailViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$14
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function07 = Function0.this;
                if (function07 != null && (creationExtras = (CreationExtras) function07.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy3);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$special$$inlined$viewModels$default$15
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy3);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? Fragment.this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.attachmentDownloadCompleteReceive = new BroadcastReceiver() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.BillDetailFragment$attachmentDownloadCompleteReceive$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("android.intent.action.DOWNLOAD_COMPLETE", intent.getAction())) {
                    long longExtra = intent.getLongExtra("extra_download_id", 0L);
                    try {
                        BillDetailFragment billDetailFragment2 = BillDetailFragment.this;
                        Context requireContext = billDetailFragment2.requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        billDetailFragment2.openDownloadedAttachment(requireContext, longExtra);
                        return;
                    } catch (Exception unused) {
                        BillDetailFragment billDetailFragment3 = BillDetailFragment.this;
                        String string = billDetailFragment3.getString(R.string.cant_download_contract);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        billDetailFragment3.showError(string);
                        return;
                    }
                }
                BillDetailFragment billDetailFragment4 = BillDetailFragment.this;
                String string2 = billDetailFragment4.getString(R.string.error_request);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                billDetailFragment4.showError(string2);
            }
        };
    }
}
