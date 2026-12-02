package com.easytrip.user.cases.login;

import android.util.Patterns;
import androidx.autofill.HintConstants;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.R;
import com.easytrip.user.core.data.LoginRepository;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.LoginResponse;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0017\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\u000fJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fJ\b\u0010!\u001a\u00020\u001dH\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/easytrip/user/cases/login/LoginViewModel;", "Landroidx/lifecycle/ViewModel;", "loginRepository", "Lcom/easytrip/user/core/data/LoginRepository;", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "(Lcom/easytrip/user/core/data/LoginRepository;Lcom/easytrip/user/core/data/TokenManager;)V", "_loginForm", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/cases/login/LoginFormState;", "_loginResource", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/LoginResponse;", "email", "", "loginForm", "Landroidx/lifecycle/LiveData;", "getLoginForm", "()Landroidx/lifecycle/LiveData;", "loginResource", "getLoginResource", HintConstants.AUTOFILL_HINT_PASSWORD, "getEmail", "getPassword", "isPasswordValid", "", "isUserNameValid", FirebaseAnalytics.Event.LOGIN, "", "setEmail", "value", "setPassword", "tokenDataChanged", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginViewModel extends ViewModel {
    private final MutableLiveData<LoginFormState> _loginForm;
    private final MutableLiveData<Event<Resource<LoginResponse>>> _loginResource;
    private String email;
    private final LiveData<LoginFormState> loginForm;
    private final LoginRepository loginRepository;
    private final LiveData<Event<Resource<LoginResponse>>> loginResource;
    private String password;

    public LoginViewModel(LoginRepository loginRepository, TokenManager tokenManager) {
        Intrinsics.checkNotNullParameter(loginRepository, "loginRepository");
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        this.loginRepository = loginRepository;
        String userName = tokenManager.getUserName();
        this.email = userName == null ? "" : userName;
        this.password = "";
        MutableLiveData<LoginFormState> mutableLiveData = new MutableLiveData<>();
        this._loginForm = mutableLiveData;
        this.loginForm = mutableLiveData;
        MutableLiveData<Event<Resource<LoginResponse>>> mutableLiveData2 = new MutableLiveData<>();
        this._loginResource = mutableLiveData2;
        this.loginResource = mutableLiveData2;
        mutableLiveData.setValue(new LoginFormState(null, null, false, 3, null));
    }

    public final LiveData<LoginFormState> getLoginForm() {
        return this.loginForm;
    }

    public final LiveData<Event<Resource<LoginResponse>>> getLoginResource() {
        return this.loginResource;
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
        tokenDataChanged();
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
        tokenDataChanged();
    }

    public final void login() {
        this._loginResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LoginViewModel$login$1(this, null), 3, null);
    }

    private final void tokenDataChanged() {
        if (!isUserNameValid()) {
            this._loginForm.setValue(new LoginFormState(Integer.valueOf(R.string.error_input_email), null, false, 6, null));
        } else if (!isPasswordValid()) {
            this._loginForm.setValue(new LoginFormState(null, Integer.valueOf(R.string.error_input_password), false, 5, null));
        } else {
            this._loginForm.setValue(new LoginFormState(null, null, true, 3, null));
        }
    }

    private final boolean isUserNameValid() {
        return this.email.length() > 0 && Patterns.EMAIL_ADDRESS.matcher(this.email).matches();
    }

    private final boolean isPasswordValid() {
        return this.password.length() > 0;
    }
}
