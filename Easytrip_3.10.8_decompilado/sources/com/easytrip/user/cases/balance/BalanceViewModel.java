package com.easytrip.user.cases.balance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.balance.BalanceDatasource;
import com.easytrip.user.core.models.balance.BalanceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: BalanceViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000e\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/easytrip/user/cases/balance/BalanceViewModel;", "Landroidx/lifecycle/ViewModel;", "balanceDatasource", "Lcom/easytrip/user/core/datasource/balance/BalanceDatasource;", "(Lcom/easytrip/user/core/datasource/balance/BalanceDatasource;)V", "_balanceResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/balance/BalanceResponse;", "balanceResource", "Landroidx/lifecycle/LiveData;", "getBalanceResource", "()Landroidx/lifecycle/LiveData;", "getBalance", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BalanceViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<BalanceResponse>>> _balanceResource;
    private final BalanceDatasource balanceDatasource;
    private final LiveData<Event<Resource<BalanceResponse>>> balanceResource;

    public BalanceViewModel(BalanceDatasource balanceDatasource) {
        Intrinsics.checkNotNullParameter(balanceDatasource, "balanceDatasource");
        this.balanceDatasource = balanceDatasource;
        MutableLiveData<Event<Resource<BalanceResponse>>> mutableLiveData = new MutableLiveData<>();
        this._balanceResource = mutableLiveData;
        this.balanceResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<BalanceResponse>>> getBalanceResource() {
        return this.balanceResource;
    }

    public final void getBalance() {
        this._balanceResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BalanceViewModel$getBalance$1(this, null), 3, null);
    }
}
