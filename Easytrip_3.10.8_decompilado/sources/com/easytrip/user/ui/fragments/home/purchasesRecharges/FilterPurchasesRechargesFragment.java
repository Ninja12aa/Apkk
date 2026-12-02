package com.easytrip.user.ui.fragments.home.purchasesRecharges;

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
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.afollestad.date.CalendarsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.datetime.DatePickerExtKt;
import com.easytrip.user.R;
import com.easytrip.user.cases.operationsStatus.OperationsStatusViewModel;
import com.easytrip.user.cases.operationsStatus.OperationsStatusViewModelFactory;
import com.easytrip.user.cases.recharges.RechargesViewModel;
import com.easytrip.user.cases.recharges.RechargesViewModelFactory;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.operationsStatus.OperationsStatusResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentFilterTripBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: FilterPurchasesRechargesFragment.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u001c\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010*\u001a\u00020\u0011H\u0002J+\u0010+\u001a\u00020\u00112!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b.\u0012\b\b/\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00110-H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u00060"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/purchasesRecharges/FilterPurchasesRechargesFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentFilterTripBinding;", "operationsStatusViewModel", "Lcom/easytrip/user/cases/operationsStatus/OperationsStatusViewModel;", "getOperationsStatusViewModel", "()Lcom/easytrip/user/cases/operationsStatus/OperationsStatusViewModel;", "operationsStatusViewModel$delegate", "Lkotlin/Lazy;", "rechargesViewModel", "Lcom/easytrip/user/cases/recharges/RechargesViewModel;", "getRechargesViewModel", "()Lcom/easytrip/user/cases/recharges/RechargesViewModel;", "rechargesViewModel$delegate", "beginLoadingBehavior", "", "endLoadingBehavior", "initButtons", "initDatesPickers", "initSpinnerOperationsStatus", "operationsStatus", "", "", "initTextDates", "initView", "isSelectedDateHigher", "", "selectedDate", "Ljava/util/Calendar;", "currentDate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setInitialQueryMyTrips", "showDatePicker", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FilterPurchasesRechargesFragment extends BaseFragment {
    private FragmentFilterTripBinding _binding;

    /* renamed from: operationsStatusViewModel$delegate, reason: from kotlin metadata */
    private final Lazy operationsStatusViewModel;

    /* renamed from: rechargesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy rechargesViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final RechargesViewModel getRechargesViewModel() {
        return (RechargesViewModel) this.rechargesViewModel.getValue();
    }

    private final OperationsStatusViewModel getOperationsStatusViewModel() {
        return (OperationsStatusViewModel) this.operationsStatusViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_filter_trip, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentFilterTripBinding fragmentFilterTripBinding = (FragmentFilterTripBinding) inflate;
        this._binding = fragmentFilterTripBinding;
        if (fragmentFilterTripBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding = null;
        }
        View root = fragmentFilterTripBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        getOperationsStatusViewModel().getOperationsStatus();
        getOperationsStatusViewModel().getOperationsStatusResource().observe(getViewLifecycleOwner(), new FilterPurchasesRechargesFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends OperationsStatusResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$onViewCreated$1

            /* compiled from: FilterPurchasesRechargesFragment.kt */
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
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends OperationsStatusResponse>> event) {
                invoke2((Event<Resource<OperationsStatusResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<OperationsStatusResponse>> event) {
                Resource<OperationsStatusResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    FilterPurchasesRechargesFragment filterPurchasesRechargesFragment = FilterPurchasesRechargesFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        filterPurchasesRechargesFragment.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        filterPurchasesRechargesFragment.endLoadingBehavior();
                        filterPurchasesRechargesFragment.showError(filterPurchasesRechargesFragment.getErrorMessageFromResource(contentIfNotHandled));
                    } else {
                        if (i != 3) {
                            return;
                        }
                        filterPurchasesRechargesFragment.endLoadingBehavior();
                        OperationsStatusResponse data = contentIfNotHandled.getData();
                        if (data != null) {
                            filterPurchasesRechargesFragment.initSpinnerOperationsStatus(data.getData());
                        }
                    }
                }
            }
        }));
    }

    private final void initView() {
        initTextDates();
        initDatesPickers();
        initButtons();
    }

    private final void initTextDates() {
        if (getRechargesViewModel().getFrom() != null && getRechargesViewModel().getTo() != null) {
            FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
            FragmentFilterTripBinding fragmentFilterTripBinding2 = null;
            if (fragmentFilterTripBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentFilterTripBinding = null;
            }
            TextView textView = fragmentFilterTripBinding.dateInputFirstRange;
            Long from = getRechargesViewModel().getFrom();
            Intrinsics.checkNotNull(from);
            textView.setText(ExtensionFunctionsKt.convertToNiceFormat(from.longValue()));
            FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
            if (fragmentFilterTripBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentFilterTripBinding2 = fragmentFilterTripBinding3;
            }
            TextView textView2 = fragmentFilterTripBinding2.dateInputSecondRange;
            Long to = getRechargesViewModel().getTo();
            Intrinsics.checkNotNull(to);
            textView2.setText(ExtensionFunctionsKt.convertToNiceFormat(to.longValue()));
            return;
        }
        setInitialQueryMyTrips();
    }

    private final void initDatesPickers() {
        FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
        FragmentFilterTripBinding fragmentFilterTripBinding2 = null;
        if (fragmentFilterTripBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding = null;
        }
        fragmentFilterTripBinding.dateInputFirstRange.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterPurchasesRechargesFragment.initDatesPickers$lambda$0(FilterPurchasesRechargesFragment.this, view);
            }
        });
        FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
        if (fragmentFilterTripBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterTripBinding2 = fragmentFilterTripBinding3;
        }
        fragmentFilterTripBinding2.dateInputSecondRange.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterPurchasesRechargesFragment.initDatesPickers$lambda$1(FilterPurchasesRechargesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initDatesPickers$lambda$0(final FilterPurchasesRechargesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDatePicker(new Function1<Calendar, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$initDatesPickers$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Calendar calendar) {
                invoke2(calendar);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Calendar selectedDate) {
                RechargesViewModel rechargesViewModel;
                RechargesViewModel rechargesViewModel2;
                RechargesViewModel rechargesViewModel3;
                FragmentFilterTripBinding fragmentFilterTripBinding;
                RechargesViewModel rechargesViewModel4;
                RechargesViewModel rechargesViewModel5;
                Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
                rechargesViewModel = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                if (rechargesViewModel.getFrom() != null) {
                    rechargesViewModel2 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                    if (rechargesViewModel2.getTo() != null) {
                        long timeInMillis = selectedDate.getTimeInMillis();
                        rechargesViewModel3 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                        Long to = rechargesViewModel3.getTo();
                        Intrinsics.checkNotNull(to);
                        if (timeInMillis <= to.longValue()) {
                            fragmentFilterTripBinding = FilterPurchasesRechargesFragment.this._binding;
                            if (fragmentFilterTripBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentFilterTripBinding = null;
                            }
                            fragmentFilterTripBinding.dateInputFirstRange.setText(ExtensionFunctionsKt.convertToNiceFormat(selectedDate.getTimeInMillis()));
                            rechargesViewModel4 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                            rechargesViewModel4.setFrom(Long.valueOf(selectedDate.getTimeInMillis()));
                            rechargesViewModel5 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                            rechargesViewModel5.setLastMonthActive(false);
                            return;
                        }
                        FilterPurchasesRechargesFragment filterPurchasesRechargesFragment = FilterPurchasesRechargesFragment.this;
                        String string = filterPurchasesRechargesFragment.getString(R.string.message_error_comparation_date);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        filterPurchasesRechargesFragment.showError(string);
                        return;
                    }
                }
                FilterPurchasesRechargesFragment.this.setInitialQueryMyTrips();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initDatesPickers$lambda$1(final FilterPurchasesRechargesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDatePicker(new Function1<Calendar, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$initDatesPickers$2$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Calendar calendar) {
                invoke2(calendar);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Calendar selectedDate) {
                RechargesViewModel rechargesViewModel;
                RechargesViewModel rechargesViewModel2;
                RechargesViewModel rechargesViewModel3;
                FragmentFilterTripBinding fragmentFilterTripBinding;
                RechargesViewModel rechargesViewModel4;
                RechargesViewModel rechargesViewModel5;
                Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
                rechargesViewModel = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                if (rechargesViewModel.getFrom() != null) {
                    rechargesViewModel2 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                    if (rechargesViewModel2.getTo() != null) {
                        long timeInMillis = selectedDate.getTimeInMillis();
                        rechargesViewModel3 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                        Long from = rechargesViewModel3.getFrom();
                        Intrinsics.checkNotNull(from);
                        if (timeInMillis >= from.longValue()) {
                            fragmentFilterTripBinding = FilterPurchasesRechargesFragment.this._binding;
                            if (fragmentFilterTripBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentFilterTripBinding = null;
                            }
                            fragmentFilterTripBinding.dateInputSecondRange.setText(ExtensionFunctionsKt.convertToNiceFormat(selectedDate.getTimeInMillis()));
                            rechargesViewModel4 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                            rechargesViewModel4.setTo(Long.valueOf(selectedDate.getTimeInMillis()));
                            rechargesViewModel5 = FilterPurchasesRechargesFragment.this.getRechargesViewModel();
                            rechargesViewModel5.setLastMonthActive(false);
                            return;
                        }
                        FilterPurchasesRechargesFragment filterPurchasesRechargesFragment = FilterPurchasesRechargesFragment.this;
                        String string = filterPurchasesRechargesFragment.getString(R.string.message_error_comparation_date);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        filterPurchasesRechargesFragment.showError(string);
                        return;
                    }
                }
                FilterPurchasesRechargesFragment.this.setInitialQueryMyTrips();
            }
        });
    }

    private final void initButtons() {
        FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
        FragmentFilterTripBinding fragmentFilterTripBinding2 = null;
        if (fragmentFilterTripBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding = null;
        }
        fragmentFilterTripBinding.btnFilterTrip.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterPurchasesRechargesFragment.initButtons$lambda$2(FilterPurchasesRechargesFragment.this, view);
            }
        });
        FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
        if (fragmentFilterTripBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterTripBinding2 = fragmentFilterTripBinding3;
        }
        fragmentFilterTripBinding2.btnLastMonth.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterPurchasesRechargesFragment.initButtons$lambda$3(FilterPurchasesRechargesFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtons$lambda$2(FilterPurchasesRechargesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtons$lambda$3(FilterPurchasesRechargesFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setInitialQueryMyTrips();
        this$0.initTextDates();
        FragmentKt.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSpinnerOperationsStatus(Map<String, String> operationsStatus) {
        ArrayAdapter arrayAdapter = new ArrayAdapter(requireContext(), R.layout.support_simple_spinner_dropdown_item, CollectionsKt.toList(operationsStatus.values()));
        FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
        FragmentFilterTripBinding fragmentFilterTripBinding2 = null;
        if (fragmentFilterTripBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding = null;
        }
        fragmentFilterTripBinding.operationsStatusAutocompleteTextview.setAdapter(arrayAdapter);
        FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
        if (fragmentFilterTripBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterTripBinding2 = fragmentFilterTripBinding3;
        }
        fragmentFilterTripBinding2.operationsStatusAutocompleteTextview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$$ExternalSyntheticLambda2
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                FilterPurchasesRechargesFragment.initSpinnerOperationsStatus$lambda$4(FilterPurchasesRechargesFragment.this, adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSpinnerOperationsStatus$lambda$4(FilterPurchasesRechargesFragment this$0, AdapterView adapterView, View view, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getRechargesViewModel().setOperationsStatus(this$0.getOperationsStatusViewModel().getOperationsStatusKeysList().get(i));
    }

    private final void showDatePicker(final Function1<? super Calendar, Unit> action) {
        final Calendar calendar = Calendar.getInstance();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        MaterialDialog materialDialog = new MaterialDialog(requireContext, null, 2, null);
        DatePickerExtKt.datePicker$default(materialDialog, null, null, null, false, new Function2<MaterialDialog, Calendar, Unit>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$showDatePicker$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog2, Calendar calendar2) {
                invoke2(materialDialog2, calendar2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MaterialDialog dialog, Calendar datetime) {
                boolean isSelectedDateHigher;
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                Intrinsics.checkNotNullParameter(datetime, "datetime");
                FilterPurchasesRechargesFragment filterPurchasesRechargesFragment = FilterPurchasesRechargesFragment.this;
                Calendar currentDate = calendar;
                Intrinsics.checkNotNullExpressionValue(currentDate, "$currentDate");
                isSelectedDateHigher = filterPurchasesRechargesFragment.isSelectedDateHigher(datetime, currentDate);
                if (!isSelectedDateHigher) {
                    action.invoke(datetime);
                    return;
                }
                FilterPurchasesRechargesFragment filterPurchasesRechargesFragment2 = FilterPurchasesRechargesFragment.this;
                String string = filterPurchasesRechargesFragment2.getString(R.string.message_error_higher_date);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                filterPurchasesRechargesFragment2.showError(string);
            }
        }, 15, null);
        materialDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSelectedDateHigher(Calendar selectedDate, Calendar currentDate) {
        if (CalendarsKt.getYear(selectedDate) > CalendarsKt.getYear(currentDate)) {
            return true;
        }
        if (CalendarsKt.getMonth(selectedDate) <= CalendarsKt.getMonth(currentDate) || CalendarsKt.getYear(selectedDate) < CalendarsKt.getYear(currentDate)) {
            return CalendarsKt.getDayOfMonth(selectedDate) > CalendarsKt.getDayOfMonth(currentDate) && CalendarsKt.getMonth(selectedDate) >= CalendarsKt.getMonth(currentDate) && CalendarsKt.getYear(selectedDate) >= CalendarsKt.getYear(currentDate);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInitialQueryMyTrips() {
        Calendar calendar = Calendar.getInstance();
        getRechargesViewModel().setFrom(Long.valueOf(new Date(calendar.getTimeInMillis() - 2592000000L).getTime()));
        getRechargesViewModel().setTo(Long.valueOf(calendar.getTimeInMillis()));
        getRechargesViewModel().setLastMonthActive(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
        FragmentFilterTripBinding fragmentFilterTripBinding2 = null;
        if (fragmentFilterTripBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding = null;
        }
        fragmentFilterTripBinding.cardDateInputFirstRange.setVisibility(8);
        FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
        if (fragmentFilterTripBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding3 = null;
        }
        fragmentFilterTripBinding3.cardDateInputSecondRange.setVisibility(8);
        FragmentFilterTripBinding fragmentFilterTripBinding4 = this._binding;
        if (fragmentFilterTripBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding4 = null;
        }
        fragmentFilterTripBinding4.operationsStatusInputLayout.setVisibility(8);
        FragmentFilterTripBinding fragmentFilterTripBinding5 = this._binding;
        if (fragmentFilterTripBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding5 = null;
        }
        fragmentFilterTripBinding5.btnFilterTrip.setVisibility(8);
        FragmentFilterTripBinding fragmentFilterTripBinding6 = this._binding;
        if (fragmentFilterTripBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterTripBinding2 = fragmentFilterTripBinding6;
        }
        fragmentFilterTripBinding2.btnLastMonth.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
        FragmentFilterTripBinding fragmentFilterTripBinding2 = null;
        if (fragmentFilterTripBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding = null;
        }
        fragmentFilterTripBinding.cardDateInputFirstRange.setVisibility(0);
        FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
        if (fragmentFilterTripBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding3 = null;
        }
        fragmentFilterTripBinding3.cardDateInputSecondRange.setVisibility(0);
        FragmentFilterTripBinding fragmentFilterTripBinding4 = this._binding;
        if (fragmentFilterTripBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding4 = null;
        }
        fragmentFilterTripBinding4.operationsStatusInputLayout.setVisibility(0);
        FragmentFilterTripBinding fragmentFilterTripBinding5 = this._binding;
        if (fragmentFilterTripBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding5 = null;
        }
        fragmentFilterTripBinding5.btnFilterTrip.setVisibility(0);
        FragmentFilterTripBinding fragmentFilterTripBinding6 = this._binding;
        if (fragmentFilterTripBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterTripBinding2 = fragmentFilterTripBinding6;
        }
        fragmentFilterTripBinding2.btnLastMonth.setVisibility(0);
    }

    public FilterPurchasesRechargesFragment() {
        final FilterPurchasesRechargesFragment filterPurchasesRechargesFragment = this;
        final Function0 function0 = null;
        this.rechargesViewModel = FragmentViewModelLazyKt.createViewModelLazy(filterPurchasesRechargesFragment, Reflection.getOrCreateKotlinClass(RechargesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? filterPurchasesRechargesFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$rechargesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = FilterPurchasesRechargesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new RechargesViewModelFactory(new TokenManager(requireContext));
            }
        });
        Function0<ViewModelProvider.Factory> function02 = new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$operationsStatusViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = FilterPurchasesRechargesFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new OperationsStatusViewModelFactory(requireContext);
            }
        };
        final Function0<Fragment> function03 = new Function0<Fragment>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) Function0.this.invoke();
            }
        });
        this.operationsStatusViewModel = FragmentViewModelLazyKt.createViewModelLazy(filterPurchasesRechargesFragment, Reflection.getOrCreateKotlinClass(OperationsStatusViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$special$$inlined$viewModels$default$3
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
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.purchasesRecharges.FilterPurchasesRechargesFragment$special$$inlined$viewModels$default$4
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
        }, function02);
    }
}
