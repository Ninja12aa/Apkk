package company.codeman.efectivale.navigations.access.register;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.RegisterUserRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.RegisterUserResponse;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$ActivateAccount;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.i0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d extends SimpleDroidMVPPresenter implements AccessInteractorListener$ActivateAccount, AccessInteractorListener$RegisterUser {

    /* renamed from: a, reason: collision with root package name */
    i0 f11281a;

    @Inject
    public d(i0 i0Var) {
        this.f11281a = i0Var;
        i0Var.B0(this);
        this.f11281a.L0(this);
    }

    private void hideLoading() {
        if (getMvpView() != null) {
            ((RegisterView) getMvpView()).hideLoading();
        }
    }

    private void showLoading() {
        if (getMvpView() != null) {
            ((RegisterView) getMvpView()).showLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void d(RegisterUserResponse registerUserResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((RegisterView) getMvpView()).onSuccessRegisterPasswordUser(registerUserResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void i(RegisterUserResponse registerUserResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((RegisterView) getMvpView()).onSuccessRegisterUser(registerUserResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void j(RegisterUserResponse registerUserResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((RegisterView) getMvpView()).onSuccessRegisterUserResendMail(registerUserResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void k(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((RegisterView) getMvpView()).onErrorRegisterValidateCode(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((RegisterView) getMvpView()).onErrorRegisterValidateCode(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((RegisterView) getMvpView()).onErrorRegisterValidateCode(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((RegisterView) getMvpView()).onErrorRegisterValidateCode(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void l(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((RegisterView) getMvpView()).onErrorRegisterUser(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((RegisterView) getMvpView()).onErrorRegisterUser(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((RegisterView) getMvpView()).onErrorRegisterUser(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((RegisterView) getMvpView()).onErrorRegisterUser(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void m(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((RegisterView) getMvpView()).onErrorRegisterPasswordUser(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((RegisterView) getMvpView()).onErrorRegisterPasswordUser(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((RegisterView) getMvpView()).onErrorRegisterPasswordUser(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((RegisterView) getMvpView()).onErrorRegisterPasswordUser(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void s(RegisterUserResponse registerUserResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((RegisterView) getMvpView()).onSuccessRegisterValidateCode(registerUserResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RegisterUser
    public void t(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((RegisterView) getMvpView()).onErrorRegisterUserResendMail(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((RegisterView) getMvpView()).onErrorRegisterUserResendMail(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((RegisterView) getMvpView()).onErrorRegisterUserResendMail(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((RegisterView) getMvpView()).onErrorRegisterUserResendMail(efectivaleException.getMessage());
        }
    }

    public void v(String str, String str2, String str3) {
        showLoading();
        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setEmail(str);
        registerUserRequest.setName(str2);
        registerUserRequest.setLastName(str3);
        this.f11281a.z0(registerUserRequest);
    }

    public void w(String str, String str2, String str3, String str4, String str5, String str6) {
        showLoading();
        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setName(str);
        registerUserRequest.setLastName(str2);
        registerUserRequest.setZipCode(str3);
        registerUserRequest.setSuburb(str4);
        registerUserRequest.setEmail(str5);
        registerUserRequest.setPhone(str6);
        this.f11281a.x0(registerUserRequest);
    }

    public void x(String str, String str2, int i6, String str3, String str4) {
        showLoading();
        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setEmail(e5.b.c(str));
        registerUserRequest.setActivationCode(e5.b.c(str2));
        registerUserRequest.setIdUser(e5.b.c(i6 + ""));
        registerUserRequest.setActivationToken(e5.b.c(str3));
        registerUserRequest.setNewPass(e5.b.c(str4));
        this.f11281a.y0(registerUserRequest);
    }

    public void y(String str, String str2, String str3) {
        showLoading();
        RegisterUserRequest registerUserRequest = new RegisterUserRequest();
        registerUserRequest.setEmail(e5.b.c(str));
        registerUserRequest.setActivationCode(e5.b.c(str2));
        registerUserRequest.setActivationToken(e5.b.c(str3));
        this.f11281a.R0(registerUserRequest);
    }
}
