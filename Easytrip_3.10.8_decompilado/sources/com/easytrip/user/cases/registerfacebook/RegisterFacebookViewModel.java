package com.easytrip.user.cases.registerfacebook;

import android.util.Patterns;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.datasource.registerfacebook.RegisterFacebookDatasource;
import com.easytrip.user.core.models.RegisterResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: RegisterFacebookViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0019\u001a\u00020\rJ\u0006\u0010\u001a\u001a\u00020\u000fJ\u0006\u0010\u001b\u001a\u00020\u000fJ\u0006\u0010\u001c\u001a\u00020\u000fJ\u0006\u0010\u001d\u001a\u00020\u000fJ\b\u0010\u001e\u001a\u00020\rH\u0002J\b\u0010\u001f\u001a\u00020\rH\u0002J\b\u0010 \u001a\u00020!H\u0002J\u0006\u0010\"\u001a\u00020!J\u000e\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\rJ\u000e\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010&\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010'\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010(\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R#\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookViewModel;", "Landroidx/lifecycle/ViewModel;", "registerFacebookDatasource", "Lcom/easytrip/user/core/datasource/registerfacebook/RegisterFacebookDatasource;", "(Lcom/easytrip/user/core/datasource/registerfacebook/RegisterFacebookDatasource;)V", "_registerFacebookForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/registerfacebook/RegisterFacebookFormState;", "_registerFacebookResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/RegisterResponse;", "accept", "", "email", "", "phone", "registerFacebookForm", "Landroidx/lifecycle/LiveData;", "getRegisterFacebookForm", "()Landroidx/lifecycle/LiveData;", "registerFacebookResource", "getRegisterFacebookResource", "socialId", "tag", "getAccept", "getEmail", "getPhone", "getSocialId", "getTag", "isEmailValid", "isPhoneValid", "registerDataChanged", "", "registerFacebook", "setAccept", "value", "setEmail", "setPhone", "setSocialId", "setTag", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RegisterFacebookViewModel extends ViewModel {
    private final MutableLiveData<RegisterFacebookFormState> _registerFacebookForm;
    private final MutableLiveData<Event<Resource<RegisterResponse>>> _registerFacebookResource;
    private boolean accept;
    private String email;
    private String phone;
    private final RegisterFacebookDatasource registerFacebookDatasource;
    private final LiveData<RegisterFacebookFormState> registerFacebookForm;
    private final LiveData<Event<Resource<RegisterResponse>>> registerFacebookResource;
    private String socialId;
    private String tag;

    public RegisterFacebookViewModel(RegisterFacebookDatasource registerFacebookDatasource) {
        Intrinsics.checkNotNullParameter(registerFacebookDatasource, "registerFacebookDatasource");
        this.registerFacebookDatasource = registerFacebookDatasource;
        this.email = "";
        this.phone = "";
        this.tag = "";
        this.socialId = "";
        MutableLiveData<RegisterFacebookFormState> mutableLiveData = new MutableLiveData<>();
        this._registerFacebookForm = mutableLiveData;
        this.registerFacebookForm = mutableLiveData;
        MutableLiveData<Event<Resource<RegisterResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._registerFacebookResource = mutableLiveData2;
        this.registerFacebookResource = mutableLiveData2;
        mutableLiveData.setValue(new RegisterFacebookFormState(null, null, null, false, 7, null));
    }

    public final LiveData<RegisterFacebookFormState> getRegisterFacebookForm() {
        return this.registerFacebookForm;
    }

    public final LiveData<Event<Resource<RegisterResponse>>> getRegisterFacebookResource() {
        return this.registerFacebookResource;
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

    public final String getSocialId() {
        return this.socialId;
    }

    public final void setSocialId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.socialId, value)) {
            return;
        }
        this.socialId = value;
        registerDataChanged();
    }

    public final boolean getAccept() {
        return this.accept;
    }

    public final void setAccept(boolean value) {
        this.accept = value;
        registerDataChanged();
    }

    public final void registerFacebook() {
        this._registerFacebookResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new RegisterFacebookViewModel$registerFacebook$1(this, null), 3, null);
    }

    private final void registerDataChanged() {
        if (!isEmailValid()) {
            this._registerFacebookForm.setValue(new RegisterFacebookFormState(Integer.valueOf(R.string.error_input_email), null, null, false, 14, null));
        } else if (!isPhoneValid()) {
            this._registerFacebookForm.setValue(new RegisterFacebookFormState(null, Integer.valueOf(R.string.error_input_phone), null, false, 13, null));
        } else {
            this._registerFacebookForm.setValue(new RegisterFacebookFormState(null, null, null, true, 7, null));
        }
    }

    private final boolean isPhoneValid() {
        return this.phone.length() > 0 && this.phone.length() >= 10;
    }

    private final boolean isEmailValid() {
        return this.email.length() > 0 && Patterns.EMAIL_ADDRESS.matcher(this.email).matches();
    }
}
