package com.easytrip.user.ui.fragments.home.myTags.limitConsumption;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.easytrip.user.R;
import com.easytrip.user.cases.limitBalance.LimitBalanceFormState;
import com.easytrip.user.cases.limitBalance.LimitBalanceViewModel;
import com.easytrip.user.cases.limitBalance.LimitBalanceViewModelFactory;
import com.easytrip.user.core.models.limitBalance.LimitBalanceResponse;
import com.easytrip.user.core.models.tags.AccountTagList;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentLimitConsumptionBinding;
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

/* compiled from: LimitConsumptionFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\u001a\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\f\u0010\"\u001a\u00020 *\u00020#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006$"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myTags/limitConsumption/LimitConsumptionFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentLimitConsumptionBinding;", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "limitBalanceViewModel", "Lcom/easytrip/user/cases/limitBalance/LimitBalanceViewModel;", "getLimitBalanceViewModel", "()Lcom/easytrip/user/cases/limitBalance/LimitBalanceViewModel;", "limitBalanceViewModel$delegate", "Lkotlin/Lazy;", "beginLoadingBehavior", "", "endLoadingBehavior", "initSpinner", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setSpendingPeriod", "spendingPeriod", "", "setSpendingPeriodInSpinner", "convertToStringLimitBalanceSafety", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LimitConsumptionFragment extends BaseFragment {
    private FragmentLimitConsumptionBinding _binding;
    private AccountTagList accountTagList;

    /* renamed from: limitBalanceViewModel$delegate, reason: from kotlin metadata */
    private final Lazy limitBalanceViewModel;

    private final LimitBalanceViewModel getLimitBalanceViewModel() {
        return (LimitBalanceViewModel) this.limitBalanceViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.accountTagList = (AccountTagList) requireArguments().get("accountTagList");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_limit_consumption, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding = (FragmentLimitConsumptionBinding) inflate;
        this._binding = fragmentLimitConsumptionBinding;
        if (fragmentLimitConsumptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding = null;
        }
        return fragmentLimitConsumptionBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        AccountTagList accountTagList = this.accountTagList;
        if (accountTagList != null) {
            LimitBalanceViewModel limitBalanceViewModel = getLimitBalanceViewModel();
            if (accountTagList.getMaxSpending() != null) {
                str = convertToStringLimitBalanceSafety(accountTagList.getMaxSpending().doubleValue());
            } else {
                str = "";
            }
            limitBalanceViewModel.setMaxSpending(str);
            getLimitBalanceViewModel().setTagID(String.valueOf(accountTagList.getTagID()));
        }
        getLimitBalanceViewModel().getLimitBalanceForm().observe(getViewLifecycleOwner(), new LimitConsumptionFragment$sam$androidx_lifecycle_Observer$0(new Function1<LimitBalanceFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$onViewCreated$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LimitBalanceFormState limitBalanceFormState) {
                invoke2(limitBalanceFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LimitBalanceFormState limitBalanceFormState) {
                FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding;
                FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding2;
                fragmentLimitConsumptionBinding = LimitConsumptionFragment.this._binding;
                FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding3 = null;
                if (fragmentLimitConsumptionBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentLimitConsumptionBinding = null;
                }
                fragmentLimitConsumptionBinding.btnContinue.setEnabled(limitBalanceFormState.isDataValid());
                if (limitBalanceFormState.getMaxSpendingError() != null) {
                    fragmentLimitConsumptionBinding2 = LimitConsumptionFragment.this._binding;
                    if (fragmentLimitConsumptionBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentLimitConsumptionBinding3 = fragmentLimitConsumptionBinding2;
                    }
                    fragmentLimitConsumptionBinding3.maxSpendingInput.setError(LimitConsumptionFragment.this.getString(limitBalanceFormState.getMaxSpendingError().intValue()));
                }
            }
        }));
        getLimitBalanceViewModel().getLimitBalanceResource().observe(getViewLifecycleOwner(), new LimitConsumptionFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends LimitBalanceResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$onViewCreated$3

            /* compiled from: LimitConsumptionFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends LimitBalanceResponse>> event) {
                invoke2((Event<Resource<LimitBalanceResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<LimitBalanceResponse>> event) {
                Resource<LimitBalanceResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    final LimitConsumptionFragment limitConsumptionFragment = LimitConsumptionFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        limitConsumptionFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        limitConsumptionFragment.endLoadingBehavior();
                        limitConsumptionFragment.showError(limitConsumptionFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        limitConsumptionFragment.endLoadingBehavior();
                        if (contentIfNotHandled.getData() != null) {
                            String string = limitConsumptionFragment.getString(R.string.alert_easytrip_limit_balance_title);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String string2 = limitConsumptionFragment.getString(R.string.message_limit_tag_easytrip);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            limitConsumptionFragment.showConfirmTitleDialogOneAction(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$onViewCreated$3$1$1$1
                                /* JADX INFO: Access modifiers changed from: package-private */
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
                                    FragmentKt.findNavController(LimitConsumptionFragment.this).popBackStack();
                                }
                            });
                        }
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding = this._binding;
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding2 = null;
        if (fragmentLimitConsumptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding = null;
        }
        fragmentLimitConsumptionBinding.btnContinue.setVisibility(4);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding3 = this._binding;
        if (fragmentLimitConsumptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding3 = null;
        }
        fragmentLimitConsumptionBinding3.btnContinue.setEnabled(false);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding4 = this._binding;
        if (fragmentLimitConsumptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLimitConsumptionBinding2 = fragmentLimitConsumptionBinding4;
        }
        fragmentLimitConsumptionBinding2.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding = this._binding;
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding2 = null;
        if (fragmentLimitConsumptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding = null;
        }
        fragmentLimitConsumptionBinding.btnContinue.setVisibility(0);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding3 = this._binding;
        if (fragmentLimitConsumptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding3 = null;
        }
        fragmentLimitConsumptionBinding3.btnContinue.setEnabled(true);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding4 = this._binding;
        if (fragmentLimitConsumptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLimitConsumptionBinding2 = fragmentLimitConsumptionBinding4;
        }
        fragmentLimitConsumptionBinding2.loader.setVisibility(8);
    }

    private final void initView() {
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding = this._binding;
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding2 = null;
        if (fragmentLimitConsumptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding = null;
        }
        fragmentLimitConsumptionBinding.setLifecycleOwner(this);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding3 = this._binding;
        if (fragmentLimitConsumptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding3 = null;
        }
        fragmentLimitConsumptionBinding3.setViewModel(getLimitBalanceViewModel());
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding4 = this._binding;
        if (fragmentLimitConsumptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding4 = null;
        }
        TextView textView = fragmentLimitConsumptionBinding4.txtAliasTagValue;
        AccountTagList accountTagList = this.accountTagList;
        textView.setText(accountTagList != null ? accountTagList.getVehicleAlias() : null);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding5 = this._binding;
        if (fragmentLimitConsumptionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding5 = null;
        }
        TextView textView2 = fragmentLimitConsumptionBinding5.txtTagPanValue;
        AccountTagList accountTagList2 = this.accountTagList;
        textView2.setText(accountTagList2 != null ? accountTagList2.getTagPan() : null);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding6 = this._binding;
        if (fragmentLimitConsumptionBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLimitConsumptionBinding2 = fragmentLimitConsumptionBinding6;
        }
        fragmentLimitConsumptionBinding2.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LimitConsumptionFragment.initView$lambda$2(LimitConsumptionFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(LimitConsumptionFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getLimitBalanceViewModel().limitBalance();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        initSpinner();
    }

    private final void initSpinner() {
        String[] stringArray = getResources().getStringArray(R.array.options_spending_period);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, stringArray);
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding = this._binding;
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding2 = null;
        if (fragmentLimitConsumptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentLimitConsumptionBinding = null;
        }
        fragmentLimitConsumptionBinding.spendingPeriodAutocompleteTextview.setAdapter(arrayAdapter);
        AccountTagList accountTagList = this.accountTagList;
        if (accountTagList != null) {
            String spendingPeriod = accountTagList.getSpendingPeriod();
            if (spendingPeriod == null) {
                spendingPeriod = "";
            }
            getLimitBalanceViewModel().setSpendingPeriod(spendingPeriod);
            setSpendingPeriodInSpinner(spendingPeriod);
        }
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding3 = this._binding;
        if (fragmentLimitConsumptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLimitConsumptionBinding2 = fragmentLimitConsumptionBinding3;
        }
        fragmentLimitConsumptionBinding2.spendingPeriodAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$$ExternalSyntheticLambda1
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                LimitConsumptionFragment.initSpinner$lambda$4(LimitConsumptionFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinner$lambda$4(LimitConsumptionFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setSpendingPeriod(String.valueOf(adapterView != null ? adapterView.getItemAtPosition(i) : null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    private final void setSpendingPeriod(String spendingPeriod) {
        switch (spendingPeriod.hashCode()) {
            case -1679987517:
                if (spendingPeriod.equals("Mensual")) {
                    getLimitBalanceViewModel().setSpendingPeriod("M");
                    return;
                }
                getLimitBalanceViewModel().setSpendingPeriod("");
                return;
            case -682185554:
                if (spendingPeriod.equals("Quincenal")) {
                    getLimitBalanceViewModel().setSpendingPeriod("F");
                    return;
                }
                getLimitBalanceViewModel().setSpendingPeriod("");
                return;
            case -651399213:
                if (spendingPeriod.equals("Semanal")) {
                    getLimitBalanceViewModel().setSpendingPeriod(ExifInterface.LONGITUDE_WEST);
                    return;
                }
                getLimitBalanceViewModel().setSpendingPeriod("");
                return;
            case 2046754620:
                if (spendingPeriod.equals("Diario")) {
                    getLimitBalanceViewModel().setSpendingPeriod("D");
                    return;
                }
                getLimitBalanceViewModel().setSpendingPeriod("");
                return;
            default:
                getLimitBalanceViewModel().setSpendingPeriod("");
                return;
        }
    }

    private final void setSpendingPeriodInSpinner(String spendingPeriod) {
        int hashCode = spendingPeriod.hashCode();
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding = null;
        if (hashCode != 68) {
            if (hashCode != 70) {
                if (hashCode != 77) {
                    if (hashCode == 87 && spendingPeriod.equals(ExifInterface.LONGITUDE_WEST)) {
                        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding2 = this._binding;
                        if (fragmentLimitConsumptionBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_binding");
                        } else {
                            fragmentLimitConsumptionBinding = fragmentLimitConsumptionBinding2;
                        }
                        fragmentLimitConsumptionBinding.spendingPeriodAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_semanal), false);
                        return;
                    }
                } else if (spendingPeriod.equals("M")) {
                    FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding3 = this._binding;
                    if (fragmentLimitConsumptionBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    } else {
                        fragmentLimitConsumptionBinding = fragmentLimitConsumptionBinding3;
                    }
                    fragmentLimitConsumptionBinding.spendingPeriodAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_mensual), false);
                    return;
                }
            } else if (spendingPeriod.equals("F")) {
                FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding4 = this._binding;
                if (fragmentLimitConsumptionBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                } else {
                    fragmentLimitConsumptionBinding = fragmentLimitConsumptionBinding4;
                }
                fragmentLimitConsumptionBinding.spendingPeriodAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_quincenal), false);
                return;
            }
        } else if (spendingPeriod.equals("D")) {
            FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding5 = this._binding;
            if (fragmentLimitConsumptionBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentLimitConsumptionBinding = fragmentLimitConsumptionBinding5;
            }
            fragmentLimitConsumptionBinding.spendingPeriodAutocompleteTextview.setText((CharSequence) getString(R.string.spinner_diario), false);
            return;
        }
        FragmentLimitConsumptionBinding fragmentLimitConsumptionBinding6 = this._binding;
        if (fragmentLimitConsumptionBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentLimitConsumptionBinding = fragmentLimitConsumptionBinding6;
        }
        fragmentLimitConsumptionBinding.spendingPeriodAutocompleteTextview.setText((CharSequence) "", false);
    }

    private final String convertToStringLimitBalanceSafety(double d) {
        try {
            return String.valueOf(d / 100);
        } catch (Exception unused) {
            return "0.00";
        }
    }

    public LimitConsumptionFragment() {
        final LimitConsumptionFragment limitConsumptionFragment = this;
        Function0<ViewModelProvider.Factory> function0 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$limitBalanceViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = LimitConsumptionFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new LimitBalanceViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$special$$inlined$viewModels$default$2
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
        this.limitBalanceViewModel = FragmentViewModelLazyKt.createViewModelLazy(limitConsumptionFragment, Reflection.getOrCreateKotlinClass(LimitBalanceViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myTags.limitConsumption.LimitConsumptionFragment$special$$inlined$viewModels$default$4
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
