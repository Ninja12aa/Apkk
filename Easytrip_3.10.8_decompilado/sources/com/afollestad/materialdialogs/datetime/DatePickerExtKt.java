package com.afollestad.materialdialogs.datetime;

import com.afollestad.date.DatePicker;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.afollestad.materialdialogs.datetime.internal.TimeChangeListener;
import com.afollestad.materialdialogs.datetime.utils.DateTimeExtKt;
import com.afollestad.materialdialogs.datetime.utils.ViewExtKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DatePickerExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001ax\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072>\b\u0002\u0010\b\u001a8\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tj\u0002`\u000f\u001a\f\u0010\u0010\u001a\u00020\u0003*\u00020\u0001H\u0007¨\u0006\r"}, d2 = {"datePicker", "Lcom/afollestad/materialdialogs/MaterialDialog;", "minDate", "Ljava/util/Calendar;", "maxDate", "currentDate", "requireFutureDate", "", "dateCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dialog", "datetime", "", "Lcom/afollestad/materialdialogs/datetime/DateTimeCallback;", "selectedDate"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class DatePickerExtKt {
    public static /* synthetic */ MaterialDialog datePicker$default(MaterialDialog materialDialog, Calendar calendar, Calendar calendar2, Calendar calendar3, boolean z, Function2 function2, int i, Object obj) {
        Calendar calendar4;
        Calendar calendar5;
        Function2 function22 = null;
        if ((i & 1) != 0) {
            calendar = null;
        }
        if ((i & 2) != 0) {
            calendar4 = null;
        } else {
            calendar4 = calendar2;
        }
        if ((i & 4) != 0) {
            calendar5 = null;
        } else {
            calendar5 = calendar3;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
        } else {
            function22 = function2;
        }
        return datePicker(materialDialog, calendar, calendar4, calendar5, z2, function22);
    }

    public static final MaterialDialog datePicker(final MaterialDialog datePicker, final Calendar calendar, final Calendar calendar2, final Calendar calendar3, final boolean z, final Function2<? super MaterialDialog, ? super Calendar, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(datePicker, "$this$datePicker");
        DialogCustomViewExtKt.customView$default(datePicker, Integer.valueOf(R.layout.md_datetime_picker_date), null, false, true, false, MDUtil.INSTANCE.isLandscape(datePicker.getWindowContext()), 22, null);
        boolean z2 = true;
        if (!(calendar == null || calendar3 == null || calendar.before(calendar3))) {
            throw new IllegalStateException("Your `minDate` must be less than `currentDate`.".toString());
        }
        if (calendar2 != null && calendar3 != null && !calendar2.after(calendar3)) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException("Your `maxDate` must be bigger than `currentDate`.".toString());
        }
        DatePicker datePicker2 = ViewExtKt.getDatePicker(datePicker);
        if (calendar != null) {
            datePicker2.setMinDate(calendar);
        }
        if (calendar2 != null) {
            datePicker2.setMaxDate(calendar2);
        }
        if (calendar3 != null) {
            DatePicker.setDate$default(datePicker2, calendar3, false, 2, null);
        }
        datePicker2.addOnDateChanged(new Function2<Calendar, Calendar, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt$datePicker$$inlined$apply$lambda$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Calendar calendar4, Calendar calendar5) {
                invoke2(calendar4, calendar5);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Calendar calendar4, Calendar calendar5) {
                Intrinsics.checkParameterIsNotNull(calendar4, "<anonymous parameter 0>");
                Intrinsics.checkParameterIsNotNull(calendar5, "<anonymous parameter 1>");
                DatePicker datePicker3 = ViewExtKt.getDatePicker(MaterialDialog.this);
                Intrinsics.checkExpressionValueIsNotNull(datePicker3, "getDatePicker()");
                DialogActionExtKt.setActionButtonEnabled(MaterialDialog.this, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureDate(datePicker3));
            }
        });
        MaterialDialog.positiveButton$default(datePicker, Integer.valueOf(android.R.string.ok), null, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt$datePicker$4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog) {
                invoke2(materialDialog);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MaterialDialog it) {
                Function2 function22;
                Intrinsics.checkParameterIsNotNull(it, "it");
                Calendar date = ViewExtKt.getDatePicker(MaterialDialog.this).getDate();
                if (date == null || (function22 = function2) == null) {
                    return;
                }
            }
        }, 2, null);
        MaterialDialog.negativeButton$default(datePicker, Integer.valueOf(android.R.string.cancel), null, null, 6, null);
        if (z) {
            final TimeChangeListener timeChangeListener = new TimeChangeListener(datePicker.getWindowContext(), ViewExtKt.getDatePicker(datePicker), new Function1<DatePicker, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt$datePicker$changeListener$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DatePicker datePicker3) {
                    invoke2(datePicker3);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DatePicker it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    DialogActionExtKt.setActionButtonEnabled(MaterialDialog.this, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureDate(it));
                }
            });
            DialogCallbackExtKt.onDismiss(datePicker, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.DatePickerExtKt$datePicker$5
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MaterialDialog materialDialog) {
                    invoke2(materialDialog);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(MaterialDialog it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    TimeChangeListener.this.dispose();
                }
            });
        }
        return datePicker;
    }

    public static final Calendar selectedDate(MaterialDialog selectedDate) {
        Intrinsics.checkParameterIsNotNull(selectedDate, "$this$selectedDate");
        Calendar date = ViewExtKt.getDatePicker(selectedDate).getDate();
        if (date == null) {
            Intrinsics.throwNpe();
        }
        return date;
    }
}
