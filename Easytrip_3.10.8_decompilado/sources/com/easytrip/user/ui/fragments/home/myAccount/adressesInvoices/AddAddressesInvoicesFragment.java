package com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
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
import com.easytrip.user.cases.addressesInvoices.create.CreateAddressInvoiceFormState;
import com.easytrip.user.cases.addressesInvoices.create.CreateAddressInvoiceViewModel;
import com.easytrip.user.cases.addressesInvoices.create.CreateAddressInvoiceViewModelFactory;
import com.easytrip.user.cases.cfdis.CFDIViewModel;
import com.easytrip.user.cases.cfdis.CFDIViewModelFactory;
import com.easytrip.user.cases.fiscalRegimes.FiscalRegimesViewModel;
import com.easytrip.user.cases.fiscalRegimes.FiscalRegimesViewModelFactory;
import com.easytrip.user.cases.states.StatesViewModel;
import com.easytrip.user.cases.states.StatesViewModelFactory;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.easytrip.user.core.models.addressesInvoices.create.CreateAddressInvoiceResponse;
import com.easytrip.user.core.models.addressesInvoices.get.AccountAddressInvoices;
import com.easytrip.user.core.models.cfdi.CFDIResponse;
import com.easytrip.user.core.models.fiscalRegimes.FiscalRegimesResponse;
import com.easytrip.user.core.models.states.StatesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentAddAddressesInvoicesBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.List;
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

/* compiled from: AddAddressesInvoicesFragment.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020\u001fH\u0002J\b\u0010%\u001a\u00020\u001fH\u0002J\b\u0010&\u001a\u00020\u001fH\u0002J\b\u0010'\u001a\u00020\u001fH\u0002J\b\u0010(\u001a\u00020\u001fH\u0002J\u001c\u0010)\u001a\u00020\u001f2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0+H\u0002J\u001c\u0010-\u001a\u00020\u001f2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0+H\u0002J\u0016\u0010/\u001a\u00020\u001f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020,01H\u0002J\b\u00102\u001a\u00020\u001fH\u0002J\u0012\u00103\u001a\u00020\u001f2\b\u00104\u001a\u0004\u0018\u000105H\u0016J&\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u0010<\u001a\u00020\u001fH\u0016J\u001a\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u0002072\b\u00104\u001a\u0004\u0018\u000105H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001b\u0010\u001c¨\u0006?"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddAddressesInvoicesFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAddAddressesInvoicesBinding;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "accountAddressInvoice", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "cfdiViewModel", "Lcom/easytrip/user/cases/cfdis/CFDIViewModel;", "getCfdiViewModel", "()Lcom/easytrip/user/cases/cfdis/CFDIViewModel;", "cfdiViewModel$delegate", "Lkotlin/Lazy;", "createAddressInvoiceViewModel", "Lcom/easytrip/user/cases/addressesInvoices/create/CreateAddressInvoiceViewModel;", "getCreateAddressInvoiceViewModel", "()Lcom/easytrip/user/cases/addressesInvoices/create/CreateAddressInvoiceViewModel;", "createAddressInvoiceViewModel$delegate", "fiscalRegimesViewModel", "Lcom/easytrip/user/cases/fiscalRegimes/FiscalRegimesViewModel;", "getFiscalRegimesViewModel", "()Lcom/easytrip/user/cases/fiscalRegimes/FiscalRegimesViewModel;", "fiscalRegimesViewModel$delegate", "statesViewModel", "Lcom/easytrip/user/cases/states/StatesViewModel;", "getStatesViewModel", "()Lcom/easytrip/user/cases/states/StatesViewModel;", "statesViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorCFDISpinner", "beginLoadingBehaviorFiscalRegimesSpinner", "beginLoadingBehaviorStatesSpinner", "endLoadingBehavior", "endLoadingBehaviorCFDISpinner", "endLoadingBehaviorFiscalRegimesSpinner", "endLoadingBehaviorStatesSpinner", "initBindingViewModel", "initButtonContinue", "initSpinnerCFDIs", "cfdis", "", "", "initSpinnerFiscalRegimes", "fiscalRegimes", "initSpinnerStates", "states", "", "initTooltip", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddAddressesInvoicesFragment extends BaseFragment {
    private FragmentAddAddressesInvoicesBinding _binding;
    private AccountAddress accountAddress;
    private AccountAddressInvoices accountAddressInvoice;

    /* renamed from: cfdiViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cfdiViewModel;

    /* renamed from: createAddressInvoiceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy createAddressInvoiceViewModel;

    /* renamed from: fiscalRegimesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy fiscalRegimesViewModel;

    /* renamed from: statesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy statesViewModel;

    private final CreateAddressInvoiceViewModel getCreateAddressInvoiceViewModel() {
        return (CreateAddressInvoiceViewModel) this.createAddressInvoiceViewModel.getValue();
    }

    private final FiscalRegimesViewModel getFiscalRegimesViewModel() {
        return (FiscalRegimesViewModel) this.fiscalRegimesViewModel.getValue();
    }

    private final CFDIViewModel getCfdiViewModel() {
        return (CFDIViewModel) this.cfdiViewModel.getValue();
    }

    private final StatesViewModel getStatesViewModel() {
        return (StatesViewModel) this.statesViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountAddress = (AccountAddress) requireArguments().get("accountAddress");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_add_addresses_invoices, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = (FragmentAddAddressesInvoicesBinding) inflate;
        this._binding = fragmentAddAddressesInvoicesBinding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        return fragmentAddAddressesInvoicesBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initBindingViewModel();
        initButtonContinue();
        initTooltip();
        getCreateAddressInvoiceViewModel().getCreateAddressInvoiceForm().observe(getViewLifecycleOwner(), new AddAddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<CreateAddressInvoiceFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CreateAddressInvoiceFormState createAddressInvoiceFormState) {
                invoke2(createAddressInvoiceFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CreateAddressInvoiceFormState createAddressInvoiceFormState) {
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding;
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2;
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3;
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding4;
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding5;
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding6;
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding7;
                fragmentAddAddressesInvoicesBinding = AddAddressesInvoicesFragment.this._binding;
                FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding8 = null;
                if (fragmentAddAddressesInvoicesBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentAddAddressesInvoicesBinding = null;
                }
                fragmentAddAddressesInvoicesBinding.btnContinue.setEnabled(createAddressInvoiceFormState.isDataValid());
                if (createAddressInvoiceFormState.getBusinessNameError() != null) {
                    fragmentAddAddressesInvoicesBinding7 = AddAddressesInvoicesFragment.this._binding;
                    if (fragmentAddAddressesInvoicesBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddAddressesInvoicesBinding8 = fragmentAddAddressesInvoicesBinding7;
                    }
                    fragmentAddAddressesInvoicesBinding8.businessNameInput.setError(AddAddressesInvoicesFragment.this.getString(createAddressInvoiceFormState.getBusinessNameError().intValue()));
                    return;
                }
                if (createAddressInvoiceFormState.getRfcError() != null) {
                    fragmentAddAddressesInvoicesBinding6 = AddAddressesInvoicesFragment.this._binding;
                    if (fragmentAddAddressesInvoicesBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddAddressesInvoicesBinding8 = fragmentAddAddressesInvoicesBinding6;
                    }
                    fragmentAddAddressesInvoicesBinding8.rfcInput.setError(AddAddressesInvoicesFragment.this.getString(createAddressInvoiceFormState.getRfcError().intValue()));
                    return;
                }
                if (createAddressInvoiceFormState.getAddressError() != null) {
                    fragmentAddAddressesInvoicesBinding5 = AddAddressesInvoicesFragment.this._binding;
                    if (fragmentAddAddressesInvoicesBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddAddressesInvoicesBinding8 = fragmentAddAddressesInvoicesBinding5;
                    }
                    fragmentAddAddressesInvoicesBinding8.addressInput.setError(AddAddressesInvoicesFragment.this.getString(createAddressInvoiceFormState.getAddressError().intValue()));
                    return;
                }
                if (createAddressInvoiceFormState.getPostcodeError() != null) {
                    fragmentAddAddressesInvoicesBinding4 = AddAddressesInvoicesFragment.this._binding;
                    if (fragmentAddAddressesInvoicesBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddAddressesInvoicesBinding8 = fragmentAddAddressesInvoicesBinding4;
                    }
                    fragmentAddAddressesInvoicesBinding8.zipCodeInput.setError(AddAddressesInvoicesFragment.this.getString(createAddressInvoiceFormState.getPostcodeError().intValue()));
                    return;
                }
                if (createAddressInvoiceFormState.getCityError() != null) {
                    fragmentAddAddressesInvoicesBinding3 = AddAddressesInvoicesFragment.this._binding;
                    if (fragmentAddAddressesInvoicesBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddAddressesInvoicesBinding8 = fragmentAddAddressesInvoicesBinding3;
                    }
                    fragmentAddAddressesInvoicesBinding8.cityInput.setError(AddAddressesInvoicesFragment.this.getString(createAddressInvoiceFormState.getCityError().intValue()));
                    return;
                }
                if (createAddressInvoiceFormState.getSuburbError() != null) {
                    fragmentAddAddressesInvoicesBinding2 = AddAddressesInvoicesFragment.this._binding;
                    if (fragmentAddAddressesInvoicesBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAddAddressesInvoicesBinding8 = fragmentAddAddressesInvoicesBinding2;
                    }
                    fragmentAddAddressesInvoicesBinding8.suburbInput.setError(AddAddressesInvoicesFragment.this.getString(createAddressInvoiceFormState.getSuburbError().intValue()));
                }
            }
        }));
        getCreateAddressInvoiceViewModel().getCreateAddressInvoiceResource().observe(getViewLifecycleOwner(), new AddAddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CreateAddressInvoiceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$onViewCreated$2

            /* compiled from: AddAddressesInvoicesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CreateAddressInvoiceResponse>> event) {
                invoke2((Event<Resource<CreateAddressInvoiceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CreateAddressInvoiceResponse>> event) {
                Resource<CreateAddressInvoiceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddAddressesInvoicesFragment addAddressesInvoicesFragment = AddAddressesInvoicesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addAddressesInvoicesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        addAddressesInvoicesFragment.endLoadingBehavior();
                        addAddressesInvoicesFragment.showError(addAddressesInvoicesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addAddressesInvoicesFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getData() != null) {
                            String string = addAddressesInvoicesFragment.getString(R.string.message_success_address_invoice_create);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            addAddressesInvoicesFragment.showSuccess(string);
                            FragmentKt.findNavController(addAddressesInvoicesFragment).popBackStack();
                        }
                    }
                }
            }
        }));
    }

    private final void initTooltip() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.helpRfc.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAddressesInvoicesFragment.initTooltip$lambda$1(AddAddressesInvoicesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTooltip$lambda$1(AddAddressesInvoicesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.info_rfc_tooltip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showBottomSheetGenericTooltip(string);
    }

    private final void initButtonContinue() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2 = null;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAddressesInvoicesFragment.initButtonContinue$lambda$2(AddAddressesInvoicesFragment.this, view);
            }
        });
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesInvoicesBinding2 = fragmentAddAddressesInvoicesBinding3;
        }
        fragmentAddAddressesInvoicesBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAddressesInvoicesFragment.initButtonContinue$lambda$3(AddAddressesInvoicesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$2(AddAddressesInvoicesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getCreateAddressInvoiceViewModel().createAddressInvoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$3(AddAddressesInvoicesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    private final void initBindingViewModel() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = null;
        if (this.accountAddress != null) {
            CreateAddressInvoiceViewModel createAddressInvoiceViewModel = getCreateAddressInvoiceViewModel();
            AccountAddress accountAddress = this.accountAddress;
            Intrinsics.checkNotNull(accountAddress);
            String street = accountAddress.getStreet();
            if (street == null) {
                street = "";
            }
            createAddressInvoiceViewModel.setAddress(street);
            CreateAddressInvoiceViewModel createAddressInvoiceViewModel2 = getCreateAddressInvoiceViewModel();
            AccountAddress accountAddress2 = this.accountAddress;
            Intrinsics.checkNotNull(accountAddress2);
            String reference = accountAddress2.getReference();
            if (reference == null) {
                reference = "";
            }
            createAddressInvoiceViewModel2.setReferences(reference);
            CreateAddressInvoiceViewModel createAddressInvoiceViewModel3 = getCreateAddressInvoiceViewModel();
            AccountAddress accountAddress3 = this.accountAddress;
            Intrinsics.checkNotNull(accountAddress3);
            String zipCode = accountAddress3.getZipCode();
            if (zipCode == null) {
                zipCode = "";
            }
            createAddressInvoiceViewModel3.setPostcode(zipCode);
            CreateAddressInvoiceViewModel createAddressInvoiceViewModel4 = getCreateAddressInvoiceViewModel();
            AccountAddress accountAddress4 = this.accountAddress;
            Intrinsics.checkNotNull(accountAddress4);
            String state = accountAddress4.getState();
            if (state == null) {
                state = "";
            }
            createAddressInvoiceViewModel4.setState(state);
            FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2 = this._binding;
            if (fragmentAddAddressesInvoicesBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentAddAddressesInvoicesBinding2 = null;
            }
            AutoCompleteTextView autoCompleteTextView = fragmentAddAddressesInvoicesBinding2.statesAutocompleteTextview;
            AccountAddress accountAddress5 = this.accountAddress;
            Intrinsics.checkNotNull(accountAddress5);
            String state2 = accountAddress5.getState();
            if (state2 == null) {
                state2 = "";
            }
            autoCompleteTextView.setText(state2);
            CreateAddressInvoiceViewModel createAddressInvoiceViewModel5 = getCreateAddressInvoiceViewModel();
            AccountAddress accountAddress6 = this.accountAddress;
            Intrinsics.checkNotNull(accountAddress6);
            String municipality = accountAddress6.getMunicipality();
            if (municipality == null) {
                municipality = "";
            }
            createAddressInvoiceViewModel5.setCity(municipality);
            CreateAddressInvoiceViewModel createAddressInvoiceViewModel6 = getCreateAddressInvoiceViewModel();
            AccountAddress accountAddress7 = this.accountAddress;
            Intrinsics.checkNotNull(accountAddress7);
            String suburb = accountAddress7.getSuburb();
            createAddressInvoiceViewModel6.setSuburb(suburb != null ? suburb : "");
        }
        getCreateAddressInvoiceViewModel();
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding3 = null;
        }
        fragmentAddAddressesInvoicesBinding3.setLifecycleOwner(this);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesInvoicesBinding = fragmentAddAddressesInvoicesBinding4;
        }
        fragmentAddAddressesInvoicesBinding.setViewModel(getCreateAddressInvoiceViewModel());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getFiscalRegimesViewModel().getFiscalRegimes();
        getFiscalRegimesViewModel().getFiscalRegimesResource().observe(getViewLifecycleOwner(), new AddAddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends FiscalRegimesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$onResume$1

            /* compiled from: AddAddressesInvoicesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends FiscalRegimesResponse>> event) {
                invoke2((Event<Resource<FiscalRegimesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<FiscalRegimesResponse>> event) {
                Map<String, String> data;
                Resource<FiscalRegimesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddAddressesInvoicesFragment addAddressesInvoicesFragment = AddAddressesInvoicesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addAddressesInvoicesFragment.beginLoadingBehaviorFiscalRegimesSpinner();
                        return;
                    }
                    if (i == 2) {
                        addAddressesInvoicesFragment.endLoadingBehaviorFiscalRegimesSpinner();
                        addAddressesInvoicesFragment.showError(addAddressesInvoicesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addAddressesInvoicesFragment.endLoadingBehaviorFiscalRegimesSpinner();
                        FiscalRegimesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        addAddressesInvoicesFragment.initSpinnerFiscalRegimes(data);
                    }
                }
            }
        }));
        getCfdiViewModel().getCFDIs();
        getCfdiViewModel().getCfdiResource().observe(getViewLifecycleOwner(), new AddAddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CFDIResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$onResume$2

            /* compiled from: AddAddressesInvoicesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CFDIResponse>> event) {
                invoke2((Event<Resource<CFDIResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CFDIResponse>> event) {
                Map<String, String> data;
                Resource<CFDIResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddAddressesInvoicesFragment addAddressesInvoicesFragment = AddAddressesInvoicesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addAddressesInvoicesFragment.beginLoadingBehaviorCFDISpinner();
                        return;
                    }
                    if (i == 2) {
                        addAddressesInvoicesFragment.endLoadingBehaviorCFDISpinner();
                        addAddressesInvoicesFragment.showError(addAddressesInvoicesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addAddressesInvoicesFragment.endLoadingBehaviorCFDISpinner();
                        CFDIResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        addAddressesInvoicesFragment.initSpinnerCFDIs(data);
                    }
                }
            }
        }));
        getStatesViewModel().getStates();
        getStatesViewModel().getStatesResource().observe(getViewLifecycleOwner(), new AddAddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends StatesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$onResume$3

            /* compiled from: AddAddressesInvoicesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends StatesResponse>> event) {
                invoke2((Event<Resource<StatesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<StatesResponse>> event) {
                List<String> data;
                Resource<StatesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddAddressesInvoicesFragment addAddressesInvoicesFragment = AddAddressesInvoicesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addAddressesInvoicesFragment.beginLoadingBehaviorStatesSpinner();
                        return;
                    }
                    if (i == 2) {
                        addAddressesInvoicesFragment.endLoadingBehaviorStatesSpinner();
                        addAddressesInvoicesFragment.showError(addAddressesInvoicesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addAddressesInvoicesFragment.endLoadingBehaviorStatesSpinner();
                        StatesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        addAddressesInvoicesFragment.initSpinnerStates(data);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerFiscalRegimes(Map<String, String> fiscalRegimes) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(fiscalRegimes.values()));
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2 = null;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.fiscalRegimesAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesInvoicesBinding2 = fragmentAddAddressesInvoicesBinding3;
        }
        fragmentAddAddressesInvoicesBinding2.fiscalRegimesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AddAddressesInvoicesFragment.initSpinnerFiscalRegimes$lambda$5(AddAddressesInvoicesFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerFiscalRegimes$lambda$5(AddAddressesInvoicesFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CreateAddressInvoiceViewModel createAddressInvoiceViewModel = this$0.getCreateAddressInvoiceViewModel();
        String str = this$0.getFiscalRegimesViewModel().getfiscalRegiumesKeysListList().get(i);
        if (str == null) {
            str = "";
        }
        createAddressInvoiceViewModel.setFiscalRegimes(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerCFDIs(Map<String, String> cfdis) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(cfdis.values()));
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2 = null;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.cfdisAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesInvoicesBinding2 = fragmentAddAddressesInvoicesBinding3;
        }
        fragmentAddAddressesInvoicesBinding2.cfdisAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AddAddressesInvoicesFragment.initSpinnerCFDIs$lambda$6(AddAddressesInvoicesFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerCFDIs$lambda$6(AddAddressesInvoicesFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CreateAddressInvoiceViewModel createAddressInvoiceViewModel = this$0.getCreateAddressInvoiceViewModel();
        String str = this$0.getCfdiViewModel().getCfdiKeysListList().get(i);
        if (str == null) {
            str = "";
        }
        createAddressInvoiceViewModel.setCfdi(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerStates(List<String> states) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, states);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2 = null;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.statesAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesInvoicesBinding2 = fragmentAddAddressesInvoicesBinding3;
        }
        fragmentAddAddressesInvoicesBinding2.statesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AddAddressesInvoicesFragment.initSpinnerStates$lambda$7(AddAddressesInvoicesFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerStates$lambda$7(AddAddressesInvoicesFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String valueOf = String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null);
        CreateAddressInvoiceViewModel createAddressInvoiceViewModel = this$0.getCreateAddressInvoiceViewModel();
        if (valueOf == null) {
            valueOf = "";
        }
        createAddressInvoiceViewModel.setState(valueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2 = null;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.loader.setVisibility(8);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding3 = null;
        }
        fragmentAddAddressesInvoicesBinding3.btnContinue.setVisibility(0);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding4 = null;
        }
        fragmentAddAddressesInvoicesBinding4.btnContinue.setEnabled(true);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding5 = this._binding;
        if (fragmentAddAddressesInvoicesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding5 = null;
        }
        fragmentAddAddressesInvoicesBinding5.btnBack.setVisibility(0);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding6 = this._binding;
        if (fragmentAddAddressesInvoicesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesInvoicesBinding2 = fragmentAddAddressesInvoicesBinding6;
        }
        fragmentAddAddressesInvoicesBinding2.btnBack.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding2 = null;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.btnContinue.setVisibility(4);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding3 = null;
        }
        fragmentAddAddressesInvoicesBinding3.btnContinue.setEnabled(false);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding4 = null;
        }
        fragmentAddAddressesInvoicesBinding4.btnBack.setVisibility(4);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding5 = this._binding;
        if (fragmentAddAddressesInvoicesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding5 = null;
        }
        fragmentAddAddressesInvoicesBinding5.btnBack.setEnabled(false);
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding6 = this._binding;
        if (fragmentAddAddressesInvoicesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesInvoicesBinding2 = fragmentAddAddressesInvoicesBinding6;
        }
        fragmentAddAddressesInvoicesBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorFiscalRegimesSpinner() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.fiscalRegimesInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorFiscalRegimesSpinner() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.fiscalRegimesInputLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorCFDISpinner() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.cfdiInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorCFDISpinner() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.cfdiInputLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorStatesSpinner() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.statesInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorStatesSpinner() {
        FragmentAddAddressesInvoicesBinding fragmentAddAddressesInvoicesBinding = this._binding;
        if (fragmentAddAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesInvoicesBinding = null;
        }
        fragmentAddAddressesInvoicesBinding.statesInputLayout.setVisibility(8);
    }

    public AddAddressesInvoicesFragment() {
        final AddAddressesInvoicesFragment addAddressesInvoicesFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$createAddressInvoiceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddAddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CreateAddressInvoiceViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$2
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
        this.createAddressInvoiceViewModel = FragmentViewModelLazyKt.createViewModelLazy(addAddressesInvoicesFragment, Reflection.getOrCreateKotlinClass(CreateAddressInvoiceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$fiscalRegimesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddAddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new FiscalRegimesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.fiscalRegimesViewModel = FragmentViewModelLazyKt.createViewModelLazy(addAddressesInvoicesFragment, Reflection.getOrCreateKotlinClass(FiscalRegimesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$cfdiViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddAddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CFDIViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.cfdiViewModel = FragmentViewModelLazyKt.createViewModelLazy(addAddressesInvoicesFragment, Reflection.getOrCreateKotlinClass(CFDIViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$statesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddAddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new StatesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function09 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.statesViewModel = FragmentViewModelLazyKt.createViewModelLazy(addAddressesInvoicesFragment, Reflection.getOrCreateKotlinClass(StatesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddAddressesInvoicesFragment$special$$inlined$viewModels$default$19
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
    }
}
