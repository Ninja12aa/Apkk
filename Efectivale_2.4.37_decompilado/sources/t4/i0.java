package t4;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.entities.AccessEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangePasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginAdminRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RecoverPasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RegisterUserRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNewPasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.ChangePasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginAdminResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.RegisterUserResponse;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$ActivateAccount;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$ChangePassword;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$GetVersionListener;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginAdmin;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginUser;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RecoverPassword;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RestorePassword;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$SetNewPassword;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$Signout;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$checkCredentials;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$validateRecoveryCode;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.IOException;
import java.util.UUID;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15126a;

    /* renamed from: b, reason: collision with root package name */
    private AccessEntity f15127b;

    /* renamed from: c, reason: collision with root package name */
    private AccessInteractorListener$LoginUser f15128c;

    /* renamed from: d, reason: collision with root package name */
    private AccessInteractorListener$checkCredentials f15129d;

    /* renamed from: e, reason: collision with root package name */
    private AccessInteractorListener$LoginAdmin f15130e;

    /* renamed from: f, reason: collision with root package name */
    private AccessInteractorListener$Signout f15131f;

    /* renamed from: g, reason: collision with root package name */
    private AccessInteractorListener$ChangePassword f15132g;

    /* renamed from: h, reason: collision with root package name */
    private AccessInteractorListener$RecoverPassword f15133h;

    /* renamed from: i, reason: collision with root package name */
    private AccessInteractorListener$RestorePassword f15134i;

    /* renamed from: j, reason: collision with root package name */
    private AccessInteractorListener$validateRecoveryCode f15135j;

    /* renamed from: k, reason: collision with root package name */
    private AccessInteractorListener$ActivateAccount f15136k;

    /* renamed from: l, reason: collision with root package name */
    private AccessInteractorListener$RegisterUser f15137l;

    /* renamed from: m, reason: collision with root package name */
    private AccessInteractorListener$SetNewPassword f15138m;

    /* renamed from: n, reason: collision with root package name */
    private AccessInteractorListener$GetVersionListener f15139n;

    public i0(AccessEntity accessEntity) {
        this.f15127b = accessEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(CheckCredentialsResponse checkCredentialsResponse) {
        if (this.f15129d != null) {
            Log.e("PRUEBAS", "acceptTerminos Response " + checkCredentialsResponse);
            this.f15129d.onAcceptTerminosSuccess(checkCredentialsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th) {
        AccessInteractorListener$checkCredentials accessInteractorListener$checkCredentials = this.f15129d;
        if (accessInteractorListener$checkCredentials != null) {
            if (th instanceof IOException) {
                accessInteractorListener$checkCredentials.u(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$checkCredentials.u((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$checkCredentials.u((EfectivaleException) th);
            } else {
                accessInteractorListener$checkCredentials.u(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(ChangePasswordResponse changePasswordResponse) {
        AccessInteractorListener$ChangePassword accessInteractorListener$ChangePassword = this.f15132g;
        if (accessInteractorListener$ChangePassword != null) {
            accessInteractorListener$ChangePassword.e(changePasswordResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th) {
        AccessInteractorListener$ChangePassword accessInteractorListener$ChangePassword = this.f15132g;
        if (accessInteractorListener$ChangePassword != null) {
            if (th instanceof IOException) {
                accessInteractorListener$ChangePassword.r(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$ChangePassword.r((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$ChangePassword.r((EfectivaleException) th);
            } else {
                accessInteractorListener$ChangePassword.r(new EfectivaleException("Error inesperado", th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(CheckCredentialsResponse checkCredentialsResponse) {
        Log.e("PRUEBAS", "CheckCredentialsResponse Response " + checkCredentialsResponse);
        AccessInteractorListener$checkCredentials accessInteractorListener$checkCredentials = this.f15129d;
        if (accessInteractorListener$checkCredentials != null) {
            accessInteractorListener$checkCredentials.onCheckCredentialsSuccess(checkCredentialsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th) {
        AccessInteractorListener$checkCredentials accessInteractorListener$checkCredentials = this.f15129d;
        if (accessInteractorListener$checkCredentials != null) {
            if (th instanceof IOException) {
                accessInteractorListener$checkCredentials.h(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$checkCredentials.h((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$checkCredentials.h((EfectivaleException) th);
            } else {
                accessInteractorListener$checkCredentials.h(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(BaseResponse baseResponse) {
        AccessInteractorListener$GetVersionListener accessInteractorListener$GetVersionListener = this.f15139n;
        if (accessInteractorListener$GetVersionListener != null) {
            accessInteractorListener$GetVersionListener.b(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th) {
        AccessInteractorListener$GetVersionListener accessInteractorListener$GetVersionListener = this.f15139n;
        if (accessInteractorListener$GetVersionListener != null) {
            if (th instanceof IOException) {
                accessInteractorListener$GetVersionListener.o(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$GetVersionListener.o((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$GetVersionListener.o((EfectivaleException) th);
            } else {
                accessInteractorListener$GetVersionListener.o(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ObservableSource U(LoginAdminRequest loginAdminRequest, String str) {
        return this.f15127b.loginAdmin("efectivale_android_dev", str, loginAdminRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(LoginAdminResponse loginAdminResponse) {
        AccessInteractorListener$LoginAdmin accessInteractorListener$LoginAdmin = this.f15130e;
        if (accessInteractorListener$LoginAdmin != null) {
            accessInteractorListener$LoginAdmin.q(loginAdminResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th) {
        AccessInteractorListener$LoginAdmin accessInteractorListener$LoginAdmin = this.f15130e;
        if (accessInteractorListener$LoginAdmin != null) {
            if (th instanceof IOException) {
                accessInteractorListener$LoginAdmin.a(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$LoginAdmin.a((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$LoginAdmin.a((EfectivaleException) th);
            } else {
                accessInteractorListener$LoginAdmin.a(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ObservableSource X(LoginRequest loginRequest, String str) {
        return this.f15127b.loginUser("efectivale_android_dev", str, loginRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(LoginResponse loginResponse) {
        AccessInteractorListener$LoginUser accessInteractorListener$LoginUser = this.f15128c;
        if (accessInteractorListener$LoginUser != null) {
            accessInteractorListener$LoginUser.c(loginResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th) {
        AccessInteractorListener$LoginUser accessInteractorListener$LoginUser = this.f15128c;
        if (accessInteractorListener$LoginUser != null) {
            if (th instanceof IOException) {
                accessInteractorListener$LoginUser.g(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$LoginUser.g((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$LoginUser.g((EfectivaleException) th);
            } else {
                accessInteractorListener$LoginUser.g(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(RecoverPasswordResponse recoverPasswordResponse) {
        AccessInteractorListener$RecoverPassword accessInteractorListener$RecoverPassword = this.f15133h;
        if (accessInteractorListener$RecoverPassword != null) {
            accessInteractorListener$RecoverPassword.onRecoverPasswordSuccess(recoverPasswordResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(Throwable th) {
        AccessInteractorListener$RecoverPassword accessInteractorListener$RecoverPassword = this.f15133h;
        if (accessInteractorListener$RecoverPassword != null) {
            if (th instanceof IOException) {
                accessInteractorListener$RecoverPassword.n(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$RecoverPassword.n((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$RecoverPassword.n((EfectivaleException) th);
            } else {
                accessInteractorListener$RecoverPassword.n(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(RegisterUserResponse registerUserResponse) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            accessInteractorListener$RegisterUser.i(registerUserResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(Throwable th) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            if (th instanceof IOException) {
                accessInteractorListener$RegisterUser.l(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$RegisterUser.l((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$RegisterUser.l((EfectivaleException) th);
            } else {
                accessInteractorListener$RegisterUser.l(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(RegisterUserResponse registerUserResponse) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            accessInteractorListener$RegisterUser.d(registerUserResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(Throwable th) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            if (th instanceof IOException) {
                accessInteractorListener$RegisterUser.m(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$RegisterUser.m((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$RegisterUser.m((EfectivaleException) th);
            } else {
                accessInteractorListener$RegisterUser.m(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0(RegisterUserResponse registerUserResponse) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            accessInteractorListener$RegisterUser.j(registerUserResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h0(Throwable th) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            if (th instanceof IOException) {
                accessInteractorListener$RegisterUser.t(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$RegisterUser.t((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$RegisterUser.t((EfectivaleException) th);
            } else {
                accessInteractorListener$RegisterUser.t(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(RecoverPasswordResponse recoverPasswordResponse) {
        AccessInteractorListener$RestorePassword accessInteractorListener$RestorePassword = this.f15134i;
        if (accessInteractorListener$RestorePassword != null) {
            accessInteractorListener$RestorePassword.onRestorePasswordSuccess(recoverPasswordResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(Throwable th) {
        AccessInteractorListener$RestorePassword accessInteractorListener$RestorePassword = this.f15134i;
        if (accessInteractorListener$RestorePassword != null) {
            if (th instanceof IOException) {
                accessInteractorListener$RestorePassword.p(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$RestorePassword.p((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$RestorePassword.p((EfectivaleException) th);
            } else {
                accessInteractorListener$RestorePassword.p(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(BaseResponse baseResponse) {
        AccessInteractorListener$SetNewPassword accessInteractorListener$SetNewPassword = this.f15138m;
        if (accessInteractorListener$SetNewPassword != null) {
            accessInteractorListener$SetNewPassword.onSetNewPasswordSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th) {
        AccessInteractorListener$SetNewPassword accessInteractorListener$SetNewPassword = this.f15138m;
        if (accessInteractorListener$SetNewPassword != null) {
            if (th instanceof IOException) {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError((EfectivaleException) th);
            } else {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(BaseResponse baseResponse) {
        AccessInteractorListener$SetNewPassword accessInteractorListener$SetNewPassword = this.f15138m;
        if (accessInteractorListener$SetNewPassword != null) {
            accessInteractorListener$SetNewPassword.onSetNewPasswordSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(Throwable th) {
        AccessInteractorListener$SetNewPassword accessInteractorListener$SetNewPassword = this.f15138m;
        if (accessInteractorListener$SetNewPassword != null) {
            if (th instanceof IOException) {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError((EfectivaleException) th);
            } else {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(BaseResponse baseResponse) {
        AccessInteractorListener$Signout accessInteractorListener$Signout = this.f15131f;
        if (accessInteractorListener$Signout != null) {
            accessInteractorListener$Signout.onSignoutSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(Throwable th) {
        AccessInteractorListener$Signout accessInteractorListener$Signout = this.f15131f;
        if (accessInteractorListener$Signout != null) {
            if (th instanceof IOException) {
                accessInteractorListener$Signout.onSignoutError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$Signout.onSignoutError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$Signout.onSignoutError((EfectivaleException) th);
            } else {
                accessInteractorListener$Signout.onSignoutError(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(RecoverPasswordResponse recoverPasswordResponse) {
        AccessInteractorListener$validateRecoveryCode accessInteractorListener$validateRecoveryCode = this.f15135j;
        if (accessInteractorListener$validateRecoveryCode != null) {
            accessInteractorListener$validateRecoveryCode.onValidateReccoveryCodeSuccess(recoverPasswordResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(Throwable th) {
        AccessInteractorListener$validateRecoveryCode accessInteractorListener$validateRecoveryCode = this.f15135j;
        if (accessInteractorListener$validateRecoveryCode != null) {
            if (th instanceof IOException) {
                accessInteractorListener$validateRecoveryCode.f(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$validateRecoveryCode.f((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$validateRecoveryCode.f((EfectivaleException) th);
            } else {
                accessInteractorListener$validateRecoveryCode.f(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(RegisterUserResponse registerUserResponse) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            accessInteractorListener$RegisterUser.s(registerUserResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(Throwable th) {
        AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser = this.f15137l;
        if (accessInteractorListener$RegisterUser != null) {
            if (th instanceof IOException) {
                accessInteractorListener$RegisterUser.k(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                accessInteractorListener$RegisterUser.k((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                accessInteractorListener$RegisterUser.k((EfectivaleException) th);
            } else {
                accessInteractorListener$RegisterUser.k(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    public void A0(RecoverPasswordRequest recoverPasswordRequest) {
        this.f15126a = this.f15127b.restorePassword("efectivale_android_dev", recoverPasswordRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.c
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.i0((RecoverPasswordResponse) obj);
            }
        }, new Consumer() { // from class: t4.d
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.j0((Throwable) obj);
            }
        });
    }

    public void B0(AccessInteractorListener$ActivateAccount accessInteractorListener$ActivateAccount) {
        this.f15136k = accessInteractorListener$ActivateAccount;
    }

    public void C0(AccessInteractorListener$ChangePassword accessInteractorListener$ChangePassword) {
        this.f15132g = accessInteractorListener$ChangePassword;
    }

    public void D0(AccessInteractorListener$checkCredentials accessInteractorListener$checkCredentials) {
        this.f15129d = accessInteractorListener$checkCredentials;
    }

    public void E0(AccessInteractorListener$GetVersionListener accessInteractorListener$GetVersionListener) {
        this.f15139n = accessInteractorListener$GetVersionListener;
    }

    public void F0(AccessInteractorListener$LoginAdmin accessInteractorListener$LoginAdmin) {
        this.f15130e = accessInteractorListener$LoginAdmin;
    }

    public void G0(AccessInteractorListener$LoginUser accessInteractorListener$LoginUser) {
        this.f15128c = accessInteractorListener$LoginUser;
    }

    public void H0(SetNewPasswordRequest setNewPasswordRequest) {
        this.f15126a = this.f15127b.setNewPasswordAdmin("efectivale_android_dev", EfectivaleApplication.d().c().getAccessToken(), EfectivaleApplication.d().c().getIdUser(), setNewPasswordRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.q
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.k0((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.r
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.l0((Throwable) obj);
            }
        });
    }

    public void I(LoginRequest loginRequest) {
        this.f15126a = this.f15127b.acceptTerminos("efectivale_android_dev", loginRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.e
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.M((CheckCredentialsResponse) obj);
            }
        }, new Consumer() { // from class: t4.f
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.N((Throwable) obj);
            }
        });
    }

    public void I0(AccessInteractorListener$SetNewPassword accessInteractorListener$SetNewPassword) {
        this.f15138m = accessInteractorListener$SetNewPassword;
    }

    public void J(ChangePasswordRequest changePasswordRequest, String str, String str2) {
        this.f15126a = this.f15127b.changePasswordUser("efectivale_android_dev", str, str2, changePasswordRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.j
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.O((ChangePasswordResponse) obj);
            }
        }, new Consumer() { // from class: t4.k
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.P((Throwable) obj);
            }
        });
    }

    public void J0(SetNewPasswordRequest setNewPasswordRequest) {
        EfectivaleApplication d6 = EfectivaleApplication.d();
        if (d6 != null && d6.c() != null && d6.c().getUser() != null) {
            this.f15126a = this.f15127b.setNewPasswordUser("efectivale_android_dev", e5.b.c(d6.c().getAccessToken()), e5.b.c(d6.c().getIdUser()), setNewPasswordRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.a
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    i0.this.m0((BaseResponse) obj);
                }
            }, new Consumer() { // from class: t4.l
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    i0.this.n0((Throwable) obj);
                }
            });
        } else {
            AccessInteractorListener$SetNewPassword accessInteractorListener$SetNewPassword = this.f15138m;
            if (accessInteractorListener$SetNewPassword != null) {
                accessInteractorListener$SetNewPassword.onSetNewPasswordError(new EfectivaleException("La sesión ha expirado."));
            }
        }
    }

    public void K(LoginRequest loginRequest) {
        this.f15126a = this.f15127b.checkCredentials("efectivale_android_dev", loginRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.s
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.Q((CheckCredentialsResponse) obj);
            }
        }, new Consumer() { // from class: t4.t
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.R((Throwable) obj);
            }
        });
    }

    public void K0(AccessInteractorListener$RecoverPassword accessInteractorListener$RecoverPassword) {
        this.f15133h = accessInteractorListener$RecoverPassword;
    }

    public void L(String str) {
        this.f15126a = this.f15127b.getVersion("efectivale_android_dev", str).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.h0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.S((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.T((Throwable) obj);
            }
        });
    }

    public void L0(AccessInteractorListener$RegisterUser accessInteractorListener$RegisterUser) {
        this.f15137l = accessInteractorListener$RegisterUser;
    }

    public void M0(AccessInteractorListener$RestorePassword accessInteractorListener$RestorePassword) {
        this.f15134i = accessInteractorListener$RestorePassword;
    }

    public void N0(AccessInteractorListener$Signout accessInteractorListener$Signout) {
        this.f15131f = accessInteractorListener$Signout;
    }

    public void O0(AccessInteractorListener$validateRecoveryCode accessInteractorListener$validateRecoveryCode) {
        this.f15135j = accessInteractorListener$validateRecoveryCode;
    }

    public void P0() {
        this.f15126a = this.f15127b.signout("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.m
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.o0((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.n
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.p0((Throwable) obj);
            }
        });
    }

    public void Q0(RecoverPasswordRequest recoverPasswordRequest) {
        this.f15126a = this.f15127b.validateRecoveryCode("efectivale_android_dev", recoverPasswordRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.x
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.q0((RecoverPasswordResponse) obj);
            }
        }, new Consumer() { // from class: t4.y
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.r0((Throwable) obj);
            }
        });
    }

    public void R0(RegisterUserRequest registerUserRequest) {
        this.f15126a = this.f15127b.validateRegisterCode("efectivale_android_dev", registerUserRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.f0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.s0((RegisterUserResponse) obj);
            }
        }, new Consumer() { // from class: t4.g0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.t0((Throwable) obj);
            }
        });
    }

    public void u0(Context context, final LoginAdminRequest loginAdminRequest) {
        Base64.encodeToString(UUID.randomUUID().toString().getBytes(), 10);
        this.f15126a = Single.just("NO_TOKEN").flatMapObservable(new Function() { // from class: t4.g
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                ObservableSource U;
                U = i0.this.U(loginAdminRequest, (String) obj);
                return U;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.h
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.V((LoginAdminResponse) obj);
            }
        }, new Consumer() { // from class: t4.i
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.W((Throwable) obj);
            }
        });
    }

    public void v0(Context context, final LoginRequest loginRequest) {
        Base64.encodeToString(UUID.randomUUID().toString().getBytes(), 10);
        this.f15126a = Single.just("NO_TOKEN").flatMapObservable(new Function() { // from class: t4.w
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                ObservableSource X;
                X = i0.this.X(loginRequest, (String) obj);
                return X;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.b0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.Y((LoginResponse) obj);
            }
        }, new Consumer() { // from class: t4.c0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.Z((Throwable) obj);
            }
        });
    }

    public void w0(RecoverPasswordRequest recoverPasswordRequest) {
        this.f15126a = this.f15127b.recoverPassword("efectivale_android_dev", recoverPasswordRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.z
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.a0((RecoverPasswordResponse) obj);
            }
        }, new Consumer() { // from class: t4.a0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.b0((Throwable) obj);
            }
        });
    }

    public void x0(RegisterUserRequest registerUserRequest) {
        this.f15126a = this.f15127b.registerUser("efectivale_android_dev", registerUserRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.u
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.c0((RegisterUserResponse) obj);
            }
        }, new Consumer() { // from class: t4.v
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.d0((Throwable) obj);
            }
        });
    }

    public void y0(RegisterUserRequest registerUserRequest) {
        this.f15126a = this.f15127b.registerUserPassword("efectivale_android_dev", registerUserRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.d0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.e0((RegisterUserResponse) obj);
            }
        }, new Consumer() { // from class: t4.e0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.f0((Throwable) obj);
            }
        });
    }

    public void z0(RegisterUserRequest registerUserRequest) {
        this.f15126a = this.f15127b.registerUserReeSendMail("efectivale_android_dev", registerUserRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.o
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.g0((RegisterUserResponse) obj);
            }
        }, new Consumer() { // from class: t4.p
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                i0.this.h0((Throwable) obj);
            }
        });
    }
}
