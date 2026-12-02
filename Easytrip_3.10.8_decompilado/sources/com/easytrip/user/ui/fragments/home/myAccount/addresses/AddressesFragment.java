package com.easytrip.user.ui.fragments.home.myAccount.addresses;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.easytrip.user.cases.addresses.delete.DeleteAddressViewModel;
import com.easytrip.user.cases.addresses.delete.DeleteAddressViewModelFactory;
import com.easytrip.user.cases.addresses.get.AddressesViewModel;
import com.easytrip.user.cases.addresses.get.AddressesViewModelFactory;
import com.easytrip.user.core.models.addresses.delete.DeleteAddressData;
import com.easytrip.user.core.models.addresses.delete.DeleteAddressResponse;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.easytrip.user.core.models.addresses.get.AddressesData;
import com.easytrip.user.core.models.addresses.get.AddressesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentAddressesBinding;
import com.easytrip.user.ui.adapter.AddressesListAdapter;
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

/* compiled from: AddressesFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0016\u0010\u0019\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/addresses/AddressesFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAddressesBinding;", "addressesListAdapter", "Lcom/easytrip/user/ui/adapter/AddressesListAdapter;", "getAddressesListAdapter", "()Lcom/easytrip/user/ui/adapter/AddressesListAdapter;", "addressesListAdapter$delegate", "Lkotlin/Lazy;", "addressesViewModel", "Lcom/easytrip/user/cases/addresses/get/AddressesViewModel;", "getAddressesViewModel", "()Lcom/easytrip/user/cases/addresses/get/AddressesViewModel;", "addressesViewModel$delegate", "deleteAddressViewModel", "Lcom/easytrip/user/cases/addresses/delete/DeleteAddressViewModel;", "getDeleteAddressViewModel", "()Lcom/easytrip/user/cases/addresses/delete/DeleteAddressViewModel;", "deleteAddressViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "initButtonAddNewAddresses", "initListAddresses", "accountAddressList", "", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "initSwipeRefresh", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressesFragment extends BaseFragment {
    private FragmentAddressesBinding _binding;

    /* renamed from: addressesListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy addressesListAdapter;

    /* renamed from: addressesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy addressesViewModel;

    /* renamed from: deleteAddressViewModel$delegate, reason: from kotlin metadata */
    private final Lazy deleteAddressViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final AddressesViewModel getAddressesViewModel() {
        return (AddressesViewModel) this.addressesViewModel.getValue();
    }

    private final AddressesListAdapter getAddressesListAdapter() {
        return (AddressesListAdapter) this.addressesListAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeleteAddressViewModel getDeleteAddressViewModel() {
        return (DeleteAddressViewModel) this.deleteAddressViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_addresses, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAddressesBinding fragmentAddressesBinding = (FragmentAddressesBinding) inflate;
        this._binding = fragmentAddressesBinding;
        if (fragmentAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding = null;
        }
        return fragmentAddressesBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentAddressesBinding fragmentAddressesBinding = this._binding;
        if (fragmentAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding = null;
        }
        fragmentAddressesBinding.btnAddNewAddresses.setBackgroundResource(R.drawable.background_custom_accent_color);
        initButtonAddNewAddresses();
        initSwipeRefresh();
        getAddressesViewModel().getAddresses();
        getAddressesViewModel().getAddressesResource().observe(getViewLifecycleOwner(), new AddressesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AddressesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$onViewCreated$1

            /* compiled from: AddressesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends AddressesResponse>> event) {
                invoke2((Event<Resource<AddressesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<AddressesResponse>> event) {
                AddressesData data;
                List<AccountAddress> accountAddressList;
                Resource<AddressesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddressesFragment addressesFragment = AddressesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addressesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        addressesFragment.endLoadingBehavior();
                        addressesFragment.showError(addressesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addressesFragment.endLoadingBehavior();
                        AddressesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null || (accountAddressList = data.getAccountAddressList()) == null) {
                            return;
                        }
                        addressesFragment.initListAddresses(accountAddressList);
                    }
                }
            }
        }));
        getDeleteAddressViewModel().getDeleteAddressResource().observe(getViewLifecycleOwner(), new AddressesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DeleteAddressResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$onViewCreated$2

            /* compiled from: AddressesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends DeleteAddressResponse>> event) {
                invoke2((Event<Resource<DeleteAddressResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<DeleteAddressResponse>> event) {
                DeleteAddressData data;
                String status;
                AddressesViewModel addressesViewModel;
                Resource<DeleteAddressResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddressesFragment addressesFragment = AddressesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addressesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        addressesFragment.endLoadingBehavior();
                        addressesFragment.showError(addressesFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    addressesFragment.endLoadingBehavior();
                    DeleteAddressResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null || (status = data.getStatus()) == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(status, "OK")) {
                        String string = addressesFragment.getString(R.string.message_success_address_delete);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        addressesFragment.showSuccess(string);
                        addressesViewModel = addressesFragment.getAddressesViewModel();
                        addressesViewModel.getAddresses();
                        return;
                    }
                    String string2 = addressesFragment.getString(R.string.error_request);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    addressesFragment.showError(string2);
                }
            }
        }));
    }

    private final void initSwipeRefresh() {
        FragmentAddressesBinding fragmentAddressesBinding = this._binding;
        if (fragmentAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding = null;
        }
        fragmentAddressesBinding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AddressesFragment.initSwipeRefresh$lambda$0(AddressesFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSwipeRefresh$lambda$0(AddressesFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAddressesViewModel().getAddresses();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initListAddresses(List<AccountAddress> accountAddressList) {
        FragmentAddressesBinding fragmentAddressesBinding = this._binding;
        if (fragmentAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding = null;
        }
        fragmentAddressesBinding.rvAddresses.setAdapter(getAddressesListAdapter());
        getAddressesListAdapter().submitList(accountAddressList);
        getAddressesListAdapter().setItemOnClickListener(new Function1<AccountAddress, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$initListAddresses$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountAddress accountAddress) {
                invoke2(accountAddress);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final AccountAddress it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AddressesFragment addressesFragment = AddressesFragment.this;
                String string = addressesFragment.getString(R.string.txt_edit_label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                final AddressesFragment addressesFragment2 = AddressesFragment.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$initListAddresses$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        AddressesFragment.this.safeNav(AddressesFragmentDirections.INSTANCE.actionAddressesFragmentToEditAddressFragment(it));
                    }
                };
                String string2 = AddressesFragment.this.getString(R.string.txt_delete_label);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                final AddressesFragment addressesFragment3 = AddressesFragment.this;
                addressesFragment.showBottomSheetTwoOptionsMenu(string, function0, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$initListAddresses$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        AddressesFragment addressesFragment4 = AddressesFragment.this;
                        String string3 = addressesFragment4.getString(R.string.alert_confirm_dialog);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        String string4 = AddressesFragment.this.getString(R.string.message_success_address_delete_alert);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        final AddressesFragment addressesFragment5 = AddressesFragment.this;
                        final AccountAddress accountAddress = it;
                        addressesFragment4.showConfirmTitleDialogDelete(string3, string4, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment.initListAddresses.1.2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                DeleteAddressViewModel deleteAddressViewModel;
                                deleteAddressViewModel = AddressesFragment.this.getDeleteAddressViewModel();
                                deleteAddressViewModel.deleteAddress(String.valueOf(accountAddress.getAddressID()));
                            }
                        });
                    }
                });
            }
        });
    }

    private final void initButtonAddNewAddresses() {
        FragmentAddressesBinding fragmentAddressesBinding = this._binding;
        if (fragmentAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding = null;
        }
        fragmentAddressesBinding.btnAddNewAddresses.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressesFragment.initButtonAddNewAddresses$lambda$1(AddressesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonAddNewAddresses$lambda$1(AddressesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(AddressesFragmentDirections.INSTANCE.actionAddressesFragmentToAddAddressesFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentAddressesBinding fragmentAddressesBinding = this._binding;
        FragmentAddressesBinding fragmentAddressesBinding2 = null;
        if (fragmentAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding = null;
        }
        fragmentAddressesBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentAddressesBinding fragmentAddressesBinding3 = this._binding;
        if (fragmentAddressesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding3 = null;
        }
        fragmentAddressesBinding3.btnAddNewAddresses.setVisibility(0);
        FragmentAddressesBinding fragmentAddressesBinding4 = this._binding;
        if (fragmentAddressesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesBinding2 = fragmentAddressesBinding4;
        }
        fragmentAddressesBinding2.rvAddresses.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentAddressesBinding fragmentAddressesBinding = this._binding;
        FragmentAddressesBinding fragmentAddressesBinding2 = null;
        if (fragmentAddressesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding = null;
        }
        fragmentAddressesBinding.btnAddNewAddresses.setVisibility(8);
        FragmentAddressesBinding fragmentAddressesBinding3 = this._binding;
        if (fragmentAddressesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesBinding3 = null;
        }
        fragmentAddressesBinding3.rvAddresses.setVisibility(8);
        FragmentAddressesBinding fragmentAddressesBinding4 = this._binding;
        if (fragmentAddressesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesBinding2 = fragmentAddressesBinding4;
        }
        fragmentAddressesBinding2.swipeRefreshLayout.setRefreshing(true);
    }

    public AddressesFragment() {
        final AddressesFragment addressesFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$addressesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddressesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AddressesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$2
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
        this.addressesViewModel = FragmentViewModelLazyKt.createViewModelLazy(addressesFragment, Reflection.getOrCreateKotlinClass(AddressesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$4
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
        this.addressesListAdapter = LazyKt.lazy(new Function0<AddressesListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$addressesListAdapter$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AddressesListAdapter invoke() {
                Context requireContext = AddressesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AddressesListAdapter(requireContext);
            }
        });
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$deleteAddressViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddressesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DeleteAddressViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.deleteAddressViewModel = FragmentViewModelLazyKt.createViewModelLazy(addressesFragment, Reflection.getOrCreateKotlinClass(DeleteAddressViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.addresses.AddressesFragment$special$$inlined$viewModels$default$9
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
