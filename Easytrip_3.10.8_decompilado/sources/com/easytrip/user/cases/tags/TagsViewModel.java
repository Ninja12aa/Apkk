package com.easytrip.user.cases.tags;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.tags.TagsDatasource;
import com.easytrip.user.core.models.tags.TagsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.nimbusds.jose.jwk.JWKParameterNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: TagsViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u001bJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000eJ\u000e\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000eJ\b\u0010!\u001a\u00020\u001bH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\""}, d2 = {"Lcom/easytrip/user/cases/tags/TagsViewModel;", "Landroidx/lifecycle/ViewModel;", "tagsDatasource", "Lcom/easytrip/user/core/datasource/tags/TagsDatasource;", "(Lcom/easytrip/user/core/datasource/tags/TagsDatasource;)V", "_tagsForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/tags/TagsFormState;", "_tagsResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/tags/TagsResponse;", "_tagsResponse", "page", "", JWKParameterNames.RSA_SECOND_PRIME_FACTOR, "tagsForm", "Landroidx/lifecycle/LiveData;", "getTagsForm", "()Landroidx/lifecycle/LiveData;", "tagsResource", "getTagsResource", "tagsResponse", "getTagsResponse", "getPage", "getQ", "getTags", "", "isQValid", "", "setPage", "value", "setQ", "validateDataChanged", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TagsViewModel extends ViewModel {
    private final MutableLiveData<TagsFormState> _tagsForm;
    private final MutableLiveData<Event<Resource<TagsResponse>>> _tagsResource;
    private final MutableLiveData<TagsResponse> _tagsResponse;
    private String page;
    private String q;
    private final TagsDatasource tagsDatasource;
    private final LiveData<TagsFormState> tagsForm;
    private final LiveData<Event<Resource<TagsResponse>>> tagsResource;
    private final LiveData<TagsResponse> tagsResponse;

    public TagsViewModel(TagsDatasource tagsDatasource) {
        Intrinsics.checkNotNullParameter(tagsDatasource, "tagsDatasource");
        this.tagsDatasource = tagsDatasource;
        this.page = "";
        this.q = "";
        MutableLiveData<TagsResponse> mutableLiveData = new MutableLiveData<>();
        this._tagsResponse = mutableLiveData;
        this.tagsResponse = mutableLiveData;
        MutableLiveData<TagsFormState> mutableLiveData2 = new MutableLiveData<>();
        this._tagsForm = mutableLiveData2;
        this.tagsForm = mutableLiveData2;
        MutableLiveData<Event<Resource<TagsResponse>>> mutableLiveData3 = new MutableLiveData<>();
        this._tagsResource = mutableLiveData3;
        this.tagsResource = mutableLiveData3;
        mutableLiveData2.setValue(new TagsFormState(null, false, 1, null));
    }

    public final LiveData<TagsResponse> getTagsResponse() {
        return this.tagsResponse;
    }

    public final LiveData<TagsFormState> getTagsForm() {
        return this.tagsForm;
    }

    public final LiveData<Event<Resource<TagsResponse>>> getTagsResource() {
        return this.tagsResource;
    }

    public final String getPage() {
        return this.page;
    }

    public final void setPage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.page = value;
    }

    public final String getQ() {
        return this.q;
    }

    public final void setQ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.q = value;
        validateDataChanged();
    }

    /* renamed from: getTagsResponse, reason: collision with other method in class */
    public final MutableLiveData<TagsResponse> m3935getTagsResponse() {
        return this._tagsResponse;
    }

    public final void getTags() {
        this._tagsResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TagsViewModel$getTags$1(this, null), 3, null);
    }

    private final void validateDataChanged() {
        if (!isQValid()) {
            this._tagsForm.setValue(new TagsFormState(Integer.valueOf(R.string.error_input_alias_num_tag), false, 2, null));
        } else {
            this._tagsForm.setValue(new TagsFormState(null, true, 1, null));
        }
    }

    private final boolean isQValid() {
        return this.q.length() > 0;
    }
}
