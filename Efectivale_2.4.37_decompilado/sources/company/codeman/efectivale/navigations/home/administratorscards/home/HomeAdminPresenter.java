package company.codeman.efectivale.navigations.home.administratorscards.home;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.SearchCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getCards;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$searchCard;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsModel;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.b1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class HomeAdminPresenter extends SimpleDroidMVPPresenter<HomeAdminView, AdministratorCardsModel> implements AdministrationInteractorListener$getCards, AdministrationInteractorListener$searchCard {
    private b1 administrationInteractor;

    @Inject
    public HomeAdminPresenter(b1 b1Var) {
        this.administrationInteractor = b1Var;
        b1Var.W(this);
        this.administrationInteractor.b0(this);
    }

    private void hideLoading() {
        if (getMvpView() != null) {
            getMvpView().hideLoading();
        }
    }

    public void getCards(boolean z6) {
        if (getMvpView() != null) {
            if (z6) {
                getMvpView().showLoading();
            } else {
                getMvpView().showLoading();
            }
        }
        this.administrationInteractor.v(getPresentationModel().getCartTypeSelected(), getPresentationModel().getPage());
    }

    public void getNextPage() {
        if (getMvpView() != null) {
            getMvpView().showScrollProgress();
        }
        getPresentationModel().setPage(getPresentationModel().getPage() + 1);
        this.administrationInteractor.v(getPresentationModel().getCartTypeSelected(), getPresentationModel().getPage());
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getCards
    public void onGetCardsError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onErrorGetCards(EfectivaleApplication.d().getString(R.string.error_network_short));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onErrorGetCards(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onErrorGetCards(EfectivaleApplication.d().getString(R.string.service_error));
            }
            getMvpView().hideLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getCards
    public void onGetCardsSuccess(GetCardsResponse getCardsResponse) {
        hideLoading();
        if (getMvpView() != null) {
            if (getCardsResponse.getCodeResponse() == 0) {
                getPresentationModel().setGetCardsResponse(getCardsResponse);
            }
            getMvpView().onSuccessGetCards(getCardsResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$searchCard
    public void onSearchCardError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onSearchCardError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onSearchCardError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onSearchCardError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onSearchCardError(exc.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$searchCard
    public void onSearchCardSuccess(GetCardsResponse getCardsResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onSearchCardSuccess(getCardsResponse);
        }
    }

    public void searchCard() {
        if (getMvpView() != null) {
            if (!getPresentationModel().getQuerySearch().isEmpty()) {
                getMvpView().showLoading();
                SearchCardRequest searchCardRequest = new SearchCardRequest();
                searchCardRequest.setCardType(getPresentationModel().getCartTypeSelected());
                searchCardRequest.setCardNumber(getPresentationModel().getQuerySearch());
                this.administrationInteractor.S(searchCardRequest);
            }
            getMvpView().hideLoading();
        }
    }

    @Override // io.appflate.droidmvp.SimpleDroidMVPPresenter, io.appflate.droidmvp.DroidMVPPresenter
    public void attachView(HomeAdminView homeAdminView, AdministratorCardsModel administratorCardsModel) {
        super.attachView((HomeAdminPresenter) homeAdminView, (HomeAdminView) administratorCardsModel);
    }
}
