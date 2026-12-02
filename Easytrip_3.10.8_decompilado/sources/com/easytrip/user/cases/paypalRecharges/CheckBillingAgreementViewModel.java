package com.easytrip.user.cases.paypalRecharges;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.paypalRecharge.CheckBillingAgreementDatasource;
import com.easytrip.user.core.models.paypalRecharges.CheckBillingAgreementResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CheckBillingAgreementViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/cases/paypalRecharges/CheckBillingAgreementViewModel;", "Landroidx/lifecycle/ViewModel;", "checkBillingAgreementDatasource", "Lcom/easytrip/user/core/datasource/paypalRecharge/CheckBillingAgreementDatasource;", "(Lcom/easytrip/user/core/datasource/paypalRecharge/CheckBillingAgreementDatasource;)V", "_checkBillingAgreement", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/paypalRecharges/CheckBillingAgreementResponse;", "checkBillingAgreement", "Landroidx/lifecycle/LiveData;", "getCheckBillingAgreement", "()Landroidx/lifecycle/LiveData;", "hasBillingAgreement", "", "", "getHasBillingAgreement", "setHasBillingAgreement", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CheckBillingAgreementViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<CheckBillingAgreementResponse>>> _checkBillingAgreement;
    private final LiveData<Event<Resource<CheckBillingAgreementResponse>>> checkBillingAgreement;
    private final CheckBillingAgreementDatasource checkBillingAgreementDatasource;
    private boolean hasBillingAgreement;

    public CheckBillingAgreementViewModel(CheckBillingAgreementDatasource checkBillingAgreementDatasource) {
        Intrinsics.checkNotNullParameter(checkBillingAgreementDatasource, "checkBillingAgreementDatasource");
        this.checkBillingAgreementDatasource = checkBillingAgreementDatasource;
        MutableLiveData<Event<Resource<CheckBillingAgreementResponse>>> mutableLiveData = new MutableLiveData<>();
        this._checkBillingAgreement = mutableLiveData;
        this.checkBillingAgreement = mutableLiveData;
    }

    public final LiveData<Event<Resource<CheckBillingAgreementResponse>>> getCheckBillingAgreement() {
        return this.checkBillingAgreement;
    }

    public final boolean getHasBillingAgreement() {
        return this.hasBillingAgreement;
    }

    public final void setHasBillingAgreement(boolean value) {
        if (this.hasBillingAgreement != value) {
            this.hasBillingAgreement = value;
        }
    }

    public final void checkBillingAgreement() {
        this._checkBillingAgreement.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CheckBillingAgreementViewModel$checkBillingAgreement$1(this, null), 3, null);
    }
}
