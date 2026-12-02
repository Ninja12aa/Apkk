package com.easytrip.user.cases.updateTag;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.updateTag.UpdateTagDatasource;
import com.easytrip.user.core.models.UpdateTagResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: UpdateTagViewModel.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rJ\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u000fJ\u0006\u0010!\u001a\u00020\u000fJ\b\u0010\"\u001a\u0004\u0018\u00010\u000fJ\b\u0010#\u001a\u0004\u0018\u00010\u000fJ\b\u0010$\u001a\u0004\u0018\u00010\u000fJ\b\u0010%\u001a\u0004\u0018\u00010\u000fJ\b\u0010&\u001a\u0004\u0018\u00010\u000fJ\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\b\u0010*\u001a\u00020(H\u0002J\u001a\u0010+\u001a\u00020,2\u0012\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rJ\u000e\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000fJ\u000e\u0010/\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000fJ\u000e\u00100\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000fJ\u000e\u00101\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000fJ\u0010\u00102\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u000fJ\u0010\u00103\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u000fJ\u0010\u00104\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u000fJ\u0010\u00105\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u000fJ\b\u00106\u001a\u00020,H\u0002J\u0006\u00107\u001a\u00020,R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/easytrip/user/cases/updateTag/UpdateTagViewModel;", "Landroidx/lifecycle/ViewModel;", "updateTagDatasource", "Lcom/easytrip/user/core/datasource/updateTag/UpdateTagDatasource;", "(Lcom/easytrip/user/core/datasource/updateTag/UpdateTagDatasource;)V", "_updateTagForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/updateTag/UpdateTagFormState;", "_updateTagResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/UpdateTagResponse;", "optionsSpinnerModels", "", "", "", "tagID", "tagPan", "updateTagForm", "Landroidx/lifecycle/LiveData;", "getUpdateTagForm", "()Landroidx/lifecycle/LiveData;", "updateTagResource", "getUpdateTagResource", "vehicleAlias", "vehicleClass", "vehicleColor", "vehicleMake", "vehicleModel", "vehiclePlate", "getOptionsSpinnerModels", "getTagID", "getTagPan", "getVehicleAlias", "getVehicleClass", "getVehicleColor", "getVehicleMake", "getVehicleModel", "getVehiclePlate", "isTagPanValid", "", "isVehicleAliasValid", "isVehicleClassValid", "setOptionsSpinnerModels", "", "value", "setTagID", "setTagPan", "setVehicleAlias", "setVehicleClass", "setVehicleColor", "setVehicleMake", "setVehicleModel", "setVehiclePlate", "updateDataChanged", "updateTag", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UpdateTagViewModel extends ViewModel {
    private final MutableLiveData<UpdateTagFormState> _updateTagForm;
    private final MutableLiveData<Event<Resource<UpdateTagResponse>>> _updateTagResource;
    private List<List<String>> optionsSpinnerModels;
    private String tagID;
    private String tagPan;
    private final UpdateTagDatasource updateTagDatasource;
    private final LiveData<UpdateTagFormState> updateTagForm;
    private final LiveData<Event<Resource<UpdateTagResponse>>> updateTagResource;
    private String vehicleAlias;
    private String vehicleClass;
    private String vehicleColor;
    private String vehicleMake;
    private String vehicleModel;
    private String vehiclePlate;

    public UpdateTagViewModel(UpdateTagDatasource updateTagDatasource) {
        Intrinsics.checkNotNullParameter(updateTagDatasource, "updateTagDatasource");
        this.updateTagDatasource = updateTagDatasource;
        this.tagID = "";
        this.vehicleAlias = "";
        this.tagPan = "";
        this.vehicleClass = "";
        this.optionsSpinnerModels = new ArrayList();
        MutableLiveData<UpdateTagFormState> mutableLiveData = new MutableLiveData<>();
        this._updateTagForm = mutableLiveData;
        this.updateTagForm = mutableLiveData;
        MutableLiveData<Event<Resource<UpdateTagResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._updateTagResource = mutableLiveData2;
        this.updateTagResource = mutableLiveData2;
        mutableLiveData.setValue(new UpdateTagFormState(null, null, null, null, null, null, null, false, 127, null));
    }

    public final LiveData<UpdateTagFormState> getUpdateTagForm() {
        return this.updateTagForm;
    }

    public final LiveData<Event<Resource<UpdateTagResponse>>> getUpdateTagResource() {
        return this.updateTagResource;
    }

    public final String getTagID() {
        return this.tagID;
    }

    public final void setTagID(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.tagID, value)) {
            return;
        }
        this.tagID = value;
        updateDataChanged();
    }

    public final String getVehicleAlias() {
        return this.vehicleAlias;
    }

    public final void setVehicleAlias(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.vehicleAlias, value)) {
            return;
        }
        this.vehicleAlias = value;
        updateDataChanged();
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final List<List<String>> getOptionsSpinnerModels() {
        return this.optionsSpinnerModels;
    }

    public final void setOptionsSpinnerModels(List<List<String>> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.optionsSpinnerModels.addAll(value);
    }

    public final void setTagPan(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.tagPan, value)) {
            return;
        }
        this.tagPan = StringsKt.trim((CharSequence) value).toString();
        updateDataChanged();
    }

    public final String getVehicleClass() {
        return this.vehicleClass;
    }

    public final void setVehicleClass(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.vehicleClass, value)) {
            return;
        }
        this.vehicleClass = value;
        updateDataChanged();
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final void setVehicleMake(String value) {
        if (Intrinsics.areEqual(this.vehicleMake, value)) {
            return;
        }
        this.vehicleMake = value;
        updateDataChanged();
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final void setVehicleModel(String value) {
        if (Intrinsics.areEqual(this.vehicleModel, value)) {
            return;
        }
        this.vehicleModel = value;
        updateDataChanged();
    }

    public final String getVehicleColor() {
        return this.vehicleColor;
    }

    public final void setVehicleColor(String value) {
        if (Intrinsics.areEqual(this.vehicleColor, value)) {
            return;
        }
        this.vehicleColor = value;
        updateDataChanged();
    }

    public final String getVehiclePlate() {
        return this.vehiclePlate;
    }

    public final void setVehiclePlate(String value) {
        if (Intrinsics.areEqual(this.vehiclePlate, value)) {
            return;
        }
        this.vehiclePlate = value;
        updateDataChanged();
    }

    public final void updateTag() {
        this._updateTagResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UpdateTagViewModel$updateTag$1(this, null), 3, null);
    }

    private final void updateDataChanged() {
        if (!isVehicleAliasValid()) {
            this._updateTagForm.setValue(new UpdateTagFormState(Integer.valueOf(R.string.error_input), null, null, null, null, null, null, false, 254, null));
            return;
        }
        if (!isTagPanValid()) {
            this._updateTagForm.setValue(new UpdateTagFormState(null, Integer.valueOf(R.string.error_input_tag), null, null, null, null, null, false, 253, null));
        } else if (!isVehicleClassValid()) {
            this._updateTagForm.setValue(new UpdateTagFormState(null, null, Integer.valueOf(R.string.error_input_tag), null, null, null, null, false, 251, null));
        } else {
            this._updateTagForm.setValue(new UpdateTagFormState(null, null, null, null, null, null, null, true, 127, null));
        }
    }

    private final boolean isVehicleAliasValid() {
        return StringsKt.trim((CharSequence) this.vehicleAlias).toString().length() > 0;
    }

    private final boolean isTagPanValid() {
        return this.tagPan.length() > 0;
    }

    private final boolean isVehicleClassValid() {
        return this.vehicleClass.length() > 0;
    }
}
