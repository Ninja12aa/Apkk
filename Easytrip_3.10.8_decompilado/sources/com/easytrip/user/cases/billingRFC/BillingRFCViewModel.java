package com.easytrip.user.cases.billingRFC;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.datasource.billingRFC.BillingRFCDatasource;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.easytrip.user.core.models.billingRFC.BillingRFCResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: BillingRFCViewModel.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0006\u0010\u0014\u001a\u00020\u0015J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/easytrip/user/cases/billingRFC/BillingRFCViewModel;", "Landroidx/lifecycle/ViewModel;", "billingRFCDatasource", "Lcom/easytrip/user/core/datasource/billingRFC/BillingRFCDatasource;", "(Lcom/easytrip/user/core/datasource/billingRFC/BillingRFCDatasource;)V", "_billingRFCResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/billingRFC/BillingRFCResponse;", "accountRFCList", "", "Lcom/easytrip/user/core/models/billingRFC/AccountRFCList;", "billingRFCResource", "Landroidx/lifecycle/LiveData;", "getBillingRFCResource", "()Landroidx/lifecycle/LiveData;", "numberRfcList", "", "getAccountRFCList", "getBillingRFC", "", "getNumberRfcList", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillingRFCViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<BillingRFCResponse>>> _billingRFCResource;
    private List<AccountRFCList> accountRFCList;
    private final BillingRFCDatasource billingRFCDatasource;
    private final LiveData<Event<Resource<BillingRFCResponse>>> billingRFCResource;
    private List<String> numberRfcList;

    public BillingRFCViewModel(BillingRFCDatasource billingRFCDatasource) {
        Intrinsics.checkNotNullParameter(billingRFCDatasource, "billingRFCDatasource");
        this.billingRFCDatasource = billingRFCDatasource;
        this.accountRFCList = new ArrayList();
        this.numberRfcList = new ArrayList();
        MutableLiveData<Event<Resource<BillingRFCResponse>>> mutableLiveData = new MutableLiveData<>();
        this._billingRFCResource = mutableLiveData;
        this.billingRFCResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<BillingRFCResponse>>> getBillingRFCResource() {
        return this.billingRFCResource;
    }

    public final List<AccountRFCList> getAccountRFCList() {
        return this.accountRFCList;
    }

    public final List<String> getNumberRfcList() {
        return this.numberRfcList;
    }

    public final void getBillingRFC() {
        this._billingRFCResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillingRFCViewModel$getBillingRFC$1(this, null), 3, null);
    }
}
