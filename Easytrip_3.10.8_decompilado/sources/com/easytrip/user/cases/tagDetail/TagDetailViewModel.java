package com.easytrip.user.cases.tagDetail;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.tagDetail.TagDetailDatasource;
import com.easytrip.user.core.models.TagDetailResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: TagDetailViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/cases/tagDetail/TagDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "tagDetailDatasource", "Lcom/easytrip/user/core/datasource/tagDetail/TagDetailDatasource;", "tagPan", "", "(Lcom/easytrip/user/core/datasource/tagDetail/TagDetailDatasource;Ljava/lang/String;)V", "_tagDetailResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/TagDetailResponse;", "tagDetailResource", "Landroidx/lifecycle/LiveData;", "getTagDetailResource", "()Landroidx/lifecycle/LiveData;", "getTagDetail", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TagDetailViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<TagDetailResponse>>> _tagDetailResource;
    private final TagDetailDatasource tagDetailDatasource;
    private final LiveData<Event<Resource<TagDetailResponse>>> tagDetailResource;
    private final String tagPan;

    public TagDetailViewModel(TagDetailDatasource tagDetailDatasource, String tagPan) {
        Intrinsics.checkNotNullParameter(tagDetailDatasource, "tagDetailDatasource");
        Intrinsics.checkNotNullParameter(tagPan, "tagPan");
        this.tagDetailDatasource = tagDetailDatasource;
        this.tagPan = tagPan;
        MutableLiveData<Event<Resource<TagDetailResponse>>> mutableLiveData = new MutableLiveData<>();
        this._tagDetailResource = mutableLiveData;
        this.tagDetailResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<TagDetailResponse>>> getTagDetailResource() {
        return this.tagDetailResource;
    }

    public final void getTagDetail() {
        this._tagDetailResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TagDetailViewModel$getTagDetail$1(this, null), 3, null);
    }
}
