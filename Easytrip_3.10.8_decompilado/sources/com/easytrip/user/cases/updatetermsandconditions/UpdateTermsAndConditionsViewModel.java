package com.easytrip.user.cases.updatetermsandconditions;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.updatetermsandconditions.UpdateTermsAndConditionsDatasource;
import com.easytrip.user.core.models.updatetermsandconditions.UpdateTermsAndConditionsResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: UpdateTermsAndConditionsViewModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/cases/updatetermsandconditions/UpdateTermsAndConditionsViewModel;", "Landroidx/lifecycle/ViewModel;", "updateTermsAndConditionsDatasource", "Lcom/easytrip/user/core/datasource/updatetermsandconditions/UpdateTermsAndConditionsDatasource;", "(Lcom/easytrip/user/core/datasource/updatetermsandconditions/UpdateTermsAndConditionsDatasource;)V", "_updateTermsAndConditionsForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/updatetermsandconditions/UpdateTermsAndConditionsFormState;", "_updateTermsAndConditionsResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/updatetermsandconditions/UpdateTermsAndConditionsResponse;", "acceptTermsAndConditions", "", "updateTermsAndConditionsForm", "Landroidx/lifecycle/LiveData;", "getUpdateTermsAndConditionsForm", "()Landroidx/lifecycle/LiveData;", "updateTermsAndConditionsResource", "getUpdateTermsAndConditionsResource", "getAcceptTemrsAndConditions", "setAcceptTemrsAndConditions", "", "value", "updateTermsAndConditions", "updateTermsAndConditionsDataChanged", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UpdateTermsAndConditionsViewModel extends ViewModel {
    private final MutableLiveData<UpdateTermsAndConditionsFormState> _updateTermsAndConditionsForm;
    private final MutableLiveData<Event<Resource<UpdateTermsAndConditionsResponse>>> _updateTermsAndConditionsResource;
    private String acceptTermsAndConditions;
    private final UpdateTermsAndConditionsDatasource updateTermsAndConditionsDatasource;
    private final LiveData<UpdateTermsAndConditionsFormState> updateTermsAndConditionsForm;
    private final LiveData<Event<Resource<UpdateTermsAndConditionsResponse>>> updateTermsAndConditionsResource;

    public UpdateTermsAndConditionsViewModel(UpdateTermsAndConditionsDatasource updateTermsAndConditionsDatasource) {
        Intrinsics.checkNotNullParameter(updateTermsAndConditionsDatasource, "updateTermsAndConditionsDatasource");
        this.updateTermsAndConditionsDatasource = updateTermsAndConditionsDatasource;
        this.acceptTermsAndConditions = "";
        MutableLiveData<UpdateTermsAndConditionsFormState> mutableLiveData = new MutableLiveData<>();
        this._updateTermsAndConditionsForm = mutableLiveData;
        this.updateTermsAndConditionsForm = mutableLiveData;
        MutableLiveData<Event<Resource<UpdateTermsAndConditionsResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._updateTermsAndConditionsResource = mutableLiveData2;
        this.updateTermsAndConditionsResource = mutableLiveData2;
        mutableLiveData.setValue(new UpdateTermsAndConditionsFormState(null, false, 1, null));
    }

    public final LiveData<UpdateTermsAndConditionsFormState> getUpdateTermsAndConditionsForm() {
        return this.updateTermsAndConditionsForm;
    }

    public final LiveData<Event<Resource<UpdateTermsAndConditionsResponse>>> getUpdateTermsAndConditionsResource() {
        return this.updateTermsAndConditionsResource;
    }

    /* renamed from: getAcceptTemrsAndConditions, reason: from getter */
    public final String getAcceptTermsAndConditions() {
        return this.acceptTermsAndConditions;
    }

    public final void setAcceptTemrsAndConditions(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.acceptTermsAndConditions, value)) {
            return;
        }
        this.acceptTermsAndConditions = value;
        updateTermsAndConditionsDataChanged();
    }

    public final void updateTermsAndConditions() {
        this._updateTermsAndConditionsResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UpdateTermsAndConditionsViewModel$updateTermsAndConditions$1(this, null), 3, null);
    }

    private final void updateTermsAndConditionsDataChanged() {
        if (!Intrinsics.areEqual(this.acceptTermsAndConditions, "1")) {
            this._updateTermsAndConditionsForm.setValue(new UpdateTermsAndConditionsFormState(Integer.valueOf(R.string.error_input), false, 2, null));
        } else {
            this._updateTermsAndConditionsForm.setValue(new UpdateTermsAndConditionsFormState(null, true, 1, null));
        }
    }
}
