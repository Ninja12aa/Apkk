package com.easytrip.user.ui.fragments.home.myAccount.addresses;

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
import com.easytrip.user.cases.addresses.update.EditAddressViewModel;
import com.easytrip.user.cases.addresses.update.EditAddressViewModelFactory;
import com.easytrip.user.cases.addresses.update.UpdateAddressFormState;
import com.easytrip.user.cases.states.StatesViewModel;
import com.easytrip.user.cases.states.StatesViewModelFactory;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.easytrip.user.core.models.addresses.update.UpdateAddressResponse;
import com.easytrip.user.core.models.states.StatesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentEditAddressBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: EditAddressFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\u0016\u0010\u0019\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\u0012\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010'\u001a\u00020\u0013H\u0016J\u001a\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\"2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006*"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/addresses/EditAddressFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentEditAddressBinding;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "statesViewModel", "Lcom/easytrip/user/cases/states/StatesViewModel;", "getStatesViewModel", "()Lcom/easytrip/user/cases/states/StatesViewModel;", "statesViewModel$delegate", "Lkotlin/Lazy;", "updateAddressViewModel", "Lcom/easytrip/user/cases/addresses/update/EditAddressViewModel;", "getUpdateAddressViewModel", "()Lcom/easytrip/user/cases/addresses/update/EditAddressViewModel;", "updateAddressViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorStatesSpinner", "endLoadingBehavior", "endLoadingBehaviorStatesSpinner", "initBindingViewModel", "initButtonContinue", "initSpinnerStates", "states", "", "", "initTooltip", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditAddressFragment extends BaseFragment {
    private FragmentEditAddressBinding _binding;
    private AccountAddress accountAddress;

    /* renamed from: statesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy statesViewModel;

    /* renamed from: updateAddressViewModel$delegate, reason: from kotlin metadata */
    private final Lazy updateAddressViewModel;

    private final EditAddressViewModel getUpdateAddressViewModel() {
        return (EditAddressViewModel) this.updateAddressViewModel.getValue();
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
        ViewDataBinding inflate = DataBindingUtil.inflate(inflater, R.layout.fragment_edit_address, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentEditAddressBinding fragmentEditAddressBinding = (FragmentEditAddressBinding) inflate;
        this._binding = fragmentEditAddressBinding;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        return fragmentEditAddressBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initBindingViewModel();
        initButtonContinue();
        initTooltip();
        getUpdateAddressViewModel().getEditAddressForm().observe(getViewLifecycleOwner(), new EditAddressFragment$sam$androidx_lifecycle_Observer$0(new Function1<UpdateAddressFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateAddressFormState updateAddressFormState) {
                invoke2(updateAddressFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(UpdateAddressFormState updateAddressFormState) {
                FragmentEditAddressBinding fragmentEditAddressBinding;
                FragmentEditAddressBinding fragmentEditAddressBinding2;
                FragmentEditAddressBinding fragmentEditAddressBinding3;
                FragmentEditAddressBinding fragmentEditAddressBinding4;
                FragmentEditAddressBinding fragmentEditAddressBinding5;
                FragmentEditAddressBinding fragmentEditAddressBinding6;
                FragmentEditAddressBinding fragmentEditAddressBinding7;
                fragmentEditAddressBinding = EditAddressFragment.this._binding;
                FragmentEditAddressBinding fragmentEditAddressBinding8 = null;
                if (fragmentEditAddressBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentEditAddressBinding = null;
                }
                fragmentEditAddressBinding.btnContinue.setEnabled(updateAddressFormState.isDataValid());
                if (updateAddressFormState.getAliasError() != null) {
                    fragmentEditAddressBinding7 = EditAddressFragment.this._binding;
                    if (fragmentEditAddressBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentEditAddressBinding7 = null;
                    }
                    fragmentEditAddressBinding7.aliasInput.setError(EditAddressFragment.this.getString(updateAddressFormState.getAliasError().intValue()));
                } else if (updateAddressFormState.getAddressError() != null) {
                    fragmentEditAddressBinding5 = EditAddressFragment.this._binding;
                    if (fragmentEditAddressBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentEditAddressBinding5 = null;
                    }
                    fragmentEditAddressBinding5.addressInput.setError(EditAddressFragment.this.getString(updateAddressFormState.getAddressError().intValue()));
                } else if (updateAddressFormState.getPostcodeError() != null) {
                    fragmentEditAddressBinding4 = EditAddressFragment.this._binding;
                    if (fragmentEditAddressBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentEditAddressBinding4 = null;
                    }
                    fragmentEditAddressBinding4.zipCodeInput.setError(EditAddressFragment.this.getString(updateAddressFormState.getPostcodeError().intValue()));
                } else if (updateAddressFormState.getCityError() != null) {
                    fragmentEditAddressBinding3 = EditAddressFragment.this._binding;
                    if (fragmentEditAddressBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentEditAddressBinding3 = null;
                    }
                    fragmentEditAddressBinding3.cityInput.setError(EditAddressFragment.this.getString(updateAddressFormState.getCityError().intValue()));
                } else if (updateAddressFormState.getSuburbError() != null) {
                    fragmentEditAddressBinding2 = EditAddressFragment.this._binding;
                    if (fragmentEditAddressBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentEditAddressBinding2 = null;
                    }
                    fragmentEditAddressBinding2.suburbInput.setError(EditAddressFragment.this.getString(updateAddressFormState.getSuburbError().intValue()));
                }
                fragmentEditAddressBinding6 = EditAddressFragment.this._binding;
                if (fragmentEditAddressBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentEditAddressBinding8 = fragmentEditAddressBinding6;
                }
                fragmentEditAddressBinding8.btnContinue.isEnabled();
            }
        }));
        getUpdateAddressViewModel().getUpdateAddressResource().observe(getViewLifecycleOwner(), new EditAddressFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends UpdateAddressResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$onViewCreated$2

            /* compiled from: EditAddressFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends UpdateAddressResponse>> event) {
                invoke2((Event<Resource<UpdateAddressResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<UpdateAddressResponse>> event) {
                Resource<UpdateAddressResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    EditAddressFragment editAddressFragment = EditAddressFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editAddressFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        editAddressFragment.endLoadingBehavior();
                        editAddressFragment.showError(editAddressFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    editAddressFragment.endLoadingBehavior();
                    UpdateAddressResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        if (Intrinsics.areEqual(data.getData().getStatus(), "OK")) {
                            String string = editAddressFragment.getString(R.string.message_success_address_update);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            editAddressFragment.showSuccess(string);
                            FragmentKt.findNavController(editAddressFragment).popBackStack();
                            return;
                        }
                        String string2 = editAddressFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        editAddressFragment.showError(string2);
                    }
                }
            }
        }));
    }

    private final void initBindingViewModel() {
        AccountAddress accountAddress = this.accountAddress;
        FragmentEditAddressBinding fragmentEditAddressBinding = null;
        if (accountAddress != null) {
            EditAddressViewModel updateAddressViewModel = getUpdateAddressViewModel();
            AccountAddress accountAddress2 = this.accountAddress;
            updateAddressViewModel.setAddressId(String.valueOf(accountAddress2 != null ? Long.valueOf(accountAddress2.getAddressID()) : null));
            String addressAlias = accountAddress.getAddressAlias();
            if (addressAlias == null) {
                addressAlias = "";
            }
            updateAddressViewModel.setAlias(addressAlias);
            String street = accountAddress.getStreet();
            if (street == null) {
                street = "";
            }
            updateAddressViewModel.setAddress(street);
            String zipCode = accountAddress.getZipCode();
            if (zipCode == null) {
                zipCode = "";
            }
            updateAddressViewModel.setPostcode(zipCode);
            String state = accountAddress.getState();
            if (state == null) {
                state = "";
            }
            updateAddressViewModel.setState(state);
            String municipality = accountAddress.getMunicipality();
            if (municipality == null) {
                municipality = "";
            }
            updateAddressViewModel.setCity(municipality);
            String suburb = accountAddress.getSuburb();
            if (suburb == null) {
                suburb = "";
            }
            updateAddressViewModel.setSuburb(suburb);
            String reference = accountAddress.getReference();
            updateAddressViewModel.setReferences(reference != null ? reference : "");
            FragmentEditAddressBinding fragmentEditAddressBinding2 = this._binding;
            if (fragmentEditAddressBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentEditAddressBinding2 = null;
            }
            fragmentEditAddressBinding2.statesAutocompleteTextview.setText((CharSequence) updateAddressViewModel.getState(), false);
        }
        FragmentEditAddressBinding fragmentEditAddressBinding3 = this._binding;
        if (fragmentEditAddressBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding3 = null;
        }
        fragmentEditAddressBinding3.setLifecycleOwner(this);
        FragmentEditAddressBinding fragmentEditAddressBinding4 = this._binding;
        if (fragmentEditAddressBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressBinding = fragmentEditAddressBinding4;
        }
        fragmentEditAddressBinding.setViewModel(getUpdateAddressViewModel());
    }

    private final void initTooltip() {
        FragmentEditAddressBinding fragmentEditAddressBinding = this._binding;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        fragmentEditAddressBinding.helpAlias.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAddressFragment.initTooltip$lambda$3(EditAddressFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTooltip$lambda$3(EditAddressFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.message_tooltip_address_alias);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showBottomSheetGenericTooltip(string);
    }

    private final void initButtonContinue() {
        FragmentEditAddressBinding fragmentEditAddressBinding = this._binding;
        FragmentEditAddressBinding fragmentEditAddressBinding2 = null;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        fragmentEditAddressBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAddressFragment.initButtonContinue$lambda$4(EditAddressFragment.this, view);
            }
        });
        FragmentEditAddressBinding fragmentEditAddressBinding3 = this._binding;
        if (fragmentEditAddressBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressBinding2 = fragmentEditAddressBinding3;
        }
        fragmentEditAddressBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAddressFragment.initButtonContinue$lambda$5(EditAddressFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$4(EditAddressFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getUpdateAddressViewModel().updateAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$5(EditAddressFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getStatesViewModel().getStates();
        getStatesViewModel().getStatesResource().observe(getViewLifecycleOwner(), new EditAddressFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends StatesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$onResume$1

            /* compiled from: EditAddressFragment.kt */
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
                    EditAddressFragment editAddressFragment = EditAddressFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editAddressFragment.beginLoadingBehaviorStatesSpinner();
                        return;
                    }
                    if (i == 2) {
                        editAddressFragment.endLoadingBehaviorStatesSpinner();
                        editAddressFragment.showError(editAddressFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        editAddressFragment.endLoadingBehaviorStatesSpinner();
                        StatesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        editAddressFragment.initSpinnerStates(data);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerStates(List<String> states) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, states);
        FragmentEditAddressBinding fragmentEditAddressBinding = this._binding;
        FragmentEditAddressBinding fragmentEditAddressBinding2 = null;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        fragmentEditAddressBinding.statesAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentEditAddressBinding fragmentEditAddressBinding3 = this._binding;
        if (fragmentEditAddressBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressBinding2 = fragmentEditAddressBinding3;
        }
        fragmentEditAddressBinding2.statesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditAddressFragment.initSpinnerStates$lambda$6(EditAddressFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerStates$lambda$6(EditAddressFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String valueOf = String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null);
        EditAddressViewModel updateAddressViewModel = this$0.getUpdateAddressViewModel();
        if (valueOf == null) {
            valueOf = "";
        }
        updateAddressViewModel.setState(valueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentEditAddressBinding fragmentEditAddressBinding = this._binding;
        FragmentEditAddressBinding fragmentEditAddressBinding2 = null;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        fragmentEditAddressBinding.loader.setVisibility(8);
        FragmentEditAddressBinding fragmentEditAddressBinding3 = this._binding;
        if (fragmentEditAddressBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding3 = null;
        }
        fragmentEditAddressBinding3.btnContinue.setVisibility(0);
        FragmentEditAddressBinding fragmentEditAddressBinding4 = this._binding;
        if (fragmentEditAddressBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding4 = null;
        }
        fragmentEditAddressBinding4.btnContinue.setEnabled(true);
        FragmentEditAddressBinding fragmentEditAddressBinding5 = this._binding;
        if (fragmentEditAddressBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding5 = null;
        }
        fragmentEditAddressBinding5.btnBack.setVisibility(0);
        FragmentEditAddressBinding fragmentEditAddressBinding6 = this._binding;
        if (fragmentEditAddressBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressBinding2 = fragmentEditAddressBinding6;
        }
        fragmentEditAddressBinding2.btnBack.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentEditAddressBinding fragmentEditAddressBinding = this._binding;
        FragmentEditAddressBinding fragmentEditAddressBinding2 = null;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        fragmentEditAddressBinding.btnContinue.setVisibility(4);
        FragmentEditAddressBinding fragmentEditAddressBinding3 = this._binding;
        if (fragmentEditAddressBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding3 = null;
        }
        fragmentEditAddressBinding3.btnContinue.setEnabled(false);
        FragmentEditAddressBinding fragmentEditAddressBinding4 = this._binding;
        if (fragmentEditAddressBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding4 = null;
        }
        fragmentEditAddressBinding4.btnBack.setVisibility(4);
        FragmentEditAddressBinding fragmentEditAddressBinding5 = this._binding;
        if (fragmentEditAddressBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding5 = null;
        }
        fragmentEditAddressBinding5.btnBack.setEnabled(false);
        FragmentEditAddressBinding fragmentEditAddressBinding6 = this._binding;
        if (fragmentEditAddressBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditAddressBinding2 = fragmentEditAddressBinding6;
        }
        fragmentEditAddressBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorStatesSpinner() {
        FragmentEditAddressBinding fragmentEditAddressBinding = this._binding;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        fragmentEditAddressBinding.statesInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorStatesSpinner() {
        FragmentEditAddressBinding fragmentEditAddressBinding = this._binding;
        if (fragmentEditAddressBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditAddressBinding = null;
        }
        fragmentEditAddressBinding.statesInputLayout.setVisibility(8);
    }

    public EditAddressFragment() {
        final EditAddressFragment editAddressFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$updateAddressViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditAddressFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new EditAddressViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$2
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
        this.updateAddressViewModel = FragmentViewModelLazyKt.createViewModelLazy(editAddressFragment, Reflection.getOrCreateKotlinClass(EditAddressViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$statesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditAddressFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new StatesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.statesViewModel = FragmentViewModelLazyKt.createViewModelLazy(editAddressFragment, Reflection.getOrCreateKotlinClass(StatesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.EditAddressFragment$special$$inlined$viewModels$default$9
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
    }
}
