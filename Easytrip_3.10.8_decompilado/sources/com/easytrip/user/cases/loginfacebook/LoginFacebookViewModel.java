package com.easytrip.user.cases.loginfacebook;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.easytrip.user.core.data.LoginRepository;
import com.easytrip.user.core.models.loginsocialfacebook.LoginResponseFacebook;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: LoginFacebookViewModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fJ\u0006\u0010\u0015\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fR \u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/cases/loginfacebook/LoginFacebookViewModel;", "Landroidx/lifecycle/ViewModel;", "loginRepository", "Lcom/easytrip/user/core/data/LoginRepository;", "(Lcom/easytrip/user/core/data/LoginRepository;)V", "_loginFacebookResource", "Landroidx/lifecycle/MutableLiveData;", "Lcom/easytrip/user/core/util/Event;", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/loginsocialfacebook/LoginResponseFacebook;", "loginFacebookResource", "Landroidx/lifecycle/LiveData;", "getLoginFacebookResource", "()Landroidx/lifecycle/LiveData;", "loginWithWho", "", LogWriteConstants.PROVIDER, "providerId", "tokenFacebook", "getLoginWithWho", "getProvider", "getProviderId", "getTokenFacebook", "loginFacebook", "", "setLoginWithWho", "value", "setProvider", "setProviderId", "setTokenFacebook", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginFacebookViewModel extends ViewModel {
    private final MutableLiveData<Event<Resource<LoginResponseFacebook>>> _loginFacebookResource;
    private final LiveData<Event<Resource<LoginResponseFacebook>>> loginFacebookResource;
    private final LoginRepository loginRepository;
    private String loginWithWho;
    private String provider;
    private String providerId;
    private String tokenFacebook;

    public LoginFacebookViewModel(LoginRepository loginRepository) {
        Intrinsics.checkNotNullParameter(loginRepository, "loginRepository");
        this.loginRepository = loginRepository;
        this.loginWithWho = "";
        this.provider = "";
        this.providerId = "";
        this.tokenFacebook = "";
        MutableLiveData<Event<Resource<LoginResponseFacebook>>> mutableLiveData = new MutableLiveData<>();
        this._loginFacebookResource = mutableLiveData;
        this.loginFacebookResource = mutableLiveData;
    }

    public final LiveData<Event<Resource<LoginResponseFacebook>>> getLoginFacebookResource() {
        return this.loginFacebookResource;
    }

    public final String getLoginWithWho() {
        return this.loginWithWho;
    }

    public final void setLoginWithWho(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.loginWithWho, value)) {
            return;
        }
        this.loginWithWho = StringsKt.trim((CharSequence) value).toString();
    }

    public final String getProvider() {
        return this.provider;
    }

    public final void setProvider(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.provider, value)) {
            return;
        }
        this.provider = StringsKt.trim((CharSequence) value).toString();
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final void setProviderId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.providerId, value)) {
            return;
        }
        this.providerId = value;
    }

    public final String getTokenFacebook() {
        return this.tokenFacebook;
    }

    public final void setTokenFacebook(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(this.tokenFacebook, value)) {
            return;
        }
        this.tokenFacebook = value;
    }

    public final void loginFacebook() {
        this._loginFacebookResource.setValue(new Event<>(new Resource(Status.LOADING, null, null, null, 0, 28, null), null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LoginFacebookViewModel$loginFacebook$1(this, null), 3, null);
    }
}
