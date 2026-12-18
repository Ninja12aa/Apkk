package z4;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.RecoverPasswordRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RecoverPassword;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RestorePassword;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$validateRecoveryCode;
import company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.i0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e extends SimpleDroidMVPPresenter implements AccessInteractorListener$RecoverPassword, AccessInteractorListener$RestorePassword, AccessInteractorListener$validateRecoveryCode {

    /* renamed from: a, reason: collision with root package name */
    i0 f15571a;

    @Inject
    public e(i0 i0Var) {
        this.f15571a = i0Var;
        i0Var.K0(this);
        this.f15571a.M0(this);
        this.f15571a.O0(this);
    }

    private void hideLoading() {
        if (getMvpView() != null) {
            ((RecoverPasswordView) getMvpView()).hideLoading();
        }
    }

    private void showLoading() {
        if (getMvpView() != null) {
            ((RecoverPasswordView) getMvpView()).showLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$validateRecoveryCode
    public void f(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((RecoverPasswordView) getMvpView()).onValidateReccoveryCodeError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((RecoverPasswordView) getMvpView()).onValidateReccoveryCodeError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((RecoverPasswordView) getMvpView()).onValidateReccoveryCodeError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((RecoverPasswordView) getMvpView()).onValidateReccoveryCodeError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RecoverPassword
    public void n(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((RecoverPasswordView) getMvpView()).onRecoverPasswordError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((RecoverPasswordView) getMvpView()).onRecoverPasswordError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((RecoverPasswordView) getMvpView()).onRecoverPasswordError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((RecoverPasswordView) getMvpView()).onRecoverPasswordError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RecoverPassword
    public void onRecoverPasswordSuccess(RecoverPasswordResponse recoverPasswordResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((RecoverPasswordView) getMvpView()).onRecoverPasswordSuccess(recoverPasswordResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RestorePassword
    public void onRestorePasswordSuccess(RecoverPasswordResponse recoverPasswordResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((RecoverPasswordView) getMvpView()).onRestorePasswordSuccess(recoverPasswordResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$validateRecoveryCode
    public void onValidateReccoveryCodeSuccess(RecoverPasswordResponse recoverPasswordResponse) {
        hideLoading();
        if (getMvpView() != null) {
            ((RecoverPasswordView) getMvpView()).onValidateReccoveryCodeSuccess(recoverPasswordResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$RestorePassword
    public void p(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((RecoverPasswordView) getMvpView()).onRestorePasswordError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((RecoverPasswordView) getMvpView()).onRestorePasswordError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((RecoverPasswordView) getMvpView()).onRestorePasswordError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((RecoverPasswordView) getMvpView()).onRestorePasswordError(efectivaleException.getMessage());
        }
    }

    public void v(String str) {
        showLoading();
        if (getMvpView() != null) {
            RecoverPasswordRequest recoverPasswordRequest = new RecoverPasswordRequest();
            recoverPasswordRequest.setEmail(e5.b.c(str));
            this.f15571a.w0(recoverPasswordRequest);
        }
    }

    public void w(String str, String str2, String str3) {
        showLoading();
        if (getMvpView() != null) {
            RecoverPasswordRequest recoverPasswordRequest = new RecoverPasswordRequest();
            recoverPasswordRequest.setEmail(e5.b.c(str));
            recoverPasswordRequest.setTokenCode(e5.b.c(str2));
            recoverPasswordRequest.setNewPass(e5.b.c(str3));
            this.f15571a.A0(recoverPasswordRequest);
        }
    }

    public void x(String str, String str2) {
        showLoading();
        if (getMvpView() != null) {
            RecoverPasswordRequest recoverPasswordRequest = new RecoverPasswordRequest();
            recoverPasswordRequest.setEmail(e5.b.c(str));
            recoverPasswordRequest.setTokenCode(e5.b.c(str2));
            this.f15571a.Q0(recoverPasswordRequest);
        }
    }
}
