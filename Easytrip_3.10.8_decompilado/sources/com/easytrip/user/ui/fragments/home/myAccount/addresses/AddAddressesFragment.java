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
import com.easytrip.user.cases.addresses.create.CreateAddressFormState;
import com.easytrip.user.cases.addresses.create.CreateAddressViewModel;
import com.easytrip.user.cases.addresses.create.CreateAddressViewModelFactory;
import com.easytrip.user.cases.states.StatesViewModel;
import com.easytrip.user.cases.states.StatesViewModelFactory;
import com.easytrip.user.core.models.addresses.create.CreateAddressData;
import com.easytrip.user.core.models.addresses.create.CreateAddressResponse;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.easytrip.user.core.models.states.StatesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentAddAddressesBinding;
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

/* compiled from: AddAddressesFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\u0016\u0010\u0019\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u0013H\u0016J\u001a\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006)"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/addresses/AddAddressesFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAddAddressesBinding;", "accountAddress", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "createAddressViewModel", "Lcom/easytrip/user/cases/addresses/create/CreateAddressViewModel;", "getCreateAddressViewModel", "()Lcom/easytrip/user/cases/addresses/create/CreateAddressViewModel;", "createAddressViewModel$delegate", "Lkotlin/Lazy;", "statesViewModel", "Lcom/easytrip/user/cases/states/StatesViewModel;", "getStatesViewModel", "()Lcom/easytrip/user/cases/states/StatesViewModel;", "statesViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorStatesSpinner", "endLoadingBehavior", "endLoadingBehaviorStatesSpinner", "initBindingViewModel", "initButtonContinue", "initSpinnerStates", "states", "", "", "initTooltip", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddAddressesFragment extends BaseFragment {
    private FragmentAddAddressesBinding _binding;
    private AccountAddress accountAddress;

    /* renamed from: createAddressViewModel$delegate, reason: from kotlin metadata */
    private final Lazy createAddressViewModel;

    /* renamed from: statesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy statesViewModel;

    private final CreateAddressViewModel getCreateAddressViewModel() {
        return (CreateAddressViewModel) this.createAddressViewModel.getValue();
    }

    private final StatesViewModel getStatesViewModel() {
        return (StatesViewModel) this.statesViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_add_addresses, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAddAddressesBinding fragmentAddAddressesBinding = (FragmentAddAddressesBinding) inflate;
        this._binding = fragmentAddAddressesBinding;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        return fragmentAddAddressesBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initBindingViewModel();
        initButtonContinue();
        initTooltip();
        getCreateAddressViewModel().getCreateAddressForm().observe(getViewLifecycleOwner(), new AddAddressesFragment$sam$androidx_lifecycle_Observer$0(new Function1<CreateAddressFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CreateAddressFormState createAddressFormState) {
                invoke2(createAddressFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CreateAddressFormState createAddressFormState) {
                FragmentAddAddressesBinding fragmentAddAddressesBinding;
                FragmentAddAddressesBinding fragmentAddAddressesBinding2;
                FragmentAddAddressesBinding fragmentAddAddressesBinding3;
                FragmentAddAddressesBinding fragmentAddAddressesBinding4;
                FragmentAddAddressesBinding fragmentAddAddressesBinding5;
                FragmentAddAddressesBinding fragmentAddAddressesBinding6;
                FragmentAddAddressesBinding fragmentAddAddressesBinding7;
                fragmentAddAddressesBinding = AddAddressesFragment.this._binding;
                FragmentAddAddressesBinding fragmentAddAddressesBinding8 = null;
                if (fragmentAddAddressesBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentAddAddressesBinding = null;
                }
                fragmentAddAddressesBinding.btnContinue.setEnabled(createAddressFormState.isDataValid());
                if (createAddressFormState.getAliasError() != null) {
                    fragmentAddAddressesBinding7 = AddAddressesFragment.this._binding;
                    if (fragmentAddAddressesBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentAddAddressesBinding7 = null;
                    }
                    fragmentAddAddressesBinding7.aliasInput.setError(AddAddressesFragment.this.getString(createAddressFormState.getAliasError().intValue()));
                } else if (createAddressFormState.getAddressError() != null) {
                    fragmentAddAddressesBinding5 = AddAddressesFragment.this._binding;
                    if (fragmentAddAddressesBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentAddAddressesBinding5 = null;
                    }
                    fragmentAddAddressesBinding5.addressInput.setError(AddAddressesFragment.this.getString(createAddressFormState.getAddressError().intValue()));
                } else if (createAddressFormState.getPostcodeError() != null) {
                    fragmentAddAddressesBinding4 = AddAddressesFragment.this._binding;
                    if (fragmentAddAddressesBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentAddAddressesBinding4 = null;
                    }
                    fragmentAddAddressesBinding4.zipCodeInput.setError(AddAddressesFragment.this.getString(createAddressFormState.getPostcodeError().intValue()));
                } else if (createAddressFormState.getCityError() != null) {
                    fragmentAddAddressesBinding3 = AddAddressesFragment.this._binding;
                    if (fragmentAddAddressesBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentAddAddressesBinding3 = null;
                    }
                    fragmentAddAddressesBinding3.cityInput.setError(AddAddressesFragment.this.getString(createAddressFormState.getCityError().intValue()));
                } else if (createAddressFormState.getSuburbError() != null) {
                    fragmentAddAddressesBinding2 = AddAddressesFragment.this._binding;
                    if (fragmentAddAddressesBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        fragmentAddAddressesBinding2 = null;
                    }
                    fragmentAddAddressesBinding2.suburbInput.setError(AddAddressesFragment.this.getString(createAddressFormState.getSuburbError().intValue()));
                }
                fragmentAddAddressesBinding6 = AddAddressesFragment.this._binding;
                if (fragmentAddAddressesBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentAddAddressesBinding8 = fragmentAddAddressesBinding6;
                }
                fragmentAddAddressesBinding8.btnContinue.isEnabled();
            }
        }));
        getCreateAddressViewModel().getCreateAddressResource().observe(getViewLifecycleOwner(), new AddAddressesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CreateAddressResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$onViewCreated$2

            /* compiled from: AddAddressesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CreateAddressResponse>> event) {
                invoke2((Event<Resource<CreateAddressResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CreateAddressResponse>> event) {
                Resource<CreateAddressResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddAddressesFragment addAddressesFragment = AddAddressesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addAddressesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        addAddressesFragment.endLoadingBehavior();
                        addAddressesFragment.showError(addAddressesFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    addAddressesFragment.endLoadingBehavior();
                    CreateAddressResponse data = contentIfNotHandled.getData();
                    if (data != null) {
                        CreateAddressData data2 = data.getData();
                        if (Intrinsics.areEqual(data2 != null ? data2.getRequestAccountAddressStatus() : null, "OK")) {
                            String string = addAddressesFragment.getString(R.string.message_success_address_create);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            addAddressesFragment.showSuccess(string);
                            FragmentKt.findNavController(addAddressesFragment).popBackStack();
                            return;
                        }
                        String string2 = addAddressesFragment.getString(R.string.error_request);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        addAddressesFragment.showError(string2);
                    }
                }
            }
        }));
    }

    private final void initBindingViewModel() {
        AccountAddress accountAddress = this.accountAddress;
        FragmentAddAddressesBinding fragmentAddAddressesBinding = null;
        if (accountAddress != null) {
            CreateAddressViewModel createAddressViewModel = getCreateAddressViewModel();
            String addressAlias = accountAddress.getAddressAlias();
            if (addressAlias == null) {
                addressAlias = "";
            }
            createAddressViewModel.setAlias(addressAlias);
            String street = accountAddress.getStreet();
            if (street == null) {
                street = "";
            }
            createAddressViewModel.setAddress(street);
            String zipCode = accountAddress.getZipCode();
            if (zipCode == null) {
                zipCode = "";
            }
            createAddressViewModel.setPostcode(zipCode);
            String state = accountAddress.getState();
            if (state == null) {
                state = "";
            }
            createAddressViewModel.setState(state);
            String municipality = accountAddress.getMunicipality();
            if (municipality == null) {
                municipality = "";
            }
            createAddressViewModel.setCity(municipality);
            String suburb = accountAddress.getSuburb();
            if (suburb == null) {
                suburb = "";
            }
            createAddressViewModel.setSuburb(suburb);
            String reference = accountAddress.getReference();
            createAddressViewModel.setReferences(reference != null ? reference : "");
            FragmentAddAddressesBinding fragmentAddAddressesBinding2 = this._binding;
            if (fragmentAddAddressesBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentAddAddressesBinding2 = null;
            }
            fragmentAddAddressesBinding2.statesAutocompleteTextview.setText((CharSequence) createAddressViewModel.getState(), false);
        }
        FragmentAddAddressesBinding fragmentAddAddressesBinding3 = this._binding;
        if (fragmentAddAddressesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding3 = null;
        }
        fragmentAddAddressesBinding3.setLifecycleOwner(this);
        FragmentAddAddressesBinding fragmentAddAddressesBinding4 = this._binding;
        if (fragmentAddAddressesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesBinding = fragmentAddAddressesBinding4;
        }
        fragmentAddAddressesBinding.setViewModel(getCreateAddressViewModel());
    }

    private final void initTooltip() {
        FragmentAddAddressesBinding fragmentAddAddressesBinding = this._binding;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        fragmentAddAddressesBinding.helpAlias.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAddressesFragment.initTooltip$lambda$2(AddAddressesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTooltip$lambda$2(AddAddressesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.message_tooltip_address_alias);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showBottomSheetGenericTooltip(string);
    }

    private final void initButtonContinue() {
        FragmentAddAddressesBinding fragmentAddAddressesBinding = this._binding;
        FragmentAddAddressesBinding fragmentAddAddressesBinding2 = null;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        fragmentAddAddressesBinding.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAddressesFragment.initButtonContinue$lambda$3(AddAddressesFragment.this, view);
            }
        });
        FragmentAddAddressesBinding fragmentAddAddressesBinding3 = this._binding;
        if (fragmentAddAddressesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesBinding2 = fragmentAddAddressesBinding3;
        }
        fragmentAddAddressesBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddAddressesFragment.initButtonContinue$lambda$4(AddAddressesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$3(AddAddressesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getCreateAddressViewModel().createAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonContinue$lambda$4(AddAddressesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getStatesViewModel().getStates();
        getStatesViewModel().getStatesResource().observe(getViewLifecycleOwner(), new AddAddressesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends StatesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$onResume$1

            /* compiled from: AddAddressesFragment.kt */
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
                    AddAddressesFragment addAddressesFragment = AddAddressesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addAddressesFragment.beginLoadingBehaviorStatesSpinner();
                        return;
                    }
                    if (i == 2) {
                        addAddressesFragment.endLoadingBehaviorStatesSpinner();
                        addAddressesFragment.showError(addAddressesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addAddressesFragment.endLoadingBehaviorStatesSpinner();
                        StatesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        addAddressesFragment.initSpinnerStates(data);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerStates(List<String> states) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, states);
        FragmentAddAddressesBinding fragmentAddAddressesBinding = this._binding;
        FragmentAddAddressesBinding fragmentAddAddressesBinding2 = null;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        fragmentAddAddressesBinding.statesAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentAddAddressesBinding fragmentAddAddressesBinding3 = this._binding;
        if (fragmentAddAddressesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesBinding2 = fragmentAddAddressesBinding3;
        }
        fragmentAddAddressesBinding2.statesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AddAddressesFragment.initSpinnerStates$lambda$5(AddAddressesFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerStates$lambda$5(AddAddressesFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String valueOf = String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null);
        CreateAddressViewModel createAddressViewModel = this$0.getCreateAddressViewModel();
        if (valueOf == null) {
            valueOf = "";
        }
        createAddressViewModel.setState(valueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentAddAddressesBinding fragmentAddAddressesBinding = this._binding;
        FragmentAddAddressesBinding fragmentAddAddressesBinding2 = null;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        fragmentAddAddressesBinding.loader.setVisibility(8);
        FragmentAddAddressesBinding fragmentAddAddressesBinding3 = this._binding;
        if (fragmentAddAddressesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding3 = null;
        }
        fragmentAddAddressesBinding3.btnContinue.setVisibility(0);
        FragmentAddAddressesBinding fragmentAddAddressesBinding4 = this._binding;
        if (fragmentAddAddressesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding4 = null;
        }
        fragmentAddAddressesBinding4.btnContinue.setEnabled(true);
        FragmentAddAddressesBinding fragmentAddAddressesBinding5 = this._binding;
        if (fragmentAddAddressesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding5 = null;
        }
        fragmentAddAddressesBinding5.btnBack.setVisibility(0);
        FragmentAddAddressesBinding fragmentAddAddressesBinding6 = this._binding;
        if (fragmentAddAddressesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesBinding2 = fragmentAddAddressesBinding6;
        }
        fragmentAddAddressesBinding2.btnBack.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentAddAddressesBinding fragmentAddAddressesBinding = this._binding;
        FragmentAddAddressesBinding fragmentAddAddressesBinding2 = null;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        fragmentAddAddressesBinding.btnContinue.setVisibility(4);
        FragmentAddAddressesBinding fragmentAddAddressesBinding3 = this._binding;
        if (fragmentAddAddressesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding3 = null;
        }
        fragmentAddAddressesBinding3.btnContinue.setEnabled(false);
        FragmentAddAddressesBinding fragmentAddAddressesBinding4 = this._binding;
        if (fragmentAddAddressesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding4 = null;
        }
        fragmentAddAddressesBinding4.btnBack.setVisibility(4);
        FragmentAddAddressesBinding fragmentAddAddressesBinding5 = this._binding;
        if (fragmentAddAddressesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding5 = null;
        }
        fragmentAddAddressesBinding5.btnBack.setEnabled(false);
        FragmentAddAddressesBinding fragmentAddAddressesBinding6 = this._binding;
        if (fragmentAddAddressesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddAddressesBinding2 = fragmentAddAddressesBinding6;
        }
        fragmentAddAddressesBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorStatesSpinner() {
        FragmentAddAddressesBinding fragmentAddAddressesBinding = this._binding;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        fragmentAddAddressesBinding.statesInputLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorStatesSpinner() {
        FragmentAddAddressesBinding fragmentAddAddressesBinding = this._binding;
        if (fragmentAddAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddAddressesBinding = null;
        }
        fragmentAddAddressesBinding.statesInputLayout.setVisibility(8);
    }

    public AddAddressesFragment() {
        final AddAddressesFragment addAddressesFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$createAddressViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddAddressesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CreateAddressViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$2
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
        this.createAddressViewModel = FragmentViewModelLazyKt.createViewModelLazy(addAddressesFragment, Reflection.getOrCreateKotlinClass(CreateAddressViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$4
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
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$statesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddAddressesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new StatesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.statesViewModel = FragmentViewModelLazyKt.createViewModelLazy(addAddressesFragment, Reflection.getOrCreateKotlinClass(StatesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddAddressesFragment$special$$inlined$viewModels$default$9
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
