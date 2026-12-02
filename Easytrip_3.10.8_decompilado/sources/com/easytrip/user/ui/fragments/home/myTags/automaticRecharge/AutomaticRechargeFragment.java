package com.easytrip.user.ui.fragments.home.myTags.automaticRecharge;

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
import com.easytrip.user.cases.automaticRecharge.AutomaticRechargeFormState;
import com.easytrip.user.cases.automaticRecharge.AutomaticRechargeViewModel;
import com.easytrip.user.cases.automaticRecharge.AutomaticRechargeViewModelFactory;
import com.easytrip.user.core.models.rechargeStatus.RechargeStatusData;
import com.easytrip.user.databinding.FragmentAutomaticRechargeBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: AutomaticRechargeFragment.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0012\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\u001a\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/automaticRecharge/AutomaticRechargeFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentAutomaticRechargeBinding;", "automaticRechargeViewModel", "Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeViewModel;", "getAutomaticRechargeViewModel", "()Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeViewModel;", "automaticRechargeViewModel$delegate", "Lkotlin/Lazy;", "rechargeStatusData", "Lcom/easytrip/user/core/models/rechargeStatus/RechargeStatusData;", "initSpinner", "", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setRechargeType", "rechargeType", "", "setRechargeTypeInSpinner", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AutomaticRechargeFragment extends BaseFragment {
    private FragmentAutomaticRechargeBinding _binding;

    /* renamed from: automaticRechargeViewModel$delegate, reason: from kotlin metadata */
    private final Lazy automaticRechargeViewModel;
    private RechargeStatusData rechargeStatusData;

    private final AutomaticRechargeViewModel getAutomaticRechargeViewModel() {
        return (AutomaticRechargeViewModel) this.automaticRechargeViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.rechargeStatusData = (RechargeStatusData) requireArguments().get("rechargeStatusData");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_automatic_recharge, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding = (FragmentAutomaticRechargeBinding) inflate;
        this._binding = fragmentAutomaticRechargeBinding;
        if (fragmentAutomaticRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeBinding = null;
        }
        return fragmentAutomaticRechargeBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getAutomaticRechargeViewModel().getAutomaticRechargeForm().observe(getViewLifecycleOwner(), new AutomaticRechargeFragment$sam$androidx_lifecycle_Observer$0(new Function1<AutomaticRechargeFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AutomaticRechargeFormState automaticRechargeFormState) {
                invoke2(automaticRechargeFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutomaticRechargeFormState automaticRechargeFormState) {
                FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding;
                fragmentAutomaticRechargeBinding = AutomaticRechargeFragment.this._binding;
                if (fragmentAutomaticRechargeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentAutomaticRechargeBinding = null;
                }
                fragmentAutomaticRechargeBinding.btnContinue.setEnabled(automaticRechargeFormState.isDataValid());
            }
        }));
    }

    private final void initView() {
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding = this._binding;
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding2 = null;
        if (fragmentAutomaticRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeBinding = null;
        }
        fragmentAutomaticRechargeBinding.tooltipRechargeTypes.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutomaticRechargeFragment.initView$lambda$1(AutomaticRechargeFragment.this, view);
            }
        });
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding3 = this._binding;
        if (fragmentAutomaticRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeBinding3 = null;
        }
        fragmentAutomaticRechargeBinding3.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutomaticRechargeFragment.initView$lambda$2(AutomaticRechargeFragment.this, view);
            }
        });
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding4 = this._binding;
        if (fragmentAutomaticRechargeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeBinding2 = fragmentAutomaticRechargeBinding4;
        }
        fragmentAutomaticRechargeBinding2.btnBack.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutomaticRechargeFragment.initView$lambda$3(AutomaticRechargeFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(AutomaticRechargeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showBottomSheetTooltipRechargeTypesInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(AutomaticRechargeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.safeNav(AutomaticRechargeFragmentDirections.INSTANCE.actionAutomaticRechargeFragmentToAutomaticRechargePaymentMathodSelect(this$0.getAutomaticRechargeViewModel().getType()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$3(AutomaticRechargeFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        initSpinner();
    }

    private final void initSpinner() {
        String[] stringArray = getResources().getStringArray(R.array.options_recharges_types);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, stringArray);
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding = this._binding;
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding2 = null;
        if (fragmentAutomaticRechargeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentAutomaticRechargeBinding = null;
        }
        fragmentAutomaticRechargeBinding.rechargesTypesAutocompleteTextview.setAdapter(arrayAdapter);
        RechargeStatusData rechargeStatusData = this.rechargeStatusData;
        if (rechargeStatusData != null) {
            String rechargeType = rechargeStatusData.getRechargeType();
            if (rechargeType == null) {
                rechargeType = "";
            }
            getAutomaticRechargeViewModel().setType(rechargeType);
            setRechargeTypeInSpinner(rechargeType);
        }
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding3 = this._binding;
        if (fragmentAutomaticRechargeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeBinding2 = fragmentAutomaticRechargeBinding3;
        }
        fragmentAutomaticRechargeBinding2.rechargesTypesAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                AutomaticRechargeFragment.initSpinner$lambda$5(AutomaticRechargeFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$5(AutomaticRechargeFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setRechargeType(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    private final void setRechargeType(String rechargeType) {
        int hashCode = rechargeType.hashCode();
        if (hashCode != -523110049) {
            if (hashCode != -294244612) {
                if (hashCode == 1369498100 && rechargeType.equals("Saldo mínimo")) {
                    getAutomaticRechargeViewModel().setType("AS");
                    return;
                }
            } else if (rechargeType.equals("Recurrente y saldo mínimo")) {
                getAutomaticRechargeViewModel().setType("AA");
                return;
            }
        } else if (rechargeType.equals("Recurrente")) {
            getAutomaticRechargeViewModel().setType("AR");
            return;
        }
        getAutomaticRechargeViewModel().setType("");
    }

    private final void setRechargeTypeInSpinner(String rechargeType) {
        int hashCode = rechargeType.hashCode();
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding = null;
        if (hashCode != 2080) {
            if (hashCode != 2097) {
                if (hashCode == 2098 && rechargeType.equals("AS")) {
                    FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding2 = this._binding;
                    if (fragmentAutomaticRechargeBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentAutomaticRechargeBinding = fragmentAutomaticRechargeBinding2;
                    }
                    fragmentAutomaticRechargeBinding.rechargesTypesAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_min_balance), false);
                    return;
                }
            } else if (rechargeType.equals("AR")) {
                FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding3 = this._binding;
                if (fragmentAutomaticRechargeBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentAutomaticRechargeBinding = fragmentAutomaticRechargeBinding3;
                }
                fragmentAutomaticRechargeBinding.rechargesTypesAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_recurring), false);
                return;
            }
        } else if (rechargeType.equals("AA")) {
            FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding4 = this._binding;
            if (fragmentAutomaticRechargeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentAutomaticRechargeBinding = fragmentAutomaticRechargeBinding4;
            }
            fragmentAutomaticRechargeBinding.rechargesTypesAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_recurring_min_balance), false);
            return;
        }
        FragmentAutomaticRechargeBinding fragmentAutomaticRechargeBinding5 = this._binding;
        if (fragmentAutomaticRechargeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentAutomaticRechargeBinding = fragmentAutomaticRechargeBinding5;
        }
        fragmentAutomaticRechargeBinding.rechargesTypesAutocompleteTextview.setText((CharSequence) "", false);
    }

    public AutomaticRechargeFragment() {
        final AutomaticRechargeFragment automaticRechargeFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$automaticRechargeViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = AutomaticRechargeFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new AutomaticRechargeViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$special$$inlined$viewModels$default$2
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
        this.automaticRechargeViewModel = FragmentViewModelLazyKt.createViewModelLazy(automaticRechargeFragment, Reflection.getOrCreateKotlinClass(AutomaticRechargeViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.automaticRecharge.AutomaticRechargeFragment$special$$inlined$viewModels$default$4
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
}
