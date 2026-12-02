package com.easytrip.user.cases.myroute.calculateroute;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.datasource.myroute.calculateroute.CalculateRouteDatasource;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CalculateRouteViewModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0011R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteViewModel;", "Landroidx/lifecycle/ViewModel;", "calculateRouteDatasource", "Lcom/easytrip/user/core/datasource/myroute/calculateroute/CalculateRouteDatasource;", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "(Lcom/easytrip/user/core/datasource/myroute/calculateroute/CalculateRouteDatasource;Lcom/easytrip/user/core/data/ReviewAppManager;)V", "_calculateRouteResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteResponse;", "calculateRouteResource", "Landroidx/lifecycle/LiveData;", "getCalculateRouteResource", "()Landroidx/lifecycle/LiveData;", "uuid", "", "getCalculateRoute", "", "getUuid", "setUuid", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CalculateRouteViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<CalculateRouteResponse>>> _calculateRouteResource;
    private final CalculateRouteDatasource calculateRouteDatasource;
    private final LiveData<Event<Resource<CalculateRouteResponse>>> calculateRouteResource;
    private final ReviewAppManager reviewAppManager;
    private String uuid;

    public CalculateRouteViewModel(CalculateRouteDatasource calculateRouteDatasource, ReviewAppManager reviewAppManager) {
        Intrinsics.checkNotNullParameter(calculateRouteDatasource, "calculateRouteDatasource");
        Intrinsics.checkNotNullParameter(reviewAppManager, "reviewAppManager");
        this.calculateRouteDatasource = calculateRouteDatasource;
        this.reviewAppManager = reviewAppManager;
        this.uuid = "";
        MutableLiveData<Event<Resource<CalculateRouteResponse>>> mutableLiveData = new MutableLiveData<>();
        this._calculateRouteResource = mutableLiveData;
        this.calculateRouteResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<CalculateRouteResponse>>> getCalculateRouteResource() {
        return this.calculateRouteResource;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final void setUuid(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.uuid, value)) {
            return;
        }
        this.uuid = value;
    }

    public final void getCalculateRoute() {
        this._calculateRouteResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CalculateRouteViewModel$getCalculateRoute$1(this, null), 3, null);
    }
}
