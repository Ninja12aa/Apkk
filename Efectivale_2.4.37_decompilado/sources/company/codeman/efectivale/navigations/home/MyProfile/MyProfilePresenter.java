package company.codeman.efectivale.navigations.home.MyProfile;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNewPasswordRequest;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$SetNewPassword;
import e5.b;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.i0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyProfilePresenter extends SimpleDroidMVPPresenter<MyProfileView, MyProfileModel> implements AccessInteractorListener$SetNewPassword {
    private i0 accessInteractor;

    @Inject
    public MyProfilePresenter(i0 i0Var) {
        this.accessInteractor = i0Var;
        i0Var.I0(this);
    }

    private void hideLoading() {
        if (getMvpView() != null) {
            getMvpView().hideLoading();
        }
    }

    private void showLoading() {
        if (getMvpView() != null) {
            getMvpView().showLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$SetNewPassword
    public void onSetNewPasswordError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onErrorChangePassword(EfectivaleApplication.d().getString(R.string.error_network_short));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorChangePassword(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onErrorChangePassword(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onErrorChangePassword(efectivaleException.getError().getBody().getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$SetNewPassword
    public void onSetNewPasswordSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onSuccessChangePassword(baseResponse);
        }
    }

    public void setNewPassword(String str, String str2, boolean z6) {
        showLoading();
        if (getMvpView() != null) {
            SetNewPasswordRequest setNewPasswordRequest = new SetNewPasswordRequest();
            setNewPasswordRequest.setCurrentPassword(b.c(str));
            setNewPasswordRequest.setNewPassword(b.c(str2));
            if (z6) {
                this.accessInteractor.J0(setNewPasswordRequest);
            } else {
                this.accessInteractor.H0(setNewPasswordRequest);
            }
        }
    }
}
