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
import com.easytrip.user.cases.addressesInvoices.update.UpdateAddressInvoiceFormState;
import com.easytrip.user.cases.addressesInvoices.update.UpdateAddressInvoiceViewModel;
import com.easytrip.user.cases.addressesInvoices.update.UpdateAddressInvoiceViewModelFactory;
import com.easytrip.user.cases.cfdis.CFDIViewModel;
import com.easytrip.user.cases.cfdis.CFDIViewModelFactory;
import com.easytrip.user.cases.fiscalRegimes.FiscalRegimesViewModel;
import com.easytrip.user.cases.fiscalRegimes.FiscalRegimesViewModelFactory;
import com.easytrip.user.cases.states.StatesViewModel;
import com.easytrip.user.cases.states.StatesViewModelFactory;
import com.easytrip.user.core.models.addressesInvoices.get.AccountAddressInvoices;
import com.easytrip.user.core.models.addressesInvoices.update.UpdateAddressInvoiceResponse;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.easytrip.user.core.models.cfdi.CFDIResponse;
import com.easytrip.user.core.models.fiscalRegimes.FiscalRegimesResponse;
import com.easytrip.user.core.models.states.StatesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentEditAddressInvoiceBinding;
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
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: EditAddressInvoiceFragment.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u001dH\u0002J\u001c\u0010'\u001a\u00020\u001d2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0)H\u0002J\u001c\u0010+\u001a\u00020\u001d2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0)H\u0002J\u0016\u0010-\u001a\u00020\u001d2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020*0/H\u0002J\b\u00100\u001a\u00020\u001dH\u0002J\u0012\u00101\u001a\u00020\u001d2\b\u00102\u001a\u0004\u0018\u000103H\u0016J&\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u0010:\u001a\u00020\u001dH\u0016J\u001a\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u0002052\b\u00102\u001a\u0004\u0018\u000103H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0019\u0010\u001a¨\u0006="}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/EditAddressInvoiceFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentEditAddressInvoiceBinding;", "accountAddressInvoice", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "cfdiViewModel", "Lcom/easytrip/user/cases/cfdis/CFDIViewModel;", "getCfdiViewModel", "()Lcom/easytrip/user/cases/cfdis/CFDIViewModel;", "cfdiViewModel$delegate", "Lkotlin/Lazy;", "fiscalRegimesViewModel", "Lcom/easytrip/user/cases/fiscalRegimes/FiscalRegimesViewModel;", "getFiscalRegimesViewModel", "()Lcom/easytrip/user/cases/fiscalRegimes/FiscalRegimesViewModel;", "fiscalRegimesViewModel$delegate", "statesViewModel", "Lcom/easytrip/user/cases/states/StatesViewModel;", "getStatesViewModel", "()Lcom/easytrip/user/cases/states/StatesViewModel;", "statesViewModel$delegate", "updateAddressInvoiceViewModel", "Lcom/easytrip/user/cases/addressesInvoices/update/UpdateAddressInvoiceViewModel;", "getUpdateAddressInvoiceViewModel", "()Lcom/easytrip/user/cases/addressesInvoices/update/UpdateAddressInvoiceViewModel;", "updateAddressInvoiceViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorCFDISpinner", "beginLoadingBehaviorFiscalRegimesSpinner", "beginLoadingBehaviorStatesSpinner", "endLoadingBehavior", "endLoadingBehaviorCFDISpinner", "endLoadingBehaviorFiscalRegimesSpinner", "endLoadingBehaviorStatesSpinner", "initBindingViewModel", "initButtonContinue", "initSpinnerCFDIs", "cfdis", "", "", "initSpinnerFiscalRegimes", "fiscalRegimes", "initSpinnerStates", "states", "", "initTooltip", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditAddressInvoiceFragment extends BaseFragment {
    private FragmentEditAddressInvoiceBinding _binding;
    private AccountAddressInvoices accountAddressInvoice;

    /* renamed from: cfdiViewModel$delegate, reason: from kotlin metadata */
    private final Lazy cfdiViewModel;

    /* renamed from: fiscalRegimesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy fiscalRegimesViewModel;

    /* renamed from: statesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy statesViewModel;

    /* renamed from: updateAddressInvoiceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy updateAddressInvoiceViewModel;

    private final UpdateAddressInvoiceViewModel getUpdateAddressInvoiceViewModel() {
        return (UpdateAddressInvoiceViewModel) this.updateAddressInvoiceViewModel.getValue();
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
        this.accountAddressInvoice = (AccountAddressInvoices) requireArguments().get("accountAddressInvoice");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(inflater, R.layout.fragment_edit_address_invoice, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = (FragmentEditAddressInvoiceBinding) inflate;
        this._binding = fragmentEditAddressInvoiceBinding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        return fragmentEditAddressInvoiceBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initBindingViewModel();
        initButtonContinue();
        initTooltip();
        getUpdateAddressInvoiceViewModel().getUpdateAddressInvoiceForm().observe(getViewLifecycleOwner(), new EditAddressInvoiceFragment$sam$androidx_lifecycle_Observer$0(new Function1<UpdateAddressInvoiceFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateAddressInvoiceFormState updateAddressInvoiceFormState) {
                invoke2(updateAddressInvoiceFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UpdateAddressInvoiceFormState updateAddressInvoiceFormState) {
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding;
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2;
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3;
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding4;
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding5;
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding6;
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding7;
                fragmentEditAddressInvoiceBinding = EditAddressInvoiceFragment.this._binding;
                FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding8 = null;
                if (fragmentEditAddressInvoiceBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentEditAddressInvoiceBinding = null;
                }
                fragmentEditAddressInvoiceBinding.btnContinue.setEnabled(updateAddressInvoiceFormState.isDataValid());
                if (updateAddressInvoiceFormState.getBusinessNameError() != null) {
                    fragmentEditAddressInvoiceBinding7 = EditAddressInvoiceFragment.this._binding;
                    if (fragmentEditAddressInvoiceBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAddressInvoiceBinding8 = fragmentEditAddressInvoiceBinding7;
                    }
                    fragmentEditAddressInvoiceBinding8.businessNameInput.setError(EditAddressInvoiceFragment.this.getString(updateAddressInvoiceFormState.getBusinessNameError().intValue()));
                    return;
                }
                if (updateAddressInvoiceFormState.getNewRfcError() != null) {
                    fragmentEditAddressInvoiceBinding6 = EditAddressInvoiceFragment.this._binding;
                    if (fragmentEditAddressInvoiceBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAddressInvoiceBinding8 = fragmentEditAddressInvoiceBinding6;
                    }
                    fragmentEditAddressInvoiceBinding8.rfcInput.setError(EditAddressInvoiceFragment.this.getString(updateAddressInvoiceFormState.getNewRfcError().intValue()));
                    return;
                }
                if (updateAddressInvoiceFormState.getAddressError() != null) {
                    fragmentEditAddressInvoiceBinding5 = EditAddressInvoiceFragment.this._binding;
                    if (fragmentEditAddressInvoiceBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAddressInvoiceBinding8 = fragmentEditAddressInvoiceBinding5;
                    }
                    fragmentEditAddressInvoiceBinding8.addressInput.setError(EditAddressInvoiceFragment.this.getString(updateAddressInvoiceFormState.getAddressError().intValue()));
                    return;
                }
                if (updateAddressInvoiceFormState.getPostcodeError() != null) {
                    fragmentEditAddressInvoiceBinding4 = EditAddressInvoiceFragment.this._binding;
                    if (fragmentEditAddressInvoiceBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAddressInvoiceBinding8 = fragmentEditAddressInvoiceBinding4;
                    }
                    fragmentEditAddressInvoiceBinding8.zipCodeInput.setError(EditAddressInvoiceFragment.this.getString(updateAddressInvoiceFormState.getPostcodeError().intValue()));
                    return;
                }
                if (updateAddressInvoiceFormState.getCityError() != null) {
                    fragmentEditAddressInvoiceBinding3 = EditAddressInvoiceFragment.this._binding;
                    if (fragmentEditAddressInvoiceBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAddressInvoiceBinding8 = fragmentEditAddressInvoiceBinding3;
                    }
                    fragmentEditAddressInvoiceBinding8.cityInput.setError(EditAddressInvoiceFragment.this.getString(updateAddressInvoiceFormState.getCityError().intValue()));
                    return;
                }
                if (updateAddressInvoiceFormState.getSuburbError() != null) {
                    fragmentEditAddressInvoiceBinding2 = EditAddressInvoiceFragment.this._binding;
                    if (fragmentEditAddressInvoiceBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditAddressInvoiceBinding8 = fragmentEditAddressInvoiceBinding2;
                    }
                    fragmentEditAddressInvoiceBinding8.suburbInput.setError(EditAddressInvoiceFragment.this.getString(updateAddressInvoiceFormState.getSuburbError().intValue()));
                }
            }
        }));
        getUpdateAddressInvoiceViewModel().getUpdateAddressInvoiceResource().observe(getViewLifecycleOwner(), new EditAddressInvoiceFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends UpdateAddressInvoiceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$onViewCreated$2

            /* compiled from: EditAddressInvoiceFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends UpdateAddressInvoiceResponse>> event) {
                invoke2((Event<Resource<UpdateAddressInvoiceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<UpdateAddressInvoiceResponse>> event) {
                Resource<UpdateAddressInvoiceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    EditAddressInvoiceFragment editAddressInvoiceFragment = EditAddressInvoiceFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editAddressInvoiceFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        editAddressInvoiceFragment.endLoadingBehavior();
                        editAddressInvoiceFragment.showError(editAddressInvoiceFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    editAddressInvoiceFragment.endLoadingBehavior();
                    UpdateAddressInvoiceResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        if (Intrinsics.areEqual(data.getData().getStatus(), "OK")) {
                            String string = editAddressInvoiceFragment.getString(R.string.message_success_address_invoice_update);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            editAddressInvoiceFragment.showSuccess(string);
                            FragmentKt.findNavController(editAddressInvoiceFragment).popBackStack();
                            return;
                        }
                        String string2 = editAddressInvoiceFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        editAddressInvoiceFragment.showError(string2);
                    }
                }
            }
        }));
    }

    private final void initTooltip() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.helpRfc.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAddressInvoiceFragment.initTooltip$lambda$1(EditAddressInvoiceFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTooltip$lambda$1(EditAddressInvoiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.info_rfc_tooltip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showBottomSheetGenericTooltip(string);
    }

    private final void initButtonContinue() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2 = null;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAddressInvoiceFragment.initButtonContinue$lambda$2(EditAddressInvoiceFragment.this, view);
            }
        });
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3 = this._binding;
        if (fragmentEditAddressInvoiceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressInvoiceBinding2 = fragmentEditAddressInvoiceBinding3;
        }
        fragmentEditAddressInvoiceBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAddressInvoiceFragment.initButtonContinue$lambda$3(EditAddressInvoiceFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$2(EditAddressInvoiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateAddressInvoiceViewModel().updateAddressInvoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$3(EditAddressInvoiceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    private final void initBindingViewModel() {
        String str;
        String str2;
        String str3;
        AccountAddressInvoices accountAddressInvoices = this.accountAddressInvoice;
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = null;
        if (accountAddressInvoices != null) {
            UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = getUpdateAddressInvoiceViewModel();
            AccountRFCList rfcItem = accountAddressInvoices.getRfcItem();
            if (rfcItem == null || (str = rfcItem.getRfcNumber()) == null) {
                str = "";
            }
            updateAddressInvoiceViewModel.setRfcId(str);
            AccountRFCList rfcItem2 = accountAddressInvoices.getRfcItem();
            if (rfcItem2 == null || (str2 = rfcItem2.getName()) == null) {
                str2 = "";
            }
            updateAddressInvoiceViewModel.setBusinessName(str2);
            AccountRFCList rfcItem3 = accountAddressInvoices.getRfcItem();
            if (rfcItem3 == null || (str3 = rfcItem3.getRfcNumber()) == null) {
                str3 = "";
            }
            updateAddressInvoiceViewModel.setNewRfc(str3);
            String street = accountAddressInvoices.getStreet();
            if (street == null) {
                street = "";
            }
            updateAddressInvoiceViewModel.setAddress(street);
            String reference = accountAddressInvoices.getReference();
            if (reference == null) {
                reference = "";
            }
            updateAddressInvoiceViewModel.setReferences(reference);
            String zipCode = accountAddressInvoices.getZipCode();
            if (zipCode == null) {
                zipCode = "";
            }
            updateAddressInvoiceViewModel.setPostcode(zipCode);
            String state = accountAddressInvoices.getState();
            if (state == null) {
                state = "";
            }
            updateAddressInvoiceViewModel.setState(state);
            String municipality = accountAddressInvoices.getMunicipality();
            if (municipality == null) {
                municipality = "";
            }
            updateAddressInvoiceViewModel.setCity(municipality);
            String suburb = accountAddressInvoices.getSuburb();
            updateAddressInvoiceViewModel.setSuburb(suburb != null ? suburb : "");
            FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2 = this._binding;
            if (fragmentEditAddressInvoiceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentEditAddressInvoiceBinding2 = null;
            }
            fragmentEditAddressInvoiceBinding2.statesAutocompleteTextview.setText((CharSequence) getUpdateAddressInvoiceViewModel().getState(), false);
        }
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3 = this._binding;
        if (fragmentEditAddressInvoiceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding3 = null;
        }
        fragmentEditAddressInvoiceBinding3.setLifecycleOwner(this);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding4 = this._binding;
        if (fragmentEditAddressInvoiceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressInvoiceBinding = fragmentEditAddressInvoiceBinding4;
        }
        fragmentEditAddressInvoiceBinding.setViewModel(getUpdateAddressInvoiceViewModel());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getFiscalRegimesViewModel().getFiscalRegimes();
        getFiscalRegimesViewModel().getFiscalRegimesResource().observe(getViewLifecycleOwner(), new EditAddressInvoiceFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends FiscalRegimesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$onResume$1

            /* compiled from: EditAddressInvoiceFragment.kt */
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
                    EditAddressInvoiceFragment editAddressInvoiceFragment = EditAddressInvoiceFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editAddressInvoiceFragment.beginLoadingBehaviorFiscalRegimesSpinner();
                        return;
                    }
                    if (i == 2) {
                        editAddressInvoiceFragment.endLoadingBehaviorFiscalRegimesSpinner();
                        editAddressInvoiceFragment.showError(editAddressInvoiceFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        editAddressInvoiceFragment.endLoadingBehaviorFiscalRegimesSpinner();
                        FiscalRegimesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        editAddressInvoiceFragment.initSpinnerFiscalRegimes(data);
                    }
                }
            }
        }));
        getCfdiViewModel().getCFDIs();
        getCfdiViewModel().getCfdiResource().observe(getViewLifecycleOwner(), new EditAddressInvoiceFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CFDIResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$onResume$2

            /* compiled from: EditAddressInvoiceFragment.kt */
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
                    EditAddressInvoiceFragment editAddressInvoiceFragment = EditAddressInvoiceFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editAddressInvoiceFragment.beginLoadingBehaviorCFDISpinner();
                        return;
                    }
                    if (i == 2) {
                        editAddressInvoiceFragment.endLoadingBehaviorCFDISpinner();
                        editAddressInvoiceFragment.showError(editAddressInvoiceFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        editAddressInvoiceFragment.endLoadingBehaviorCFDISpinner();
                        CFDIResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        editAddressInvoiceFragment.initSpinnerCFDIs(data);
                    }
                }
            }
        }));
        getStatesViewModel().getStates();
        getStatesViewModel().getStatesResource().observe(getViewLifecycleOwner(), new EditAddressInvoiceFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends StatesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$onResume$3

            /* compiled from: EditAddressInvoiceFragment.kt */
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
                    EditAddressInvoiceFragment editAddressInvoiceFragment = EditAddressInvoiceFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editAddressInvoiceFragment.beginLoadingBehaviorStatesSpinner();
                        return;
                    }
                    if (i == 2) {
                        editAddressInvoiceFragment.endLoadingBehaviorStatesSpinner();
                        editAddressInvoiceFragment.showError(editAddressInvoiceFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        editAddressInvoiceFragment.endLoadingBehaviorStatesSpinner();
                        StatesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        editAddressInvoiceFragment.initSpinnerStates(data);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerFiscalRegimes(Map<String, String> fiscalRegimes) {
        AccountRFCList rfcItem;
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(fiscalRegimes.values()));
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2 = null;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.fiscalRegimesAutocompleteTextview.setAdapter(arrayAdapter);
        AccountAddressInvoices accountAddressInvoices = this.accountAddressInvoice;
        String regimenFiscal = (accountAddressInvoices == null || (rfcItem = accountAddressInvoices.getRfcItem()) == null) ? null : rfcItem.getRegimenFiscal();
        if (fiscalRegimes.containsKey(regimenFiscal)) {
            FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3 = this._binding;
            if (fragmentEditAddressInvoiceBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentEditAddressInvoiceBinding3 = null;
            }
            AutoCompleteTextView autoCompleteTextView = fragmentEditAddressInvoiceBinding3.fiscalRegimesAutocompleteTextview;
            Intrinsics.checkNotNull(regimenFiscal);
            autoCompleteTextView.setText((CharSequence) MapsKt.getValue(fiscalRegimes, regimenFiscal), false);
            getUpdateAddressInvoiceViewModel().setFiscalRegimen(regimenFiscal);
        }
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding4 = this._binding;
        if (fragmentEditAddressInvoiceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressInvoiceBinding2 = fragmentEditAddressInvoiceBinding4;
        }
        fragmentEditAddressInvoiceBinding2.fiscalRegimesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditAddressInvoiceFragment.initSpinnerFiscalRegimes$lambda$6(EditAddressInvoiceFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerFiscalRegimes$lambda$6(EditAddressInvoiceFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = this$0.getUpdateAddressInvoiceViewModel();
        String str = this$0.getFiscalRegimesViewModel().getfiscalRegiumesKeysListList().get(i);
        if (str == null) {
            str = "";
        }
        updateAddressInvoiceViewModel.setFiscalRegimen(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerCFDIs(Map<String, String> cfdis) {
        AccountRFCList rfcItem;
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(cfdis.values()));
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2 = null;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.cfdisAutocompleteTextview.setAdapter(arrayAdapter);
        AccountAddressInvoices accountAddressInvoices = this.accountAddressInvoice;
        String usoCfdi = (accountAddressInvoices == null || (rfcItem = accountAddressInvoices.getRfcItem()) == null) ? null : rfcItem.getUsoCfdi();
        if (cfdis.containsKey(usoCfdi)) {
            FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3 = this._binding;
            if (fragmentEditAddressInvoiceBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentEditAddressInvoiceBinding3 = null;
            }
            AutoCompleteTextView autoCompleteTextView = fragmentEditAddressInvoiceBinding3.cfdisAutocompleteTextview;
            Intrinsics.checkNotNull(usoCfdi);
            autoCompleteTextView.setText((CharSequence) MapsKt.getValue(cfdis, usoCfdi), false);
            getUpdateAddressInvoiceViewModel().setCfdi(usoCfdi);
        }
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding4 = this._binding;
        if (fragmentEditAddressInvoiceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressInvoiceBinding2 = fragmentEditAddressInvoiceBinding4;
        }
        fragmentEditAddressInvoiceBinding2.cfdisAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditAddressInvoiceFragment.initSpinnerCFDIs$lambda$7(EditAddressInvoiceFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerCFDIs$lambda$7(EditAddressInvoiceFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = this$0.getUpdateAddressInvoiceViewModel();
        String str = this$0.getCfdiViewModel().getCfdiKeysListList().get(i);
        if (str == null) {
            str = "";
        }
        updateAddressInvoiceViewModel.setCfdi(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerStates(List<String> states) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, states);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2 = null;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.statesAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3 = this._binding;
        if (fragmentEditAddressInvoiceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressInvoiceBinding2 = fragmentEditAddressInvoiceBinding3;
        }
        fragmentEditAddressInvoiceBinding2.statesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditAddressInvoiceFragment.initSpinnerStates$lambda$8(EditAddressInvoiceFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerStates$lambda$8(EditAddressInvoiceFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String valueOf = String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null);
        UpdateAddressInvoiceViewModel updateAddressInvoiceViewModel = this$0.getUpdateAddressInvoiceViewModel();
        if (valueOf == null) {
            valueOf = "";
        }
        updateAddressInvoiceViewModel.setState(valueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2 = null;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.loader.setVisibility(8);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3 = this._binding;
        if (fragmentEditAddressInvoiceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding3 = null;
        }
        fragmentEditAddressInvoiceBinding3.btnContinue.setVisibility(0);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding4 = this._binding;
        if (fragmentEditAddressInvoiceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding4 = null;
        }
        fragmentEditAddressInvoiceBinding4.btnContinue.setEnabled(true);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding5 = this._binding;
        if (fragmentEditAddressInvoiceBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding5 = null;
        }
        fragmentEditAddressInvoiceBinding5.btnBack.setVisibility(0);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding6 = this._binding;
        if (fragmentEditAddressInvoiceBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressInvoiceBinding2 = fragmentEditAddressInvoiceBinding6;
        }
        fragmentEditAddressInvoiceBinding2.btnBack.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding2 = null;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.btnContinue.setVisibility(4);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding3 = this._binding;
        if (fragmentEditAddressInvoiceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding3 = null;
        }
        fragmentEditAddressInvoiceBinding3.btnContinue.setEnabled(false);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding4 = this._binding;
        if (fragmentEditAddressInvoiceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding4 = null;
        }
        fragmentEditAddressInvoiceBinding4.btnBack.setVisibility(4);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding5 = this._binding;
        if (fragmentEditAddressInvoiceBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding5 = null;
        }
        fragmentEditAddressInvoiceBinding5.btnBack.setEnabled(false);
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding6 = this._binding;
        if (fragmentEditAddressInvoiceBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressInvoiceBinding2 = fragmentEditAddressInvoiceBinding6;
        }
        fragmentEditAddressInvoiceBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorFiscalRegimesSpinner() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.fiscalRegimesInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorFiscalRegimesSpinner() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.fiscalRegimesInputLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorCFDISpinner() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.cfdiInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorCFDISpinner() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.cfdiInputLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorStatesSpinner() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.statesInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorStatesSpinner() {
        FragmentEditAddressInvoiceBinding fragmentEditAddressInvoiceBinding = this._binding;
        if (fragmentEditAddressInvoiceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressInvoiceBinding = null;
        }
        fragmentEditAddressInvoiceBinding.statesInputLayout.setVisibility(8);
    }

    public EditAddressInvoiceFragment() {
        final EditAddressInvoiceFragment editAddressInvoiceFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$updateAddressInvoiceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditAddressInvoiceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new UpdateAddressInvoiceViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$2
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
        this.updateAddressInvoiceViewModel = FragmentViewModelLazyKt.createViewModelLazy(editAddressInvoiceFragment, Reflection.getOrCreateKotlinClass(UpdateAddressInvoiceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$fiscalRegimesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditAddressInvoiceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new FiscalRegimesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.fiscalRegimesViewModel = FragmentViewModelLazyKt.createViewModelLazy(editAddressInvoiceFragment, Reflection.getOrCreateKotlinClass(FiscalRegimesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$cfdiViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditAddressInvoiceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CFDIViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.cfdiViewModel = FragmentViewModelLazyKt.createViewModelLazy(editAddressInvoiceFragment, Reflection.getOrCreateKotlinClass(CFDIViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$14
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
        Function0<ViewModelProvider.Factory> function08 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$statesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditAddressInvoiceFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new StatesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function09 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$16
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy4 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$17
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.statesViewModel = FragmentViewModelLazyKt.createViewModelLazy(editAddressInvoiceFragment, Reflection.getOrCreateKotlinClass(StatesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$18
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.EditAddressInvoiceFragment$special$$inlined$viewModels$default$19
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
