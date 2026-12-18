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
import t4.x1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class EfectiMapsPresenter extends SimpleDroidMVPPresenter<EfectiMapsView, EfectiMapsModel> implements LocationInteractorListener$getLocationStation {
    private x1 locationInteractor;

    @Inject
    public EfectiMapsPresenter(x1 x1Var) {
        this.locationInteractor = x1Var;
        x1Var.k(this);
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
