package com.easytrip.user.cases.activeNewTag;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.datasource.activeNewTag.ActiveNewTagDatasource;
import com.easytrip.user.core.models.ActiveNewTagResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: ActiveNewTagViewModel.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001f\u001a\u00020 J\b\u0010!\u001a\u00020 H\u0002J\u0006\u0010\"\u001a\u00020 J\u0006\u0010#\u001a\u00020\u0015J\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00180\u0017J\u0006\u0010%\u001a\u00020\u0015J\u0006\u0010&\u001a\u00020\u0015J\b\u0010'\u001a\u0004\u0018\u00010\u0015J\b\u0010(\u001a\u0004\u0018\u00010\u0015J\b\u0010)\u001a\u0004\u0018\u00010\u0015J\b\u0010*\u001a\u0004\u0018\u00010\u0015J\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020,H\u0002J\u000e\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020\u0015J\u001a\u00101\u001a\u00020 2\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00180\u0017J\u000e\u00102\u001a\u00020 2\u0006\u00100\u001a\u00020\u0015J\u000e\u00103\u001a\u00020 2\u0006\u00100\u001a\u00020\u0015J\u0010\u00104\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u00010\u0015J\u0010\u00105\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u00010\u0015J\u0010\u00106\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u00010\u0015J\u0010\u00107\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u00010\u0015R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/easytrip/user/cases/activeNewTag/ActiveNewTagViewModel;", "Landroidx/lifecycle/ViewModel;", "activeNewTagDatasource", "Lcom/easytrip/user/core/datasource/activeNewTag/ActiveNewTagDatasource;", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "(Lcom/easytrip/user/core/datasource/activeNewTag/ActiveNewTagDatasource;Lcom/easytrip/user/core/data/ReviewAppManager;)V", "_activeNewTagForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/activeNewTag/ActiveNewTagFormState;", "_activeNewTagResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/ActiveNewTagResponse;", "activeNewTagForm", "Landroidx/lifecycle/LiveData;", "getActiveNewTagForm", "()Landroidx/lifecycle/LiveData;", "activeNewTagResource", "getActiveNewTagResource", "categoryCar", "", "optionsSpinnerModels", "", "", "tagPan", "vehicleAlias", "vehicleColor", "vehicleMake", "vehicleModel", "vehiclePlate", "activeNewTag", "", "activeNewTagDataChanged", "activeNewTagFormDataInvalid", "getCategoryCar", "getOptionsSpinnerModels", "getTagPan", "getVehicleAlias", "getVehicleColor", "getVehicleMake", "getVehicleModel", "getVehiclePlate", "isCategoryCarValid", "", "isTagPanValid", "isVehicleAliasValid", "setCategoryCar", "value", "setOptionsSpinnerModels", "setTagPan", "setVehicleAlias", "setVehicleColor", "setVehicleMake", "setVehicleModel", "setVehiclePlate", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ActiveNewTagViewModel extends ViewModel {
    private final MutableLiveData<ActiveNewTagFormState> _activeNewTagForm;
    private final MutableLiveData<Event<Resource<ActiveNewTagResponse>>> _activeNewTagResource;
    private final ActiveNewTagDatasource activeNewTagDatasource;
    private final LiveData<ActiveNewTagFormState> activeNewTagForm;
    private final LiveData<Event<Resource<ActiveNewTagResponse>>> activeNewTagResource;
    private String categoryCar;
    private List<List<String>> optionsSpinnerModels;
    private final ReviewAppManager reviewAppManager;
    private String tagPan;
    private String vehicleAlias;
    private String vehicleColor;
    private String vehicleMake;
    private String vehicleModel;
    private String vehiclePlate;

    public ActiveNewTagViewModel(ActiveNewTagDatasource activeNewTagDatasource, ReviewAppManager reviewAppManager) {
        Intrinsics.checkNotNullParameter(activeNewTagDatasource, "activeNewTagDatasource");
        Intrinsics.checkNotNullParameter(reviewAppManager, "reviewAppManager");
        this.activeNewTagDatasource = activeNewTagDatasource;
        this.reviewAppManager = reviewAppManager;
        this.vehicleAlias = "";
        this.tagPan = "";
        this.categoryCar = "";
        this.optionsSpinnerModels = new ArrayList();
        MutableLiveData<ActiveNewTagFormState> mutableLiveData = new MutableLiveData<>();
        this._activeNewTagForm = mutableLiveData;
        this.activeNewTagForm = mutableLiveData;
        MutableLiveData<Event<Resource<ActiveNewTagResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._activeNewTagResource = mutableLiveData2;
        this.activeNewTagResource = mutableLiveData2;
        mutableLiveData.setValue(new ActiveNewTagFormState(null, null, null, false, 7, null));
    }

    public final LiveData<ActiveNewTagFormState> getActiveNewTagForm() {
        return this.activeNewTagForm;
    }

    public final LiveData<Event<Resource<ActiveNewTagResponse>>> getActiveNewTagResource() {
        return this.activeNewTagResource;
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
        activeNewTagDataChanged();
    }

    public final String getTagPan() {
        return this.tagPan;
    }

    public final void setTagPan(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.tagPan, value)) {
            return;
        }
        this.tagPan = StringsKt.trim((CharSequence) value).toString();
        activeNewTagDataChanged();
    }

    public final String getCategoryCar() {
        return this.categoryCar;
    }

    public final void setCategoryCar(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.categoryCar, value)) {
            return;
        }
        this.categoryCar = StringsKt.trim((CharSequence) value).toString();
        activeNewTagDataChanged();
    }

    public final List<List<String>> getOptionsSpinnerModels() {
        return this.optionsSpinnerModels;
    }

    public final void setOptionsSpinnerModels(List<List<String>> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.optionsSpinnerModels.addAll(value);
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final void setVehicleMake(String value) {
        if (Intrinsics.areEqual(this.vehicleMake, value)) {
            return;
        }
        this.vehicleMake = value;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final void setVehicleModel(String value) {
        if (Intrinsics.areEqual(this.vehicleModel, value)) {
            return;
        }
        this.vehicleModel = value;
    }

    public final String getVehicleColor() {
        return this.vehicleColor;
    }

    public final void setVehicleColor(String value) {
        if (Intrinsics.areEqual(this.vehicleColor, value)) {
            return;
        }
        this.vehicleColor = value;
    }

    public final String getVehiclePlate() {
        return this.vehiclePlate;
    }

    public final void setVehiclePlate(String value) {
        if (Intrinsics.areEqual(this.vehiclePlate, value)) {
            return;
        }
        this.vehiclePlate = value;
    }

    public final void activeNewTagFormDataInvalid() {
        this._activeNewTagForm.setValue(new ActiveNewTagFormState(null, null, null, false, 7, null));
    }

    public final void activeNewTag() {
        this._activeNewTagResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ActiveNewTagViewModel$activeNewTag$1(this, null), 3, null);
    }

    private final void activeNewTagDataChanged() {
        if (!isTagPanValid()) {
            this._activeNewTagForm.setValue(new ActiveNewTagFormState(Integer.valueOf(R.string.error_input_tag), null, null, false, 14, null));
            return;
        }
        if (!isVehicleAliasValid()) {
            this._activeNewTagForm.setValue(new ActiveNewTagFormState(null, Integer.valueOf(R.string.error_input), null, false, 13, null));
        } else if (!isCategoryCarValid()) {
            this._activeNewTagForm.setValue(new ActiveNewTagFormState(null, null, Integer.valueOf(R.string.error_input), false, 11, null));
        } else {
            this._activeNewTagForm.setValue(new ActiveNewTagFormState(null, null, null, true, 7, null));
        }
    }

    private final boolean isTagPanValid() {
        return this.tagPan.length() > 0 && this.tagPan.length() == 13;
    }

    private final boolean isVehicleAliasValid() {
        return StringsKt.trim((CharSequence) this.vehicleAlias).toString().length() > 0;
    }

    private final boolean isCategoryCarValid() {
        return StringsKt.trim((CharSequence) this.categoryCar).toString().length() > 0;
    }
}
