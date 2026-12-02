package com.easytrip.user.cases.myroute.calculateroute;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.myroute.calculateroute.CalculateRouteStoreRequestDatasource;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteStoreRequestResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CalculateRouteStoreRequestViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0013J\u0006\u0010\u001c\u001a\u00020\u0013J\u0006\u0010\u001d\u001a\u00020\u0013J\u0006\u0010\u001e\u001a\u00020\u0013J\u0006\u0010\u001f\u001a\u00020\u0013J\u0006\u0010 \u001a\u00020\u0013J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\"H\u0002J\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0013J\u000e\u0010(\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0013J\u000e\u0010)\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0013J\u000e\u0010*\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0013J\u000e\u0010+\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0013J\u000e\u0010,\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0013J\b\u0010-\u001a\u00020\u001aH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteStoreRequestViewModel;", "Landroidx/lifecycle/ViewModel;", "calculateRouteStoreRequestDatasource", "Lcom/easytrip/user/core/datasource/myroute/calculateroute/CalculateRouteStoreRequestDatasource;", "(Lcom/easytrip/user/core/datasource/myroute/calculateroute/CalculateRouteStoreRequestDatasource;)V", "_calculateRouteForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteFormState;", "_calculateRouteStoreRequestResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteStoreRequestResponse;", "calculateRouteForm", "Landroidx/lifecycle/LiveData;", "getCalculateRouteForm", "()Landroidx/lifecycle/LiveData;", "calculateRouteStoreRequestResource", "getCalculateRouteStoreRequestResource", "endX", "", "endY", "startX", "startY", "titleSearchPlaceEnd", "titleSearchPlaceStart", "getCalculateRouteStoreRequest", "", "getEndX", "getEndY", "getStartX", "getStartY", "getTitleSearchPlaceEnd", "getTitleSearchPlaceStart", "isEndXValid", "", "isEndYValid", "isStartXValid", "isStartYValid", "setEndX", "value", "setEndY", "setStartX", "setStartY", "setTitleSearchPlaceEnd", "setTitleSearchPlaceStart", "validateFieldsAreEmpty", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CalculateRouteStoreRequestViewModel extends ViewModel {
    private final MutableLiveData<CalculateRouteFormState> _calculateRouteForm;
    private final MutableLiveData<Event<Resource<CalculateRouteStoreRequestResponse>>> _calculateRouteStoreRequestResource;
    private final LiveData<CalculateRouteFormState> calculateRouteForm;
    private final CalculateRouteStoreRequestDatasource calculateRouteStoreRequestDatasource;
    private final LiveData<Event<Resource<CalculateRouteStoreRequestResponse>>> calculateRouteStoreRequestResource;
    private String endX;
    private String endY;
    private String startX;
    private String startY;
    private String titleSearchPlaceEnd;
    private String titleSearchPlaceStart;

    public CalculateRouteStoreRequestViewModel(CalculateRouteStoreRequestDatasource calculateRouteStoreRequestDatasource) {
        Intrinsics.checkNotNullParameter(calculateRouteStoreRequestDatasource, "calculateRouteStoreRequestDatasource");
        this.calculateRouteStoreRequestDatasource = calculateRouteStoreRequestDatasource;
        this.titleSearchPlaceStart = "";
        this.titleSearchPlaceEnd = "";
        this.startX = "";
        this.startY = "";
        this.endX = "";
        this.endY = "";
        MutableLiveData<CalculateRouteFormState> mutableLiveData = new MutableLiveData<>();
        this._calculateRouteForm = mutableLiveData;
        this.calculateRouteForm = mutableLiveData;
        MutableLiveData<Event<Resource<CalculateRouteStoreRequestResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._calculateRouteStoreRequestResource = mutableLiveData2;
        this.calculateRouteStoreRequestResource = mutableLiveData2;
    }

    public final LiveData<CalculateRouteFormState> getCalculateRouteForm() {
        return this.calculateRouteForm;
    }

    public final LiveData<Event<Resource<CalculateRouteStoreRequestResponse>>> getCalculateRouteStoreRequestResource() {
        return this.calculateRouteStoreRequestResource;
    }

    public final String getTitleSearchPlaceStart() {
        return this.titleSearchPlaceStart;
    }

    public final void setTitleSearchPlaceStart(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.titleSearchPlaceStart, value)) {
            return;
        }
        this.titleSearchPlaceStart = value;
    }

    public final String getTitleSearchPlaceEnd() {
        return this.titleSearchPlaceEnd;
    }

    public final void setTitleSearchPlaceEnd(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.titleSearchPlaceEnd, value)) {
            return;
        }
        this.titleSearchPlaceEnd = value;
    }

    public final String getStartX() {
        return this.startX;
    }

    public final void setStartX(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.startX, value)) {
            return;
        }
        this.startX = value;
        validateFieldsAreEmpty();
    }

    public final String getStartY() {
        return this.startY;
    }

    public final void setStartY(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.startY, value)) {
            return;
        }
        this.startY = value;
        validateFieldsAreEmpty();
    }

    public final String getEndX() {
        return this.endX;
    }

    public final void setEndX(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.endX, value)) {
            return;
        }
        this.endX = value;
        validateFieldsAreEmpty();
    }

    public final String getEndY() {
        return this.endY;
    }

    public final void setEndY(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.endY, value)) {
            return;
        }
        this.endY = value;
        validateFieldsAreEmpty();
    }

    public final void getCalculateRouteStoreRequest() {
        this._calculateRouteStoreRequestResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CalculateRouteStoreRequestViewModel$getCalculateRouteStoreRequest$1(this, null), 3, null);
    }

    private final void validateFieldsAreEmpty() {
        if (!isStartXValid()) {
            this._calculateRouteForm.setValue(new CalculateRouteFormState(false, 1, null));
            return;
        }
        if (!isStartYValid()) {
            this._calculateRouteForm.setValue(new CalculateRouteFormState(false, 1, null));
            return;
        }
        if (!isEndXValid()) {
            this._calculateRouteForm.setValue(new CalculateRouteFormState(false, 1, null));
        } else if (!isEndYValid()) {
            this._calculateRouteForm.setValue(new CalculateRouteFormState(false, 1, null));
        } else {
            this._calculateRouteForm.setValue(new CalculateRouteFormState(true));
        }
    }

    private final boolean isStartXValid() {
        return this.startX.length() > 0;
    }

    private final boolean isStartYValid() {
        return this.startY.length() > 0;
    }

    private final boolean isEndXValid() {
        return this.endX.length() > 0;
    }

    private final boolean isEndYValid() {
        return this.endY.length() > 0;
    }
}
