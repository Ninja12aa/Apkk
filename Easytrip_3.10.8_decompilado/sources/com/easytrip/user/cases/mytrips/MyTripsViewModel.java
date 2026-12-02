package com.easytrip.user.cases.mytrips;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.mytrips.MyTripsDatasource;
import com.easytrip.user.core.models.mytrips.MyTripsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: MyTripsViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\r\u0010\u001a\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0015J\u0006\u0010\u001b\u001a\u00020\u000eJ\u000e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000bJ\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000eJ\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000bR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006 "}, d2 = {"Lcom/easytrip/user/cases/mytrips/MyTripsViewModel;", "Landroidx/lifecycle/ViewModel;", "myTripsDatasource", "Lcom/easytrip/user/core/datasource/mytrips/MyTripsDatasource;", "(Lcom/easytrip/user/core/datasource/mytrips/MyTripsDatasource;)V", "_myTripsResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/mytrips/MyTripsResponse;", "from", "", "Ljava/lang/Long;", "lastMonthActive", "", "myTripsResource", "Landroidx/lifecycle/LiveData;", "getMyTripsResource", "()Landroidx/lifecycle/LiveData;", "to", "getFrom", "()Ljava/lang/Long;", "getMyTrips", "", "numberPage", "", "getTo", "isLastMonthActived", "setFrom", "value", "setLastMonthActive", "setTo", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyTripsViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<MyTripsResponse>>> _myTripsResource;
    private Long from;
    private boolean lastMonthActive;
    private final MyTripsDatasource myTripsDatasource;
    private final LiveData<Event<Resource<MyTripsResponse>>> myTripsResource;
    private Long to;

    public MyTripsViewModel(MyTripsDatasource myTripsDatasource) {
        Intrinsics.checkNotNullParameter(myTripsDatasource, "myTripsDatasource");
        this.myTripsDatasource = myTripsDatasource;
        this.lastMonthActive = true;
        MutableLiveData<Event<Resource<MyTripsResponse>>> mutableLiveData = new MutableLiveData<>();
        this._myTripsResource = mutableLiveData;
        this.myTripsResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<MyTripsResponse>>> getMyTripsResource() {
        return this.myTripsResource;
    }

    public final Long getFrom() {
        return this.from;
    }

    public final void setFrom(long value) {
        this.from = Long.valueOf(value);
    }

    public final Long getTo() {
        return this.to;
    }

    public final void setTo(long value) {
        this.to = Long.valueOf(value);
    }

    /* renamed from: isLastMonthActived, reason: from getter */
    public final boolean getLastMonthActive() {
        return this.lastMonthActive;
    }

    public final void setLastMonthActive(boolean value) {
        this.lastMonthActive = value;
    }

    public final void getMyTrips(String numberPage) {
        Intrinsics.checkNotNullParameter(numberPage, "numberPage");
        this._myTripsResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new MyTripsViewModel$getMyTrips$1(this, numberPage, null), 3, null);
    }
}
