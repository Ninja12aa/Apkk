package y4;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangePasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.ChangePasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$ChangePassword;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginUser;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$setNip;
import company.codeman.efectivale.navigations.access.newpassword.NewPasswordView;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.i0;
import t4.s1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d extends SimpleDroidMVPPresenter implements AccessInteractorListener$ChangePassword, AccessInteractorListener$LoginUser, CardManagementInteractorListener$setNip {

    /* renamed from: a, reason: collision with root package name */
    private i0 f15541a;

    /* renamed from: b, reason: collision with root package name */
    private s1 f15542b;

    @Inject
    public d(i0 i0Var, s1 s1Var) {
        this.f15541a = i0Var;
        this.f15542b = s1Var;
        i0Var.C0(this);
        this.f15541a.G0(this);
        this.f15542b.Q(this);
    }

    private void hideLoading() {
        if (getMvpView() != null) {
            ((NewPasswordView) getMvpView()).hideLoading();
        }
    }

    private void showLoading() {
        if (getMvpView() != null) {
            ((NewPasswordView) getMvpView()).showLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginUser
    public void c(LoginResponse loginResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((NewPasswordView) getMvpView()).onSuccessLogin(loginResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$ChangePassword
    public void e(ChangePasswordResponse changePasswordResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((NewPasswordView) getMvpView()).onSuccessChangePassword(changePasswordResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginUser
    public void g(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((NewPasswordView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((NewPasswordView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((NewPasswordView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((NewPasswordView) getMvpView()).onErrorLogin(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$setNip
    public void onSetNipError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((NewPasswordView) getMvpView()).onErrorRecoverNip(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((NewPasswordView) getMvpView()).onErrorRecoverNip(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((NewPasswordView) getMvpView()).onErrorRecoverNip(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((NewPasswordView) getMvpView()).onErrorChangePassword(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$setNip
    public void onSetNipSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((NewPasswordView) getMvpView()).onSuccessRecoverNip(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$ChangePassword
    public void r(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((NewPasswordView) getMvpView()).onErrorChangePassword(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((NewPasswordView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((NewPasswordView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((NewPasswordView) getMvpView()).onErrorChangePassword(efectivaleException.getMessage());
        }
    }

    public void v(String str, int i6, String str2, String str3) {
        showLoading();
        if (getMvpView() != null) {
            ChangePasswordRequest changePasswordRequest = new ChangePasswordRequest();
            changePasswordRequest.setNewPassword(e5.b.c(str));
            changePasswordRequest.setAction(i6);
            this.f15541a.J(changePasswordRequest, str2, str3);
        }
    }

    public void w(String str, String str2) {
        showLoading();
        if (getMvpView() != null) {
            LoginRequest loginRequest = new LoginRequest();
            loginRequest.setUser(str);
            loginRequest.setPassword(e5.b.c(str2));
            loginRequest.setDeviceInfo(b5.b.b());
            this.f15541a.v0(EfectivaleApplication.d(), loginRequest);
        }
    }

    public void x(String str, String str2, String str3, String str4) {
        showLoading();
        if (getMvpView() != null) {
            SetNipRequest setNipRequest = new SetNipRequest();
            setNipRequest.setIdCard(e5.b.c(str));
            setNipRequest.setNewNIP(e5.b.c(str2));
            this.f15542b.P(setNipRequest, str3, str4);
        }
    }
}
