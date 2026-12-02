package com.easytrip.user.ui.fragments.home.myAccount.editAccount;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.DialogFragment;
import com.easytrip.user.R;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DatePickerFragment.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0002\u0013\u0014B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J*\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/editAccount/DatePickerFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/app/DatePickerDialog$OnDateSetListener;", "()V", "callback", "Lcom/easytrip/user/ui/fragments/home/myAccount/editAccount/DatePickerFragment$OnDatePickerListener;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onDateSet", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/widget/DatePicker;", "year", "", "month", "dayOfMonth", "setOnDatePickerListener", "Companion", "OnDatePickerListener", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DatePickerFragment extends DialogFragment implements DatePickerDialog.OnDateSetListener {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DEFAULT_ARG = "DIALOG_DATE_DEFAULT_ARG";
    public static final String DIALOG_TITLE = "DIALOG_DATE_TITLE";
    public static final String REQUEST_KEY = "DIALOG_DATE_REQUEST_KEY";
    private OnDatePickerListener callback;

    /* compiled from: DatePickerFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/editAccount/DatePickerFragment$OnDatePickerListener;", "", "onDateSelected", "", "requestKey", "", "date", "Ljava/util/Date;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public interface OnDatePickerListener {
        void onDateSelected(String requestKey, Date date);
    }

    /* compiled from: DatePickerFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myAccount/editAccount/DatePickerFragment$Companion;", "", "()V", "DEFAULT_ARG", "", "DIALOG_TITLE", "REQUEST_KEY", "newInstance", "Lcom/easytrip/user/ui/fragments/home/myAccount/editAccount/DatePickerFragment;", "requestKey", "title", "date", "Ljava/util/Date;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ DatePickerFragment newInstance$default(Companion companion, String str, String str2, Date date, int i, Object obj) {
            if ((i & 4) != 0) {
                date = null;
            }
            return companion.newInstance(str, str2, date);
        }

        public final DatePickerFragment newInstance(String requestKey, String title, Date date) {
            Intrinsics.checkNotNullParameter(requestKey, "requestKey");
            Intrinsics.checkNotNullParameter(title, "title");
            DatePickerFragment datePickerFragment = new DatePickerFragment();
            Bundle bundle = new Bundle();
            bundle.putLong(DatePickerFragment.DEFAULT_ARG, date != null ? date.getTime() : Calendar.getInstance().getTimeInMillis());
            bundle.putString(DatePickerFragment.REQUEST_KEY, requestKey);
            bundle.putString(DatePickerFragment.DIALOG_TITLE, title);
            datePickerFragment.setArguments(bundle);
            return datePickerFragment;
        }
    }

    public final void setOnDatePickerListener(OnDatePickerListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Bundle requireArguments = requireArguments();
        Intrinsics.checkNotNullExpressionValue(requireArguments, "requireArguments(...)");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(requireArguments.getLong(DEFAULT_ARG));
        Triple triple = new Triple(Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2)), Integer.valueOf(calendar.get(5)));
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireActivity(), R.style.SpinnerDatePickerDialog, this, ((Number) triple.component1()).intValue(), ((Number) triple.component2()).intValue(), ((Number) triple.component3()).intValue());
        datePickerDialog.setTitle(requireArguments.getString(DIALOG_TITLE));
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1923, 0, 1);
        datePickerDialog.getDatePicker().setMinDate(calendar2.getTimeInMillis());
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis() - 1000);
        return datePickerDialog;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        String string;
        OnDatePickerListener onDatePickerListener = this.callback;
        if (onDatePickerListener != null) {
            Bundle arguments = getArguments();
            String str = REQUEST_KEY;
            if (arguments != null && (string = arguments.getString(REQUEST_KEY)) != null) {
                str = string;
            }
            Intrinsics.checkNotNull(str);
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, year);
            calendar.set(2, month);
            calendar.set(5, dayOfMonth);
            Date time = calendar.getTime();
            Intrinsics.checkNotNull(time);
            onDatePickerListener.onDateSelected(str, time);
        }
    }
}
