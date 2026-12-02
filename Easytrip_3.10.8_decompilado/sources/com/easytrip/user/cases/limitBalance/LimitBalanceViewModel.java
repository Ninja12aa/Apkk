package com.easytrip.user.cases.limitBalance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.limitBalance.LimitBalanceDatasource;
import com.easytrip.user.core.models.limitBalance.LimitBalanceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.appevents.AppEventsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: LimitBalanceViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0016\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\u0013J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u000e\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0013J\u000e\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0013J\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0013J\f\u0010$\u001a\u00020\u0013*\u00020\u0013H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/easytrip/user/cases/limitBalance/LimitBalanceViewModel;", "Landroidx/lifecycle/ViewModel;", "limitBalanceDatsource", "Lcom/easytrip/user/core/datasource/limitBalance/LimitBalanceDatasource;", "(Lcom/easytrip/user/core/datasource/limitBalance/LimitBalanceDatasource;)V", "_limitBalanceForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/limitBalance/LimitBalanceFormState;", "_limitBalanceResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/limitBalance/LimitBalanceResponse;", "limitBalanceForm", "Landroidx/lifecycle/LiveData;", "getLimitBalanceForm", "()Landroidx/lifecycle/LiveData;", "limitBalanceResource", "getLimitBalanceResource", "maxSpending", "", "spendingPeriod", "tagID", "getMaxSpending", "getSpendingPeriod", "getTagID", "isMaxSpendingValid", "", "isMaxSpendingValidFormat", "isSpendingPeriodValid", "limitBalance", "", "limitBalanceDataChanged", "setMaxSpending", "value", "setSpendingPeriod", "setTagID", "convertToIntLimitBalance", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LimitBalanceViewModel extends ViewModel {
    private final MutableLiveData<LimitBalanceFormState> _limitBalanceForm;
    private final MutableLiveData<Event<Resource<LimitBalanceResponse>>> _limitBalanceResource;
    private final LimitBalanceDatasource limitBalanceDatsource;
    private final LiveData<LimitBalanceFormState> limitBalanceForm;
    private final LiveData<Event<Resource<LimitBalanceResponse>>> limitBalanceResource;
    private String maxSpending;
    private String spendingPeriod;
    private String tagID;

    public LimitBalanceViewModel(LimitBalanceDatasource limitBalanceDatsource) {
        Intrinsics.checkNotNullParameter(limitBalanceDatsource, "limitBalanceDatsource");
        this.limitBalanceDatsource = limitBalanceDatsource;
        this.tagID = "";
        this.maxSpending = "";
        this.spendingPeriod = "";
        MutableLiveData<LimitBalanceFormState> mutableLiveData = new MutableLiveData<>();
        this._limitBalanceForm = mutableLiveData;
        this.limitBalanceForm = mutableLiveData;
        MutableLiveData<Event<Resource<LimitBalanceResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._limitBalanceResource = mutableLiveData2;
        this.limitBalanceResource = mutableLiveData2;
        mutableLiveData.setValue(new LimitBalanceFormState(null, null, false, 3, null));
    }

    public final LiveData<LimitBalanceFormState> getLimitBalanceForm() {
        return this.limitBalanceForm;
    }

    public final LiveData<Event<Resource<LimitBalanceResponse>>> getLimitBalanceResource() {
        return this.limitBalanceResource;
    }

    public final String getTagID() {
        return this.tagID;
    }

    public final void setTagID(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.tagID, value)) {
            return;
        }
        this.tagID = value;
    }

    public final String getMaxSpending() {
        return this.maxSpending;
    }

    public final void setMaxSpending(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.maxSpending, value)) {
            return;
        }
        this.maxSpending = value;
        limitBalanceDataChanged();
    }

    public final String getSpendingPeriod() {
        return this.spendingPeriod;
    }

    public final void setSpendingPeriod(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.spendingPeriod, value)) {
            return;
        }
        this.spendingPeriod = StringsKt.trim((CharSequence) value).toString();
        limitBalanceDataChanged();
    }

    public final void limitBalance() {
        this._limitBalanceResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        if (isMaxSpendingValidFormat()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LimitBalanceViewModel$limitBalance$1(this, null), 3, null);
        } else {
            this._limitBalanceResource.setValue(new Event<>(Resource.Companion.error$default(Resource.INSTANCE, "Introducir un consumo máximo válido", null, null, 0, 14, null), null, 2, null));
        }
    }

    private final void limitBalanceDataChanged() {
        if (!isMaxSpendingValid()) {
            this._limitBalanceForm.setValue(new LimitBalanceFormState(Integer.valueOf(R.string.error_input_max_spending), null, false, 6, null));
        } else if (!isSpendingPeriodValid()) {
            this._limitBalanceForm.setValue(new LimitBalanceFormState(null, Integer.valueOf(R.string.error_input_spending_period), false, 5, null));
        } else {
            this._limitBalanceForm.setValue(new LimitBalanceFormState(null, null, true, 3, null));
        }
    }

    private final boolean isMaxSpendingValid() {
        return this.maxSpending.length() > 0;
    }

    private final boolean isSpendingPeriodValid() {
        return this.spendingPeriod.length() > 0;
    }

    private final boolean isMaxSpendingValidFormat() {
        try {
            Double.parseDouble(this.maxSpending);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertToIntLimitBalance(String str) {
        try {
            return String.valueOf((int) (Double.parseDouble(str) * 100));
        } catch (Exception unused) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
    }
}
