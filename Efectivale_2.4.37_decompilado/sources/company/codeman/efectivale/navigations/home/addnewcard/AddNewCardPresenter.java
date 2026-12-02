package company.codeman.efectivale.navigations.home.addnewcard;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.AddCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$addNewCard;
import e5.b;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.s1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AddNewCardPresenter extends SimpleDroidMVPPresenter<AddNewCardView, AddNewCardModel> implements CardManagementInteractorListener$addNewCard {
    private s1 cardManagementInteractor;

    @Inject
    public AddNewCardPresenter(s1 s1Var) {
        this.cardManagementInteractor = s1Var;
        s1Var.M(this);
    }

    public void addNewCard(int i6, String str, String str2, String str3, int i7) {
        if (getMvpView() != null) {
            getMvpView().showLoading();
            AddCardRequest addCardRequest = new AddCardRequest();
            addCardRequest.setCardType(i6);
            addCardRequest.setCardNumber(b.c(str));
            addCardRequest.setExpiryDate(str2);
            if (i6 != 2) {
                if (i6 != 3 && i6 != 4 && i6 != 5 && i6 != 6) {
                    if (i6 != 8) {
                        addCardRequest.setEmployeNumber(b.c(str3));
                    }
                } else {
                    addCardRequest.setEmployeNumber(b.c(str3));
                    addCardRequest.setNipVerify(b.c(i7 + ""));
                }
                this.cardManagementInteractor.q(addCardRequest);
            }
            addCardRequest.setPin(b.c(str3));
            this.cardManagementInteractor.q(addCardRequest);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$addNewCard
    public void onAddNewCardError(Exception exc) {
        if (getMvpView() != null) {
            getMvpView().hideLoading();
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onErrorAddNewCard(EfectivaleApplication.d().getString(R.string.error_network_short));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorAddNewCard(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onErrorAddNewCard(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            if (exc instanceof EfectivaleException) {
                getMvpView().onErrorAddNewCard(((EfectivaleException) exc).getError().getBody().getMessage());
            } else {
                getMvpView().onErrorAddNewCard(EfectivaleApplication.d().getString(R.string.service_error));
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$addNewCard
    public void onAddNewCardSuccess(AddCardResponse addCardResponse) {
        if (getMvpView() != null) {
            getMvpView().onSuccessAddNewCard(addCardResponse);
            getMvpView().hideLoading();
        }
    }
}
