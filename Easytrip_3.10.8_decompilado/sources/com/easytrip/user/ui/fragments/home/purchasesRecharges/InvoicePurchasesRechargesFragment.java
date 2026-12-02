package com.easytrip.user.ui.fragments.home.purchasesRecharges;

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
import com.easytrip.user.cases.bill.BillFormState;
import com.easytrip.user.cases.bill.BillViewModel;
import com.easytrip.user.cases.bill.BillViewModelFatory;
import com.easytrip.user.cases.billingRFC.BillingRFCViewModel;
import com.easytrip.user.cases.billingRFC.BillingRFCViewModelFactory;
import com.easytrip.user.core.models.AccountOperation;
import com.easytrip.user.core.models.bill.BillResponse;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.easytrip.user.core.models.billingRFC.BillingRFCResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentInvoicePurchasesRechargesBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

/* compiled from: InvoicePurchasesRechargesFragment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0016\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\u0012\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0016J\u001a\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010!\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\"²\u0006\n\u0010#\u001a\u00020$X\u008a\u0084\u0002"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/purchasesRecharges/InvoicePurchasesRechargesFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentInvoicePurchasesRechargesBinding;", "accountOperation", "Lcom/easytrip/user/core/models/AccountOperation;", "billViewModel", "Lcom/easytrip/user/cases/bill/BillViewModel;", "getBillViewModel", "()Lcom/easytrip/user/cases/bill/BillViewModel;", "billViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initSpinner", "accountRFCList", "", "Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setRFCBillViewModel", "app_googleRelease", "billingRFCViewModel", "Lcom/easytrip/user/cases/billingRFC/BillingRFCViewModel;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class InvoicePurchasesRechargesFragment extends BaseFragment {
    private FragmentInvoicePurchasesRechargesBinding _binding;
    private AccountOperation accountOperation;

    /* renamed from: billViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billViewModel;

    private final BillViewModel getBillViewModel() {
        return (BillViewModel) this.billViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountOperation = (AccountOperation) requireArguments().get("accountOperation");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_invoice_purchases_recharges, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding = (FragmentInvoicePurchasesRechargesBinding) inflate;
        this._binding = fragmentInvoicePurchasesRechargesBinding;
        if (fragmentInvoicePurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding = null;
        }
        return fragmentInvoicePurchasesRechargesBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setRFCBillViewModel();
        initView();
        getBillViewModel().getBillForm().observe(getViewLifecycleOwner(), new InvoicePurchasesRechargesFragment$sam$androidx_lifecycle_Observer$0(new Function1<BillFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillFormState billFormState) {
                invoke2(billFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BillFormState billFormState) {
                FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding;
                fragmentInvoicePurchasesRechargesBinding = InvoicePurchasesRechargesFragment.this._binding;
                if (fragmentInvoicePurchasesRechargesBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentInvoicePurchasesRechargesBinding = null;
                }
                fragmentInvoicePurchasesRechargesBinding.btnContinue.setEnabled(billFormState.isDataValid());
            }
        }));
        getBillViewModel().getBillResource().observe(getViewLifecycleOwner(), new InvoicePurchasesRechargesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onViewCreated$2

            /* compiled from: InvoicePurchasesRechargesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BillResponse>> event) {
                invoke2((Event<Resource<BillResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BillResponse>> event) {
                Resource<BillResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    InvoicePurchasesRechargesFragment invoicePurchasesRechargesFragment = InvoicePurchasesRechargesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        invoicePurchasesRechargesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        invoicePurchasesRechargesFragment.endLoadingBehavior();
                        invoicePurchasesRechargesFragment.showError(invoicePurchasesRechargesFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    invoicePurchasesRechargesFragment.endLoadingBehavior();
                    BillResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        if (Intrinsics.areEqual(data.getData().getRequestAccountBillingManualStatus(), "OK")) {
                            FragmentKt.findNavController(invoicePurchasesRechargesFragment).popBackStack();
                            String string = invoicePurchasesRechargesFragment.getString(R.string.message_success_bill_generated);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            invoicePurchasesRechargesFragment.showSuccess(string);
                            return;
                        }
                        invoicePurchasesRechargesFragment.showSoftError(data.getData().getRequestAccountBillingManualStatus().toString());
                    }
                }
            }
        }));
    }

    private final void setRFCBillViewModel() {
        BillViewModel billViewModel = getBillViewModel();
        AccountOperation accountOperation = this.accountOperation;
        billViewModel.setOperations(String.valueOf(accountOperation != null ? Integer.valueOf(accountOperation.getOperationId()) : null));
    }

    private final void initView() {
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding = this._binding;
        if (fragmentInvoicePurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding = null;
        }
        fragmentInvoicePurchasesRechargesBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InvoicePurchasesRechargesFragment.initView$lambda$1(InvoicePurchasesRechargesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(InvoicePurchasesRechargesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBillViewModel().bill();
    }

    private static final BillingRFCViewModel onResume$lambda$2(Lazy<BillingRFCViewModel> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinner(List<AccountRFCList> accountRFCList) {
        List<AccountRFCList> list = accountRFCList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AccountRFCList) it.next()).getRfcNumber());
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, arrayList);
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding = this._binding;
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding2 = null;
        if (fragmentInvoicePurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding = null;
        }
        fragmentInvoicePurchasesRechargesBinding.rfcAutocompleteTextview.setAdapter(arrayAdapter);
        if (getBillViewModel().getRfc().length() == 0) {
            getBillViewModel().setBillFormDataInvalid();
        }
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding3 = this._binding;
        if (fragmentInvoicePurchasesRechargesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding3 = null;
        }
        fragmentInvoicePurchasesRechargesBinding3.rfcAutocompleteTextview.setText((CharSequence) getBillViewModel().getRfc(), false);
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding4 = this._binding;
        if (fragmentInvoicePurchasesRechargesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentInvoicePurchasesRechargesBinding2 = fragmentInvoicePurchasesRechargesBinding4;
        }
        fragmentInvoicePurchasesRechargesBinding2.rfcAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                InvoicePurchasesRechargesFragment.initSpinner$lambda$4(InvoicePurchasesRechargesFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$4(InvoicePurchasesRechargesFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBillViewModel().setRfc(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding = this._binding;
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding2 = null;
        if (fragmentInvoicePurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding = null;
        }
        fragmentInvoicePurchasesRechargesBinding.loader.setVisibility(8);
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding3 = this._binding;
        if (fragmentInvoicePurchasesRechargesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding3 = null;
        }
        fragmentInvoicePurchasesRechargesBinding3.btnContinue.setVisibility(0);
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding4 = this._binding;
        if (fragmentInvoicePurchasesRechargesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentInvoicePurchasesRechargesBinding2 = fragmentInvoicePurchasesRechargesBinding4;
        }
        fragmentInvoicePurchasesRechargesBinding2.btnContinue.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding = this._binding;
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding2 = null;
        if (fragmentInvoicePurchasesRechargesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding = null;
        }
        fragmentInvoicePurchasesRechargesBinding.btnContinue.setVisibility(4);
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding3 = this._binding;
        if (fragmentInvoicePurchasesRechargesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentInvoicePurchasesRechargesBinding3 = null;
        }
        fragmentInvoicePurchasesRechargesBinding3.btnContinue.setEnabled(false);
        FragmentInvoicePurchasesRechargesBinding fragmentInvoicePurchasesRechargesBinding4 = this._binding;
        if (fragmentInvoicePurchasesRechargesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentInvoicePurchasesRechargesBinding2 = fragmentInvoicePurchasesRechargesBinding4;
        }
        fragmentInvoicePurchasesRechargesBinding2.loader.setVisibility(0);
    }

    public InvoicePurchasesRechargesFragment() {
        final InvoicePurchasesRechargesFragment invoicePurchasesRechargesFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$billViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = InvoicePurchasesRechargesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillViewModelFatory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$special$$inlined$viewModels$default$2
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
        this.billViewModel = FragmentViewModelLazyKt.createViewModelLazy(invoicePurchasesRechargesFragment, Reflection.getOrCreateKotlinClass(BillViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$special$$inlined$viewModels$default$4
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

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        final InvoicePurchasesRechargesFragment invoicePurchasesRechargesFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onResume$billingRFCViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = InvoicePurchasesRechargesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillingRFCViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onResume$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onResume$$inlined$viewModels$default$2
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
        Lazy createViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(invoicePurchasesRechargesFragment, Reflection.getOrCreateKotlinClass(BillingRFCViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onResume$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onResume$$inlined$viewModels$default$4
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
        onResume$lambda$2(createViewModelLazy).getBillingRFC();
        onResume$lambda$2(createViewModelLazy).getBillingRFCResource().observe(getViewLifecycleOwner(), new InvoicePurchasesRechargesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BillingRFCResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.InvoicePurchasesRechargesFragment$onResume$1

            /* compiled from: InvoicePurchasesRechargesFragment.kt */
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
                Resource<BillingRFCResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    InvoicePurchasesRechargesFragment invoicePurchasesRechargesFragment2 = InvoicePurchasesRechargesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        invoicePurchasesRechargesFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        invoicePurchasesRechargesFragment2.endLoadingBehavior();
                        invoicePurchasesRechargesFragment2.showError(invoicePurchasesRechargesFragment2.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        invoicePurchasesRechargesFragment2.endLoadingBehavior();
                        BillingRFCResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            invoicePurchasesRechargesFragment2.initSpinner(data.getData().getAccountRFCList());
                        }
                    }
                }
            }
        }));
    }
}
