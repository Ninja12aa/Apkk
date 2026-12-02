package com.easytrip.user.cases.rechargeCard;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.datasource.rechargeCard.RechargeCardIntentDatasource;
import com.easytrip.user.core.models.RechargeCardResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: RechargeCardIntentViewModel.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0019\u001a\u00020\u000fJ\u0006\u0010\u001a\u001a\u00020\u000fJ\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u0013\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u000e\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u000fJ\u000e\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u000fJ\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u000fR \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/easytrip/user/cases/rechargeCard/RechargeCardIntentViewModel;", "Landroidx/lifecycle/ViewModel;", "rechargeCardIntentDatasource", "Lcom/easytrip/user/core/datasource/rechargeCard/RechargeCardIntentDatasource;", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "(Lcom/easytrip/user/core/datasource/rechargeCard/RechargeCardIntentDatasource;Lcom/easytrip/user/core/data/ReviewAppManager;)V", "_rechargeCard", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/RechargeCardResponse;", "_rechargeCardForm", "Lcom/easytrip/user/cases/rechargeCard/RechargeCardFormState;", BaseSheetViewModel.SAVE_AMOUNT, "", "cardId", "cvc", "extraCharge", "rechargeCard", "Landroidx/lifecycle/LiveData;", "getRechargeCard", "()Landroidx/lifecycle/LiveData;", "rechargeCardForm", "getRechargeCardForm", "getAmount", "getCardId", "getCvc", "isAmountValid", "", "", "rechargeCardDataChanged", "setAmount", "value", "setCardId", "setCvc", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RechargeCardIntentViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<RechargeCardResponse>>> _rechargeCard;
    private final MutableLiveData<RechargeCardFormState> _rechargeCardForm;
    private String amount;
    private String cardId;
    private String cvc;
    private String extraCharge;
    private final LiveData<Event<Resource<RechargeCardResponse>>> rechargeCard;
    private final LiveData<RechargeCardFormState> rechargeCardForm;
    private final RechargeCardIntentDatasource rechargeCardIntentDatasource;
    private final ReviewAppManager reviewAppManager;

    public RechargeCardIntentViewModel(RechargeCardIntentDatasource rechargeCardIntentDatasource, ReviewAppManager reviewAppManager) {
        Intrinsics.checkNotNullParameter(rechargeCardIntentDatasource, "rechargeCardIntentDatasource");
        Intrinsics.checkNotNullParameter(reviewAppManager, "reviewAppManager");
        this.rechargeCardIntentDatasource = rechargeCardIntentDatasource;
        this.reviewAppManager = reviewAppManager;
        this.cardId = "";
        this.amount = "";
        this.extraCharge = "1";
        MutableLiveData<RechargeCardFormState> mutableLiveData = new MutableLiveData<>();
        this._rechargeCardForm = mutableLiveData;
        this.rechargeCardForm = mutableLiveData;
        MutableLiveData<Event<Resource<RechargeCardResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._rechargeCard = mutableLiveData2;
        this.rechargeCard = mutableLiveData2;
        mutableLiveData.setValue(new RechargeCardFormState(null, false, 1, null));
    }

    public final LiveData<RechargeCardFormState> getRechargeCardForm() {
        return this.rechargeCardForm;
    }

    public final LiveData<Event<Resource<RechargeCardResponse>>> getRechargeCard() {
        return this.rechargeCard;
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
        rechargeCardDataChanged();
    }

    public final String getCvc() {
        return this.cvc;
    }

    public final void setCvc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.cvc, value)) {
            return;
        }
        if (value.length() == 0) {
            this.cvc = null;
        } else {
            this.cvc = value;
        }
        rechargeCardDataChanged();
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

    public final void rechargeCard() {
        this._rechargeCard.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RechargeCardIntentViewModel$rechargeCard$1(this, null), 3, null);
    }

    private final void rechargeCardDataChanged() {
        if (!isAmountValid()) {
            this._rechargeCardForm.setValue(new RechargeCardFormState(Integer.valueOf(R.string.error_input), false, 2, null));
        } else {
            this._rechargeCardForm.setValue(new RechargeCardFormState(null, true, 1, null));
        }
    }

    private final boolean isAmountValid() {
        try {
            return Integer.parseInt(this.amount) > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
