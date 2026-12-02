package com.easytrip.user.cases.recharges;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.recharges.RechargesDatasource;
import com.easytrip.user.core.models.RechargesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: RechargesViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0016\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u0019\u001a\u00020\u001aJ\r\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0017J\u0006\u0010\u001c\u001a\u00020\u000eJ\u0015\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000eJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0010J\u0015\u0010\"\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u001fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006#"}, d2 = {"Lcom/easytrip/user/cases/recharges/RechargesViewModel;", "Landroidx/lifecycle/ViewModel;", "rechargesDatasource", "Lcom/easytrip/user/core/datasource/recharges/RechargesDatasource;", "(Lcom/easytrip/user/core/datasource/recharges/RechargesDatasource;)V", "_rechargesResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/RechargesResponse;", "from", "", "Ljava/lang/Long;", "lastMonthActive", "", "operationsStatus", "", "rechargesResource", "Landroidx/lifecycle/LiveData;", "getRechargesResource", "()Landroidx/lifecycle/LiveData;", "to", "getFrom", "()Ljava/lang/Long;", "getOperationsStatus", "getRecharges", "", "getTo", "isLastMonthActived", "setFrom", "value", "(Ljava/lang/Long;)V", "setLastMonthActive", "setOperationsStatus", "setTo", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RechargesViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<RechargesResponse>>> _rechargesResource;
    private Long from;
    private boolean lastMonthActive;
    private String operationsStatus;
    private final RechargesDatasource rechargesDatasource;
    private final LiveData<Event<Resource<RechargesResponse>>> rechargesResource;
    private Long to;

    public RechargesViewModel(RechargesDatasource rechargesDatasource) {
        Intrinsics.checkNotNullParameter(rechargesDatasource, "rechargesDatasource");
        this.rechargesDatasource = rechargesDatasource;
        this.lastMonthActive = true;
        this.operationsStatus = "";
        MutableLiveData<Event<Resource<RechargesResponse>>> mutableLiveData = new MutableLiveData<>();
        this._rechargesResource = mutableLiveData;
        this.rechargesResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<RechargesResponse>>> getRechargesResource() {
        return this.rechargesResource;
    }

    public final Long getFrom() {
        return this.from;
    }

    public final void setFrom(Long value) {
        this.from = value;
    }

    public final Long getTo() {
        return this.to;
    }

    public final void setTo(Long value) {
        this.to = value;
    }

    /* renamed from: isLastMonthActived, reason: from getter */
    public final boolean getLastMonthActive() {
        return this.lastMonthActive;
    }

    public final void setLastMonthActive(boolean value) {
        this.lastMonthActive = value;
    }

    public final String getOperationsStatus() {
        return this.operationsStatus;
    }

    public final void setOperationsStatus(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.operationsStatus = value;
    }

    public final void getRecharges() {
        this._rechargesResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RechargesViewModel$getRecharges$1(this, null), 3, null);
    }
}
