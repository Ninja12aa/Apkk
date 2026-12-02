package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;
import company.codeman.efectivale.connection.interactors.listener.LocationInteractorListener$getLocationStation;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.a2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EfectiMapsPresenter extends SimpleDroidMVPPresenter<EfectiMapsView, EfectiMapsModel> implements LocationInteractorListener$getLocationStation {
    private a2 locationInteractor;

    @Inject
    public EfectiMapsPresenter(a2 a2Var) {
        this.locationInteractor = a2Var;
        a2Var.k(this);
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

    public void getLocationPantryStations(String str, String str2) {
        showLoading();
        if (getMvpView() != null) {
            this.locationInteractor.e(str, str2);
        }
    }

    public void getLocationStations(String str, String str2, String str3, int i6) {
        showLoading();
        if (getMvpView() != null) {
            this.locationInteractor.f(str, str2, str3, i6);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.LocationInteractorListener$getLocationStation
    public void onGetLocationStationError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onGetLocationStationError(EfectivaleApplication.d().getString(R.string.error_network_short));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onGetLocationStationError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onGetLocationStationError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            if (exc instanceof EfectivaleException) {
                getMvpView().onGetLocationStationError(((EfectivaleException) exc).getError().getBody().getMessage());
            } else {
                getMvpView().onGetLocationStationError(EfectivaleApplication.d().getString(R.string.service_error));
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.LocationInteractorListener$getLocationStation
    public void onGetLocationStationSuccess(GetLocationStationsResponse getLocationStationsResponse) {
        hideLoading();
        if (getMvpView() != null) {
            if (getLocationStationsResponse.getData() != null) {
                getPresentationModel().setStations(getLocationStationsResponse.getData().getStations());
            }
            getMvpView().onGetLocationStationSuccess(getLocationStationsResponse);
        }
    }
}
