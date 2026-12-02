package com.easytrip.user.ui.fragments.home.myHistoryBilling;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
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
import com.easytrip.user.cases.billAutomatic.BillAutomaticDesactiveViewModel;
import com.easytrip.user.cases.billAutomatic.BillAutomaticDesactiveViewModelFactory;
import com.easytrip.user.cases.billAutomatic.BillAutomaticFormState;
import com.easytrip.user.cases.billAutomatic.BillAutomaticStatusViewModel;
import com.easytrip.user.cases.billAutomatic.BillAutomaticStatusViewModelFactory;
import com.easytrip.user.cases.billAutomatic.BillAutomaticViewModel;
import com.easytrip.user.cases.billAutomatic.BillAutomaticViewModelFactory;
import com.easytrip.user.cases.billAutomaticPeriods.BillAutomaticPeriodsViewModel;
import com.easytrip.user.cases.billAutomaticPeriods.BillAutomaticPeriodsViewModelFactory;
import com.easytrip.user.cases.billingRFC.BillingRFCViewModel;
import com.easytrip.user.cases.billingRFC.BillingRFCViewModelFactory;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticDeleteResponse;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticResponse;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticStatusData;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticStatusResponse;
import com.easytrip.user.core.models.billAutomaticPeriods.BillAutomaticPeriodsResponse;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.easytrip.user.core.models.billingRFC.BillingRFCResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentConfigAutomaticBillingBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* compiled from: ConfigAutomaticBillingFragment.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\b\u0010$\u001a\u00020 H\u0002J\b\u0010%\u001a\u00020 H\u0002J\b\u0010&\u001a\u00020 H\u0002J\b\u0010'\u001a\u00020 H\u0002J\b\u0010(\u001a\u00020 H\u0002J\u0016\u0010)\u001a\u00020 2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002J\u0016\u0010-\u001a\u00020 2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H\u0002J\u0012\u00101\u001a\u00020 2\b\u00102\u001a\u0004\u0018\u000103H\u0002J$\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020 H\u0016J\u001a\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0010\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020 2\u0006\u0010@\u001a\u00020AH\u0002J\b\u0010C\u001a\u00020 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001c\u0010\u001d¨\u0006D"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/ConfigAutomaticBillingFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentConfigAutomaticBillingBinding;", "billAutomaticDesactiveViewModel", "Lcom/easytrip/user/cases/billAutomatic/BillAutomaticDesactiveViewModel;", "getBillAutomaticDesactiveViewModel", "()Lcom/easytrip/user/cases/billAutomatic/BillAutomaticDesactiveViewModel;", "billAutomaticDesactiveViewModel$delegate", "Lkotlin/Lazy;", "billAutomaticStatusViewModel", "Lcom/easytrip/user/cases/billAutomatic/BillAutomaticStatusViewModel;", "getBillAutomaticStatusViewModel", "()Lcom/easytrip/user/cases/billAutomatic/BillAutomaticStatusViewModel;", "billAutomaticStatusViewModel$delegate", "billAutomaticViewModel", "Lcom/easytrip/user/cases/billAutomatic/BillAutomaticViewModel;", "getBillAutomaticViewModel", "()Lcom/easytrip/user/cases/billAutomatic/BillAutomaticViewModel;", "billAutomaticViewModel$delegate", "billingPeriodsViewModel", "Lcom/easytrip/user/cases/billAutomaticPeriods/BillAutomaticPeriodsViewModel;", "getBillingPeriodsViewModel", "()Lcom/easytrip/user/cases/billAutomaticPeriods/BillAutomaticPeriodsViewModel;", "billingPeriodsViewModel$delegate", "billingRFCViewModel", "Lcom/easytrip/user/cases/billingRFC/BillingRFCViewModel;", "getBillingRFCViewModel", "()Lcom/easytrip/user/cases/billingRFC/BillingRFCViewModel;", "billingRFCViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorSpinnerPeriods", "beginLoadingBehaviorSpinnerRFC", "beginLoadingBehaviorStatus", "endLoadingBehavior", "endLoadingBehaviorSpinnerPeriods", "endLoadingBehaviorSpinnerRFC", "endLoadingBehaviorStatus", "hideButtonCancel", "initSpinnerPeriods", "peridos", "", "", "initSpinnerRFC", "accountRFCList", "", "Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;", "initView", "billAutomaticStatusResponse", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusResponse;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setBillViewModelAndSpinnerPeriod", "billAutomaticStatusData", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticStatusData;", "setBillViewModelAndSpinnerRFC", "showButtonDesactive", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ConfigAutomaticBillingFragment extends BaseFragment {
    private FragmentConfigAutomaticBillingBinding _binding;

    /* renamed from: billAutomaticDesactiveViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billAutomaticDesactiveViewModel;

    /* renamed from: billAutomaticStatusViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billAutomaticStatusViewModel;

    /* renamed from: billAutomaticViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billAutomaticViewModel;

    /* renamed from: billingPeriodsViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billingPeriodsViewModel;

    /* renamed from: billingRFCViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billingRFCViewModel;

    private final BillAutomaticViewModel getBillAutomaticViewModel() {
        return (BillAutomaticViewModel) this.billAutomaticViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillAutomaticStatusViewModel getBillAutomaticStatusViewModel() {
        return (BillAutomaticStatusViewModel) this.billAutomaticStatusViewModel.getValue();
    }

    private final BillingRFCViewModel getBillingRFCViewModel() {
        return (BillingRFCViewModel) this.billingRFCViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillAutomaticPeriodsViewModel getBillingPeriodsViewModel() {
        return (BillAutomaticPeriodsViewModel) this.billingPeriodsViewModel.getValue();
    }

    private final BillAutomaticDesactiveViewModel getBillAutomaticDesactiveViewModel() {
        return (BillAutomaticDesactiveViewModel) this.billAutomaticDesactiveViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_config_automatic_billing, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = (FragmentConfigAutomaticBillingBinding) inflate;
        this._binding = fragmentConfigAutomaticBillingBinding;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        View root = fragmentConfigAutomaticBillingBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getBillAutomaticStatusViewModel().getBillAutomaticResource().observe(getViewLifecycleOwner(), new ConfigAutomaticBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillAutomaticStatusResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$onViewCreated$1

            /* compiled from: ConfigAutomaticBillingFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BillAutomaticStatusResponse>> event) {
                invoke2((Event<Resource<BillAutomaticStatusResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BillAutomaticStatusResponse>> event) {
                Resource<BillAutomaticStatusResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ConfigAutomaticBillingFragment configAutomaticBillingFragment = ConfigAutomaticBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        configAutomaticBillingFragment.beginLoadingBehaviorStatus();
                        return;
                    }
                    if (i == 2) {
                        configAutomaticBillingFragment.endLoadingBehaviorStatus();
                        if (contentIfNotHandled.getCode() == 422) {
                            configAutomaticBillingFragment.initView(null);
                            return;
                        } else {
                            configAutomaticBillingFragment.showError(configAutomaticBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                            return;
                        }
                    }
                    if (i != 3) {
                        return;
                    }
                    configAutomaticBillingFragment.endLoadingBehaviorStatus();
                    BillAutomaticStatusResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        configAutomaticBillingFragment.initView(data);
                    }
                }
            }
        }));
        getBillAutomaticViewModel().getBillAutomaticFormStateResource().observe(getViewLifecycleOwner(), new ConfigAutomaticBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<BillAutomaticFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$onViewCreated$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillAutomaticFormState billAutomaticFormState) {
                invoke2(billAutomaticFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BillAutomaticFormState billAutomaticFormState) {
                FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding;
                fragmentConfigAutomaticBillingBinding = ConfigAutomaticBillingFragment.this._binding;
                if (fragmentConfigAutomaticBillingBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentConfigAutomaticBillingBinding = null;
                }
                fragmentConfigAutomaticBillingBinding.btnContinue.setEnabled(billAutomaticFormState.isDataValid());
            }
        }));
        getBillAutomaticViewModel().getBillAutomaticResource().observe(getViewLifecycleOwner(), new ConfigAutomaticBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillAutomaticResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$onViewCreated$3

            /* compiled from: ConfigAutomaticBillingFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BillAutomaticResponse>> event) {
                invoke2((Event<Resource<BillAutomaticResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BillAutomaticResponse>> event) {
                Resource<BillAutomaticResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ConfigAutomaticBillingFragment configAutomaticBillingFragment = ConfigAutomaticBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        configAutomaticBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        configAutomaticBillingFragment.endLoadingBehavior();
                        configAutomaticBillingFragment.showError(configAutomaticBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    configAutomaticBillingFragment.endLoadingBehavior();
                    BillAutomaticResponse data = contentIfNotHandled.getData();
                    if (data == null || !data.getSuccess()) {
                        return;
                    }
                    FragmentKt.findNavController(configAutomaticBillingFragment).popBackStack();
                    String string = configAutomaticBillingFragment.getString(R.string.title_completed_bill_automatic);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = configAutomaticBillingFragment.getString(R.string.message_completed_bill_automatic);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = configAutomaticBillingFragment.getString(R.string.close_bill_automatic);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    configAutomaticBillingFragment.showConfirmTitleDialogSucessBillAutomatic(string, string2, string3);
                }
            }
        }));
        getBillAutomaticDesactiveViewModel().getBillAutomaticDeleteResource().observe(getViewLifecycleOwner(), new ConfigAutomaticBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillAutomaticDeleteResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$onViewCreated$4

            /* compiled from: ConfigAutomaticBillingFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BillAutomaticDeleteResponse>> event) {
                invoke2((Event<Resource<BillAutomaticDeleteResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BillAutomaticDeleteResponse>> event) {
                Resource<BillAutomaticDeleteResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ConfigAutomaticBillingFragment configAutomaticBillingFragment = ConfigAutomaticBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        configAutomaticBillingFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        configAutomaticBillingFragment.endLoadingBehavior();
                        configAutomaticBillingFragment.showError(configAutomaticBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    configAutomaticBillingFragment.endLoadingBehavior();
                    BillAutomaticDeleteResponse data = contentIfNotHandled.getData();
                    if (data == null || !data.getSuccess()) {
                        return;
                    }
                    FragmentKt.findNavController(configAutomaticBillingFragment).popBackStack();
                    String string = configAutomaticBillingFragment.getString(R.string.title_completed_bill_automatic);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = configAutomaticBillingFragment.getString(R.string.message_completed_bill_automatic_desactived);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = configAutomaticBillingFragment.getString(R.string.close_bill_automatic);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    configAutomaticBillingFragment.showConfirmTitleDialogSucessBillAutomatic(string, string2, string3);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initView(BillAutomaticStatusResponse billAutomaticStatusResponse) {
        String message;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfigAutomaticBillingFragment.initView$lambda$0(ConfigAutomaticBillingFragment.this, view);
            }
        });
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding3 = null;
        }
        fragmentConfigAutomaticBillingBinding3.btnAddRfc.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfigAutomaticBillingFragment.initView$lambda$1(ConfigAutomaticBillingFragment.this, view);
            }
        });
        if (!(billAutomaticStatusResponse != null ? Intrinsics.areEqual((Object) billAutomaticStatusResponse.getSuccess(), (Object) true) : false)) {
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding4 = this._binding;
            if (fragmentConfigAutomaticBillingBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentConfigAutomaticBillingBinding4 = null;
            }
            fragmentConfigAutomaticBillingBinding4.txtSubtitleValue.setTextColor(-65536);
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding5 = this._binding;
            if (fragmentConfigAutomaticBillingBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentConfigAutomaticBillingBinding5 = null;
            }
            fragmentConfigAutomaticBillingBinding5.txtSubtitleValue.setText((billAutomaticStatusResponse == null || (message = billAutomaticStatusResponse.getMessage()) == null) ? getString(R.string.message_desactived_bill_automatic) : message);
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding6 = this._binding;
            if (fragmentConfigAutomaticBillingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding6;
            }
            fragmentConfigAutomaticBillingBinding2.btnContinue.setText(getString(R.string.activar));
            hideButtonCancel();
            return;
        }
        BillAutomaticStatusData data = billAutomaticStatusResponse.getData();
        if (data != null) {
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding7 = this._binding;
            if (fragmentConfigAutomaticBillingBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentConfigAutomaticBillingBinding7 = null;
            }
            fragmentConfigAutomaticBillingBinding7.txtSubtitleValue.setTextColor(requireContext().getColor(R.color.green));
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding8 = this._binding;
            if (fragmentConfigAutomaticBillingBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentConfigAutomaticBillingBinding8 = null;
            }
            fragmentConfigAutomaticBillingBinding8.txtSubtitleValue.setText(getString(R.string.message_actived_bill_automatic));
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding9 = this._binding;
            if (fragmentConfigAutomaticBillingBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding9;
            }
            fragmentConfigAutomaticBillingBinding2.btnContinue.setText(getString(R.string.guardar));
            showButtonDesactive();
            setBillViewModelAndSpinnerRFC(data);
            setBillViewModelAndSpinnerPeriod(data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(ConfigAutomaticBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBillAutomaticViewModel().activeBillAutomatic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(ConfigAutomaticBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(ConfigAutomaticBillingFragmentDirections.INSTANCE.actionConfigAutomaticBillingFragmentToAddAddressesInvoicesFragment(null));
    }

    private final void setBillViewModelAndSpinnerRFC(BillAutomaticStatusData billAutomaticStatusData) {
        List<AccountRFCList> accountRFCList = getBillingRFCViewModel().getAccountRFCList();
        new ArrayList();
        int i = 0;
        for (Object obj : accountRFCList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String obj2 = StringsKt.trim((CharSequence) ((AccountRFCList) obj).getRfcNumber()).toString();
            String rfcNumber = billAutomaticStatusData.getRfcNumber();
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = null;
            if (Intrinsics.areEqual(obj2, rfcNumber != null ? StringsKt.trim((CharSequence) rfcNumber).toString() : null)) {
                FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = this._binding;
                if (fragmentConfigAutomaticBillingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentConfigAutomaticBillingBinding = fragmentConfigAutomaticBillingBinding2;
                }
                fragmentConfigAutomaticBillingBinding.rfcAutocompleteTextview.setText((CharSequence) getString(R.string.print_rfc_complete, getBillingRFCViewModel().getAccountRFCList().get(i).getRfcNumber(), getBillingRFCViewModel().getAccountRFCList().get(i).getName()), false);
                getBillAutomaticViewModel().setRFC(getBillingRFCViewModel().getAccountRFCList().get(i).getRfcNumber());
                return;
            }
            i = i2;
        }
    }

    private final void setBillViewModelAndSpinnerPeriod(BillAutomaticStatusData billAutomaticStatusData) {
        Set keySet = MapsKt.toMutableMap(getBillingPeriodsViewModel().getPeriodsObjMap()).keySet();
        new ArrayList();
        int i = 0;
        for (Object obj : keySet) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String obj2 = StringsKt.trim((CharSequence) obj).toString();
            String billingPeriod = billAutomaticStatusData.getBillingPeriod();
            FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = null;
            if (Intrinsics.areEqual(obj2, billingPeriod != null ? StringsKt.trim((CharSequence) billingPeriod).toString() : null)) {
                FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = this._binding;
                if (fragmentConfigAutomaticBillingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentConfigAutomaticBillingBinding = fragmentConfigAutomaticBillingBinding2;
                }
                fragmentConfigAutomaticBillingBinding.perdiosAutocompleteTextview.setText((CharSequence) CollectionsKt.elementAt(getBillingPeriodsViewModel().getPeriodsObjMap().values(), i), false);
                getBillAutomaticViewModel().setPeriod(billAutomaticStatusData.getBillingPeriod());
                return;
            }
            i = i2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getBillingRFCViewModel().getBillingRFC();
        getBillingRFCViewModel().getBillingRFCResource().observe(getViewLifecycleOwner(), new ConfigAutomaticBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillingRFCResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$onResume$1

            /* compiled from: ConfigAutomaticBillingFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BillingRFCResponse>> event) {
                invoke2((Event<Resource<BillingRFCResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BillingRFCResponse>> event) {
                BillAutomaticPeriodsViewModel billingPeriodsViewModel;
                Resource<BillingRFCResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ConfigAutomaticBillingFragment configAutomaticBillingFragment = ConfigAutomaticBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        configAutomaticBillingFragment.beginLoadingBehaviorSpinnerRFC();
                        return;
                    }
                    if (i == 2) {
                        configAutomaticBillingFragment.endLoadingBehaviorSpinnerRFC();
                        configAutomaticBillingFragment.showError(configAutomaticBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        configAutomaticBillingFragment.endLoadingBehaviorSpinnerRFC();
                        BillingRFCResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            configAutomaticBillingFragment.initSpinnerRFC(data.getData().getAccountRFCList());
                            billingPeriodsViewModel = configAutomaticBillingFragment.getBillingPeriodsViewModel();
                            billingPeriodsViewModel.getBillingPeriods();
                        }
                    }
                }
            }
        }));
        getBillingPeriodsViewModel().getBillingPeriodsResource().observe(getViewLifecycleOwner(), new ConfigAutomaticBillingFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillAutomaticPeriodsResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$onResume$2

            /* compiled from: ConfigAutomaticBillingFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BillAutomaticPeriodsResponse>> event) {
                invoke2((Event<Resource<BillAutomaticPeriodsResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BillAutomaticPeriodsResponse>> event) {
                BillAutomaticStatusViewModel billAutomaticStatusViewModel;
                Resource<BillAutomaticPeriodsResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    ConfigAutomaticBillingFragment configAutomaticBillingFragment = ConfigAutomaticBillingFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        configAutomaticBillingFragment.beginLoadingBehaviorSpinnerPeriods();
                        return;
                    }
                    if (i == 2) {
                        configAutomaticBillingFragment.endLoadingBehaviorSpinnerPeriods();
                        configAutomaticBillingFragment.showError(configAutomaticBillingFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        configAutomaticBillingFragment.endLoadingBehaviorSpinnerPeriods();
                        BillAutomaticPeriodsResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            configAutomaticBillingFragment.initSpinnerPeriods(data.getData().values());
                            billAutomaticStatusViewModel = configAutomaticBillingFragment.getBillAutomaticStatusViewModel();
                            billAutomaticStatusViewModel.getBillAutomaticStatus();
                        }
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerRFC(List<AccountRFCList> accountRFCList) {
        List<AccountRFCList> list = accountRFCList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AccountRFCList accountRFCList2 : list) {
            arrayList.add(getString(R.string.print_rfc_complete, accountRFCList2.getRfcNumber(), accountRFCList2.getName()));
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, arrayList);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.rfcAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding3;
        }
        fragmentConfigAutomaticBillingBinding2.rfcAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$$ExternalSyntheticLambda4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ConfigAutomaticBillingFragment.initSpinnerRFC$lambda$6(ConfigAutomaticBillingFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerRFC$lambda$6(ConfigAutomaticBillingFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.getBillingRFCViewModel().getNumberRfcList().get(i);
        if (str != null) {
            this$0.getBillAutomaticViewModel().setRFC(str);
        }
        BillAutomaticViewModel billAutomaticViewModel = this$0.getBillAutomaticViewModel();
        if (str == null) {
            str = "";
        }
        billAutomaticViewModel.setRFC(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerPeriods(Collection<String> peridos) {
        Collection<String> collection = peridos;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, arrayList);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.perdiosAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding3;
        }
        fragmentConfigAutomaticBillingBinding2.perdiosAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                ConfigAutomaticBillingFragment.initSpinnerPeriods$lambda$8(ConfigAutomaticBillingFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerPeriods$lambda$8(ConfigAutomaticBillingFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = (String) ((Pair) MapsKt.toList(this$0.getBillingPeriodsViewModel().getPeriodsObjMap()).get(i)).getFirst();
        if (str != null) {
            this$0.getBillAutomaticViewModel().setPeriod(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.loader.setVisibility(8);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding3 = null;
        }
        fragmentConfigAutomaticBillingBinding3.txtSubtitleLabel.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding4 = this._binding;
        if (fragmentConfigAutomaticBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding4 = null;
        }
        fragmentConfigAutomaticBillingBinding4.txtSubtitleValue.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding5 = this._binding;
        if (fragmentConfigAutomaticBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding5 = null;
        }
        fragmentConfigAutomaticBillingBinding5.btnAddRfc.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding6 = this._binding;
        if (fragmentConfigAutomaticBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding6 = null;
        }
        fragmentConfigAutomaticBillingBinding6.rfcInputLayout.setEnabled(true);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding7 = this._binding;
        if (fragmentConfigAutomaticBillingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding7 = null;
        }
        fragmentConfigAutomaticBillingBinding7.periodsInputLayout.setEnabled(true);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding8 = this._binding;
        if (fragmentConfigAutomaticBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding8 = null;
        }
        fragmentConfigAutomaticBillingBinding8.btnContinue.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding9 = this._binding;
        if (fragmentConfigAutomaticBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding9;
        }
        fragmentConfigAutomaticBillingBinding2.btnContinue.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        hideButtonCancel();
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.txtSubtitleLabel.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding3 = null;
        }
        fragmentConfigAutomaticBillingBinding3.txtSubtitleValue.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding4 = this._binding;
        if (fragmentConfigAutomaticBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding4 = null;
        }
        fragmentConfigAutomaticBillingBinding4.btnContinue.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding5 = this._binding;
        if (fragmentConfigAutomaticBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding5 = null;
        }
        fragmentConfigAutomaticBillingBinding5.btnAddRfc.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding6 = this._binding;
        if (fragmentConfigAutomaticBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding6 = null;
        }
        fragmentConfigAutomaticBillingBinding6.rfcInputLayout.setEnabled(false);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding7 = this._binding;
        if (fragmentConfigAutomaticBillingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding7 = null;
        }
        fragmentConfigAutomaticBillingBinding7.periodsInputLayout.setEnabled(false);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding8 = this._binding;
        if (fragmentConfigAutomaticBillingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding8 = null;
        }
        fragmentConfigAutomaticBillingBinding8.btnContinue.setEnabled(false);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding9 = this._binding;
        if (fragmentConfigAutomaticBillingBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding9;
        }
        fragmentConfigAutomaticBillingBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorStatus() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.loader.setVisibility(8);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding3 = null;
        }
        fragmentConfigAutomaticBillingBinding3.txtSubtitleLabel.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding4 = this._binding;
        if (fragmentConfigAutomaticBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding4 = null;
        }
        fragmentConfigAutomaticBillingBinding4.txtSubtitleValue.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding5 = this._binding;
        if (fragmentConfigAutomaticBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding5 = null;
        }
        fragmentConfigAutomaticBillingBinding5.btnContinue.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding6 = this._binding;
        if (fragmentConfigAutomaticBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding6;
        }
        fragmentConfigAutomaticBillingBinding2.btnAddRfc.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorStatus() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.txtSubtitleLabel.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding3 = null;
        }
        fragmentConfigAutomaticBillingBinding3.txtSubtitleValue.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding4 = this._binding;
        if (fragmentConfigAutomaticBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding4 = null;
        }
        fragmentConfigAutomaticBillingBinding4.btnContinue.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding5 = this._binding;
        if (fragmentConfigAutomaticBillingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding5 = null;
        }
        fragmentConfigAutomaticBillingBinding5.btnAddRfc.setVisibility(4);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding6 = this._binding;
        if (fragmentConfigAutomaticBillingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding6;
        }
        fragmentConfigAutomaticBillingBinding2.loader.setVisibility(0);
    }

    private final void hideButtonCancel() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.btnDesactive.setVisibility(8);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding3;
        }
        fragmentConfigAutomaticBillingBinding2.btnDesactive.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorSpinnerPeriods() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.periodsInputLayout.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorSpinnerPeriods() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.periodsInputLayout.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorSpinnerRFC() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.rfcInputLayout.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorSpinnerRFC() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.rfcInputLayout.setEnabled(false);
    }

    private final void showButtonDesactive() {
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding = this._binding;
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding2 = null;
        if (fragmentConfigAutomaticBillingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding = null;
        }
        fragmentConfigAutomaticBillingBinding.btnDesactive.setVisibility(0);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding3 = this._binding;
        if (fragmentConfigAutomaticBillingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentConfigAutomaticBillingBinding3 = null;
        }
        fragmentConfigAutomaticBillingBinding3.btnDesactive.setEnabled(true);
        FragmentConfigAutomaticBillingBinding fragmentConfigAutomaticBillingBinding4 = this._binding;
        if (fragmentConfigAutomaticBillingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentConfigAutomaticBillingBinding2 = fragmentConfigAutomaticBillingBinding4;
        }
        fragmentConfigAutomaticBillingBinding2.btnDesactive.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfigAutomaticBillingFragment.showButtonDesactive$lambda$9(ConfigAutomaticBillingFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showButtonDesactive$lambda$9(ConfigAutomaticBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBillAutomaticDesactiveViewModel().desactiveBillAutomatic();
    }

    public ConfigAutomaticBillingFragment() {
        final ConfigAutomaticBillingFragment configAutomaticBillingFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$billAutomaticViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ConfigAutomaticBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillAutomaticViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$2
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
        this.billAutomaticViewModel = FragmentViewModelLazyKt.createViewModelLazy(configAutomaticBillingFragment, Reflection.getOrCreateKotlinClass(BillAutomaticViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$billAutomaticStatusViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ConfigAutomaticBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillAutomaticStatusViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.billAutomaticStatusViewModel = FragmentViewModelLazyKt.createViewModelLazy(configAutomaticBillingFragment, Reflection.getOrCreateKotlinClass(BillAutomaticStatusViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$billingRFCViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ConfigAutomaticBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillingRFCViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.billingRFCViewModel = FragmentViewModelLazyKt.createViewModelLazy(configAutomaticBillingFragment, Reflection.getOrCreateKotlinClass(BillingRFCViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$billingPeriodsViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ConfigAutomaticBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillAutomaticPeriodsViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function09 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.billingPeriodsViewModel = FragmentViewModelLazyKt.createViewModelLazy(configAutomaticBillingFragment, Reflection.getOrCreateKotlinClass(BillAutomaticPeriodsViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$19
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
        Function0<ViewModelProvider.Factory> function010 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$billAutomaticDesactiveViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = ConfigAutomaticBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillAutomaticDesactiveViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function011 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$21
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy5 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$22
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.billAutomaticDesactiveViewModel = FragmentViewModelLazyKt.createViewModelLazy(configAutomaticBillingFragment, Reflection.getOrCreateKotlinClass(BillAutomaticDesactiveViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$23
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.ConfigAutomaticBillingFragment$special$$inlined$viewModels$default$24
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                ViewModelStoreOwner m3794viewModels$lambda1;
                CreationExtras creationExtras;
                Function0 function012 = Function0.this;
                if (function012 != null && (creationExtras = (CreationExtras) function012.invoke()) != null) {
                    return creationExtras;
                }
                m3794viewModels$lambda1 = FragmentViewModelLazyKt.m3794viewModels$lambda1(lazy5);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = m3794viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) m3794viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, function010);
    }
}
