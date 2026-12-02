package com.easytrip.user.cases.billAutomatic;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.billAutomatic.BillAutomaticDatasource;
import com.easytrip.user.core.models.billAutomatic.BillAutomaticResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: BillAutomaticViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0006\u0010\u0018\u001a\u00020\u0013J\u0006\u0010\u0019\u001a\u00020\u0013J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0013J\u000e\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0013R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/easytrip/user/cases/billAutomatic/BillAutomaticViewModel;", "Landroidx/lifecycle/ViewModel;", "billAutomaticDatasource", "Lcom/easytrip/user/core/datasource/billAutomatic/BillAutomaticDatasource;", "(Lcom/easytrip/user/core/datasource/billAutomatic/BillAutomaticDatasource;)V", "_billAutomaticFormStateResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/billAutomatic/BillAutomaticFormState;", "_billAutomaticResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/billAutomatic/BillAutomaticResponse;", "billAutomaticFormStateResource", "Landroidx/lifecycle/LiveData;", "getBillAutomaticFormStateResource", "()Landroidx/lifecycle/LiveData;", "billAutomaticResource", "getBillAutomaticResource", TypedValues.CycleType.S_WAVE_PERIOD, "", "rfc", "activeBillAutomatic", "", "billAutomaticDataChanged", "getPeriod", "getRFC", "isPeriodValid", "", "isRFCValid", "setPeriod", "value", "setRFC", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillAutomaticViewModel extends ViewModel {
    private final MutableLiveData<BillAutomaticFormState> _billAutomaticFormStateResource;
    private final MutableLiveData<Event<Resource<BillAutomaticResponse>>> _billAutomaticResource;
    private final BillAutomaticDatasource billAutomaticDatasource;
    private final LiveData<BillAutomaticFormState> billAutomaticFormStateResource;
    private final LiveData<Event<Resource<BillAutomaticResponse>>> billAutomaticResource;
    private String period;
    private String rfc;

    public BillAutomaticViewModel(BillAutomaticDatasource billAutomaticDatasource) {
        Intrinsics.checkNotNullParameter(billAutomaticDatasource, "billAutomaticDatasource");
        this.billAutomaticDatasource = billAutomaticDatasource;
        this.rfc = "";
        this.period = "";
        MutableLiveData<BillAutomaticFormState> mutableLiveData = new MutableLiveData<>();
        this._billAutomaticFormStateResource = mutableLiveData;
        this.billAutomaticFormStateResource = mutableLiveData;
        MutableLiveData<Event<Resource<BillAutomaticResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._billAutomaticResource = mutableLiveData2;
        this.billAutomaticResource = mutableLiveData2;
        mutableLiveData.setValue(new BillAutomaticFormState(null, null, false, 3, null));
    }

    public final LiveData<BillAutomaticFormState> getBillAutomaticFormStateResource() {
        return this.billAutomaticFormStateResource;
    }

    public final LiveData<Event<Resource<BillAutomaticResponse>>> getBillAutomaticResource() {
        return this.billAutomaticResource;
    }

    /* renamed from: getRFC, reason: from getter */
    public final String getRfc() {
        return this.rfc;
    }

    public final void setRFC(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.rfc, value)) {
            return;
        }
        this.rfc = value;
        billAutomaticDataChanged();
    }

    public final String getPeriod() {
        return this.period;
    }

    public final void setPeriod(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.period, value)) {
            return;
        }
        this.period = StringsKt.trim((CharSequence) value).toString();
        billAutomaticDataChanged();
    }

    public final void activeBillAutomatic() {
        this._billAutomaticResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BillAutomaticViewModel$activeBillAutomatic$1(this, null), 3, null);
    }

    private final void billAutomaticDataChanged() {
        if (!isRFCValid()) {
            this._billAutomaticFormStateResource.setValue(new BillAutomaticFormState(Integer.valueOf(R.string.error_input_rfc), null, false, 6, null));
        } else if (!isPeriodValid()) {
            this._billAutomaticFormStateResource.setValue(new BillAutomaticFormState(null, Integer.valueOf(R.string.error_input), false, 5, null));
        } else {
            this._billAutomaticFormStateResource.setValue(new BillAutomaticFormState(null, null, true, 3, null));
        }
    }

    private final boolean isRFCValid() {
        return StringsKt.trim((CharSequence) this.rfc).toString().length() > 0;
    }

    private final boolean isPeriodValid() {
        return StringsKt.trim((CharSequence) this.period).toString().length() > 0;
    }
}
