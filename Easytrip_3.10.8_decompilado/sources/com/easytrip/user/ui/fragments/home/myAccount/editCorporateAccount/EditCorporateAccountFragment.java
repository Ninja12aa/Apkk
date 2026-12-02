package com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount;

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
import com.easytrip.user.cases.bussinessTypes.BussinessTypesViewModel;
import com.easytrip.user.cases.bussinessTypes.BussinessTypesViewModelFactory;
import com.easytrip.user.cases.corporateAccountUpdate.CorporateAccountFormState;
import com.easytrip.user.cases.corporateAccountUpdate.CorporateAccountViewModel;
import com.easytrip.user.cases.corporateAccountUpdate.CorporateAccountViewModelFactory;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.AccountData;
import com.easytrip.user.core.models.BussinessTypesData;
import com.easytrip.user.core.models.BussinessTypesResponse;
import com.easytrip.user.core.models.CorporativeAccountUpdateResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentEditCorporateAccountBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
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

/* compiled from: EditCorporateAccountFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0012\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J&\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010 \u001a\u00020\u000eH\u0016J\u001a\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/editCorporateAccount/EditCorporateAccountFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentEditCorporateAccountBinding;", "accountData", "Lcom/easytrip/user/core/models/AccountData;", "corporateAccountViewModel", "Lcom/easytrip/user/cases/corporateAccountUpdate/CorporateAccountViewModel;", "getCorporateAccountViewModel", "()Lcom/easytrip/user/cases/corporateAccountUpdate/CorporateAccountViewModel;", "corporateAccountViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "bussinessTypesList", "", "", "bussinessTypesData", "Lcom/easytrip/user/core/models/BussinessTypesData;", "endLoadingBehavior", "initSpinner", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "app_googleRelease", "bussinessTypesViewModel", "Lcom/easytrip/user/cases/bussinessTypes/BussinessTypesViewModel;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditCorporateAccountFragment extends BaseFragment {
    private FragmentEditCorporateAccountBinding _binding;
    private AccountData accountData;

    /* renamed from: corporateAccountViewModel$delegate, reason: from kotlin metadata */
    private final Lazy corporateAccountViewModel;

    private final CorporateAccountViewModel getCorporateAccountViewModel() {
        return (CorporateAccountViewModel) this.corporateAccountViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountData = (AccountData) requireArguments().get("accountData");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_edit_corporate_account, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = (FragmentEditCorporateAccountBinding) inflate;
        AccountData accountData = this.accountData;
        if (accountData != null) {
            CorporateAccountViewModel corporateAccountViewModel = getCorporateAccountViewModel();
            String designation = accountData.getDesignation();
            if (designation == null) {
                designation = "";
            }
            corporateAccountViewModel.setDesignation(designation);
            CorporateAccountViewModel corporateAccountViewModel2 = getCorporateAccountViewModel();
            String docNumber = accountData.getDocNumber();
            if (docNumber == null) {
                docNumber = "";
            }
            corporateAccountViewModel2.setRfc(docNumber);
            getCorporateAccountViewModel().setPhone(accountData.getPhone());
            CorporateAccountViewModel corporateAccountViewModel3 = getCorporateAccountViewModel();
            String contact = accountData.getContact();
            corporateAccountViewModel3.setContact(contact != null ? contact : "");
        }
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding = this._binding;
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding2 = null;
        if (fragmentEditCorporateAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding = null;
        }
        fragmentEditCorporateAccountBinding.setLifecycleOwner(this);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding3 = this._binding;
        if (fragmentEditCorporateAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding3 = null;
        }
        fragmentEditCorporateAccountBinding3.setViewModel(getCorporateAccountViewModel());
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding4 = this._binding;
        if (fragmentEditCorporateAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditCorporateAccountBinding2 = fragmentEditCorporateAccountBinding4;
        }
        return fragmentEditCorporateAccountBinding2.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getCorporateAccountViewModel().getCorporateAccountForm().observe(getViewLifecycleOwner(), new EditCorporateAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1<CorporateAccountFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CorporateAccountFormState corporateAccountFormState) {
                invoke2(corporateAccountFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CorporateAccountFormState corporateAccountFormState) {
                FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding;
                FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding2;
                FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding3;
                FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding4;
                FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding5;
                fragmentEditCorporateAccountBinding = EditCorporateAccountFragment.this._binding;
                FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding6 = null;
                if (fragmentEditCorporateAccountBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentEditCorporateAccountBinding = null;
                }
                fragmentEditCorporateAccountBinding.btnContinue.setEnabled(corporateAccountFormState.isDataValid());
                if (corporateAccountFormState.getDesignationError() != null) {
                    fragmentEditCorporateAccountBinding5 = EditCorporateAccountFragment.this._binding;
                    if (fragmentEditCorporateAccountBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditCorporateAccountBinding6 = fragmentEditCorporateAccountBinding5;
                    }
                    fragmentEditCorporateAccountBinding6.designationInput.setError(EditCorporateAccountFragment.this.getString(corporateAccountFormState.getDesignationError().intValue()));
                    return;
                }
                if (corporateAccountFormState.getDocNumberError() != null) {
                    fragmentEditCorporateAccountBinding4 = EditCorporateAccountFragment.this._binding;
                    if (fragmentEditCorporateAccountBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditCorporateAccountBinding6 = fragmentEditCorporateAccountBinding4;
                    }
                    fragmentEditCorporateAccountBinding6.rfcInput.setError(EditCorporateAccountFragment.this.getString(corporateAccountFormState.getDocNumberError().intValue()));
                    return;
                }
                if (corporateAccountFormState.getContactError() != null) {
                    fragmentEditCorporateAccountBinding3 = EditCorporateAccountFragment.this._binding;
                    if (fragmentEditCorporateAccountBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditCorporateAccountBinding6 = fragmentEditCorporateAccountBinding3;
                    }
                    fragmentEditCorporateAccountBinding6.contactInput.setError(EditCorporateAccountFragment.this.getString(corporateAccountFormState.getContactError().intValue()));
                    return;
                }
                if (corporateAccountFormState.getPhoneError() != null) {
                    fragmentEditCorporateAccountBinding2 = EditCorporateAccountFragment.this._binding;
                    if (fragmentEditCorporateAccountBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentEditCorporateAccountBinding6 = fragmentEditCorporateAccountBinding2;
                    }
                    fragmentEditCorporateAccountBinding6.phoneInput.setError(EditCorporateAccountFragment.this.getString(corporateAccountFormState.getPhoneError().intValue()));
                }
            }
        }));
        getCorporateAccountViewModel().getCorporateAccountResource().observe(getViewLifecycleOwner(), new EditCorporateAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CorporativeAccountUpdateResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onViewCreated$2

            /* compiled from: EditCorporateAccountFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CorporativeAccountUpdateResponse>> event) {
                invoke2((Event<Resource<CorporativeAccountUpdateResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CorporativeAccountUpdateResponse>> event) {
                Resource<CorporativeAccountUpdateResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    EditCorporateAccountFragment editCorporateAccountFragment = EditCorporateAccountFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editCorporateAccountFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        editCorporateAccountFragment.endLoadingBehavior();
                        editCorporateAccountFragment.showError(editCorporateAccountFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        editCorporateAccountFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getData() != null) {
                            String string = editCorporateAccountFragment.getString(R.string.print_info_update);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            editCorporateAccountFragment.showSuccess(string);
                            FragmentKt.findNavController(editCorporateAccountFragment).popBackStack();
                        }
                    }
                }
            }
        }));
    }

    private final void initView() {
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding = this._binding;
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding2 = null;
        if (fragmentEditCorporateAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding = null;
        }
        fragmentEditCorporateAccountBinding.helpRfc.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditCorporateAccountFragment.initView$lambda$2(EditCorporateAccountFragment.this, view);
            }
        });
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding3 = this._binding;
        if (fragmentEditCorporateAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding3 = null;
        }
        fragmentEditCorporateAccountBinding3.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditCorporateAccountFragment.initView$lambda$3(EditCorporateAccountFragment.this, view);
            }
        });
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding4 = this._binding;
        if (fragmentEditCorporateAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding4 = null;
        }
        fragmentEditCorporateAccountBinding4.btnCancelAccount.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditCorporateAccountFragment.initView$lambda$4(EditCorporateAccountFragment.this, view);
            }
        });
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding5 = this._binding;
        if (fragmentEditCorporateAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditCorporateAccountBinding2 = fragmentEditCorporateAccountBinding5;
        }
        fragmentEditCorporateAccountBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditCorporateAccountFragment.initView$lambda$5(EditCorporateAccountFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(EditCorporateAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTooltipRFC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(EditCorporateAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getCorporateAccountViewModel().updateCorporativeAccount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(EditCorporateAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(EditCorporateAccountFragmentDirections.INSTANCE.actionEditCorporateAccountFragmentToDeleteAccountFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(EditCorporateAccountFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding = this._binding;
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding2 = null;
        if (fragmentEditCorporateAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding = null;
        }
        fragmentEditCorporateAccountBinding.loader.setVisibility(8);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding3 = this._binding;
        if (fragmentEditCorporateAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding3 = null;
        }
        fragmentEditCorporateAccountBinding3.btnContinue.setEnabled(true);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding4 = this._binding;
        if (fragmentEditCorporateAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding4 = null;
        }
        fragmentEditCorporateAccountBinding4.btnContinue.setVisibility(0);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding5 = this._binding;
        if (fragmentEditCorporateAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding5 = null;
        }
        fragmentEditCorporateAccountBinding5.btnCancelAccount.setEnabled(true);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding6 = this._binding;
        if (fragmentEditCorporateAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding6 = null;
        }
        fragmentEditCorporateAccountBinding6.btnCancelAccount.setVisibility(0);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding7 = this._binding;
        if (fragmentEditCorporateAccountBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding7 = null;
        }
        fragmentEditCorporateAccountBinding7.btnBack.setEnabled(true);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding8 = this._binding;
        if (fragmentEditCorporateAccountBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditCorporateAccountBinding2 = fragmentEditCorporateAccountBinding8;
        }
        fragmentEditCorporateAccountBinding2.btnBack.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding = this._binding;
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding2 = null;
        if (fragmentEditCorporateAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding = null;
        }
        fragmentEditCorporateAccountBinding.btnContinue.setEnabled(false);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding3 = this._binding;
        if (fragmentEditCorporateAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding3 = null;
        }
        fragmentEditCorporateAccountBinding3.btnContinue.setVisibility(4);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding4 = this._binding;
        if (fragmentEditCorporateAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding4 = null;
        }
        fragmentEditCorporateAccountBinding4.btnCancelAccount.setEnabled(false);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding5 = this._binding;
        if (fragmentEditCorporateAccountBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding5 = null;
        }
        fragmentEditCorporateAccountBinding5.btnCancelAccount.setVisibility(4);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding6 = this._binding;
        if (fragmentEditCorporateAccountBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding6 = null;
        }
        fragmentEditCorporateAccountBinding6.btnBack.setEnabled(false);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding7 = this._binding;
        if (fragmentEditCorporateAccountBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding7 = null;
        }
        fragmentEditCorporateAccountBinding7.btnBack.setVisibility(4);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding8 = this._binding;
        if (fragmentEditCorporateAccountBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditCorporateAccountBinding2 = fragmentEditCorporateAccountBinding8;
        }
        fragmentEditCorporateAccountBinding2.loader.setVisibility(0);
    }

    private static final BussinessTypesViewModel onResume$lambda$6(Lazy<BussinessTypesViewModel> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinner(BussinessTypesData bussinessTypesData) {
        String automotriz;
        String automotriz2;
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, bussinessTypesList(bussinessTypesData));
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding = this._binding;
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding2 = null;
        if (fragmentEditCorporateAccountBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding = null;
        }
        fragmentEditCorporateAccountBinding.businessTypeAutocompleteTextview.setAdapter(arrayAdapter);
        CorporateAccountViewModel corporateAccountViewModel = getCorporateAccountViewModel();
        AccountData accountData = this.accountData;
        if (accountData == null || (automotriz = accountData.getBusinessType()) == null) {
            automotriz = bussinessTypesData.getAutomotriz();
        }
        corporateAccountViewModel.setBusinessType(automotriz);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding3 = this._binding;
        if (fragmentEditCorporateAccountBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentEditCorporateAccountBinding3 = null;
        }
        AutoCompleteTextView autoCompleteTextView = fragmentEditCorporateAccountBinding3.businessTypeAutocompleteTextview;
        AccountData accountData2 = this.accountData;
        if (accountData2 == null || (automotriz2 = accountData2.getBusinessType()) == null) {
            automotriz2 = bussinessTypesData.getAutomotriz();
        }
        autoCompleteTextView.setText((CharSequence) automotriz2, false);
        FragmentEditCorporateAccountBinding fragmentEditCorporateAccountBinding4 = this._binding;
        if (fragmentEditCorporateAccountBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentEditCorporateAccountBinding2 = fragmentEditCorporateAccountBinding4;
        }
        fragmentEditCorporateAccountBinding2.businessTypeAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$$ExternalSyntheticLambda4
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                EditCorporateAccountFragment.initSpinner$lambda$7(EditCorporateAccountFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$7(EditCorporateAccountFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getCorporateAccountViewModel().setBusinessType(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    private final List<String> bussinessTypesList(BussinessTypesData bussinessTypesData) {
        return CollectionsKt.mutableListOf(bussinessTypesData.getAutomotriz(), bussinessTypesData.getEnergetico(), bussinessTypesData.getFinanciero(), bussinessTypesData.getTelecomunicaciones(), bussinessTypesData.getComercial(), bussinessTypesData.getTurismo(), bussinessTypesData.getEducacion(), bussinessTypesData.getGobierno(), bussinessTypesData.getTransporte(), bussinessTypesData.getTecnologia());
    }

    public EditCorporateAccountFragment() {
        final EditCorporateAccountFragment editCorporateAccountFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$corporateAccountViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditCorporateAccountFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CorporateAccountViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$special$$inlined$viewModels$default$2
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
        this.corporateAccountViewModel = FragmentViewModelLazyKt.createViewModelLazy(editCorporateAccountFragment, Reflection.getOrCreateKotlinClass(CorporateAccountViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$special$$inlined$viewModels$default$4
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
        final EditCorporateAccountFragment editCorporateAccountFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onResume$bussinessTypesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = EditCorporateAccountFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BussinessTypesViewModelFactory(new TokenManager(requireContext));
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onResume$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onResume$$inlined$viewModels$default$2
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
        Lazy createViewModelLazy = FragmentViewModelLazyKt.createViewModelLazy(editCorporateAccountFragment, Reflection.getOrCreateKotlinClass(BussinessTypesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onResume$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onResume$$inlined$viewModels$default$4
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
        onResume$lambda$6(createViewModelLazy).getBussinessTypes();
        onResume$lambda$6(createViewModelLazy).getBussinessTypesResource().observe(getViewLifecycleOwner(), new EditCorporateAccountFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends BussinessTypesResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myAccount.editCorporateAccount.EditCorporateAccountFragment$onResume$1

            /* compiled from: EditCorporateAccountFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends BussinessTypesResponse>> event) {
                invoke2((Event<Resource<BussinessTypesResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<BussinessTypesResponse>> event) {
                BussinessTypesData data;
                Resource<BussinessTypesResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    EditCorporateAccountFragment editCorporateAccountFragment2 = EditCorporateAccountFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        editCorporateAccountFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        editCorporateAccountFragment2.endLoadingBehavior();
                        editCorporateAccountFragment2.showError(editCorporateAccountFragment2.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        editCorporateAccountFragment2.endLoadingBehavior();
                        BussinessTypesResponse data2 = contentIfNotHandled.getData();
                        if (data2 == null || (data = data2.getData()) == null) {
                            return;
                        }
                        editCorporateAccountFragment2.initSpinner(data);
                    }
                }
            }
        }));
    }
}
