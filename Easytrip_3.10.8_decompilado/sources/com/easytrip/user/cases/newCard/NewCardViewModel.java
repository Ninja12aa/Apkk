package com.easytrip.user.cases.newCard;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.newCard.NewCardDatasource;
import com.easytrip.user.core.models.NewCardResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.facebook.internal.ServerProtocol;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import j$.time.LocalDateTime;
import j$.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: NewCardViewModel.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010%\u001a\u00020\u0010J\u0006\u0010&\u001a\u00020\u0010J\u0006\u0010'\u001a\u00020\u0010J\u0006\u0010(\u001a\u00020\u0010J\u0006\u0010)\u001a\u00020\u0010J\u0006\u0010*\u001a\u00020\u0010J\u0006\u0010+\u001a\u00020\u0010J\b\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020-H\u0002J\b\u0010/\u001a\u00020-H\u0002J\b\u00100\u001a\u00020-H\u0002J\b\u00101\u001a\u00020-H\u0002J\b\u00102\u001a\u00020-H\u0002J\b\u00103\u001a\u00020-H\u0002J\b\u00104\u001a\u00020-H\u0002J\b\u00105\u001a\u00020-H\u0002J\b\u00106\u001a\u00020-H\u0002J\b\u00107\u001a\u00020-H\u0002J\b\u00108\u001a\u00020!H\u0002J\u000e\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010;\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010<\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010=\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010>\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010?\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010@\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010A\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010B\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010J\u000e\u0010C\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0010R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/easytrip/user/cases/newCard/NewCardViewModel;", "Landroidx/lifecycle/ViewModel;", "newCardDatasource", "Lcom/easytrip/user/core/datasource/newCard/NewCardDatasource;", "(Lcom/easytrip/user/core/datasource/newCard/NewCardDatasource;)V", "_newCardForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/newCard/NewCardFormStateData;", "_newCardResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/NewCardResponse;", "actualMonth", "", "actualYear", "address", "", "city", "country", "cvc", "expMonth", "expYear", "name", "newCardForm", "Landroidx/lifecycle/LiveData;", "getNewCardForm", "()Landroidx/lifecycle/LiveData;", "newCardResource", "getNewCardResource", "number", ServerProtocol.DIALOG_PARAM_STATE, "zipCode", "createNewCard", "", "getAddress", "getCity", "getCountry", "getCvc", "getExpMonth", "getExpYear", "getName", "getNumber", "getState", "getZipCode", "isAddressValid", "", "isCityValid", "isCountryValid", "isCvcValid", "isExpMonthAndYearValid", "isExpMonthValid", "isExpYearValid", "isNumberValid", "isStateValid", "isUserNameValid", "isZipCodeValid", "newCardDataChanged", "setAddress", "value", "setCity", "setCountry", "setCvc", "setExpMonth", "setExpYear", "setName", "setNumber", "setState", "setZipCode", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NewCardViewModel extends ViewModel {
    private final MutableLiveData<NewCardFormStateData> _newCardForm;
    private final MutableLiveData<Event<Resource<NewCardResponse>>> _newCardResource;
    private final int actualMonth;
    private final int actualYear;
    private String address;
    private String city;
    private String country;
    private String cvc;
    private String expMonth;
    private String expYear;
    private String name;
    private final NewCardDatasource newCardDatasource;
    private final LiveData<NewCardFormStateData> newCardForm;
    private final LiveData<Event<Resource<NewCardResponse>>> newCardResource;
    private String number;
    private String state;
    private String zipCode;

    public NewCardViewModel(NewCardDatasource newCardDatasource) {
        Intrinsics.checkNotNullParameter(newCardDatasource, "newCardDatasource");
        this.newCardDatasource = newCardDatasource;
        this.name = "";
        this.number = "";
        this.expMonth = "";
        this.expYear = "";
        this.cvc = "";
        this.address = "";
        this.city = "";
        this.state = "";
        this.zipCode = "";
        this.country = "";
        String format = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM"));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        this.actualMonth = Integer.parseInt(format);
        String format2 = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yy"));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        this.actualYear = Integer.parseInt(format2);
        MutableLiveData<NewCardFormStateData> mutableLiveData = new MutableLiveData<>();
        this._newCardForm = mutableLiveData;
        this.newCardForm = mutableLiveData;
        MutableLiveData<Event<Resource<NewCardResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._newCardResource = mutableLiveData2;
        this.newCardResource = mutableLiveData2;
        mutableLiveData.setValue(new NewCardFormStateData(null, null, null, null, null, null, null, null, null, null, false, UcsErrorCode.CHECK_PKGNAME_CERTFP_ERROR, null));
    }

    public final LiveData<NewCardFormStateData> getNewCardForm() {
        return this.newCardForm;
    }

    public final LiveData<Event<Resource<NewCardResponse>>> getNewCardResource() {
        return this.newCardResource;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.name, value)) {
            return;
        }
        this.name = StringsKt.trim((CharSequence) value).toString();
        newCardDataChanged();
    }

    public final String getNumber() {
        return this.number;
    }

    public final void setNumber(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.number, value)) {
            return;
        }
        this.number = StringsKt.trim((CharSequence) value).toString();
        newCardDataChanged();
    }

    public final String getExpMonth() {
        return this.expMonth;
    }

    public final void setExpMonth(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.expMonth, value)) {
            return;
        }
        this.expMonth = StringsKt.trim((CharSequence) value).toString();
        newCardDataChanged();
    }

    public final String getExpYear() {
        return this.expYear;
    }

    public final void setExpYear(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.expYear, value)) {
            return;
        }
        this.expYear = StringsKt.trim((CharSequence) value).toString();
        newCardDataChanged();
    }

    public final String getCvc() {
        return this.cvc;
    }

    public final void setCvc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.cvc, value)) {
            return;
        }
        this.cvc = value;
        newCardDataChanged();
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
        newCardDataChanged();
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
        newCardDataChanged();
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
        newCardDataChanged();
    }

    public final String getZipCode() {
        return this.zipCode;
    }

    public final void setZipCode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.zipCode, value)) {
            return;
        }
        this.zipCode = value;
        newCardDataChanged();
    }

    public final String getCountry() {
        return this.country;
    }

    public final void setCountry(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.country, value)) {
            return;
        }
        this.country = value;
        newCardDataChanged();
    }

    public final void createNewCard() {
        this._newCardResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new NewCardViewModel$createNewCard$1(this, null), 3, null);
    }

    private final void newCardDataChanged() {
        boolean isUserNameValid = isUserNameValid();
        Integer valueOf = Integer.valueOf(R.string.error_input);
        if (!isUserNameValid) {
            this._newCardForm.setValue(new NewCardFormStateData(valueOf, null, null, null, null, null, null, null, null, null, false, 2046, null));
            return;
        }
        if (!isNumberValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, valueOf, null, null, null, null, null, null, null, null, false, 2045, null));
            return;
        }
        if (!isExpMonthValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, Integer.valueOf(R.string.error_month), null, null, null, null, null, null, null, false, 2043, null));
            return;
        }
        if (!isExpYearValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, Integer.valueOf(R.string.error_year), null, null, null, null, null, null, false, 2039, null));
            return;
        }
        if (!isExpMonthAndYearValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, Integer.valueOf(R.string.error_month_year), null, null, null, null, null, null, false, 2039, null));
            return;
        }
        if (!isCvcValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, null, valueOf, null, null, null, null, null, false, 2031, null));
            return;
        }
        if (!isAddressValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, null, null, valueOf, null, null, null, null, false, 2015, null));
            return;
        }
        if (!isCityValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, null, null, null, valueOf, null, null, null, false, 1983, null));
            return;
        }
        if (!isStateValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, null, null, null, null, valueOf, null, null, false, 1919, null));
            return;
        }
        if (!isZipCodeValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, null, null, null, null, null, valueOf, null, false, 1791, null));
        } else if (!isCountryValid()) {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, null, null, null, null, null, null, valueOf, false, 1535, null));
        } else {
            this._newCardForm.setValue(new NewCardFormStateData(null, null, null, null, null, null, null, null, null, null, true, UcsErrorCode.CHECK_PKGNAME_CERTFP_ERROR, null));
        }
    }

    private final boolean isUserNameValid() {
        return this.name.length() > 0;
    }

    private final boolean isNumberValid() {
        return (this.number.length() > 0 && this.number.length() == 15) || this.number.length() == 16;
    }

    private final boolean isCvcValid() {
        return (this.cvc.length() > 0 && this.cvc.length() == 3) || this.cvc.length() == 4;
    }

    private final boolean isExpMonthValid() {
        try {
            if (this.expMonth.length() <= 0 || Integer.parseInt(this.expMonth) <= 0) {
                return false;
            }
            return Integer.parseInt(this.expMonth) <= 12;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean isExpYearValid() {
        try {
            if (this.expYear.length() <= 0 || this.expYear.length() != 2) {
                return false;
            }
            return Integer.parseInt(this.expYear) >= this.actualYear;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean isExpMonthAndYearValid() {
        try {
            if (Integer.parseInt(this.expYear) > this.actualYear) {
                return true;
            }
            if (Integer.parseInt(this.expYear) == this.actualYear) {
                return Integer.parseInt(this.expMonth) >= this.actualMonth;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean isAddressValid() {
        return this.address.length() > 0;
    }

    private final boolean isCityValid() {
        return this.city.length() > 0;
    }

    private final boolean isStateValid() {
        return this.state.length() > 0;
    }

    private final boolean isZipCodeValid() {
        return this.zipCode.length() > 0;
    }

    private final boolean isCountryValid() {
        return this.country.length() > 0;
    }
}
