package com.easytrip.user.cases.addressesInvoices.update;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.addressesInvoices.UpdateAddressInvoiceDatasource;
import com.easytrip.user.core.models.addressesInvoices.update.UpdateAddressInvoiceResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.internal.ServerProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: UpdateAddressInvoiceViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020\rJ\u0006\u0010 \u001a\u00020\rJ\u0006\u0010!\u001a\u00020\rJ\u0006\u0010\"\u001a\u00020\rJ\u0006\u0010#\u001a\u00020\rJ\u0006\u0010$\u001a\u00020\rJ\u0006\u0010%\u001a\u00020\rJ\u0006\u0010&\u001a\u00020\rJ\u0006\u0010'\u001a\u00020\rJ\u0006\u0010(\u001a\u00020\rJ\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020*H\u0002J\b\u0010,\u001a\u00020*H\u0002J\b\u0010-\u001a\u00020*H\u0002J\b\u0010.\u001a\u00020*H\u0002J\b\u0010/\u001a\u00020*H\u0002J\b\u00100\u001a\u00020*H\u0002J\b\u00101\u001a\u00020*H\u0002J\b\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020*H\u0002J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u00107\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u00108\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u00109\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u0010:\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u0010;\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u0010<\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u0010=\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u0010>\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u0010?\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u000e\u0010@\u001a\u0002052\u0006\u00106\u001a\u00020\rJ\u0006\u0010A\u001a\u000205J\b\u0010B\u001a\u000205H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001b¨\u0006C"}, d2 = {"Lcom/easytrip/user/cases/addressesInvoices/update/UpdateAddressInvoiceViewModel;", "Landroidx/lifecycle/ViewModel;", "updateAddressInvoiceDatasource", "Lcom/easytrip/user/core/datasource/addressesInvoices/UpdateAddressInvoiceDatasource;", "(Lcom/easytrip/user/core/datasource/addressesInvoices/UpdateAddressInvoiceDatasource;)V", "_updateAddressInvoiceForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/addressesInvoices/update/UpdateAddressInvoiceFormState;", "_updateAddressInvoiceResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/addressesInvoices/update/UpdateAddressInvoiceResponse;", "address", "", "businessName", "cfdi", "city", "fiscalRegimen", "newRfc", "postcode", "references", "rfcId", ServerProtocol.DIALOG_PARAM_STATE, "suburb", "updateAddressInvoiceForm", "Landroidx/lifecycle/LiveData;", "getUpdateAddressInvoiceForm", "()Landroidx/lifecycle/LiveData;", "updateAddressInvoiceResource", "getUpdateAddressInvoiceResource", "getAddress", "getBusinessName", "getCfdi", "getCity", "getFiscalRegimen", "getNewRfc", "getPostcode", "getReferences", "getRfcId", "getState", "getSuburb", "isAddressValid", "", "isBusinessNameValid", "isCfdiValid", "isCityValid", "isFiscalRegimenValid", "isNewRfcValid", "isPostcodeValid", "isRfcIdValid", "isStateValid", "isSuburbValid", "setAddress", "", "value", "setBusinessName", "setCfdi", "setCity", "setFiscalRegimen", "setNewRfc", "setPostcode", "setReferences", "setRfcId", "setState", "setSuburb", "updateAddressInvoice", "updateAddressInvoiceDataChanged", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UpdateAddressInvoiceViewModel extends ViewModel {
    private final MutableLiveData<UpdateAddressInvoiceFormState> _updateAddressInvoiceForm;
    private final MutableLiveData<Event<Resource<UpdateAddressInvoiceResponse>>> _updateAddressInvoiceResource;
    private String address;
    private String businessName;
    private String cfdi;
    private String city;
    private String fiscalRegimen;
    private String newRfc;
    private String postcode;
    private String references;
    private String rfcId;
    private String state;
    private String suburb;
    private final UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource;
    private final LiveData<UpdateAddressInvoiceFormState> updateAddressInvoiceForm;
    private final LiveData<Event<Resource<UpdateAddressInvoiceResponse>>> updateAddressInvoiceResource;

    public UpdateAddressInvoiceViewModel(UpdateAddressInvoiceDatasource updateAddressInvoiceDatasource) {
        Intrinsics.checkNotNullParameter(updateAddressInvoiceDatasource, "updateAddressInvoiceDatasource");
        this.updateAddressInvoiceDatasource = updateAddressInvoiceDatasource;
        this.rfcId = "";
        this.businessName = "";
        this.newRfc = "";
        this.fiscalRegimen = "";
        this.cfdi = "";
        this.address = "";
        this.postcode = "";
        this.state = "";
        this.city = "";
        this.suburb = "";
        this.references = "";
        MutableLiveData<UpdateAddressInvoiceFormState> mutableLiveData = new MutableLiveData<>();
        this._updateAddressInvoiceForm = mutableLiveData;
        this.updateAddressInvoiceForm = mutableLiveData;
        MutableLiveData<Event<Resource<UpdateAddressInvoiceResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._updateAddressInvoiceResource = mutableLiveData2;
        this.updateAddressInvoiceResource = mutableLiveData2;
        mutableLiveData.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, null, null, null, null, null, null, null, false, 2047, null));
    }

    public final LiveData<UpdateAddressInvoiceFormState> getUpdateAddressInvoiceForm() {
        return this.updateAddressInvoiceForm;
    }

    public final LiveData<Event<Resource<UpdateAddressInvoiceResponse>>> getUpdateAddressInvoiceResource() {
        return this.updateAddressInvoiceResource;
    }

    public final String getRfcId() {
        return this.rfcId;
    }

    public final void setRfcId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.rfcId, value)) {
            return;
        }
        this.rfcId = StringsKt.trim((CharSequence) value).toString();
        updateAddressInvoiceDataChanged();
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
        updateAddressInvoiceDataChanged();
    }

    public final String getNewRfc() {
        return this.newRfc;
    }

    public final void setNewRfc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.newRfc, value)) {
            return;
        }
        this.newRfc = StringsKt.trim((CharSequence) value).toString();
        updateAddressInvoiceDataChanged();
    }

    public final String getFiscalRegimen() {
        return this.fiscalRegimen;
    }

    public final void setFiscalRegimen(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.fiscalRegimen, value)) {
            return;
        }
        this.fiscalRegimen = StringsKt.trim((CharSequence) value).toString();
        updateAddressInvoiceDataChanged();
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
        updateAddressInvoiceDataChanged();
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
        updateAddressInvoiceDataChanged();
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
        updateAddressInvoiceDataChanged();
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
        updateAddressInvoiceDataChanged();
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
        updateAddressInvoiceDataChanged();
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
        updateAddressInvoiceDataChanged();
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

    public final void updateAddressInvoice() {
        this._updateAddressInvoiceResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new UpdateAddressInvoiceViewModel$updateAddressInvoice$1(this, null), 3, null);
    }

    private final void updateAddressInvoiceDataChanged() {
        if (!isRfcIdValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(Integer.valueOf(R.string.error_input_address_id_invoice), null, null, null, null, null, null, null, null, null, null, false, 4094, null));
            return;
        }
        if (!isBusinessNameValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, Integer.valueOf(R.string.error_input_business), null, null, null, null, null, null, null, null, null, false, 4093, null));
            return;
        }
        if (!isNewRfcValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, Integer.valueOf(R.string.error_input_rfc), null, null, null, null, null, null, null, null, false, 4091, null));
            return;
        }
        if (!isFiscalRegimenValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, Integer.valueOf(R.string.error_input_fiscal_regimen), null, null, null, null, null, null, null, false, 4087, null));
            return;
        }
        if (!isCfdiValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, Integer.valueOf(R.string.error_input_cfdi), null, null, null, null, null, null, false, 4079, null));
            return;
        }
        if (!isAddressValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, null, Integer.valueOf(R.string.error_input_address), null, null, null, null, null, false, 4063, null));
            return;
        }
        if (!isPostcodeValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, null, null, Integer.valueOf(R.string.error_input_postcode), null, null, null, null, false, 4031, null));
            return;
        }
        if (!isStateValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, null, null, null, Integer.valueOf(R.string.error_input_state), null, null, null, false, 3967, null));
            return;
        }
        if (!isCityValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, null, null, null, null, Integer.valueOf(R.string.error_input_city), null, null, false, 3839, null));
        } else if (!isSuburbValid()) {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, null, null, null, null, null, Integer.valueOf(R.string.error_input_suburb), null, false, 3583, null));
        } else {
            this._updateAddressInvoiceForm.setValue(new UpdateAddressInvoiceFormState(null, null, null, null, null, null, null, null, null, null, null, true, 2047, null));
        }
    }

    private final boolean isRfcIdValid() {
        return this.rfcId.length() > 0;
    }

    private final boolean isBusinessNameValid() {
        return this.businessName.length() > 0;
    }

    private final boolean isNewRfcValid() {
        return this.newRfc.length() > 0 && this.newRfc.length() == 13;
    }

    private final boolean isFiscalRegimenValid() {
        return this.cfdi.length() > 0;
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
