package company.codeman.efectivale.navigations.home;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$Signout;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import t4.i0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class HomePresenter extends SimpleDroidMVPPresenter<HomeView, HomeModel> implements AccessInteractorListener$Signout {
    private i0 accessInteractor;
    private List<String> cardType;

    @Inject
    public HomePresenter(i0 i0Var) {
        this.accessInteractor = i0Var;
        i0Var.N0(this);
    }

    public void initArray() {
        if (getPresentationModel() == null) {
            Log.e("HomePresenter", "¡El Modelo es nulo! Algo anda mal con el Singleton.");
            return;
        }
        List<Integer> cardTypes = getPresentationModel().getCardTypes();
        if (cardTypes != null && !cardTypes.isEmpty()) {
            this.cardType = new ArrayList();
            for (Integer num : cardTypes) {
                if (num.intValue() == 2) {
                    this.cardType.add(EfectivaleApplication.d().getString(R.string.label_spinner_fuel));
                }
                if (num.intValue() == 3) {
                    this.cardType.add(EfectivaleApplication.d().getString(R.string.label_spinner_corporate));
                }
            }
            if (getMvpView() != null && !this.cardType.isEmpty()) {
                getMvpView().onInitSpinner(this.cardType);
                return;
            }
            return;
        }
        Log.w("HomePresenter", "No hay tipos de tarjeta. ¿Falta llamar al servicio?");
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$Signout
    public void onSignoutError(EfectivaleException efectivaleException) {
        if (getPresentationModel().isShowLogin() && getMvpView() != null) {
            getMvpView().hideLoading();
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onErrorSignout(EfectivaleApplication.d().getString(R.string.error_network_short));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorSignout(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onErrorSignout(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onErrorSignout(efectivaleException.getError().getBody().getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AccessInteractorListener$Signout
    public void onSignoutSuccess(BaseResponse baseResponse) {
        if (getMvpView() != null) {
            if (getPresentationModel().isShowLogin()) {
                getMvpView().hideLoading();
            }
            getMvpView().onSuccessSignout(baseResponse);
        }
    }

    public void signout(boolean z6) {
        if (getPresentationModel() != null) {
            getPresentationModel().setShowLogin(z6);
        }
        if (z6 && getMvpView() != null) {
            getMvpView().showLoading(true);
        }
        this.accessInteractor.P0();
    }

    @Override // io.appflate.droidmvp.SimpleDroidMVPPresenter, io.appflate.droidmvp.DroidMVPPresenter
    public void attachView(HomeView homeView, HomeModel homeModel) {
        super.attachView((HomePresenter) homeView, (HomeView) homeModel);
        if (EfectivaleApplication.d().c() == null || EfectivaleApplication.d().c().getUser() == null || EfectivaleApplication.d().c().getUser().getUserType() != 1) {
            return;
        }
        initArray();
    }
}
