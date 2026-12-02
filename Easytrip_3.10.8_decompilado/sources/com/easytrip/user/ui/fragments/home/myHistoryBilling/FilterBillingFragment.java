package com.easytrip.user.ui.fragments.home.myHistoryBilling;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.fragment.FragmentKt;
import com.afollestad.date.CalendarsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.datetime.DatePickerExtKt;
import com.easytrip.user.R;
import com.easytrip.user.cases.billingInvoices.BillingInvoicesViewModel;
import com.easytrip.user.cases.billingInvoices.BillingInvoicesViewModelFactory;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.databinding.FragmentFilterTripBinding;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: FilterBillingFragment.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001f\u001a\u00020\fH\u0002J+\u0010 \u001a\u00020\f2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\f0\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006%"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myHistoryBilling/FilterBillingFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentFilterTripBinding;", "billingInvoicesViewModel", "Lcom/easytrip/user/cases/billingInvoices/BillingInvoicesViewModel;", "getBillingInvoicesViewModel", "()Lcom/easytrip/user/cases/billingInvoices/BillingInvoicesViewModel;", "billingInvoicesViewModel$delegate", "Lkotlin/Lazy;", "initButtons", "", "initDatesPickers", "initTextDates", "initView", "isSelectedDateHigher", "", "selectedDate", "Ljava/util/Calendar;", "currentDate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "setInitialQueryMyTrips", "showDatePicker", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FilterBillingFragment extends BaseFragment {
    private FragmentFilterTripBinding _binding;

    /* renamed from: billingInvoicesViewModel$delegate, reason: from kotlin metadata */
    private final Lazy billingInvoicesViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingInvoicesViewModel getBillingInvoicesViewModel() {
        return (BillingInvoicesViewModel) this.billingInvoicesViewModel.getValue();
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
        FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
        if (fragmentFilterTripBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentFilterTripBinding = null;
        }
        fragmentFilterTripBinding.operationsStatusInputLayout.setVisibility(8);
        initView();
    }

    private final void initView() {
        initTextDates();
        initDatesPickers();
        initButtons();
    }

    private final void initTextDates() {
        if (getBillingInvoicesViewModel().getFrom() != null && getBillingInvoicesViewModel().getTo() != null) {
            FragmentFilterTripBinding fragmentFilterTripBinding = this._binding;
            FragmentFilterTripBinding fragmentFilterTripBinding2 = null;
            if (fragmentFilterTripBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentFilterTripBinding = null;
            }
            TextView textView = fragmentFilterTripBinding.dateInputFirstRange;
            Long from = getBillingInvoicesViewModel().getFrom();
            Intrinsics.checkNotNull(from);
            textView.setText(ExtensionFunctionsKt.convertToNiceFormat(from.longValue()));
            FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
            if (fragmentFilterTripBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentFilterTripBinding2 = fragmentFilterTripBinding3;
            }
            TextView textView2 = fragmentFilterTripBinding2.dateInputSecondRange;
            Long to = getBillingInvoicesViewModel().getTo();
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
        fragmentFilterTripBinding.dateInputFirstRange.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterBillingFragment.initDatesPickers$lambda$0(FilterBillingFragment.this, view);
            }
        });
        FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
        if (fragmentFilterTripBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterTripBinding2 = fragmentFilterTripBinding3;
        }
        fragmentFilterTripBinding2.dateInputSecondRange.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterBillingFragment.initDatesPickers$lambda$1(FilterBillingFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initDatesPickers$lambda$0(final FilterBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDatePicker(new Function1<Calendar, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$initDatesPickers$1$1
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
                BillingInvoicesViewModel billingInvoicesViewModel;
                BillingInvoicesViewModel billingInvoicesViewModel2;
                BillingInvoicesViewModel billingInvoicesViewModel3;
                FragmentFilterTripBinding fragmentFilterTripBinding;
                BillingInvoicesViewModel billingInvoicesViewModel4;
                BillingInvoicesViewModel billingInvoicesViewModel5;
                Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
                billingInvoicesViewModel = FilterBillingFragment.this.getBillingInvoicesViewModel();
                if (billingInvoicesViewModel.getFrom() != null) {
                    billingInvoicesViewModel2 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                    if (billingInvoicesViewModel2.getTo() != null) {
                        long timeInMillis = selectedDate.getTimeInMillis();
                        billingInvoicesViewModel3 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                        Long to = billingInvoicesViewModel3.getTo();
                        Intrinsics.checkNotNull(to);
                        if (timeInMillis <= to.longValue()) {
                            fragmentFilterTripBinding = FilterBillingFragment.this._binding;
                            if (fragmentFilterTripBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentFilterTripBinding = null;
                            }
                            fragmentFilterTripBinding.dateInputFirstRange.setText(ExtensionFunctionsKt.convertToNiceFormat(selectedDate.getTimeInMillis()));
                            billingInvoicesViewModel4 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                            billingInvoicesViewModel4.setFrom(selectedDate.getTimeInMillis());
                            billingInvoicesViewModel5 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                            billingInvoicesViewModel5.setLastMonthActive(false);
                            return;
                        }
                        FilterBillingFragment filterBillingFragment = FilterBillingFragment.this;
                        String string = filterBillingFragment.getString(R.string.message_error_comparation_date);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        filterBillingFragment.showError(string);
                        return;
                    }
                }
                FilterBillingFragment.this.setInitialQueryMyTrips();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initDatesPickers$lambda$1(final FilterBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDatePicker(new Function1<Calendar, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$initDatesPickers$2$1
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
                BillingInvoicesViewModel billingInvoicesViewModel;
                BillingInvoicesViewModel billingInvoicesViewModel2;
                BillingInvoicesViewModel billingInvoicesViewModel3;
                FragmentFilterTripBinding fragmentFilterTripBinding;
                BillingInvoicesViewModel billingInvoicesViewModel4;
                BillingInvoicesViewModel billingInvoicesViewModel5;
                Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
                billingInvoicesViewModel = FilterBillingFragment.this.getBillingInvoicesViewModel();
                if (billingInvoicesViewModel.getFrom() != null) {
                    billingInvoicesViewModel2 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                    if (billingInvoicesViewModel2.getTo() != null) {
                        long timeInMillis = selectedDate.getTimeInMillis();
                        billingInvoicesViewModel3 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                        Long from = billingInvoicesViewModel3.getFrom();
                        Intrinsics.checkNotNull(from);
                        if (timeInMillis >= from.longValue()) {
                            fragmentFilterTripBinding = FilterBillingFragment.this._binding;
                            if (fragmentFilterTripBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                                fragmentFilterTripBinding = null;
                            }
                            fragmentFilterTripBinding.dateInputSecondRange.setText(ExtensionFunctionsKt.convertToNiceFormat(selectedDate.getTimeInMillis()));
                            billingInvoicesViewModel4 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                            billingInvoicesViewModel4.setTo(selectedDate.getTimeInMillis());
                            billingInvoicesViewModel5 = FilterBillingFragment.this.getBillingInvoicesViewModel();
                            billingInvoicesViewModel5.setLastMonthActive(false);
                            return;
                        }
                        FilterBillingFragment filterBillingFragment = FilterBillingFragment.this;
                        String string = filterBillingFragment.getString(R.string.message_error_comparation_date);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        filterBillingFragment.showError(string);
                        return;
                    }
                }
                FilterBillingFragment.this.setInitialQueryMyTrips();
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
        fragmentFilterTripBinding.btnFilterTrip.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterBillingFragment.initButtons$lambda$2(FilterBillingFragment.this, view);
            }
        });
        FragmentFilterTripBinding fragmentFilterTripBinding3 = this._binding;
        if (fragmentFilterTripBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentFilterTripBinding2 = fragmentFilterTripBinding3;
        }
        fragmentFilterTripBinding2.btnLastMonth.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FilterBillingFragment.initButtons$lambda$3(FilterBillingFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtons$lambda$2(FilterBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentKt.findNavController(this$0).popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initButtons$lambda$3(FilterBillingFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setInitialQueryMyTrips();
        this$0.initTextDates();
        FragmentKt.findNavController(this$0).popBackStack();
    }

    private final void showDatePicker(final Function1<? super Calendar, Unit> action) {
        final Calendar calendar = Calendar.getInstance();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        MaterialDialog materialDialog = new MaterialDialog(requireContext, null, 2, null);
        DatePickerExtKt.datePicker$default(materialDialog, null, null, null, false, new Function2<MaterialDialog, Calendar, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$showDatePicker$1$1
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
                FilterBillingFragment filterBillingFragment = FilterBillingFragment.this;
                Calendar currentDate = calendar;
                Intrinsics.checkNotNullExpressionValue(currentDate, "$currentDate");
                isSelectedDateHigher = filterBillingFragment.isSelectedDateHigher(datetime, currentDate);
                if (!isSelectedDateHigher) {
                    action.invoke(datetime);
                    return;
                }
                FilterBillingFragment filterBillingFragment2 = FilterBillingFragment.this;
                String string = filterBillingFragment2.getString(R.string.message_error_higher_date);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                filterBillingFragment2.showError(string);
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
        getBillingInvoicesViewModel().setFrom(new Date(calendar.getTimeInMillis() - 2592000000L).getTime());
        getBillingInvoicesViewModel().setTo(calendar.getTimeInMillis());
        getBillingInvoicesViewModel().setLastMonthActive(true);
    }

    public FilterBillingFragment() {
        final FilterBillingFragment filterBillingFragment = this;
        final Function0 function0 = null;
        this.billingInvoicesViewModel = FragmentViewModelLazyKt.createViewModelLazy(filterBillingFragment, Reflection.getOrCreateKotlinClass(BillingInvoicesViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? filterBillingFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myHistoryBilling.FilterBillingFragment$billingInvoicesViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = FilterBillingFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new BillingInvoicesViewModelFactory(requireContext);
            }
        });
    }
}
