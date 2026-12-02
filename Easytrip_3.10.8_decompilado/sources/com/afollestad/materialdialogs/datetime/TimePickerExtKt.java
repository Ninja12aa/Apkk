package com.afollestad.materialdialogs.datetime;

import android.widget.TimePicker;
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

/* compiled from: TimePickerExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007\u001aj\u0010\u0003\u001a\u00020\u0002*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062>\b\u0002\u0010\b\u001a8\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tj\u0002`\u000f¨\u0006\r"}, d2 = {"selectedTime", "Ljava/util/Calendar;", "Lcom/afollestad/materialdialogs/MaterialDialog;", "timePicker", "currentTime", "requireFutureTime", "", "show24HoursView", "timeCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dialog", "datetime", "", "Lcom/afollestad/materialdialogs/datetime/DateTimeCallback;"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class TimePickerExtKt {
    public static /* synthetic */ MaterialDialog timePicker$default(MaterialDialog materialDialog, Calendar calendar, boolean z, boolean z2, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            calendar = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            function2 = null;
        }
        return timePicker(materialDialog, calendar, z, z2, function2);
    }

    public static final MaterialDialog timePicker(final MaterialDialog timePicker, final Calendar calendar, final boolean z, final boolean z2, final Function2<? super MaterialDialog, ? super Calendar, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(timePicker, "$this$timePicker");
        DialogCustomViewExtKt.customView$default(timePicker, Integer.valueOf(R.layout.md_datetime_picker_time), null, false, true, false, MDUtil.INSTANCE.isLandscape(timePicker.getWindowContext()), 22, null);
        final TimePicker timePicker2 = ViewExtKt.getTimePicker(timePicker);
        timePicker2.setIs24HourView(Boolean.valueOf(z2));
        if (calendar != null) {
            ViewExtKt.hour(timePicker2, calendar.get(11));
            ViewExtKt.minute(timePicker2, calendar.get(12));
        }
        timePicker2.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt$timePicker$$inlined$with$lambda$1
            @Override // android.widget.TimePicker.OnTimeChangedListener
            public final void onTimeChanged(TimePicker timePicker3, int i, int i2) {
                DialogActionExtKt.setActionButtonEnabled(timePicker, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureTime(timePicker2));
            }
        });
        MaterialDialog.positiveButton$default(timePicker, Integer.valueOf(android.R.string.ok), null, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt$timePicker$2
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
                Intrinsics.checkParameterIsNotNull(it, "it");
                Function2 function22 = function2;
                if (function22 != null) {
                    TimePicker timePicker3 = ViewExtKt.getTimePicker(MaterialDialog.this);
                    Intrinsics.checkExpressionValueIsNotNull(timePicker3, "getTimePicker()");
                }
            }
        }, 2, null);
        MaterialDialog.negativeButton$default(timePicker, Integer.valueOf(android.R.string.cancel), null, null, 6, null);
        if (z) {
            final TimeChangeListener timeChangeListener = new TimeChangeListener(timePicker.getWindowContext(), ViewExtKt.getTimePicker(timePicker), new Function1<TimePicker, Unit>() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt$timePicker$changeListener$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TimePicker timePicker3) {
                    invoke2(timePicker3);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TimePicker it) {
                    Intrinsics.checkParameterIsNotNull(it, "it");
                    DialogActionExtKt.setActionButtonEnabled(MaterialDialog.this, WhichButton.POSITIVE, !z || DateTimeExtKt.isFutureTime(it));
                }
            });
            DialogCallbackExtKt.onDismiss(timePicker, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.datetime.TimePickerExtKt$timePicker$3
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
        return timePicker;
    }

    public static final Calendar selectedTime(MaterialDialog selectedTime) {
        Intrinsics.checkParameterIsNotNull(selectedTime, "$this$selectedTime");
        TimePicker timePicker = ViewExtKt.getTimePicker(selectedTime);
        Intrinsics.checkExpressionValueIsNotNull(timePicker, "getTimePicker()");
        return DateTimeExtKt.toCalendar(timePicker);
    }
}
