package com.easytrip.user.cases.activateTag;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.activeTag.ActiveTagDatasource;
import com.easytrip.user.core.models.ActiveTagResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ActivateTagViewModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010R \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/cases/activateTag/ActivateTagViewModel;", "Landroidx/lifecycle/ViewModel;", "activeTagDatasource", "Lcom/easytrip/user/core/datasource/activeTag/ActiveTagDatasource;", "(Lcom/easytrip/user/core/datasource/activeTag/ActiveTagDatasource;)V", "_activeTagResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/ActiveTagResponse;", "activeTagResource", "Landroidx/lifecycle/LiveData;", "getActiveTagResource", "()Landroidx/lifecycle/LiveData;", "tagsList", "", "", "activeTag", "", "getTagsList", "setElementTagList", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ActivateTagViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<ActiveTagResponse>>> _activeTagResource;
    private final ActiveTagDatasource activeTagDatasource;
    private final LiveData<Event<Resource<ActiveTagResponse>>> activeTagResource;
    private final List<String> tagsList;

    public ActivateTagViewModel(ActiveTagDatasource activeTagDatasource) {
        Intrinsics.checkNotNullParameter(activeTagDatasource, "activeTagDatasource");
        this.activeTagDatasource = activeTagDatasource;
        this.tagsList = new ArrayList();
        MutableLiveData<Event<Resource<ActiveTagResponse>>> mutableLiveData = new MutableLiveData<>();
        this._activeTagResource = mutableLiveData;
        this.activeTagResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<ActiveTagResponse>>> getActiveTagResource() {
        return this.activeTagResource;
    }

    public final void setElementTagList(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.tagsList.clear();
        this.tagsList.add(value);
    }

    public final List<String> getTagsList() {
        return this.tagsList;
    }

    public final void activeTag() {
        this._activeTagResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ActivateTagViewModel$activeTag$1(this, null), 3, null);
    }
}
