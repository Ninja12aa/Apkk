package com.easytrip.user.cases.gettokengoogle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.gettokengoogle.GetTokenGoogleDatasource;
import com.easytrip.user.core.models.gettokengoogle.GetTokenGoogleResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: GetTokenGoogleViewModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/cases/gettokengoogle/GetTokenGoogleViewModel;", "Landroidx/lifecycle/ViewModel;", "getTokenGoogleDatasource", "Lcom/easytrip/user/core/datasource/gettokengoogle/GetTokenGoogleDatasource;", "(Lcom/easytrip/user/core/datasource/gettokengoogle/GetTokenGoogleDatasource;)V", "_getTokenGoogleResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/gettokengoogle/GetTokenGoogleResponse;", "getTokenGoogleResource", "Landroidx/lifecycle/LiveData;", "getGetTokenGoogleResource", "()Landroidx/lifecycle/LiveData;", "tokenServerAuth", "", "getTokenGoogle", "", "getTokenServerAuth", "setTokenServerAuth", "value", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GetTokenGoogleViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<GetTokenGoogleResponse>>> _getTokenGoogleResource;
    private final GetTokenGoogleDatasource getTokenGoogleDatasource;
    private final LiveData<Event<Resource<GetTokenGoogleResponse>>> getTokenGoogleResource;
    private String tokenServerAuth;

    public GetTokenGoogleViewModel(GetTokenGoogleDatasource getTokenGoogleDatasource) {
        Intrinsics.checkNotNullParameter(getTokenGoogleDatasource, "getTokenGoogleDatasource");
        this.getTokenGoogleDatasource = getTokenGoogleDatasource;
        this.tokenServerAuth = "";
        MutableLiveData<Event<Resource<GetTokenGoogleResponse>>> mutableLiveData = new MutableLiveData<>();
        this._getTokenGoogleResource = mutableLiveData;
        this.getTokenGoogleResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<GetTokenGoogleResponse>>> getGetTokenGoogleResource() {
        return this.getTokenGoogleResource;
    }

    public final String getTokenServerAuth() {
        return this.tokenServerAuth;
    }

    public final void setTokenServerAuth(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.tokenServerAuth, value)) {
            return;
        }
        this.tokenServerAuth = StringsKt.trim((CharSequence) value).toString();
    }

    public final void getTokenGoogle() {
        this._getTokenGoogleResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GetTokenGoogleViewModel$getTokenGoogle$1(this, null), 3, null);
    }
}
