package com.easytrip.user.cases.addresses.create;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.addresses.CreateAdresseDatasource;
import com.easytrip.user.core.models.addresses.create.CreateAddressResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.internal.ServerProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CreateAddressViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u0006\u0010\u001d\u001a\u00020\rJ\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020\rJ\u0006\u0010 \u001a\u00020\rJ\u0006\u0010!\u001a\u00020\rJ\u0006\u0010\"\u001a\u00020\rJ\u0006\u0010#\u001a\u00020\rJ\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\b\u0010*\u001a\u00020%H\u0002J\u000e\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\rJ\u000e\u0010-\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\rJ\u000e\u0010.\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\rJ\u000e\u0010/\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\rJ\u000e\u00100\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\rJ\u000e\u00101\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\rJ\u000e\u00102\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/easytrip/user/cases/addresses/create/CreateAddressViewModel;", "Landroidx/lifecycle/ViewModel;", "createAdresseDatasource", "Lcom/easytrip/user/core/datasource/addresses/CreateAdresseDatasource;", "(Lcom/easytrip/user/core/datasource/addresses/CreateAdresseDatasource;)V", "_createAddressForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/addresses/create/CreateAddressFormState;", "_createAddressResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addresses/create/CreateAddressResponse;", "address", "", "alias", "city", "createAddressForm", "Landroidx/lifecycle/LiveData;", "getCreateAddressForm", "()Landroidx/lifecycle/LiveData;", "createAddressResource", "getCreateAddressResource", "postcode", "references", ServerProtocol.DIALOG_PARAM_STATE, "suburb", "createAddress", "", "createAddressDataChanged", "getAddress", "getAlias", "getCity", "getPostcode", "getReferences", "getState", "getSuburb", "isAddressValid", "", "isAlaisValid", "isCityValid", "isPostcodeValid", "isStateValid", "isSuburbValid", "setAddress", "value", "setAlias", "setCity", "setPostcode", "setReferences", "setState", "setSuburb", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateAddressViewModel extends ViewModel {
    private final MutableLiveData<CreateAddressFormState> _createAddressForm;
    private final MutableLiveData<Event<Resource<CreateAddressResponse>>> _createAddressResource;
    private String address;
    private String alias;
    private String city;
    private final LiveData<CreateAddressFormState> createAddressForm;
    private final LiveData<Event<Resource<CreateAddressResponse>>> createAddressResource;
    private final CreateAdresseDatasource createAdresseDatasource;
    private String postcode;
    private String references;
    private String state;
    private String suburb;

    public CreateAddressViewModel(CreateAdresseDatasource createAdresseDatasource) {
        Intrinsics.checkNotNullParameter(createAdresseDatasource, "createAdresseDatasource");
        this.createAdresseDatasource = createAdresseDatasource;
        this.alias = "";
        this.address = "";
        this.postcode = "";
        this.state = "";
        this.city = "";
        this.suburb = "";
        this.references = "";
        MutableLiveData<CreateAddressFormState> mutableLiveData = new MutableLiveData<>();
        this._createAddressForm = mutableLiveData;
        this.createAddressForm = mutableLiveData;
        MutableLiveData<Event<Resource<CreateAddressResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._createAddressResource = mutableLiveData2;
        this.createAddressResource = mutableLiveData2;
        mutableLiveData.setValue(new CreateAddressFormState(null, null, null, null, null, null, null, false, 127, null));
    }

    public final LiveData<CreateAddressFormState> getCreateAddressForm() {
        return this.createAddressForm;
    }

    public final LiveData<Event<Resource<CreateAddressResponse>>> getCreateAddressResource() {
        return this.createAddressResource;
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
        createAddressDataChanged();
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
        createAddressDataChanged();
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
        createAddressDataChanged();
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
        createAddressDataChanged();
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
        createAddressDataChanged();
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
        createAddressDataChanged();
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

    public final void createAddress() {
        this._createAddressResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreateAddressViewModel$createAddress$1(this, null), 3, null);
    }

    private final void createAddressDataChanged() {
        if (!isAlaisValid()) {
            this._createAddressForm.setValue(new CreateAddressFormState(Integer.valueOf(R.string.error_input_alias), null, null, null, null, null, null, false, 254, null));
            return;
        }
        if (!isAddressValid()) {
            this._createAddressForm.setValue(new CreateAddressFormState(null, Integer.valueOf(R.string.error_input_address), null, null, null, null, null, false, 253, null));
            return;
        }
        if (!isPostcodeValid()) {
            this._createAddressForm.setValue(new CreateAddressFormState(null, null, Integer.valueOf(R.string.error_input_postcode), null, null, null, null, false, 251, null));
            return;
        }
        if (!isStateValid()) {
            this._createAddressForm.setValue(new CreateAddressFormState(null, null, null, Integer.valueOf(R.string.error_input_state), null, null, null, false, 247, null));
            return;
        }
        if (!isCityValid()) {
            this._createAddressForm.setValue(new CreateAddressFormState(null, null, null, null, Integer.valueOf(R.string.error_input_city), null, null, false, 239, null));
        } else if (!isSuburbValid()) {
            this._createAddressForm.setValue(new CreateAddressFormState(null, null, null, null, null, Integer.valueOf(R.string.error_input_suburb), null, false, 223, null));
        } else {
            this._createAddressForm.setValue(new CreateAddressFormState(null, null, null, null, null, null, null, true, 127, null));
        }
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
