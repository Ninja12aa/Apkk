package com.easytrip.user.cases.myroute.searchplace;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.myroute.searchplace.SearchPlaceDatasource;
import com.easytrip.user.core.models.myroute.searchplace.SearchPlaceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: SearchPlaceViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/cases/myroute/searchplace/SearchPlaceViewModel;", "Landroidx/lifecycle/ViewModel;", "searchPlaceDatasource", "Lcom/easytrip/user/core/datasource/myroute/searchplace/SearchPlaceDatasource;", "(Lcom/easytrip/user/core/datasource/myroute/searchplace/SearchPlaceDatasource;)V", "_searchPlaceResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/myroute/searchplace/SearchPlaceResponse;", "paramSearch", "", "searchPlaceResource", "Landroidx/lifecycle/LiveData;", "getSearchPlaceResource", "()Landroidx/lifecycle/LiveData;", "getParamSearch", "getSearchPlace", "", "setParamSearch", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SearchPlaceViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<SearchPlaceResponse>>> _searchPlaceResource;
    private String paramSearch;
    private final SearchPlaceDatasource searchPlaceDatasource;
    private final LiveData<Event<Resource<SearchPlaceResponse>>> searchPlaceResource;

    public SearchPlaceViewModel(SearchPlaceDatasource searchPlaceDatasource) {
        Intrinsics.checkNotNullParameter(searchPlaceDatasource, "searchPlaceDatasource");
        this.searchPlaceDatasource = searchPlaceDatasource;
        this.paramSearch = "";
        MutableLiveData<Event<Resource<SearchPlaceResponse>>> mutableLiveData = new MutableLiveData<>();
        this._searchPlaceResource = mutableLiveData;
        this.searchPlaceResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<SearchPlaceResponse>>> getSearchPlaceResource() {
        return this.searchPlaceResource;
    }

    public final String getParamSearch() {
        return this.paramSearch;
    }

    public final void setParamSearch(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.paramSearch, value) || value.length() <= 0) {
            return;
        }
        this.paramSearch = value;
        getSearchPlace();
    }

    public final void getSearchPlace() {
        this._searchPlaceResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SearchPlaceViewModel$getSearchPlace$1(this, null), 3, null);
    }
}
