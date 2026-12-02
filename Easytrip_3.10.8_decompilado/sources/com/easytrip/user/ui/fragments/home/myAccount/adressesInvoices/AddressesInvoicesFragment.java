package com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices;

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
import com.easytrip.user.cases.addresses.get.AddressesViewModel;
import com.easytrip.user.cases.addresses.get.AddressesViewModelFactory;
import com.easytrip.user.cases.addressesInvoices.delete.DeleteAddressInvoiceViewModel;
import com.easytrip.user.cases.addressesInvoices.delete.DeleteAddressInvoiceViewModelFactory;
import com.easytrip.user.cases.addressesInvoices.get.AddressesInvoicesViewModel;
import com.easytrip.user.cases.addressesInvoices.get.AddressesInvoicesViewModelFactory;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.easytrip.user.core.models.addresses.get.AddressesData;
import com.easytrip.user.core.models.addresses.get.AddressesResponse;
import com.easytrip.user.core.models.addressesInvoices.delete.DeleteAddressInvoiceData;
import com.easytrip.user.core.models.addressesInvoices.delete.DeleteAddressInvoiceResponse;
import com.easytrip.user.core.models.addressesInvoices.get.AccountAddressInvoices;
import com.easytrip.user.core.models.addressesInvoices.get.AddressesInvoicesData;
import com.easytrip.user.core.models.addressesInvoices.get.AddressesInvoicesResponse;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentAddressesInvoicesBinding;
import com.easytrip.user.ui.adapter.AddressesInvoicesListAdapter;
import com.easytrip.user.ui.customViews.customSheet.CustomBottomSheet;
import com.easytrip.user.ui.customViews.customSheet.listeners.IListenerCustomBottomSheet;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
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

/* compiled from: AddressesInvoicesFragment.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\u0016\u0010\"\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\u0016\u0010'\u001a\u00020\u001c2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0$H\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\u0010\u0010+\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020%H\u0016J&\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u001a\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020-2\b\u00102\u001a\u0004\u0018\u000103H\u0016J(\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u0002082\f\u00109\u001a\b\u0012\u0004\u0012\u00020%0$2\b\u0010:\u001a\u0004\u0018\u00010\u0002H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019¨\u0006;"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/adressesInvoices/AddressesInvoicesFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Lcom/easytrip/user/ui/customViews/customSheet/listeners/IListenerCustomBottomSheet;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAddressesInvoicesBinding;", "addressesInvoicesListAdapter", "Lcom/easytrip/user/ui/adapter/AddressesInvoicesListAdapter;", "getAddressesInvoicesListAdapter", "()Lcom/easytrip/user/ui/adapter/AddressesInvoicesListAdapter;", "addressesInvoicesListAdapter$delegate", "Lkotlin/Lazy;", "addressesInvoicesViewModel", "Lcom/easytrip/user/cases/addressesInvoices/get/AddressesInvoicesViewModel;", "getAddressesInvoicesViewModel", "()Lcom/easytrip/user/cases/addressesInvoices/get/AddressesInvoicesViewModel;", "addressesInvoicesViewModel$delegate", "addressesViewModel", "Lcom/easytrip/user/cases/addresses/get/AddressesViewModel;", "getAddressesViewModel", "()Lcom/easytrip/user/cases/addresses/get/AddressesViewModel;", "addressesViewModel$delegate", "deleteAddressInvoiceViewModel", "Lcom/easytrip/user/cases/addressesInvoices/delete/DeleteAddressInvoiceViewModel;", "getDeleteAddressInvoiceViewModel", "()Lcom/easytrip/user/cases/addressesInvoices/delete/DeleteAddressInvoiceViewModel;", "deleteAddressInvoiceViewModel$delegate", "beginLoadingBehavior", "", "beginLoadingBehaviorShowAddress", "continueWithOutAdress", "endLoadingBehavior", "endLoadingBehaviorAdresses", "endLoadingBehaviorShowAddress", "initBottomSheetForSelectAddress", "addressList", "", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "initButtonAddNewAddressesInvoices", "initListAddressesInvoices", "accountAddressInvoicesList", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "initSwipeRefresh", "itemSelected", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "showModalBottomSheet", "titleModalBottom", "", "listAddress", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressesInvoicesFragment extends BaseFragment implements IListenerCustomBottomSheet {
    private FragmentAddressesInvoicesBinding _binding;

    /* renamed from: addressesInvoicesListAdapter$delegate, reason: from kotlin metadata */
    private final Lazy addressesInvoicesListAdapter;

    /* renamed from: addressesInvoicesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy addressesInvoicesViewModel;

    /* renamed from: addressesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy addressesViewModel;

    /* renamed from: deleteAddressInvoiceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy deleteAddressInvoiceViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final AddressesInvoicesViewModel getAddressesInvoicesViewModel() {
        return (AddressesInvoicesViewModel) this.addressesInvoicesViewModel.getValue();
    }

    private final AddressesInvoicesListAdapter getAddressesInvoicesListAdapter() {
        return (AddressesInvoicesListAdapter) this.addressesInvoicesListAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeleteAddressInvoiceViewModel getDeleteAddressInvoiceViewModel() {
        return (DeleteAddressInvoiceViewModel) this.deleteAddressInvoiceViewModel.getValue();
    }

    private final AddressesViewModel getAddressesViewModel() {
        return (AddressesViewModel) this.addressesViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_addresses_invoices, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = (FragmentAddressesInvoicesBinding) inflate;
        this._binding = fragmentAddressesInvoicesBinding;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        return fragmentAddressesInvoicesBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.btnAddNewAddressInvoice.setBackgroundResource(R.drawable.background_custom_accent_color);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding3;
        }
        fragmentAddressesInvoicesBinding2.btnAddConfigAutomaticRecharge.setBackgroundResource(R.drawable.background_custom_special_color);
        initButtonAddNewAddressesInvoices();
        initSwipeRefresh();
        getAddressesInvoicesViewModel().getAddressesInvoices();
        getAddressesInvoicesViewModel().getAddressesInvoicesResource().observe(getViewLifecycleOwner(), new AddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AddressesInvoicesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$onViewCreated$1

            /* compiled from: AddressesInvoicesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends AddressesInvoicesResponse>> event) {
                invoke2((Event<Resource<AddressesInvoicesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<AddressesInvoicesResponse>> event) {
                AddressesInvoicesData data;
                List<AccountAddressInvoices> accountAddressList;
                Resource<AddressesInvoicesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddressesInvoicesFragment addressesInvoicesFragment = AddressesInvoicesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addressesInvoicesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        addressesInvoicesFragment.endLoadingBehavior();
                        addressesInvoicesFragment.showError(addressesInvoicesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addressesInvoicesFragment.endLoadingBehavior();
                        AddressesInvoicesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null || (accountAddressList = data.getAccountAddressList()) == null) {
                            return;
                        }
                        addressesInvoicesFragment.initListAddressesInvoices(accountAddressList);
                    }
                }
            }
        }));
        getDeleteAddressInvoiceViewModel().getDeleteAddressInvoiceResource().observe(getViewLifecycleOwner(), new AddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends DeleteAddressInvoiceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$onViewCreated$2

            /* compiled from: AddressesInvoicesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends DeleteAddressInvoiceResponse>> event) {
                invoke2((Event<Resource<DeleteAddressInvoiceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<DeleteAddressInvoiceResponse>> event) {
                DeleteAddressInvoiceData data;
                String status;
                AddressesInvoicesViewModel addressesInvoicesViewModel;
                Resource<DeleteAddressInvoiceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    AddressesInvoicesFragment addressesInvoicesFragment = AddressesInvoicesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addressesInvoicesFragment.beginLoadingBehaviorShowAddress();
                        return;
                    }
                    if (i == 2) {
                        addressesInvoicesFragment.endLoadingBehaviorShowAddress();
                        addressesInvoicesFragment.showError(addressesInvoicesFragment.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i != 3) {
                        return;
                    }
                    addressesInvoicesFragment.endLoadingBehaviorShowAddress();
                    DeleteAddressInvoiceResponse data2 = contentIfNotHandled.getData();
                    if (data2 == null || (data = data2.getData()) == null || (status = data.getStatus()) == null) {
                        return;
                    }
                    if (Intrinsics.areEqual(status, "OK")) {
                        String string = addressesInvoicesFragment.getString(R.string.message_success_address_invoice_delete);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        addressesInvoicesFragment.showSuccess(string);
                        addressesInvoicesViewModel = addressesInvoicesFragment.getAddressesInvoicesViewModel();
                        addressesInvoicesViewModel.getAddressesInvoices();
                        return;
                    }
                    String string2 = addressesInvoicesFragment.getString(R.string.error_request);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    addressesInvoicesFragment.showError(string2);
                }
            }
        }));
        getAddressesViewModel().getAddressesResource().observe(getViewLifecycleOwner(), new AddressesInvoicesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends AddressesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$onViewCreated$3

            /* compiled from: AddressesInvoicesFragment.kt */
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
                    AddressesInvoicesFragment addressesInvoicesFragment = AddressesInvoicesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        addressesInvoicesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        addressesInvoicesFragment.endLoadingBehaviorAdresses();
                        addressesInvoicesFragment.showError(addressesInvoicesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        addressesInvoicesFragment.endLoadingBehaviorAdresses();
                        AddressesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null || (accountAddressList = data.getAccountAddressList()) == null) {
                            return;
                        }
                        addressesInvoicesFragment.initBottomSheetForSelectAddress(accountAddressList);
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initListAddressesInvoices(List<AccountAddressInvoices> accountAddressInvoicesList) {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.rvAddressesInvoices.setAdapter(getAddressesInvoicesListAdapter());
        getAddressesInvoicesListAdapter().submitList(accountAddressInvoicesList);
        List<AccountAddressInvoices> list = accountAddressInvoicesList;
        if (list != null && !list.isEmpty()) {
            FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
            if (fragmentAddressesInvoicesBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding3;
            }
            fragmentAddressesInvoicesBinding2.btnAddConfigAutomaticRecharge.setVisibility(0);
        } else {
            FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding4 = this._binding;
            if (fragmentAddressesInvoicesBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding4;
            }
            fragmentAddressesInvoicesBinding2.btnAddConfigAutomaticRecharge.setVisibility(8);
        }
        getAddressesInvoicesListAdapter().setOnItemClickListener(new Function1<AccountAddressInvoices, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$initListAddressesInvoices$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AccountAddressInvoices accountAddressInvoices) {
                invoke2(accountAddressInvoices);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final AccountAddressInvoices it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AddressesInvoicesFragment addressesInvoicesFragment = AddressesInvoicesFragment.this;
                String string = addressesInvoicesFragment.getString(R.string.txt_edit_label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                final AddressesInvoicesFragment addressesInvoicesFragment2 = AddressesInvoicesFragment.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$initListAddressesInvoices$1.1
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
                        AddressesInvoicesFragment.this.safeNav(AddressesInvoicesFragmentDirections.INSTANCE.actionAddressesInvoicesFragmentToEditAddressInvoiceFragment(it));
                    }
                };
                String string2 = AddressesInvoicesFragment.this.getString(R.string.txt_delete_label);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                final AddressesInvoicesFragment addressesInvoicesFragment3 = AddressesInvoicesFragment.this;
                addressesInvoicesFragment.showBottomSheetTwoOptionsMenu(string, function0, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$initListAddressesInvoices$1.2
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
                        AddressesInvoicesFragment addressesInvoicesFragment4 = AddressesInvoicesFragment.this;
                        String string3 = addressesInvoicesFragment4.getString(R.string.alert_confirm_dialog);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        String string4 = AddressesInvoicesFragment.this.getString(R.string.message_success_address_invoice_delete_alert);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        final AddressesInvoicesFragment addressesInvoicesFragment5 = AddressesInvoicesFragment.this;
                        final AccountAddressInvoices accountAddressInvoices = it;
                        addressesInvoicesFragment4.showConfirmTitleDialogDelete(string3, string4, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment.initListAddressesInvoices.1.2.1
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
                                DeleteAddressInvoiceViewModel deleteAddressInvoiceViewModel;
                                String str;
                                deleteAddressInvoiceViewModel = AddressesInvoicesFragment.this.getDeleteAddressInvoiceViewModel();
                                AccountRFCList rfcItem = accountAddressInvoices.getRfcItem();
                                if (rfcItem == null || (str = rfcItem.getRfcNumber()) == null) {
                                    str = "";
                                }
                                deleteAddressInvoiceViewModel.deleteAddressInvoice(str);
                            }
                        });
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.btnAddNewAddressInvoice.setVisibility(8);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding3 = null;
        }
        fragmentAddressesInvoicesBinding3.btnAddConfigAutomaticRecharge.setVisibility(8);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding4 = null;
        }
        fragmentAddressesInvoicesBinding4.rvAddressesInvoices.setVisibility(8);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding5 = this._binding;
        if (fragmentAddressesInvoicesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding5;
        }
        fragmentAddressesInvoicesBinding2.swipeRefreshLayout.setRefreshing(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding3 = null;
        }
        fragmentAddressesInvoicesBinding3.btnAddNewAddressInvoice.setVisibility(0);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding4;
        }
        fragmentAddressesInvoicesBinding2.rvAddressesInvoices.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorAdresses() {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.swipeRefreshLayout.setRefreshing(false);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding3 = null;
        }
        fragmentAddressesInvoicesBinding3.btnAddNewAddressInvoice.setVisibility(0);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding4 = null;
        }
        fragmentAddressesInvoicesBinding4.rvAddressesInvoices.setVisibility(0);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding5 = this._binding;
        if (fragmentAddressesInvoicesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding5;
        }
        fragmentAddressesInvoicesBinding2.btnAddConfigAutomaticRecharge.setVisibility(0);
    }

    private final void initSwipeRefresh() {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AddressesInvoicesFragment.initSwipeRefresh$lambda$0(AddressesInvoicesFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSwipeRefresh$lambda$0(AddressesInvoicesFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAddressesInvoicesViewModel().getAddressesInvoices();
    }

    private final void initButtonAddNewAddressesInvoices() {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.btnAddNewAddressInvoice.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressesInvoicesFragment.initButtonAddNewAddressesInvoices$lambda$1(AddressesInvoicesFragment.this, view);
            }
        });
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding3;
        }
        fragmentAddressesInvoicesBinding2.btnAddConfigAutomaticRecharge.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddressesInvoicesFragment.initButtonAddNewAddressesInvoices$lambda$2(AddressesInvoicesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonAddNewAddressesInvoices$lambda$1(AddressesInvoicesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getAddressesViewModel().getAddresses();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtonAddNewAddressesInvoices$lambda$2(AddressesInvoicesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(AddressesInvoicesFragmentDirections.INSTANCE.actionAddressesInvoicesFragmentToConfigAutomaticBillingFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initBottomSheetForSelectAddress(List<AccountAddress> addressList) {
        List<AccountAddress> list = addressList;
        if (list == null || list.isEmpty()) {
            safeNav(AddressesInvoicesFragmentDirections.INSTANCE.actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(null));
            return;
        }
        String string = getString(R.string.seleccionar_opcion_direccion);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showModalBottomSheet(string, addressList, this);
    }

    private final void showModalBottomSheet(String titleModalBottom, List<AccountAddress> listAddress, IListenerCustomBottomSheet listener) {
        CustomBottomSheet customBottomSheet = new CustomBottomSheet(titleModalBottom, listAddress, listener);
        customBottomSheet.show(requireActivity().getSupportFragmentManager(), customBottomSheet.getTag());
    }

    @Override // com.easytrip.user.ui.customViews.customSheet.listeners.IListenerCustomBottomSheet
    public void itemSelected(AccountAddress itemSelected) {
        Intrinsics.checkNotNullParameter(itemSelected, "itemSelected");
        safeNav(AddressesInvoicesFragmentDirections.INSTANCE.actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(itemSelected));
    }

    @Override // com.easytrip.user.ui.customViews.customSheet.listeners.IListenerCustomBottomSheet
    public void continueWithOutAdress() {
        safeNav(AddressesInvoicesFragmentDirections.INSTANCE.actionAddressesInvoicesFragmentToAddAddressesInvoicesFragment(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehaviorShowAddress() {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.btnAddNewAddressInvoice.setVisibility(8);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding3 = null;
        }
        fragmentAddressesInvoicesBinding3.btnAddConfigAutomaticRecharge.setVisibility(8);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding4;
        }
        fragmentAddressesInvoicesBinding2.loaderAddress.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehaviorShowAddress() {
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding = this._binding;
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding2 = null;
        if (fragmentAddressesInvoicesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding = null;
        }
        fragmentAddressesInvoicesBinding.btnAddNewAddressInvoice.setVisibility(0);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding3 = this._binding;
        if (fragmentAddressesInvoicesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAddressesInvoicesBinding3 = null;
        }
        fragmentAddressesInvoicesBinding3.btnAddConfigAutomaticRecharge.setVisibility(0);
        FragmentAddressesInvoicesBinding fragmentAddressesInvoicesBinding4 = this._binding;
        if (fragmentAddressesInvoicesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAddressesInvoicesBinding2 = fragmentAddressesInvoicesBinding4;
        }
        fragmentAddressesInvoicesBinding2.loaderAddress.setVisibility(8);
    }

    public AddressesInvoicesFragment() {
        final AddressesInvoicesFragment addressesInvoicesFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$addressesInvoicesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AddressesInvoicesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$2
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
        this.addressesInvoicesViewModel = FragmentViewModelLazyKt.createViewModelLazy(addressesInvoicesFragment, Reflection.getOrCreateKotlinClass(AddressesInvoicesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$4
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
        this.addressesInvoicesListAdapter = LazyKt.lazy(new Function0<AddressesInvoicesListAdapter>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$addressesInvoicesListAdapter$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final AddressesInvoicesListAdapter invoke() {
                Context requireContext = AddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AddressesInvoicesListAdapter(requireContext);
            }
        });
        Function0<ViewModelProvider.Factory> function04 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$deleteAddressInvoiceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new DeleteAddressInvoiceViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function05 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$6
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$7
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.deleteAddressInvoiceViewModel = FragmentViewModelLazyKt.createViewModelLazy(addressesInvoicesFragment, Reflection.getOrCreateKotlinClass(DeleteAddressInvoiceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$8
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$9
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
        Function0<ViewModelProvider.Factory> function06 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$addressesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AddressesInvoicesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AddressesViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function07 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$11
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$12
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.addressesViewModel = FragmentViewModelLazyKt.createViewModelLazy(addressesInvoicesFragment, Reflection.getOrCreateKotlinClass(AddressesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$13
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.adressesInvoices.AddressesInvoicesFragment$special$$inlined$viewModels$default$14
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
    }
}
