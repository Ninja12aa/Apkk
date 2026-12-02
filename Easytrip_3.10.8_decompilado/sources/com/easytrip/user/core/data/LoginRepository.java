package com.easytrip.user.core.data;

import androidx.autofill.HintConstants;
import com.easytrip.user.core.datasource.login.LoginDatasource;
import com.easytrip.user.core.datasource.loginfacebook.LoginFacebookDatasource;
import com.easytrip.user.core.datasource.logout.LogoutDatasource;
import com.easytrip.user.core.models.LoginRequest;
import com.easytrip.user.core.models.LoginResponse;
import com.easytrip.user.core.models.LogoutResponse;
import com.easytrip.user.core.models.Profile;
import com.easytrip.user.core.models.loginsocialfacebook.LoginRequestFacebook;
import com.easytrip.user.core.models.loginsocialfacebook.LoginResponseFacebook;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoginRepository.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0014H\u0086@¢\u0006\u0002\u0010 J\u001a\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000f2\b\u0010$\u001a\u0004\u0018\u00010\u000fH\u0002R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/easytrip/user/core/data/LoginRepository;", "", "loginDatasource", "Lcom/easytrip/user/core/datasource/login/LoginDatasource;", "loginFacebookDatasource", "Lcom/easytrip/user/core/datasource/loginfacebook/LoginFacebookDatasource;", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "logoutDatasource", "Lcom/easytrip/user/core/datasource/logout/LogoutDatasource;", "(Lcom/easytrip/user/core/datasource/login/LoginDatasource;Lcom/easytrip/user/core/datasource/loginfacebook/LoginFacebookDatasource;Lcom/easytrip/user/core/data/TokenManager;Lcom/easytrip/user/core/datasource/logout/LogoutDatasource;)V", "isLoggedIn", "", "()Z", "<set-?>", "", "token", "getToken", "()Ljava/lang/String;", "logged", "Lcom/easytrip/user/core/util/Resource;", "Lcom/easytrip/user/core/models/LoginResponse;", "loginRequest", "Lcom/easytrip/user/core/models/LoginRequest;", "(Lcom/easytrip/user/core/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loggedWithFacebook", "Lcom/easytrip/user/core/models/loginsocialfacebook/LoginResponseFacebook;", "loginRequestFacebook", "Lcom/easytrip/user/core/models/loginsocialfacebook/LoginRequestFacebook;", "(Lcom/easytrip/user/core/models/loginsocialfacebook/LoginRequestFacebook;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logoutOutUser", "Lcom/easytrip/user/core/models/LogoutResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLoggedInUser", "", "tokenValue", HintConstants.AUTOFILL_HINT_USERNAME, "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LoginRepository {
    private final LoginDatasource loginDatasource;
    private final LoginFacebookDatasource loginFacebookDatasource;
    private final LogoutDatasource logoutDatasource;
    private String token;
    private final TokenManager tokenManager;

    public LoginRepository(LoginDatasource loginDatasource, LoginFacebookDatasource loginFacebookDatasource, TokenManager tokenManager, LogoutDatasource logoutDatasource) {
        Intrinsics.checkNotNullParameter(loginDatasource, "loginDatasource");
        Intrinsics.checkNotNullParameter(loginFacebookDatasource, "loginFacebookDatasource");
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        Intrinsics.checkNotNullParameter(logoutDatasource, "logoutDatasource");
        this.loginDatasource = loginDatasource;
        this.loginFacebookDatasource = loginFacebookDatasource;
        this.tokenManager = tokenManager;
        this.logoutDatasource = logoutDatasource;
        this.token = null;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean isLoggedIn() {
        return this.token != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object logged(LoginRequest loginRequest, Continuation<? super Resource<LoginResponse>> continuation) {
        LoginRepository$logged$1 loginRepository$logged$1;
        int i;
        LoginRepository loginRepository;
        Resource resource;
        Profile data;
        Profile data2;
        if (continuation instanceof LoginRepository$logged$1) {
            loginRepository$logged$1 = (LoginRepository$logged$1) continuation;
            if ((loginRepository$logged$1.label & Integer.MIN_VALUE) != 0) {
                loginRepository$logged$1.label -= Integer.MIN_VALUE;
                Object obj = loginRepository$logged$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginRepository$logged$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LoginDatasource loginDatasource = this.loginDatasource;
                    loginRepository$logged$1.L$0 = this;
                    loginRepository$logged$1.L$1 = loginRequest;
                    loginRepository$logged$1.label = 1;
                    obj = loginDatasource.login(loginRequest, loginRepository$logged$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loginRepository = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    loginRequest = (LoginRequest) loginRepository$logged$1.L$1;
                    loginRepository = (LoginRepository) loginRepository$logged$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                resource = (Resource) obj;
                if (resource.getStatus() == Status.SUCCESS) {
                    LoginResponse loginResponse = (LoginResponse) resource.getData();
                    String str = null;
                    String token = (loginResponse == null || (data2 = loginResponse.getData()) == null) ? null : data2.getToken();
                    if (token != null && token.length() != 0) {
                        if (loginResponse != null && (data = loginResponse.getData()) != null) {
                            str = data.getToken();
                        }
                        Intrinsics.checkNotNull(str);
                        loginRepository.setLoggedInUser(str, loginRequest.getEmail());
                    }
                }
                return resource;
            }
        }
        loginRepository$logged$1 = new LoginRepository$logged$1(this, continuation);
        Object obj2 = loginRepository$logged$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginRepository$logged$1.label;
        if (i != 0) {
        }
        resource = (Resource) obj2;
        if (resource.getStatus() == Status.SUCCESS) {
        }
        return resource;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loggedWithFacebook(LoginRequestFacebook loginRequestFacebook, Continuation<? super Resource<LoginResponseFacebook>> continuation) {
        LoginRepository$loggedWithFacebook$1 loginRepository$loggedWithFacebook$1;
        int i;
        LoginRepository loginRepository;
        Resource resource;
        if (continuation instanceof LoginRepository$loggedWithFacebook$1) {
            loginRepository$loggedWithFacebook$1 = (LoginRepository$loggedWithFacebook$1) continuation;
            if ((loginRepository$loggedWithFacebook$1.label & Integer.MIN_VALUE) != 0) {
                loginRepository$loggedWithFacebook$1.label -= Integer.MIN_VALUE;
                Object obj = loginRepository$loggedWithFacebook$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginRepository$loggedWithFacebook$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LoginFacebookDatasource loginFacebookDatasource = this.loginFacebookDatasource;
                    loginRepository$loggedWithFacebook$1.L$0 = this;
                    loginRepository$loggedWithFacebook$1.label = 1;
                    obj = loginFacebookDatasource.loginFacebook(loginRequestFacebook, loginRepository$loggedWithFacebook$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loginRepository = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    loginRepository = (LoginRepository) loginRepository$loggedWithFacebook$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                resource = (Resource) obj;
                if (resource.getStatus() == Status.SUCCESS) {
                    LoginResponseFacebook loginResponseFacebook = (LoginResponseFacebook) resource.getData();
                    if ((loginResponseFacebook != null ? loginResponseFacebook.getData() : null) != null && loginResponseFacebook.getData().getUser() != null) {
                        loginRepository.setLoggedInUser(loginResponseFacebook.getData().getUser().getToken(), loginResponseFacebook.getData().getUser().getEmail());
                    }
                }
                return resource;
            }
        }
        loginRepository$loggedWithFacebook$1 = new LoginRepository$loggedWithFacebook$1(this, continuation);
        Object obj2 = loginRepository$loggedWithFacebook$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginRepository$loggedWithFacebook$1.label;
        if (i != 0) {
        }
        resource = (Resource) obj2;
        if (resource.getStatus() == Status.SUCCESS) {
        }
        return resource;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object logoutOutUser(Continuation<? super Resource<LogoutResponse>> continuation) {
        LoginRepository$logoutOutUser$1 loginRepository$logoutOutUser$1;
        int i;
        LoginRepository loginRepository;
        Resource resource;
        if (continuation instanceof LoginRepository$logoutOutUser$1) {
            loginRepository$logoutOutUser$1 = (LoginRepository$logoutOutUser$1) continuation;
            if ((loginRepository$logoutOutUser$1.label & Integer.MIN_VALUE) != 0) {
                loginRepository$logoutOutUser$1.label -= Integer.MIN_VALUE;
                Object obj = loginRepository$logoutOutUser$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = loginRepository$logoutOutUser$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LogoutDatasource logoutDatasource = this.logoutDatasource;
                    loginRepository$logoutOutUser$1.L$0 = this;
                    loginRepository$logoutOutUser$1.label = 1;
                    obj = logoutDatasource.logout(loginRepository$logoutOutUser$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loginRepository = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    loginRepository = (LoginRepository) loginRepository$logoutOutUser$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                resource = (Resource) obj;
                if (resource.getStatus() == Status.SUCCESS) {
                    loginRepository.tokenManager.clearAuthenticatedToken();
                    loginRepository.token = null;
                }
                return resource;
            }
        }
        loginRepository$logoutOutUser$1 = new LoginRepository$logoutOutUser$1(this, continuation);
        Object obj2 = loginRepository$logoutOutUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = loginRepository$logoutOutUser$1.label;
        if (i != 0) {
        }
        resource = (Resource) obj2;
        if (resource.getStatus() == Status.SUCCESS) {
        }
        return resource;
    }

    private final void setLoggedInUser(String tokenValue, String username) {
        this.token = tokenValue;
        TokenManager tokenManager = this.tokenManager;
        if (username == null) {
            username = "";
        }
        tokenManager.persistTokenData(tokenValue, username);
    }
}
