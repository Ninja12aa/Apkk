package com.easytrip.user.cases.fiscalRegimes;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.fiscalRegimes.FiscalRegimesDatasource;
import com.easytrip.user.core.models.fiscalRegimes.FiscalRegimesResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: FiscalRegimesViewModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/easytrip/user/cases/fiscalRegimes/FiscalRegimesViewModel;", "Landroidx/lifecycle/ViewModel;", "fiscalRegimesDatasource", "Lcom/easytrip/user/core/datasource/fiscalRegimes/FiscalRegimesDatasource;", "(Lcom/easytrip/user/core/datasource/fiscalRegimes/FiscalRegimesDatasource;)V", "_fiscalRegimesResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/fiscalRegimes/FiscalRegimesResponse;", "fiscalRegimesKeysList", "", "", "fiscalRegimesResource", "Landroidx/lifecycle/LiveData;", "getFiscalRegimesResource", "()Landroidx/lifecycle/LiveData;", "getFiscalRegimes", "", "getfiscalRegiumesKeysListList", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FiscalRegimesViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<FiscalRegimesResponse>>> _fiscalRegimesResource;
    private final FiscalRegimesDatasource fiscalRegimesDatasource;
    private List<String> fiscalRegimesKeysList;
    private final LiveData<Event<Resource<FiscalRegimesResponse>>> fiscalRegimesResource;

    public FiscalRegimesViewModel(FiscalRegimesDatasource fiscalRegimesDatasource) {
        Intrinsics.checkNotNullParameter(fiscalRegimesDatasource, "fiscalRegimesDatasource");
        this.fiscalRegimesDatasource = fiscalRegimesDatasource;
        this.fiscalRegimesKeysList = new ArrayList();
        MutableLiveData<Event<Resource<FiscalRegimesResponse>>> mutableLiveData = new MutableLiveData<>();
        this._fiscalRegimesResource = mutableLiveData;
        this.fiscalRegimesResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<FiscalRegimesResponse>>> getFiscalRegimesResource() {
        return this.fiscalRegimesResource;
    }

    public final List<String> getfiscalRegiumesKeysListList() {
        return this.fiscalRegimesKeysList;
    }

    public final void getFiscalRegimes() {
        this._fiscalRegimesResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FiscalRegimesViewModel$getFiscalRegimes$1(this, null), 3, null);
    }
}
