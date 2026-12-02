package com.easytrip.user.cases.personalAccountUpdate;

import androidx.autofill.HintConstants;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.personalAccountUpdate.PersonalAccountUpdateDatasource;
import com.easytrip.user.core.models.PersonalAccountUpdateResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: PersonalAccountUpdateViewModel.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0018\u001a\u00020\rJ\u0006\u0010\u0019\u001a\u00020\rJ\b\u0010\u001a\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u001b\u001a\u00020\rJ\u0006\u0010\u001c\u001a\u00020\rJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\b\u0010!\u001a\u00020\u001eH\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u000e\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\rJ\u000e\u0010&\u001a\u00020#2\u0006\u0010%\u001a\u00020\rJ\u0010\u0010'\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\rJ\u000e\u0010(\u001a\u00020#2\u0006\u0010%\u001a\u00020\rJ\u0010\u0010)\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\rJ\u0006\u0010*\u001a\u00020#R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014¨\u0006+"}, d2 = {"Lcom/easytrip/user/cases/personalAccountUpdate/PersonalAccountUpdateViewModel;", "Landroidx/lifecycle/ViewModel;", "personalAccountUpdateDatasource", "Lcom/easytrip/user/core/datasource/personalAccountUpdate/PersonalAccountUpdateDatasource;", "(Lcom/easytrip/user/core/datasource/personalAccountUpdate/PersonalAccountUpdateDatasource;)V", "_personalAccountForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/personalAccountUpdate/PersonalAccountUpdateFormState;", "_personalAccountResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/PersonalAccountUpdateResponse;", "birthday", "", "firstName", HintConstants.AUTOFILL_HINT_GENDER, "lastName", "personalAccountResource", "Landroidx/lifecycle/LiveData;", "getPersonalAccountResource", "()Landroidx/lifecycle/LiveData;", "phone", "registerForm", "getRegisterForm", "getBirthday", "getFirstName", "getGender", "getLastName", "getPhone", "isBirthdayValid", "", "isFirstNameValid", "isLastNameValid", "isPhoneValid", "personalAccountUpdateDataChanged", "", "setBirthday", "value", "setFirstName", "setGender", "setLastName", "setPhone", "updatePersonalAccount", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PersonalAccountUpdateViewModel extends ViewModel {
    private final MutableLiveData<PersonalAccountUpdateFormState> _personalAccountForm;
    private final MutableLiveData<Event<Resource<PersonalAccountUpdateResponse>>> _personalAccountResource;
    private String birthday;
    private String firstName;
    private String gender;
    private String lastName;
    private final LiveData<Event<Resource<PersonalAccountUpdateResponse>>> personalAccountResource;
    private final PersonalAccountUpdateDatasource personalAccountUpdateDatasource;
    private String phone;
    private final LiveData<PersonalAccountUpdateFormState> registerForm;

    public PersonalAccountUpdateViewModel(PersonalAccountUpdateDatasource personalAccountUpdateDatasource) {
        Intrinsics.checkNotNullParameter(personalAccountUpdateDatasource, "personalAccountUpdateDatasource");
        this.personalAccountUpdateDatasource = personalAccountUpdateDatasource;
        this.firstName = "";
        this.lastName = "";
        this.phone = "";
        this.birthday = "";
        MutableLiveData<PersonalAccountUpdateFormState> mutableLiveData = new MutableLiveData<>();
        this._personalAccountForm = mutableLiveData;
        this.registerForm = mutableLiveData;
        MutableLiveData<Event<Resource<PersonalAccountUpdateResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._personalAccountResource = mutableLiveData2;
        this.personalAccountResource = mutableLiveData2;
        mutableLiveData.setValue(new PersonalAccountUpdateFormState(null, null, null, null, false, 15, null));
    }

    public final LiveData<PersonalAccountUpdateFormState> getRegisterForm() {
        return this.registerForm;
    }

    public final LiveData<Event<Resource<PersonalAccountUpdateResponse>>> getPersonalAccountResource() {
        return this.personalAccountResource;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final void setPhone(String value) {
        if (Intrinsics.areEqual(this.phone, value)) {
            return;
        }
        if (value == null) {
            value = "";
        }
        this.phone = value;
        personalAccountUpdateDataChanged();
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.firstName, value)) {
            return;
        }
        this.firstName = StringsKt.trim((CharSequence) value).toString();
        personalAccountUpdateDataChanged();
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final void setBirthday(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.birthday, value)) {
            return;
        }
        this.birthday = value;
        personalAccountUpdateDataChanged();
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.lastName, value)) {
            return;
        }
        this.lastName = value;
        personalAccountUpdateDataChanged();
    }

    public final String getGender() {
        return this.gender;
    }

    public final void setGender(String value) {
        if (Intrinsics.areEqual(this.gender, value)) {
            return;
        }
        this.gender = value;
    }

    public final void updatePersonalAccount() {
        this._personalAccountResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PersonalAccountUpdateViewModel$updatePersonalAccount$1(this, null), 3, null);
    }

    private final void personalAccountUpdateDataChanged() {
        if (!isFirstNameValid()) {
            this._personalAccountForm.setValue(new PersonalAccountUpdateFormState(Integer.valueOf(R.string.error_input_firstName), null, null, null, false, 30, null));
            return;
        }
        if (!isLastNameValid()) {
            this._personalAccountForm.setValue(new PersonalAccountUpdateFormState(null, Integer.valueOf(R.string.error_input_lastName), null, null, false, 29, null));
            return;
        }
        if (!isPhoneValid()) {
            this._personalAccountForm.setValue(new PersonalAccountUpdateFormState(null, null, Integer.valueOf(R.string.error_input_phone), null, false, 27, null));
        } else if (!isBirthdayValid()) {
            this._personalAccountForm.setValue(new PersonalAccountUpdateFormState(null, null, null, Integer.valueOf(R.string.error_input), false, 23, null));
        } else {
            this._personalAccountForm.setValue(new PersonalAccountUpdateFormState(null, null, null, null, true, 15, null));
        }
    }

    private final boolean isFirstNameValid() {
        return this.firstName.length() > 0;
    }

    private final boolean isLastNameValid() {
        return this.lastName.length() > 0;
    }

    private final boolean isPhoneValid() {
        return this.phone.length() > 0 && this.phone.length() >= 10;
    }

    private final boolean isBirthdayValid() {
        return this.birthday.length() > 0;
    }
}
