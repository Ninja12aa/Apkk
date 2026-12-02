package com.easytrip.user.cases.paypalRecharges;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.paypalRecharge.CloseBillingAgreementDatasource;
import com.easytrip.user.core.models.paypalRecharges.CloseBillingAgreementResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CloseBillingAgreementViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000eR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/cases/paypalRecharges/CloseBillingAgreementViewModel;", "Landroidx/lifecycle/ViewModel;", "closeBillingAgreementDatasource", "Lcom/easytrip/user/core/datasource/paypalRecharge/CloseBillingAgreementDatasource;", "(Lcom/easytrip/user/core/datasource/paypalRecharge/CloseBillingAgreementDatasource;)V", "_closeBillingAgreement", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/paypalRecharges/CloseBillingAgreementResponse;", "closeBillingAgreement", "Landroidx/lifecycle/LiveData;", "getCloseBillingAgreement", "()Landroidx/lifecycle/LiveData;", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CloseBillingAgreementViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<CloseBillingAgreementResponse>>> _closeBillingAgreement;
    private final LiveData<Event<Resource<CloseBillingAgreementResponse>>> closeBillingAgreement;
    private final CloseBillingAgreementDatasource closeBillingAgreementDatasource;

    public CloseBillingAgreementViewModel(CloseBillingAgreementDatasource closeBillingAgreementDatasource) {
        Intrinsics.checkNotNullParameter(closeBillingAgreementDatasource, "closeBillingAgreementDatasource");
        this.closeBillingAgreementDatasource = closeBillingAgreementDatasource;
        MutableLiveData<Event<Resource<CloseBillingAgreementResponse>>> mutableLiveData = new MutableLiveData<>();
        this._closeBillingAgreement = mutableLiveData;
        this.closeBillingAgreement = mutableLiveData;
    }

    public final LiveData<Event<Resource<CloseBillingAgreementResponse>>> getCloseBillingAgreement() {
        return this.closeBillingAgreement;
    }

    public final void closeBillingAgreement() {
        this._closeBillingAgreement.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CloseBillingAgreementViewModel$closeBillingAgreement$1(this, null), 3, null);
    }
}
