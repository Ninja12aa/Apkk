package com.easytrip.user.cases.recharges;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.recharges.GetPointsOfSaleDatasource;
import com.easytrip.user.core.models.recharges.PointsOfRechargeObject;
import com.easytrip.user.core.models.recharges.PointsOfSaleResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: GetPointsOfSaleViewModel.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/cases/recharges/GetPointsOfSaleViewModel;", "Landroidx/lifecycle/ViewModel;", "getPointsOfSaleDatasource", "Lcom/easytrip/user/core/datasource/recharges/GetPointsOfSaleDatasource;", "(Lcom/easytrip/user/core/datasource/recharges/GetPointsOfSaleDatasource;)V", "_getPointsOfSaleResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/recharges/PointsOfSaleResponse;", "getPointsOfSaleResource", "Landroidx/lifecycle/LiveData;", "getGetPointsOfSaleResource", "()Landroidx/lifecycle/LiveData;", "pointsOfRechargeMap", "", "", "Lcom/easytrip/user/core/models/recharges/PointsOfRechargeObject;", "gePointsOfSale", "", "getPointsOfRechargeMap", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GetPointsOfSaleViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<PointsOfSaleResponse>>> _getPointsOfSaleResource;
    private final GetPointsOfSaleDatasource getPointsOfSaleDatasource;
    private final LiveData<Event<Resource<PointsOfSaleResponse>>> getPointsOfSaleResource;
    private Map<String, PointsOfRechargeObject> pointsOfRechargeMap;

    public GetPointsOfSaleViewModel(GetPointsOfSaleDatasource getPointsOfSaleDatasource) {
        Intrinsics.checkNotNullParameter(getPointsOfSaleDatasource, "getPointsOfSaleDatasource");
        this.getPointsOfSaleDatasource = getPointsOfSaleDatasource;
        MutableLiveData<Event<Resource<PointsOfSaleResponse>>> mutableLiveData = new MutableLiveData<>();
        this._getPointsOfSaleResource = mutableLiveData;
        this.getPointsOfSaleResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<PointsOfSaleResponse>>> getGetPointsOfSaleResource() {
        return this.getPointsOfSaleResource;
    }

    public final Map<String, PointsOfRechargeObject> getPointsOfRechargeMap() {
        Map<String, PointsOfRechargeObject> map = this.pointsOfRechargeMap;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pointsOfRechargeMap");
        return null;
    }

    public final void gePointsOfSale() {
        this._getPointsOfSaleResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GetPointsOfSaleViewModel$gePointsOfSale$1(this, null), 3, null);
    }
}
