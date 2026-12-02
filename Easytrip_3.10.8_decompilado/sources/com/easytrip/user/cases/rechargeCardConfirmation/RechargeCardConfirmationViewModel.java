package com.easytrip.user.cases.rechargeCardConfirmation;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.rechargeCardConfirmation.RechargeCardConfirmationDatasource;
import com.easytrip.user.core.models.RechargeCardConfirmationResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: RechargeCardConfirmationViewModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000bR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/cases/rechargeCardConfirmation/RechargeCardConfirmationViewModel;", "Landroidx/lifecycle/ViewModel;", "rechargeCardConfirmationDatasource", "Lcom/easytrip/user/core/datasource/rechargeCardConfirmation/RechargeCardConfirmationDatasource;", "(Lcom/easytrip/user/core/datasource/rechargeCardConfirmation/RechargeCardConfirmationDatasource;)V", "_rechargeCardConfirmation", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/RechargeCardConfirmationResponse;", BaseSheetViewModel.SAVE_AMOUNT, "", "cardId", "extraCharge", "paymentIntentId", "paymentIntentStatus", "rechargeCardConfirmation", "Landroidx/lifecycle/LiveData;", "getRechargeCardConfirmation", "()Landroidx/lifecycle/LiveData;", "getAmount", "getCardId", "getPaymentIntentId", "getPaymentIntentStatus", "", "setAmount", "value", "setCardId", "setPaymentIntentId", "setPaymentIntentStatus", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RechargeCardConfirmationViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<RechargeCardConfirmationResponse>>> _rechargeCardConfirmation;
    private String amount;
    private String cardId;
    private String extraCharge;
    private String paymentIntentId;
    private String paymentIntentStatus;
    private final LiveData<Event<Resource<RechargeCardConfirmationResponse>>> rechargeCardConfirmation;
    private final RechargeCardConfirmationDatasource rechargeCardConfirmationDatasource;

    public RechargeCardConfirmationViewModel(RechargeCardConfirmationDatasource rechargeCardConfirmationDatasource) {
        Intrinsics.checkNotNullParameter(rechargeCardConfirmationDatasource, "rechargeCardConfirmationDatasource");
        this.rechargeCardConfirmationDatasource = rechargeCardConfirmationDatasource;
        this.cardId = "";
        this.amount = "";
        this.extraCharge = "1";
        this.paymentIntentId = "";
        this.paymentIntentStatus = "";
        MutableLiveData<Event<Resource<RechargeCardConfirmationResponse>>> mutableLiveData = new MutableLiveData<>();
        this._rechargeCardConfirmation = mutableLiveData;
        this.rechargeCardConfirmation = mutableLiveData;
    }

    public final LiveData<Event<Resource<RechargeCardConfirmationResponse>>> getRechargeCardConfirmation() {
        return this.rechargeCardConfirmation;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final void setCardId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.cardId, value)) {
            return;
        }
        this.cardId = StringsKt.trim((CharSequence) value).toString();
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
    }

    public final String getPaymentIntentId() {
        return this.paymentIntentId;
    }

    public final void setPaymentIntentId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.paymentIntentId, value)) {
            return;
        }
        this.paymentIntentId = value;
    }

    public final String getPaymentIntentStatus() {
        return this.paymentIntentStatus;
    }

    public final void setPaymentIntentStatus(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.paymentIntentStatus, value)) {
            return;
        }
        this.paymentIntentStatus = value;
    }

    public final void rechargeCardConfirmation() {
        this._rechargeCardConfirmation.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RechargeCardConfirmationViewModel$rechargeCardConfirmation$1(this, null), 3, null);
    }
}
