package com.easytrip.user.cases.paypalRecharges;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.datasource.paypalRecharge.PaypalRechargeDatasource;
import com.easytrip.user.core.models.paypalRecharges.PaypalRechargeResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.appevents.AppEventsConstants;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: PaypalRechargeViewModel.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0019\u001a\u00020\u000fJ\u0006\u0010\u001a\u001a\u00020\u000fJ\b\u0010\u001b\u001a\u00020\u0011H\u0002J\u0006\u0010\u0013\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u000fJ\f\u0010!\u001a\u00020\u000f*\u00020\u000fH\u0002R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/easytrip/user/cases/paypalRecharges/PaypalRechargeViewModel;", "Landroidx/lifecycle/ViewModel;", "paypalRechargeDatasource", "Lcom/easytrip/user/core/datasource/paypalRecharge/PaypalRechargeDatasource;", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "(Lcom/easytrip/user/core/datasource/paypalRecharge/PaypalRechargeDatasource;Lcom/easytrip/user/core/data/ReviewAppManager;)V", "_paypalRecharge", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/paypalRecharges/PaypalRechargeResponse;", "_paypalRechargeForm", "Lcom/easytrip/user/cases/paypalRecharges/PaypalRechargeFormState;", BaseSheetViewModel.SAVE_AMOUNT, "", "extraCharge", "", "paypalClientMetadataId", "paypalRecharge", "Landroidx/lifecycle/LiveData;", "getPaypalRecharge", "()Landroidx/lifecycle/LiveData;", "paypalRechargeForm", "getPaypalRechargeForm", "getAmount", "getPaypalClientMetadataId", "isAmountValid", "", "paypalRechargeDataChanged", "setAmount", "value", "setPaypalClientMetadataId", "convertToDoubleSpeiRecharge", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaypalRechargeViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<PaypalRechargeResponse>>> _paypalRecharge;
    private final MutableLiveData<PaypalRechargeFormState> _paypalRechargeForm;
    private String amount;
    private boolean extraCharge;
    private String paypalClientMetadataId;
    private final LiveData<Event<Resource<PaypalRechargeResponse>>> paypalRecharge;
    private final PaypalRechargeDatasource paypalRechargeDatasource;
    private final LiveData<PaypalRechargeFormState> paypalRechargeForm;
    private final ReviewAppManager reviewAppManager;

    public PaypalRechargeViewModel(PaypalRechargeDatasource paypalRechargeDatasource, ReviewAppManager reviewAppManager) {
        Intrinsics.checkNotNullParameter(paypalRechargeDatasource, "paypalRechargeDatasource");
        Intrinsics.checkNotNullParameter(reviewAppManager, "reviewAppManager");
        this.paypalRechargeDatasource = paypalRechargeDatasource;
        this.reviewAppManager = reviewAppManager;
        this.amount = "";
        this.extraCharge = true;
        this.paypalClientMetadataId = "";
        MutableLiveData<PaypalRechargeFormState> mutableLiveData = new MutableLiveData<>();
        this._paypalRechargeForm = mutableLiveData;
        this.paypalRechargeForm = mutableLiveData;
        MutableLiveData<Event<Resource<PaypalRechargeResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._paypalRecharge = mutableLiveData2;
        this.paypalRecharge = mutableLiveData2;
        mutableLiveData.setValue(new PaypalRechargeFormState(null, false, 1, null));
    }

    public final LiveData<PaypalRechargeFormState> getPaypalRechargeForm() {
        return this.paypalRechargeForm;
    }

    public final LiveData<Event<Resource<PaypalRechargeResponse>>> getPaypalRecharge() {
        return this.paypalRecharge;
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
        paypalRechargeDataChanged();
    }

    public final String getPaypalClientMetadataId() {
        return this.paypalClientMetadataId;
    }

    public final void setPaypalClientMetadataId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.paypalClientMetadataId, value)) {
            return;
        }
        this.paypalClientMetadataId = value;
    }

    public final void paypalRecharge() {
        this._paypalRecharge.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PaypalRechargeViewModel$paypalRecharge$1(this, null), 3, null);
    }

    private final void paypalRechargeDataChanged() {
        if (!isAmountValid()) {
            this._paypalRechargeForm.setValue(new PaypalRechargeFormState(Integer.valueOf(R.string.error_input), false, 2, null));
        } else {
            this._paypalRechargeForm.setValue(new PaypalRechargeFormState(null, true, 1, null));
        }
    }

    private final boolean isAmountValid() {
        return this.amount.length() > 0;
    }

    private final String convertToDoubleSpeiRecharge(String str) {
        try {
            return String.valueOf((int) (Double.parseDouble(str) * 100));
        } catch (Exception unused) {
            return AppEventsConstants.EVENT_PARAM_VALUE_NO;
        }
    }
}
