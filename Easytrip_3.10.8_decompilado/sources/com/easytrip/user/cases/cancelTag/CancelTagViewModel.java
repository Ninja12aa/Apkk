package com.easytrip.user.cases.cancelTag;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.cancelTag.CancelTagDatasource;
import com.easytrip.user.core.models.CancelTagResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CancelTagViewModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u000fJ\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000fJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/easytrip/user/cases/cancelTag/CancelTagViewModel;", "Landroidx/lifecycle/ViewModel;", "cancelTagDatasource", "Lcom/easytrip/user/core/datasource/cancelTag/CancelTagDatasource;", "(Lcom/easytrip/user/core/datasource/cancelTag/CancelTagDatasource;)V", "_cancelTagResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/CancelTagResponse;", "cancelTagResource", "Landroidx/lifecycle/LiveData;", "getCancelTagResource", "()Landroidx/lifecycle/LiveData;", "reason", "", "tagsList", "", "cancelTag", "", "getReason", "getTagsList", "setElementTagList", "value", "setReason", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CancelTagViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<CancelTagResponse>>> _cancelTagResource;
    private final CancelTagDatasource cancelTagDatasource;
    private final LiveData<Event<Resource<CancelTagResponse>>> cancelTagResource;
    private String reason;
    private final List<String> tagsList;

    public CancelTagViewModel(CancelTagDatasource cancelTagDatasource) {
        Intrinsics.checkNotNullParameter(cancelTagDatasource, "cancelTagDatasource");
        this.cancelTagDatasource = cancelTagDatasource;
        this.tagsList = new ArrayList();
        this.reason = "";
        MutableLiveData<Event<Resource<CancelTagResponse>>> mutableLiveData = new MutableLiveData<>();
        this._cancelTagResource = mutableLiveData;
        this.cancelTagResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<CancelTagResponse>>> getCancelTagResource() {
        return this.cancelTagResource;
    }

    public final void setElementTagList(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.tagsList.add(value);
    }

    public final List<String> getTagsList() {
        return this.tagsList;
    }

    public final void setReason(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.reason, value)) {
            return;
        }
        this.reason = value;
    }

    public final String getReason() {
        return this.reason;
    }

    public final void cancelTag() {
        this._cancelTagResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CancelTagViewModel$cancelTag$1(this, null), 3, null);
    }
}
