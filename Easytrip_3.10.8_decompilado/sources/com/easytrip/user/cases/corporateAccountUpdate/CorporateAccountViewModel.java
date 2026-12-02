package com.easytrip.user.cases.corporateAccountUpdate;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.corporateAccountUpdate.CorporateAccountDatasource;
import com.easytrip.user.core.models.CorporativeAccountUpdateResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: CorporateAccountViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\rJ\u0006\u0010\u0019\u001a\u00020\rJ\u0006\u0010\u001a\u001a\u00020\rJ\u0006\u0010\u001b\u001a\u00020\rJ\u0006\u0010\u001c\u001a\u00020\rJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\b\u0010#\u001a\u00020$H\u0002J\u000e\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\rJ\u000e\u0010'\u001a\u00020$2\u0006\u0010&\u001a\u00020\rJ\u000e\u0010(\u001a\u00020$2\u0006\u0010&\u001a\u00020\rJ\u000e\u0010)\u001a\u00020$2\u0006\u0010&\u001a\u00020\rJ\u000e\u0010*\u001a\u00020$2\u0006\u0010&\u001a\u00020\rJ\u0006\u0010+\u001a\u00020$R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/easytrip/user/cases/corporateAccountUpdate/CorporateAccountViewModel;", "Landroidx/lifecycle/ViewModel;", "corporateAccountDatasource", "Lcom/easytrip/user/core/datasource/corporateAccountUpdate/CorporateAccountDatasource;", "(Lcom/easytrip/user/core/datasource/corporateAccountUpdate/CorporateAccountDatasource;)V", "_corporateAccountForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/corporateAccountUpdate/CorporateAccountFormState;", "_corporateAccountResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/CorporativeAccountUpdateResponse;", "businessType", "", "contact", "corporateAccountForm", "Landroidx/lifecycle/LiveData;", "getCorporateAccountForm", "()Landroidx/lifecycle/LiveData;", "corporateAccountResource", "getCorporateAccountResource", "designation", "phone", "rfc", "getBusinessType", "getContact", "getDesignation", "getPhone", "getRfc", "isBusinessTypeValid", "", "isContactValid", "isDesignationValid", "isPhoneValid", "isRfcValid", "personalAccountUpdateDataChanged", "", "setBusinessType", "value", "setContact", "setDesignation", "setPhone", "setRfc", "updateCorporativeAccount", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CorporateAccountViewModel extends ViewModel {
    private final MutableLiveData<CorporateAccountFormState> _corporateAccountForm;
    private final MutableLiveData<Event<Resource<CorporativeAccountUpdateResponse>>> _corporateAccountResource;
    private String businessType;
    private String contact;
    private final CorporateAccountDatasource corporateAccountDatasource;
    private final LiveData<CorporateAccountFormState> corporateAccountForm;
    private final LiveData<Event<Resource<CorporativeAccountUpdateResponse>>> corporateAccountResource;
    private String designation;
    private String phone;
    private String rfc;

    public CorporateAccountViewModel(CorporateAccountDatasource corporateAccountDatasource) {
        Intrinsics.checkNotNullParameter(corporateAccountDatasource, "corporateAccountDatasource");
        this.corporateAccountDatasource = corporateAccountDatasource;
        this.designation = "";
        this.rfc = "";
        this.contact = "";
        this.businessType = "";
        this.phone = "";
        MutableLiveData<CorporateAccountFormState> mutableLiveData = new MutableLiveData<>();
        this._corporateAccountForm = mutableLiveData;
        this.corporateAccountForm = mutableLiveData;
        MutableLiveData<Event<Resource<CorporativeAccountUpdateResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._corporateAccountResource = mutableLiveData2;
        this.corporateAccountResource = mutableLiveData2;
        mutableLiveData.setValue(new CorporateAccountFormState(null, null, null, null, null, false, 31, null));
    }

    public final LiveData<CorporateAccountFormState> getCorporateAccountForm() {
        return this.corporateAccountForm;
    }

    public final LiveData<Event<Resource<CorporativeAccountUpdateResponse>>> getCorporateAccountResource() {
        return this.corporateAccountResource;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final void setPhone(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.phone, value)) {
            return;
        }
        this.phone = value;
        personalAccountUpdateDataChanged();
    }

    public final String getDesignation() {
        return this.designation;
    }

    public final void setDesignation(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.designation, value)) {
            return;
        }
        this.designation = StringsKt.trim((CharSequence) value).toString();
        personalAccountUpdateDataChanged();
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final void setBusinessType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.businessType, value)) {
            return;
        }
        this.businessType = value;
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
        personalAccountUpdateDataChanged();
    }

    public final String getContact() {
        return this.contact;
    }

    public final void setContact(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.contact, value)) {
            return;
        }
        this.contact = value;
        personalAccountUpdateDataChanged();
    }

    public final void updateCorporativeAccount() {
        this._corporateAccountResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CorporateAccountViewModel$updateCorporativeAccount$1(this, null), 3, null);
    }

    private final void personalAccountUpdateDataChanged() {
        if (!isDesignationValid()) {
            this._corporateAccountForm.setValue(new CorporateAccountFormState(null, null, Integer.valueOf(R.string.error_input_physical_person), null, null, false, 59, null));
            return;
        }
        if (!isRfcValid()) {
            this._corporateAccountForm.setValue(new CorporateAccountFormState(null, Integer.valueOf(R.string.error_input_rfc), null, null, null, false, 61, null));
            return;
        }
        if (!isContactValid()) {
            this._corporateAccountForm.setValue(new CorporateAccountFormState(null, null, null, Integer.valueOf(R.string.error_input_legal_representative), null, false, 55, null));
            return;
        }
        if (!isBusinessTypeValid()) {
            this._corporateAccountForm.setValue(new CorporateAccountFormState(null, null, null, null, Integer.valueOf(R.string.error_input_bussiness_type), false, 47, null));
        } else if (!isPhoneValid()) {
            this._corporateAccountForm.setValue(new CorporateAccountFormState(Integer.valueOf(R.string.error_input_phone), null, null, null, null, false, 62, null));
        } else {
            this._corporateAccountForm.setValue(new CorporateAccountFormState(null, null, null, null, null, true, 31, null));
        }
    }

    private final boolean isDesignationValid() {
        return this.designation.length() > 0;
    }

    private final boolean isRfcValid() {
        return this.rfc.length() > 0 && this.rfc.length() == 13;
    }

    private final boolean isContactValid() {
        return this.contact.length() > 0;
    }

    private final boolean isBusinessTypeValid() {
        return this.businessType.length() > 0;
    }

    private final boolean isPhoneValid() {
        return this.phone.length() > 0 && this.phone.length() >= 10;
    }
}
