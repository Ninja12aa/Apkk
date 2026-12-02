package x4;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginAdminRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginAdminResponse;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginAdmin;
import company.codeman.efectivale.navigations.access.loginadmin.LoginAdminView;
import e5.b;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.i0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends SimpleDroidMVPPresenter implements AccessInteractorListener$LoginAdmin {

    /* renamed from: a, reason: collision with root package name */
    private i0 f15473a;

    @Inject
    public a(i0 i0Var) {
        this.f15473a = i0Var;
        i0Var.F0(this);
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginAdmin
    public void a(EfectivaleException efectivaleException) {
        if (getMvpView() != null) {
            ((LoginAdminView) getMvpView()).hideLoading();
            if (efectivaleException instanceof EfectivaleNetworkException) {
                ((LoginAdminView) getMvpView()).onErrorLoginAdmin(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    ((LoginAdminView) getMvpView()).onErrorLoginAdmin(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        ((LoginAdminView) getMvpView()).onErrorLoginAdmin(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            ((LoginAdminView) getMvpView()).onErrorLoginAdmin(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$LoginAdmin
    public void q(LoginAdminResponse loginAdminResponse) {
        if (getMvpView() != null) {
            ((LoginAdminView) getMvpView()).hideLoading();
            ((LoginAdminView) getMvpView()).onSuccessLoginAdmin(loginAdminResponse);
        }
    }

    public void v(String str, String str2, String str3, String str4) {
        if (getMvpView() != null) {
            ((LoginAdminView) getMvpView()).showLoading();
            LoginAdminRequest loginAdminRequest = new LoginAdminRequest();
            loginAdminRequest.setUser(b.c(str));
            loginAdminRequest.setPassword(b.c(str2));
            loginAdminRequest.setCliente(b.c(str3));
            loginAdminRequest.setConsignatario(b.c(str4));
            loginAdminRequest.setDeviceInfo(b5.b.b());
            this.f15473a.u0(EfectivaleApplication.d(), loginAdminRequest);
        }
    }
}
