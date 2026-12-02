package com.easytrip.user.cases.bill;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.bill.BillDatasource;
import com.easytrip.user.core.models.bill.BillResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: BillViewModel.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0006\u0010\u001a\u001a\u00020\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u0006\u0010\u001e\u001a\u00020\u0017J\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0014J\u000e\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0014R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/easytrip/user/cases/bill/BillViewModel;", "Landroidx/lifecycle/ViewModel;", "billDatasource", "Lcom/easytrip/user/core/datasource/bill/BillDatasource;", "(Lcom/easytrip/user/core/datasource/bill/BillDatasource;)V", "_billForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/bill/BillFormState;", "_billResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/bill/BillResponse;", "billForm", "Landroidx/lifecycle/LiveData;", "getBillForm", "()Landroidx/lifecycle/LiveData;", "billResource", "getBillResource", "operations", "", "", "rfc", "bill", "", "billDataChanged", "getOperations", "getRfc", "isOperationsValid", "", "isRFCValid", "setBillFormDataInvalid", "setOperations", "value", "setRfc", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillViewModel extends ViewModel {
    private final MutableLiveData<BillFormState> _billForm;
    private final MutableLiveData<Event<Resource<BillResponse>>> _billResource;
    private final BillDatasource billDatasource;
    private final LiveData<BillFormState> billForm;
    private final LiveData<Event<Resource<BillResponse>>> billResource;
    private List<String> operations;
    private String rfc;

    public BillViewModel(BillDatasource billDatasource) {
        Intrinsics.checkNotNullParameter(billDatasource, "billDatasource");
        this.billDatasource = billDatasource;
        this.rfc = "";
        this.operations = CollectionsKt.mutableListOf("");
        MutableLiveData<BillFormState> mutableLiveData = new MutableLiveData<>();
        this._billForm = mutableLiveData;
        this.billForm = mutableLiveData;
        MutableLiveData<Event<Resource<BillResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._billResource = mutableLiveData2;
        this.billResource = mutableLiveData2;
        mutableLiveData.setValue(new BillFormState(null, null, false, 3, null));
    }

    public final LiveData<BillFormState> getBillForm() {
        return this.billForm;
    }

    public final LiveData<Event<Resource<BillResponse>>> getBillResource() {
        return this.billResource;
    }

    public final void setBillFormDataInvalid() {
        this._billForm.setValue(new BillFormState(null, null, false, 3, null));
    }

    public final String getRfc() {
        return this.rfc;
    }

    public final void setRfc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.rfc, value)) {
            return;
        }
        this.rfc = value;
        billDataChanged();
    }

    public final List<String> getOperations() {
        return this.operations;
    }

    public final void setOperations(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.operations.isEmpty()) {
            if (Intrinsics.areEqual(this.operations.get(0), value)) {
                return;
            }
            this.operations = CollectionsKt.mutableListOf(value);
            billDataChanged();
            return;
        }
        this.operations = CollectionsKt.mutableListOf(value);
    }

    public final void bill() {
        this._billResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillViewModel$bill$1(this, null), 3, null);
    }

    private final void billDataChanged() {
        if (!isRFCValid()) {
            this._billForm.setValue(new BillFormState(Integer.valueOf(R.string.error_input_rfc), null, false, 6, null));
        } else if (!isOperationsValid()) {
            this._billForm.setValue(new BillFormState(null, Integer.valueOf(R.string.error_input), false, 5, null));
        } else {
            this._billForm.setValue(new BillFormState(null, null, true, 3, null));
        }
    }

    private final boolean isRFCValid() {
        return this.rfc.length() > 0;
    }

    private final boolean isOperationsValid() {
        return !this.operations.isEmpty();
    }
}
