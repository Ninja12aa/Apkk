package com.easytrip.user.cases.addresses.update;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.addresses.EditAddressesDatasource;
import com.easytrip.user.core.models.addresses.update.UpdateAddressResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.internal.ServerProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: EditAddressViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\rJ\u0006\u0010\u001c\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\rJ\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020\rJ\u0006\u0010 \u001a\u00020\rJ\u0006\u0010!\u001a\u00020\rJ\u0006\u0010\"\u001a\u00020\rJ\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020$H\u0002J\b\u0010(\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020$H\u0002J\b\u0010*\u001a\u00020$H\u0002J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u000e\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u000e\u0010/\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u000e\u00100\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u000e\u00101\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u000e\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u000e\u00103\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u000e\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020\rJ\u0006\u00105\u001a\u00020,J\b\u00106\u001a\u00020,H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u00067"}, d2 = {"Lcom/easytrip/user/cases/addresses/update/EditAddressViewModel;", "Landroidx/lifecycle/ViewModel;", "editAddressesDatasource", "Lcom/easytrip/user/core/datasource/addresses/EditAddressesDatasource;", "(Lcom/easytrip/user/core/datasource/addresses/EditAddressesDatasource;)V", "_editAddressForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/addresses/update/UpdateAddressFormState;", "_updateAddressResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addresses/update/UpdateAddressResponse;", "address", "", "addressId", "alias", "city", "editAddressForm", "Landroidx/lifecycle/LiveData;", "getEditAddressForm", "()Landroidx/lifecycle/LiveData;", "postcode", "references", ServerProtocol.DIALOG_PARAM_STATE, "suburb", "updateAddressResource", "getUpdateAddressResource", "getAddress", "getAddressId", "getAlias", "getCity", "getPostcode", "getReferences", "getState", "getSuburb", "isAddressIdValid", "", "isAddressValid", "isAlaisValid", "isCityValid", "isPostcodeValid", "isStateValid", "isSuburbValid", "setAddress", "", "value", "setAddressId", "setAlias", "setCity", "setPostcode", "setReferences", "setState", "setSuburb", "updateAddress", "updateAddressDataChanged", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EditAddressViewModel extends ViewModel {
    private final MutableLiveData<UpdateAddressFormState> _editAddressForm;
    private final MutableLiveData<Event<Resource<UpdateAddressResponse>>> _updateAddressResource;
    private String address;
    private String addressId;
    private String alias;
    private String city;
    private final LiveData<UpdateAddressFormState> editAddressForm;
    private final EditAddressesDatasource editAddressesDatasource;
    private String postcode;
    private String references;
    private String state;
    private String suburb;
    private final LiveData<Event<Resource<UpdateAddressResponse>>> updateAddressResource;

    public EditAddressViewModel(EditAddressesDatasource editAddressesDatasource) {
        Intrinsics.checkNotNullParameter(editAddressesDatasource, "editAddressesDatasource");
        this.editAddressesDatasource = editAddressesDatasource;
        this.addressId = "";
        this.alias = "";
        this.address = "";
        this.postcode = "";
        this.state = "";
        this.city = "";
        this.suburb = "";
        this.references = "";
        MutableLiveData<UpdateAddressFormState> mutableLiveData = new MutableLiveData<>();
        this._editAddressForm = mutableLiveData;
        this.editAddressForm = mutableLiveData;
        MutableLiveData<Event<Resource<UpdateAddressResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._updateAddressResource = mutableLiveData2;
        this.updateAddressResource = mutableLiveData2;
        mutableLiveData.setValue(new UpdateAddressFormState(null, null, null, null, null, null, null, null, false, 255, null));
    }

    public final LiveData<UpdateAddressFormState> getEditAddressForm() {
        return this.editAddressForm;
    }

    public final LiveData<Event<Resource<UpdateAddressResponse>>> getUpdateAddressResource() {
        return this.updateAddressResource;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final void setAddressId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.addressId, value)) {
            return;
        }
        this.addressId = StringsKt.trim((CharSequence) value).toString();
        updateAddressDataChanged();
    }

    public final String getAlias() {
        return this.alias;
    }

    public final void setAlias(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.alias, value)) {
            return;
        }
        this.alias = StringsKt.trim((CharSequence) value).toString();
        updateAddressDataChanged();
    }

    public final String getAddress() {
        return this.address;
    }

    public final void setAddress(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.address, value)) {
            return;
        }
        this.address = value;
        updateAddressDataChanged();
    }

    public final String getPostcode() {
        return this.postcode;
    }

    public final void setPostcode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.postcode, value)) {
            return;
        }
        this.postcode = value;
        updateAddressDataChanged();
    }

    public final String getState() {
        return this.state;
    }

    public final void setState(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.state, value)) {
            return;
        }
        this.state = value;
        updateAddressDataChanged();
    }

    public final String getCity() {
        return this.city;
    }

    public final void setCity(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.city, value)) {
            return;
        }
        this.city = value;
        updateAddressDataChanged();
    }

    public final String getSuburb() {
        return this.suburb;
    }

    public final void setSuburb(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.suburb, value)) {
            return;
        }
        this.suburb = value;
        updateAddressDataChanged();
    }

    public final String getReferences() {
        return this.references;
    }

    public final void setReferences(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.references, value)) {
            return;
        }
        this.references = value;
    }

    public final void updateAddress() {
        this._updateAddressResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new EditAddressViewModel$updateAddress$1(this, null), 3, null);
    }

    private final void updateAddressDataChanged() {
        if (!isAddressIdValid()) {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, null, Integer.valueOf(R.string.error_input_address_id), null, null, null, null, null, false, TypedValues.PositionType.TYPE_PERCENT_Y, null));
            return;
        }
        if (!isAlaisValid()) {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, Integer.valueOf(R.string.error_input_alias), null, null, null, null, null, null, false, 509, null));
            return;
        }
        if (!isAddressValid()) {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, null, Integer.valueOf(R.string.error_input_address), null, null, null, null, null, false, TypedValues.PositionType.TYPE_PERCENT_Y, null));
            return;
        }
        if (!isPostcodeValid()) {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, null, null, Integer.valueOf(R.string.error_input_postcode), null, null, null, null, false, 503, null));
            return;
        }
        if (!isStateValid()) {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, null, null, null, Integer.valueOf(R.string.error_input_state), null, null, null, false, 495, null));
            return;
        }
        if (!isCityValid()) {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, null, null, null, null, Integer.valueOf(R.string.error_input_city), null, null, false, 479, null));
        } else if (!isSuburbValid()) {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, null, null, null, null, null, Integer.valueOf(R.string.error_input_suburb), null, false, 447, null));
        } else {
            this._editAddressForm.setValue(new UpdateAddressFormState(null, null, null, null, null, null, null, null, true, 255, null));
        }
    }

    private final boolean isAddressIdValid() {
        return this.addressId.length() > 0;
    }

    private final boolean isAlaisValid() {
        return this.alias.length() > 0;
    }

    private final boolean isAddressValid() {
        return this.address.length() > 0;
    }

    private final boolean isPostcodeValid() {
        return this.postcode.length() > 0;
    }

    private final boolean isStateValid() {
        return this.state.length() > 0;
    }

    private final boolean isCityValid() {
        return this.city.length() > 0;
    }

    private final boolean isSuburbValid() {
        return this.suburb.length() > 0;
    }
}
