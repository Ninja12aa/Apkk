package com.easytrip.user.cases.oxxoRecharges;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.oxxoRecharge.OxxoRechargeDatasource;
import com.easytrip.user.core.models.oxxoRecharges.OxxoRechargeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.appevents.AppEventsConstants;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: OxxoRechargeViewModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\rJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u000e\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\rJ\f\u0010\u001b\u001a\u00020\r*\u00020\rH\u0002R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/easytrip/user/cases/oxxoRecharges/OxxoRechargeViewModel;", "Landroidx/lifecycle/ViewModel;", "oxxoRechargeDatasource", "Lcom/easytrip/user/core/datasource/oxxoRecharge/OxxoRechargeDatasource;", "(Lcom/easytrip/user/core/datasource/oxxoRecharge/OxxoRechargeDatasource;)V", "_oxxoRecharge", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/oxxoRecharges/OxxoRechargeResponse;", "_oxxoRechargeForm", "Lcom/easytrip/user/cases/oxxoRecharges/OxxoRechargeFormState;", BaseSheetViewModel.SAVE_AMOUNT, "", "oxxoRecharge", "Landroidx/lifecycle/LiveData;", "getOxxoRecharge", "()Landroidx/lifecycle/LiveData;", "oxxoRechargeForm", "getOxxoRechargeForm", "getAmount", "isAmountValid", "", "", "oxxoRechargeDataChanged", "setAmount", "value", "convertToDoubleOxxoRecharge", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OxxoRechargeViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<OxxoRechargeResponse>>> _oxxoRecharge;
    private final MutableLiveData<OxxoRechargeFormState> _oxxoRechargeForm;
    private String amount;
    private final LiveData<Event<Resource<OxxoRechargeResponse>>> oxxoRecharge;
    private final OxxoRechargeDatasource oxxoRechargeDatasource;
    private final LiveData<OxxoRechargeFormState> oxxoRechargeForm;

    public OxxoRechargeViewModel(OxxoRechargeDatasource oxxoRechargeDatasource) {
        Intrinsics.checkNotNullParameter(oxxoRechargeDatasource, "oxxoRechargeDatasource");
        this.oxxoRechargeDatasource = oxxoRechargeDatasource;
        this.amount = "";
        MutableLiveData<OxxoRechargeFormState> mutableLiveData = new MutableLiveData<>();
        this._oxxoRechargeForm = mutableLiveData;
        this.oxxoRechargeForm = mutableLiveData;
        MutableLiveData<Event<Resource<OxxoRechargeResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._oxxoRecharge = mutableLiveData2;
        this.oxxoRecharge = mutableLiveData2;
        mutableLiveData.setValue(new OxxoRechargeFormState(null, false, 1, null));
    }

    public final LiveData<OxxoRechargeFormState> getOxxoRechargeForm() {
        return this.oxxoRechargeForm;
    }

    public final LiveData<Event<Resource<OxxoRechargeResponse>>> getOxxoRecharge() {
        return this.oxxoRecharge;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final void setAmount(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.amount, value)) {
            return;
        }
        this.amount = value;
        oxxoRechargeDataChanged();
    }

    public final void oxxoRecharge() {
        this._oxxoRecharge.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new OxxoRechargeViewModel$oxxoRecharge$1(this, null), 3, null);
    }

    private final void oxxoRechargeDataChanged() {
        if (!isAmountValid()) {
            this._oxxoRechargeForm.setValue(new OxxoRechargeFormState(Integer.valueOf(R.string.error_input), false, 2, null));
        } else {
            this._oxxoRechargeForm.setValue(new OxxoRechargeFormState(null, true, 1, null));
        }
    }

    private final boolean isAmountValid() {
        return this.amount.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertToDoubleOxxoRecharge(String str) {
        try {
            return String.valueOf((int) (Double.parseDouble(str) * 100));
        } catch (Exception unused) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
    }
}
