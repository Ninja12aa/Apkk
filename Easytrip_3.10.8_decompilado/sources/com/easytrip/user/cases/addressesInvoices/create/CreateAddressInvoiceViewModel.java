package com.easytrip.user.cases.addressesInvoices.create;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.addressesInvoices.CreateAddressInvoiceDatasource;
import com.easytrip.user.core.models.addressesInvoices.create.CreateAddressInvoiceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.internal.ServerProtocol;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CreateAddressInvoiceViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0006\u0010 \u001a\u00020\rJ\u0006\u0010!\u001a\u00020\rJ\u0006\u0010\"\u001a\u00020\rJ\u0006\u0010#\u001a\u00020\rJ\u0006\u0010$\u001a\u00020\rJ\u0006\u0010%\u001a\u00020\rJ\u0006\u0010&\u001a\u00020\rJ\u0006\u0010'\u001a\u00020\rJ\u0006\u0010(\u001a\u00020\rJ\u0006\u0010)\u001a\u00020\rJ\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\b\u0010-\u001a\u00020+H\u0002J\b\u0010.\u001a\u00020+H\u0002J\b\u0010/\u001a\u00020+H\u0002J\b\u00100\u001a\u00020+H\u0002J\b\u00101\u001a\u00020+H\u0002J\b\u00102\u001a\u00020+H\u0002J\b\u00103\u001a\u00020+H\u0002J\u000e\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u00106\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u00107\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u00108\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u00109\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u0010:\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u0010;\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u0010<\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u0010=\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rJ\u000e\u0010>\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/easytrip/user/cases/addressesInvoices/create/CreateAddressInvoiceViewModel;", "Landroidx/lifecycle/ViewModel;", "createAdressInvoiceDatasource", "Lcom/easytrip/user/core/datasource/addressesInvoices/CreateAddressInvoiceDatasource;", "(Lcom/easytrip/user/core/datasource/addressesInvoices/CreateAddressInvoiceDatasource;)V", "_createAddressInvoiceForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/addressesInvoices/create/CreateAddressInvoiceFormState;", "_createAddressInvoiceResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addressesInvoices/create/CreateAddressInvoiceResponse;", "address", "", "businessName", "cfdi", "city", "createAddressInvoiceForm", "Landroidx/lifecycle/LiveData;", "getCreateAddressInvoiceForm", "()Landroidx/lifecycle/LiveData;", "createAddressInvoiceResource", "getCreateAddressInvoiceResource", "fiscalRegimen", "postcode", "references", "rfc", ServerProtocol.DIALOG_PARAM_STATE, "suburb", "createAddressInvoice", "", "createAddressInvoiceDataChanged", "getAddress", "getBusinessName", "getCfdi", "getCity", "getFiscalRegimes", "getPostcode", "getReferences", "getRfc", "getState", "getSuburb", "isAddressValid", "", "isBusinessNameValid", "isCfdiValid", "isCityValid", "isFiscalRegimesValid", "isPostcodeValid", "isRfcValid", "isStateValid", "isSuburbValid", "setAddress", "value", "setBusinessName", "setCfdi", "setCity", "setFiscalRegimes", "setPostcode", "setReferences", "setRfc", "setState", "setSuburb", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateAddressInvoiceViewModel extends ViewModel {
    private final MutableLiveData<CreateAddressInvoiceFormState> _createAddressInvoiceForm;
    private final MutableLiveData<Event<Resource<CreateAddressInvoiceResponse>>> _createAddressInvoiceResource;
    private String address;
    private String businessName;
    private String cfdi;
    private String city;
    private final LiveData<CreateAddressInvoiceFormState> createAddressInvoiceForm;
    private final LiveData<Event<Resource<CreateAddressInvoiceResponse>>> createAddressInvoiceResource;
    private final CreateAddressInvoiceDatasource createAdressInvoiceDatasource;
    private String fiscalRegimen;
    private String postcode;
    private String references;
    private String rfc;
    private String state;
    private String suburb;

    public CreateAddressInvoiceViewModel(CreateAddressInvoiceDatasource createAdressInvoiceDatasource) {
        Intrinsics.checkNotNullParameter(createAdressInvoiceDatasource, "createAdressInvoiceDatasource");
        this.createAdressInvoiceDatasource = createAdressInvoiceDatasource;
        this.businessName = "";
        this.rfc = "";
        this.fiscalRegimen = "";
        this.cfdi = "";
        this.address = "";
        this.references = "";
        this.postcode = "";
        this.state = "";
        this.city = "";
        this.suburb = "";
        MutableLiveData<CreateAddressInvoiceFormState> mutableLiveData = new MutableLiveData<>();
        this._createAddressInvoiceForm = mutableLiveData;
        this.createAddressInvoiceForm = mutableLiveData;
        MutableLiveData<Event<Resource<CreateAddressInvoiceResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._createAddressInvoiceResource = mutableLiveData2;
        this.createAddressInvoiceResource = mutableLiveData2;
        mutableLiveData.setValue(new CreateAddressInvoiceFormState(null, null, null, null, null, null, null, null, null, null, false, UcsErrorCode.CHECK_PKGNAME_CERTFP_ERROR, null));
    }

    public final LiveData<CreateAddressInvoiceFormState> getCreateAddressInvoiceForm() {
        return this.createAddressInvoiceForm;
    }

    public final LiveData<Event<Resource<CreateAddressInvoiceResponse>>> getCreateAddressInvoiceResource() {
        return this.createAddressInvoiceResource;
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public final void setBusinessName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.businessName, value)) {
            return;
        }
        this.businessName = StringsKt.trim((CharSequence) value).toString();
        createAddressInvoiceDataChanged();
    }

    public final String getRfc() {
        return this.rfc;
    }

    public final void setRfc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.rfc, value)) {
            return;
        }
        this.rfc = StringsKt.trim((CharSequence) value).toString();
        createAddressInvoiceDataChanged();
    }

    /* renamed from: getFiscalRegimes, reason: from getter */
    public final String getFiscalRegimen() {
        return this.fiscalRegimen;
    }

    public final void setFiscalRegimes(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.fiscalRegimen, value)) {
            return;
        }
        this.fiscalRegimen = StringsKt.trim((CharSequence) value).toString();
        createAddressInvoiceDataChanged();
    }

    public final String getCfdi() {
        return this.cfdi;
    }

    public final void setCfdi(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.cfdi, value)) {
            return;
        }
        this.cfdi = StringsKt.trim((CharSequence) value).toString();
        createAddressInvoiceDataChanged();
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
        createAddressInvoiceDataChanged();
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
        createAddressInvoiceDataChanged();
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
        createAddressInvoiceDataChanged();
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
        createAddressInvoiceDataChanged();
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
        createAddressInvoiceDataChanged();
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

    public final void createAddressInvoice() {
        this._createAddressInvoiceResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CreateAddressInvoiceViewModel$createAddressInvoice$1(this, null), 3, null);
    }

    private final void createAddressInvoiceDataChanged() {
        if (!isBusinessNameValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(Integer.valueOf(R.string.error_input_business), null, null, null, null, null, null, null, null, null, false, 2046, null));
            return;
        }
        if (!isRfcValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, Integer.valueOf(R.string.error_input_rfc), null, null, null, null, null, null, null, null, false, 2045, null));
            return;
        }
        if (!isFiscalRegimesValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, Integer.valueOf(R.string.error_input_fiscal_regimen), null, null, null, null, null, null, null, false, 2043, null));
            return;
        }
        if (!isCfdiValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, null, Integer.valueOf(R.string.error_input_cfdi), null, null, null, null, null, null, false, 2039, null));
            return;
        }
        if (!isAddressValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, null, null, Integer.valueOf(R.string.error_input_address), null, null, null, null, null, false, 2031, null));
            return;
        }
        if (!isPostcodeValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, null, null, null, Integer.valueOf(R.string.error_input_postcode), null, null, null, null, false, 2015, null));
            return;
        }
        if (!isStateValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, null, null, null, null, Integer.valueOf(R.string.error_input_state), null, null, null, false, 1983, null));
            return;
        }
        if (!isCityValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, null, null, null, null, null, Integer.valueOf(R.string.error_input_city), null, null, false, 1919, null));
        } else if (!isSuburbValid()) {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, null, null, null, null, null, null, Integer.valueOf(R.string.error_input_suburb), null, false, 1791, null));
        } else {
            this._createAddressInvoiceForm.setValue(new CreateAddressInvoiceFormState(null, null, null, null, null, null, null, null, null, null, true, UcsErrorCode.CHECK_PKGNAME_CERTFP_ERROR, null));
        }
    }

    private final boolean isBusinessNameValid() {
        return this.businessName.length() > 0;
    }

    private final boolean isRfcValid() {
        return this.rfc.length() > 0 && this.rfc.length() == 13;
    }

    private final boolean isFiscalRegimesValid() {
        return this.fiscalRegimen.length() > 0;
    }

    private final boolean isCfdiValid() {
        return this.cfdi.length() > 0;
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
