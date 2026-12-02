package com.easytrip.user.cases.speiRecharges;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.datasource.speiRecharge.SpeiRechargeDatasource;
import com.easytrip.user.core.models.speiRecharges.SpeiRechargeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.appevents.AppEventsConstants;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: SpeiRechargeViewModel.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0019\u001a\u00020\u000fJ\u0006\u0010\u001a\u001a\u00020\u0012J\b\u0010\u001b\u001a\u00020\u0012H\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fJ\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u001dJ\b\u0010 \u001a\u00020\u001dH\u0002J\f\u0010!\u001a\u00020\u000f*\u00020\u000fH\u0002R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006\""}, d2 = {"Lcom/easytrip/user/cases/speiRecharges/SpeiRechargeViewModel;", "Landroidx/lifecycle/ViewModel;", "speiRechargeDatasource", "Lcom/easytrip/user/core/datasource/speiRecharge/SpeiRechargeDatasource;", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "(Lcom/easytrip/user/core/datasource/speiRecharge/SpeiRechargeDatasource;Lcom/easytrip/user/core/data/ReviewAppManager;)V", "_speiRecharge", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/speiRecharges/SpeiRechargeResponse;", "_speiRechargeForm", "Lcom/easytrip/user/cases/speiRecharges/SpeiRechargeFormState;", BaseSheetViewModel.SAVE_AMOUNT, "", "extraCharge", "reqCancelPreviousBK", "", "speiRecharge", "Landroidx/lifecycle/LiveData;", "getSpeiRecharge", "()Landroidx/lifecycle/LiveData;", "speiRechargeForm", "getSpeiRechargeForm", "getAmount", "getReqCancelPreviousBK", "isAmountValid", "setAmount", "", "value", "setReqCancelPreviousBK", "speiRechargeDataChanged", "convertToDoubleSpeiRecharge", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SpeiRechargeViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<SpeiRechargeResponse>>> _speiRecharge;
    private final MutableLiveData<SpeiRechargeFormState> _speiRechargeForm;
    private String amount;
    private String extraCharge;
    private boolean reqCancelPreviousBK;
    private final ReviewAppManager reviewAppManager;
    private final LiveData<Event<Resource<SpeiRechargeResponse>>> speiRecharge;
    private final SpeiRechargeDatasource speiRechargeDatasource;
    private final LiveData<SpeiRechargeFormState> speiRechargeForm;

    public SpeiRechargeViewModel(SpeiRechargeDatasource speiRechargeDatasource, ReviewAppManager reviewAppManager) {
        Intrinsics.checkNotNullParameter(speiRechargeDatasource, "speiRechargeDatasource");
        Intrinsics.checkNotNullParameter(reviewAppManager, "reviewAppManager");
        this.speiRechargeDatasource = speiRechargeDatasource;
        this.reviewAppManager = reviewAppManager;
        this.amount = "";
        this.extraCharge = "1";
        MutableLiveData<SpeiRechargeFormState> mutableLiveData = new MutableLiveData<>();
        this._speiRechargeForm = mutableLiveData;
        this.speiRechargeForm = mutableLiveData;
        MutableLiveData<Event<Resource<SpeiRechargeResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._speiRecharge = mutableLiveData2;
        this.speiRecharge = mutableLiveData2;
        mutableLiveData.setValue(new SpeiRechargeFormState(null, false, 1, null));
    }

    public final LiveData<SpeiRechargeFormState> getSpeiRechargeForm() {
        return this.speiRechargeForm;
    }

    public final LiveData<Event<Resource<SpeiRechargeResponse>>> getSpeiRecharge() {
        return this.speiRecharge;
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
        speiRechargeDataChanged();
    }

    public final boolean getReqCancelPreviousBK() {
        return this.reqCancelPreviousBK;
    }

    public final void setReqCancelPreviousBK(boolean value) {
        if (this.reqCancelPreviousBK != value) {
            this.reqCancelPreviousBK = value;
        }
    }

    public final void speiRecharge() {
        this._speiRecharge.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SpeiRechargeViewModel$speiRecharge$1(this, null), 3, null);
    }

    private final void speiRechargeDataChanged() {
        if (!isAmountValid()) {
            this._speiRechargeForm.setValue(new SpeiRechargeFormState(Integer.valueOf(R.string.error_input), false, 2, null));
        } else {
            this._speiRechargeForm.setValue(new SpeiRechargeFormState(null, true, 1, null));
        }
    }

    private final boolean isAmountValid() {
        return this.amount.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertToDoubleSpeiRecharge(String str) {
        try {
            return String.valueOf((int) (Double.parseDouble(str) * 100));
        } catch (Exception unused) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
    }
}
