package com.easytrip.user.cases.billCancel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.billCancel.BillCancelDatasource;
import com.easytrip.user.core.models.billCancel.CancelBillResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CancelBillViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0006\u0010\u0019\u001a\u00020\u0013J\u0006\u0010\u001a\u001a\u00020\u0013J\u0006\u0010\u001b\u001a\u00020\u0013J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u000e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0013J\u000e\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0013J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0013R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/easytrip/user/cases/billCancel/CancelBillViewModel;", "Landroidx/lifecycle/ViewModel;", "billCancelDatasource", "Lcom/easytrip/user/core/datasource/billCancel/BillCancelDatasource;", "(Lcom/easytrip/user/core/datasource/billCancel/BillCancelDatasource;)V", "_cancelBillFormStateResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/billCancel/CancelBillFormState;", "_cancelBillResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/billCancel/CancelBillResponse;", "cancelBillFormStateResource", "Landroidx/lifecycle/LiveData;", "getCancelBillFormStateResource", "()Landroidx/lifecycle/LiveData;", "cancelBillResource", "getCancelBillResource", "comment", "", "id", "reason", "cancelBill", "", "cancelBillDataChanged", "getComment", "getId", "getReason", "isCommentValid", "", "isIdValid", "isReasonValid", "setComment", "value", "setId", "setReason", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CancelBillViewModel extends ViewModel {
    private final MutableLiveData<CancelBillFormState> _cancelBillFormStateResource;
    private final MutableLiveData<Event<Resource<CancelBillResponse>>> _cancelBillResource;
    private final BillCancelDatasource billCancelDatasource;
    private final LiveData<CancelBillFormState> cancelBillFormStateResource;
    private final LiveData<Event<Resource<CancelBillResponse>>> cancelBillResource;
    private String comment;
    private String id;
    private String reason;

    public CancelBillViewModel(BillCancelDatasource billCancelDatasource) {
        Intrinsics.checkNotNullParameter(billCancelDatasource, "billCancelDatasource");
        this.billCancelDatasource = billCancelDatasource;
        this.id = "";
        this.reason = "";
        this.comment = "";
        MutableLiveData<CancelBillFormState> mutableLiveData = new MutableLiveData<>();
        this._cancelBillFormStateResource = mutableLiveData;
        this.cancelBillFormStateResource = mutableLiveData;
        MutableLiveData<Event<Resource<CancelBillResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._cancelBillResource = mutableLiveData2;
        this.cancelBillResource = mutableLiveData2;
        mutableLiveData.setValue(new CancelBillFormState(null, null, null, false, 7, null));
    }

    public final LiveData<CancelBillFormState> getCancelBillFormStateResource() {
        return this.cancelBillFormStateResource;
    }

    public final LiveData<Event<Resource<CancelBillResponse>>> getCancelBillResource() {
        return this.cancelBillResource;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.id, value)) {
            return;
        }
        this.id = value;
        cancelBillDataChanged();
    }

    public final String getReason() {
        return this.reason;
    }

    public final void setReason(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.reason, value)) {
            return;
        }
        this.reason = value;
        cancelBillDataChanged();
    }

    public final String getComment() {
        return this.comment;
    }

    public final void setComment(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.comment, value)) {
            return;
        }
        this.comment = StringsKt.trim((CharSequence) value).toString();
        cancelBillDataChanged();
    }

    public final void cancelBill() {
        this._cancelBillResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CancelBillViewModel$cancelBill$1(this, null), 3, null);
    }

    private final void cancelBillDataChanged() {
        boolean isIdValid = isIdValid();
        Integer valueOf = Integer.valueOf(R.string.error_input);
        if (!isIdValid) {
            this._cancelBillFormStateResource.setValue(new CancelBillFormState(valueOf, null, null, false, 14, null));
            return;
        }
        if (!isReasonValid()) {
            this._cancelBillFormStateResource.setValue(new CancelBillFormState(null, valueOf, null, false, 13, null));
        } else if (!isCommentValid()) {
            this._cancelBillFormStateResource.setValue(new CancelBillFormState(null, null, valueOf, false, 11, null));
        } else {
            this._cancelBillFormStateResource.setValue(new CancelBillFormState(null, null, null, true, 7, null));
        }
    }

    private final boolean isIdValid() {
        return StringsKt.trim((CharSequence) this.id).toString().length() > 0;
    }

    private final boolean isReasonValid() {
        return StringsKt.trim((CharSequence) this.reason).toString().length() > 0;
    }

    private final boolean isCommentValid() {
        return StringsKt.trim((CharSequence) this.comment).toString().length() > 0;
    }
}
