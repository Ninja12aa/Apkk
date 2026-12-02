package company.codeman.efectivale.navigations.access.login;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginUser;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$checkCredentials;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.i0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c extends SimpleDroidMVPPresenter implements AccessInteractorListener$LoginUser, AccessInteractorListener$checkCredentials {

    /* renamed from: a, reason: collision with root package name */
    private i0 f11217a;

    @Inject
    public c(i0 i0Var) {
        this.f11217a = i0Var;
        i0Var.G0(this);
        this.f11217a.D0(this);
    }

    private void hideLoading() {
        if (getMvpView() != null) {
            ((LoginView) getMvpView()).hideLoading();
        }
    }

    private void showLoading() {
        if (getMvpView() != null) {
            ((LoginView) getMvpView()).showLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginUser
    public void c(LoginResponse loginResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((LoginView) getMvpView()).onSuccessLogin(loginResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginUser
    public void g(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((LoginView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((LoginView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((LoginView) getMvpView()).onErrorLogin(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((LoginView) getMvpView()).onErrorLogin(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$checkCredentials
    public void h(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((LoginView) getMvpView()).onCheckCredentialsError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((LoginView) getMvpView()).onCheckCredentialsError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((LoginView) getMvpView()).onCheckCredentialsError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((LoginView) getMvpView()).onCheckCredentialsError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$checkCredentials
    public void onAcceptTerminosSuccess(CheckCredentialsResponse checkCredentialsResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((LoginView) getMvpView()).onAcceptTerminosSuccess(checkCredentialsResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$checkCredentials
    public void onCheckCredentialsSuccess(CheckCredentialsResponse checkCredentialsResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((LoginView) getMvpView()).onCheckCredentialsSuccess(checkCredentialsResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$checkCredentials
    public void u(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((LoginView) getMvpView()).onAcceptTerminosError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((LoginView) getMvpView()).onAcceptTerminosError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((LoginView) getMvpView()).onAcceptTerminosError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((LoginView) getMvpView()).onAcceptTerminosError(efectivaleException.getMessage());
        }
    }

    public void v(String str, String str2, int i6) {
        showLoading();
        if (getMvpView() != null) {
            LoginRequest loginRequest = new LoginRequest();
            loginRequest.setUser(e5.b.c(str));
            loginRequest.setPassword(e5.b.c(str2));
            loginRequest.setServicio(i6);
            this.f11217a.I(loginRequest);
        }
    }

    public void w(String str, String str2) {
        showLoading();
        if (getMvpView() != null) {
            LoginRequest loginRequest = new LoginRequest();
            loginRequest.setUser(e5.b.c(str));
            loginRequest.setPassword(e5.b.c(str2));
            loginRequest.setDeviceInfo(b5.b.b());
            this.f11217a.K(loginRequest);
        }
    }

    public void x(String str, String str2) {
        showLoading();
        if (getMvpView() != null) {
            LoginRequest loginRequest = new LoginRequest();
            loginRequest.setUser(e5.b.c(str));
            loginRequest.setPassword(e5.b.c(str2));
            loginRequest.setDeviceInfo(b5.b.b());
            this.f11217a.v0(EfectivaleApplication.d(), loginRequest);
        }
    }
}
