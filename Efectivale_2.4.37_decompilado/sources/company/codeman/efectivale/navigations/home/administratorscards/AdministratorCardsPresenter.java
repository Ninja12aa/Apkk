package company.codeman.efectivale.navigations.home.administratorscards;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeCardStatusRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeParametersRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RefundAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ResetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$assignAmount;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardParameters;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardStatus;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getLastTransactions;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getParameters;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$refundAmount;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$resetNip;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.b1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AdministratorCardsPresenter extends SimpleDroidMVPPresenter<AdministratorCardsView, AdministratorCardsModel> implements AdministrationInteractorListener$assignAmount, AdministrationInteractorListener$refundAmount, AdministrationInteractorListener$changeCardStatus, AdministrationInteractorListener$resetNip, AdministrationInteractorListener$getLastTransactions, AdministrationInteractorListener$changeCardParameters, AdministrationInteractorListener$getParameters {
    private b1 administrationInteractor;

    @Inject
    public AdministratorCardsPresenter(b1 b1Var) {
        this.administrationInteractor = b1Var;
        b1Var.T(this);
        this.administrationInteractor.Z(this);
        this.administrationInteractor.V(this);
        this.administrationInteractor.a0(this);
        this.administrationInteractor.X(this);
        this.administrationInteractor.U(this);
        this.administrationInteractor.Y(this);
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

    public void assignAmount(int i6, String str, int i7, String str2, double d6, boolean z6, int i8, String str3) {
        showLoading();
        if (getMvpView() != null) {
            AssignAmountRequest assignAmountRequest = new AssignAmountRequest();
            assignAmountRequest.setIdCard(str);
            assignAmountRequest.setCardNumber(str3);
            assignAmountRequest.setStatus(i7);
            assignAmountRequest.setComment(str2);
            assignAmountRequest.setAmount(d6);
            assignAmountRequest.setAuthorized(z6);
            assignAmountRequest.setIdRequestAmount(i6);
            assignAmountRequest.setCardType(i8);
            this.administrationInteractor.s(assignAmountRequest);
        }
    }

    public void changeCardParameters(ChangeParametersRequest changeParametersRequest) {
        showLoading();
        if (getMvpView() != null) {
            this.administrationInteractor.t(changeParametersRequest);
        }
    }

    public void changeCardStatus(int i6, String str, int i7, int i8, int i9) {
        showLoading();
        if (getMvpView() != null) {
            ChangeCardStatusRequest changeCardStatusRequest = new ChangeCardStatusRequest();
            changeCardStatusRequest.setCardType(i6);
            changeCardStatusRequest.setIdCard(str);
            changeCardStatusRequest.setStatus(i7);
            changeCardStatusRequest.setCliente(i8);
            changeCardStatusRequest.setConsignatario(i9);
            this.administrationInteractor.u(changeCardStatusRequest);
        }
    }

    public void getLastTransactions(String str, String str2) {
        showLoading();
        this.administrationInteractor.w(str, str2);
    }

    public void getParameters(String str, String str2) {
        showLoading();
        this.administrationInteractor.x(str, str2);
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$assignAmount
    public void onAssignAmountError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onAssignAmountError(EfectivaleApplication.d().getString(R.string.error_network));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onAssignAmountError(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onAssignAmountError(exc.getMessage());
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$assignAmount
    public void onAssignAmountSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onAssignAmountSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardParameters
    public void onChangeCardParametersError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onChangeCardParametersError(EfectivaleApplication.d().getString(R.string.error_network));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onChangeCardParametersError(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onChangeCardParametersError(exc.getMessage());
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardParameters
    public void onChangeCardParametersSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onChangeCardParametersSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardStatus
    public void onChangeCardStatusError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onChangeCardStatusError(EfectivaleApplication.d().getString(R.string.error_network));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onChangeCardStatusError(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onChangeCardStatusError(exc.getMessage());
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardStatus
    public void onChangeCardStatusSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onChangeCardStatusSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getLastTransactions
    public void onGetLastTransactionsError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onGetLastTransactionsError(EfectivaleApplication.d().getString(R.string.error_network));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onGetLastTransactionsError(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onGetLastTransactionsError(exc.getMessage());
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getLastTransactions
    public void onGetLastTransactionsSuccess(LastTransactionsResponse lastTransactionsResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onGetLastTransactionsSuccess(lastTransactionsResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getParameters
    public void onGetParametersError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onGetParametersError(EfectivaleApplication.d().getString(R.string.error_network));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onGetParametersError(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onGetParametersError(exc.getMessage());
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getParameters
    public void onGetParametersSuccess(GetParametersResponse getParametersResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onGetParametersSuccess(getParametersResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$refundAmount
    public void onRefundAmountError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onRefundAmountError(EfectivaleApplication.d().getString(R.string.error_network));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onRefundAmountError(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onRefundAmountError(exc.getMessage());
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$refundAmount
    public void onRefundAmountSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onRefundAmountSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$resetNip
    public void onResetNipError(Exception exc) {
        hideLoading();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onResetNipError(EfectivaleApplication.d().getString(R.string.error_network));
            } else if (exc instanceof EfectivaleHttpException) {
                getMvpView().onResetNipError(EfectivaleApplication.d().getString(R.string.service_error_server));
            } else {
                getMvpView().onResetNipError(exc.getMessage());
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$resetNip
    public void onResetNipSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onResetNipSuccess(baseResponse);
        }
    }

    public void refundAmount(int i6, String str, double d6) {
        showLoading();
        if (getMvpView() != null) {
            RefundAmountRequest refundAmountRequest = new RefundAmountRequest();
            refundAmountRequest.setTypeCard(i6);
            refundAmountRequest.setIdCard(str);
            refundAmountRequest.setAmount(d6);
            Log.e("REFUND", refundAmountRequest.toString());
            this.administrationInteractor.Q(refundAmountRequest);
        }
    }

    public void resetNip(int i6) {
        showLoading();
        if (getMvpView() != null) {
            ResetNipRequest resetNipRequest = new ResetNipRequest();
            resetNipRequest.setIdCard(i6);
            this.administrationInteractor.R(resetNipRequest);
        }
    }
}
