package com.easytrip.user.cases.register;

import android.util.Patterns;
import androidx.autofill.HintConstants;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.register.RegisterDatasource;
import com.easytrip.user.core.models.RegisterResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: RegisterViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001a\u001a\u00020\rJ\u0006\u0010\u001b\u001a\u00020\u000fJ\u0006\u0010\u001c\u001a\u00020\u000fJ\u0006\u0010\u001d\u001a\u00020\u000fJ\u0006\u0010\u001e\u001a\u00020\u000fJ\u0006\u0010\u001f\u001a\u00020\u000fJ\b\u0010 \u001a\u00020\rH\u0002J\b\u0010!\u001a\u00020\rH\u0002J\b\u0010\"\u001a\u00020\rH\u0002J\b\u0010#\u001a\u00020\rH\u0002J\u0006\u0010$\u001a\u00020%J\b\u0010&\u001a\u00020%H\u0002J\u000e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\rJ\u000e\u0010)\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010*\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010+\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010,\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010-\u001a\u00020%2\u0006\u0010(\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/easytrip/user/cases/register/RegisterViewModel;", "Landroidx/lifecycle/ViewModel;", "registerDatasource", "Lcom/easytrip/user/core/datasource/register/RegisterDatasource;", "(Lcom/easytrip/user/core/datasource/register/RegisterDatasource;)V", "_registerForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/register/RegisterFormState;", "_registerResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/RegisterResponse;", "accept", "", "email", "", HintConstants.AUTOFILL_HINT_PASSWORD, "passwordConfirmation", "phone", "registerForm", "Landroidx/lifecycle/LiveData;", "getRegisterForm", "()Landroidx/lifecycle/LiveData;", "registerResource", "getRegisterResource", "tag", "getAccept", "getEmail", "getPassword", "getPasswordConfirmation", "getPhone", "getTag", "isEmailValid", "isPasswordConfirmationValid", "isPasswordValid", "isPhoneValid", "register", "", "registerDataChanged", "setAccept", "value", "setEmail", "setPassword", "setPasswordConfirmation", "setPhone", "setTag", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RegisterViewModel extends ViewModel {
    private final MutableLiveData<RegisterFormState> _registerForm;
    private final MutableLiveData<Event<Resource<RegisterResponse>>> _registerResource;
    private boolean accept;
    private String email;
    private String password;
    private String passwordConfirmation;
    private String phone;
    private final RegisterDatasource registerDatasource;
    private final LiveData<RegisterFormState> registerForm;
    private final LiveData<Event<Resource<RegisterResponse>>> registerResource;
    private String tag;

    public RegisterViewModel(RegisterDatasource registerDatasource) {
        Intrinsics.checkNotNullParameter(registerDatasource, "registerDatasource");
        this.registerDatasource = registerDatasource;
        this.email = "";
        this.phone = "";
        this.password = "";
        this.passwordConfirmation = "";
        this.tag = "";
        MutableLiveData<RegisterFormState> mutableLiveData = new MutableLiveData<>();
        this._registerForm = mutableLiveData;
        this.registerForm = mutableLiveData;
        MutableLiveData<Event<Resource<RegisterResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._registerResource = mutableLiveData2;
        this.registerResource = mutableLiveData2;
        mutableLiveData.setValue(new RegisterFormState(null, null, null, null, null, false, 31, null));
    }

    public final LiveData<RegisterFormState> getRegisterForm() {
        return this.registerForm;
    }

    public final LiveData<Event<Resource<RegisterResponse>>> getRegisterResource() {
        return this.registerResource;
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
        registerDataChanged();
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.email, value)) {
            return;
        }
        this.email = StringsKt.trim((CharSequence) value).toString();
        registerDataChanged();
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setTag(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.tag, value)) {
            return;
        }
        this.tag = value;
        registerDataChanged();
    }

    public final String getPassword() {
        return this.password;
    }

    public final void setPassword(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.password, value)) {
            return;
        }
        this.password = value;
        registerDataChanged();
    }

    public final String getPasswordConfirmation() {
        return this.passwordConfirmation;
    }

    public final void setPasswordConfirmation(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.passwordConfirmation, value)) {
            return;
        }
        this.passwordConfirmation = value;
        registerDataChanged();
    }

    public final boolean getAccept() {
        return this.accept;
    }

    public final void setAccept(boolean value) {
        this.accept = value;
        registerDataChanged();
    }

    public final void register() {
        this._registerResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RegisterViewModel$register$1(this, null), 3, null);
    }

    private final void registerDataChanged() {
        if (!isEmailValid()) {
            this._registerForm.setValue(new RegisterFormState(Integer.valueOf(R.string.error_input_email), null, null, null, null, false, 62, null));
            return;
        }
        if (!isPhoneValid()) {
            this._registerForm.setValue(new RegisterFormState(null, Integer.valueOf(R.string.error_input_phone), null, null, null, false, 61, null));
            return;
        }
        if (!isPasswordValid()) {
            this._registerForm.setValue(new RegisterFormState(null, null, Integer.valueOf(R.string.error_input_password), null, null, false, 59, null));
        } else if (!isPasswordConfirmationValid()) {
            this._registerForm.setValue(new RegisterFormState(null, null, null, Integer.valueOf(R.string.error_input_password_confirmation), null, false, 55, null));
        } else {
            this._registerForm.setValue(new RegisterFormState(null, null, null, null, null, true, 31, null));
        }
    }

    private final boolean isPhoneValid() {
        return this.phone.length() > 0 && this.phone.length() >= 10;
    }

    private final boolean isEmailValid() {
        return this.email.length() > 0 && Patterns.EMAIL_ADDRESS.matcher(this.email).matches();
    }

    private final boolean isPasswordValid() {
        return this.password.length() > 0;
    }

    private final boolean isPasswordConfirmationValid() {
        return this.passwordConfirmation.length() > 0 && Intrinsics.areEqual(this.passwordConfirmation, this.password);
    }
}
