package com.easytrip.user.cases.automaticRecharge;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.automaticRecharge.AutomaticRechargesDatasource;
import com.easytrip.user.core.models.automaticRecharge.AutomaticRechargeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.appevents.AppEventsConstants;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: AutomaticRechargeViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u0006\u0010\u001d\u001a\u00020\rJ\u0006\u0010\u001e\u001a\u00020\rJ\b\u0010\u001f\u001a\u0004\u0018\u00010\rJ\b\u0010 \u001a\u0004\u0018\u00010\rJ\b\u0010!\u001a\u0004\u0018\u00010\rJ\u0006\u0010\"\u001a\u00020\rJ\b\u0010#\u001a\u0004\u0018\u00010\rJ\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0002J\b\u0010+\u001a\u00020%H\u0002J\b\u0010,\u001a\u00020\u001bH\u0002J\u000e\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\rJ\u000e\u0010/\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\rJ\u000e\u00100\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\rJ\u0010\u00101\u001a\u00020\u001b2\b\u0010.\u001a\u0004\u0018\u00010\rJ\u000e\u00102\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\rJ\u000e\u00103\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\rJ\u0010\u00104\u001a\u00020\u001b2\b\u0010.\u001a\u0004\u0018\u00010\rJ\u0010\u00105\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\rH\u0002J\f\u00106\u001a\u00020\r*\u00020\rH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeViewModel;", "Landroidx/lifecycle/ViewModel;", "automaticRechargesDatasource", "Lcom/easytrip/user/core/datasource/automaticRecharge/AutomaticRechargesDatasource;", "(Lcom/easytrip/user/core/datasource/automaticRecharge/AutomaticRechargesDatasource;)V", "_automaticRechargeForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/automaticRecharge/AutomaticRechargeFormState;", "_automaticRechargeResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/automaticRecharge/AutomaticRechargeResponse;", BaseSheetViewModel.SAVE_AMOUNT, "", "automaticRechargeForm", "Landroidx/lifecycle/LiveData;", "getAutomaticRechargeForm", "()Landroidx/lifecycle/LiveData;", "automaticRechargeResource", "getAutomaticRechargeResource", "cardID", "minBalance", "monthDay", TypedValues.CycleType.S_WAVE_PERIOD, "type", "weekDay", "automaticRecharge", "", "automaticRechargeDataChanged", "getAmount", "getCardID", "getMinBalance", "getMonthDay", "getPeriod", "getType", "getWeekDay", "isAmountValid", "", "isCardIDValid", "isMinBalanceValid", "isMonthDayValid", "isPeriodValid", "isTypeValid", "isWeekDayValid", "rechargeTypeDataChanged", "setAmount", "value", "setCardID", "setMinBalance", "setMonthDay", "setPeriod", "setType", "setWeekDay", "convertNullableStringToDoubleAutomaticRecharge", "convertToDoubleAutomaticRecharge", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AutomaticRechargeViewModel extends ViewModel {
    private final MutableLiveData<AutomaticRechargeFormState> _automaticRechargeForm;
    private final MutableLiveData<Event<Resource<AutomaticRechargeResponse>>> _automaticRechargeResource;
    private String amount;
    private final LiveData<AutomaticRechargeFormState> automaticRechargeForm;
    private final LiveData<Event<Resource<AutomaticRechargeResponse>>> automaticRechargeResource;
    private final AutomaticRechargesDatasource automaticRechargesDatasource;
    private String cardID;
    private String minBalance;
    private String monthDay;
    private String period;
    private String type;
    private String weekDay;

    private final void automaticRechargeDataChanged() {
    }

    public AutomaticRechargeViewModel(AutomaticRechargesDatasource automaticRechargesDatasource) {
        Intrinsics.checkNotNullParameter(automaticRechargesDatasource, "automaticRechargesDatasource");
        this.automaticRechargesDatasource = automaticRechargesDatasource;
        this.type = "";
        this.cardID = "";
        this.amount = "";
        MutableLiveData<AutomaticRechargeFormState> mutableLiveData = new MutableLiveData<>();
        this._automaticRechargeForm = mutableLiveData;
        this.automaticRechargeForm = mutableLiveData;
        MutableLiveData<Event<Resource<AutomaticRechargeResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._automaticRechargeResource = mutableLiveData2;
        this.automaticRechargeResource = mutableLiveData2;
        mutableLiveData.setValue(new AutomaticRechargeFormState(null, null, null, null, null, null, null, false, 127, null));
    }

    public final LiveData<AutomaticRechargeFormState> getAutomaticRechargeForm() {
        return this.automaticRechargeForm;
    }

    public final LiveData<Event<Resource<AutomaticRechargeResponse>>> getAutomaticRechargeResource() {
        return this.automaticRechargeResource;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.type, value)) {
            return;
        }
        this.type = value;
        rechargeTypeDataChanged();
    }

    public final String getPeriod() {
        return this.period;
    }

    public final void setPeriod(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.period, value)) {
            return;
        }
        this.period = StringsKt.trim((CharSequence) value).toString();
        automaticRechargeDataChanged();
    }

    public final String getWeekDay() {
        return this.weekDay;
    }

    public final void setWeekDay(String value) {
        if (Intrinsics.areEqual(this.weekDay, value)) {
            return;
        }
        this.weekDay = value;
        automaticRechargeDataChanged();
    }

    public final String getMonthDay() {
        return this.monthDay;
    }

    public final void setMonthDay(String value) {
        if (Intrinsics.areEqual(this.monthDay, value)) {
            return;
        }
        this.monthDay = value;
        automaticRechargeDataChanged();
    }

    public final String getMinBalance() {
        return this.minBalance;
    }

    public final void setMinBalance(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.minBalance, value)) {
            return;
        }
        this.minBalance = StringsKt.trim((CharSequence) value).toString();
        automaticRechargeDataChanged();
    }

    public final String getCardID() {
        return this.cardID;
    }

    public final void setCardID(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.cardID, value)) {
            return;
        }
        this.cardID = StringsKt.trim((CharSequence) value).toString();
        automaticRechargeDataChanged();
    }

    public final String getAmount() {
        return this.amount;
    }

    public final void setAmount(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.amount, value)) {
            return;
        }
        this.amount = StringsKt.trim((CharSequence) value).toString();
        automaticRechargeDataChanged();
    }

    public final void automaticRecharge() {
        this._automaticRechargeResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AutomaticRechargeViewModel$automaticRecharge$1(this, null), 3, null);
    }

    private final void rechargeTypeDataChanged() {
        if (!isTypeValid()) {
            this._automaticRechargeForm.setValue(new AutomaticRechargeFormState(Integer.valueOf(R.string.error_input_type), null, null, null, null, null, null, false, 254, null));
        } else {
            this._automaticRechargeForm.setValue(new AutomaticRechargeFormState(null, null, null, null, null, null, null, true, 127, null));
        }
    }

    private final boolean isTypeValid() {
        return this.type.length() > 0;
    }

    private final boolean isPeriodValid() {
        String str = this.period;
        return str == null || str.length() == 0;
    }

    private final boolean isWeekDayValid() {
        String str = this.weekDay;
        return str == null || str.length() == 0;
    }

    private final boolean isMonthDayValid() {
        String str = this.monthDay;
        return str == null || str.length() == 0;
    }

    private final boolean isMinBalanceValid() {
        String str = this.minBalance;
        return str == null || str.length() == 0;
    }

    private final boolean isCardIDValid() {
        return this.cardID.length() > 0;
    }

    private final boolean isAmountValid() {
        return this.amount.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertNullableStringToDoubleAutomaticRecharge(String str) {
        try {
            String str2 = str;
            if (str2 != null && str2.length() != 0) {
                return String.valueOf((int) (Double.parseDouble(str) * 100));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertToDoubleAutomaticRecharge(String str) {
        try {
            return String.valueOf((int) (Double.parseDouble(str) * 100));
        } catch (Exception unused) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
    }
}
