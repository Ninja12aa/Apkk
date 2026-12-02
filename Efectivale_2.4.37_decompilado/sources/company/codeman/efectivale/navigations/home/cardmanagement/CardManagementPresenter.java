package company.codeman.efectivale.navigations.home.cardmanagement;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.BlockCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RecoverNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestCancellationRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.UnasignCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.BlockCardResponse;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$blockCard;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$changeNip;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$recoverNip;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestAmount;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestCancellation;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$setNip;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$unasignCard;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.s1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardManagementPresenter extends SimpleDroidMVPPresenter<CardManagementView, CardManagementModel> implements CardManagementInteractorListener$blockCard, CardManagementInteractorListener$recoverNip, CardManagementInteractorListener$changeNip, CardManagementInteractorListener$requestAmount, CardManagementInteractorListener$requestCancellation, CardManagementInteractorListener$setNip, CardManagementInteractorListener$unasignCard {
    private s1 cardManagementInteractor;

    @Inject
    public CardManagementPresenter(s1 s1Var) {
        this.cardManagementInteractor = s1Var;
        s1Var.N(this);
        this.cardManagementInteractor.R(this);
        this.cardManagementInteractor.O(this);
        this.cardManagementInteractor.S(this);
        this.cardManagementInteractor.T(this);
        this.cardManagementInteractor.Q(this);
        this.cardManagementInteractor.U(this);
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

    public void blockCard(String str, int i6) {
        showLoading();
        if (getMvpView() != null) {
            BlockCardRequest blockCardRequest = new BlockCardRequest();
            blockCardRequest.setIdCard(e5.b.c(str));
            blockCardRequest.setStatus(i6);
            this.cardManagementInteractor.r(blockCardRequest);
        }
    }

    public void changeNip(String str, String str2, String str3) {
        showLoading();
        if (getMvpView() != null) {
            ChangeNipRequest changeNipRequest = new ChangeNipRequest();
            changeNipRequest.setIdCard(e5.b.c(str));
            changeNipRequest.setCurrentNip(e5.b.c(str2));
            changeNipRequest.setNewNip(e5.b.c(str3));
            this.cardManagementInteractor.s(changeNipRequest);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$blockCard
    public void onBlockCardError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onBlockCardError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onBlockCardError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onBlockCardError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onBlockCardError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$blockCard
    public void onBlockCardSuccess(BlockCardResponse blockCardResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onBlockCardSuccess(blockCardResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$changeNip
    public void onChangeNipError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onChangeNipError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onChangeNipError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onChangeNipError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onRecoverNipError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$changeNip
    public void onChangeNipSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onChangeNipSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$recoverNip
    public void onRecoverNipError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onRecoverNipError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onRecoverNipError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onRecoverNipError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onRecoverNipError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$recoverNip
    public void onRecoverNipSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onRecoverNipSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestAmount
    public void onRequestAmountError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onRequestAmountError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onRequestAmountError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onRequestAmountError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onRequestAmountError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestAmount
    public void onRequestAmountSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onRequestAmountSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestCancellation
    public void onRequestCancellationError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onRequestCancellationError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onRequestCancellationError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onRequestCancellationError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onRequestCancellationError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestCancellation
    public void onRequestCancellationSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onRequestCancellationSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$setNip
    public void onSetNipError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onSetNipError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onSetNipError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onSetNipError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onSetNipError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$setNip
    public void onSetNipSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onSetNipSuccess(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$unasignCard
    public void onUnasignCardError(EfectivaleException efectivaleException) {
        hideLoading();
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onUnasignCardError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onUnasignCardError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onUnasignCardError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onUnasignCardError(efectivaleException.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$unasignCard
    public void onUnasignCardSuccess(BaseResponse baseResponse) {
        hideLoading();
        if (getMvpView() != null) {
            getMvpView().onUnasignCardSuccess(baseResponse);
        }
    }

    public void recoverNip(String str, String str2) {
        showLoading();
        if (getMvpView() != null) {
            RecoverNipRequest recoverNipRequest = new RecoverNipRequest();
            recoverNipRequest.setIdCard(e5.b.c(str));
            recoverNipRequest.setPassword(e5.b.c(str2));
            Log.e("PRUEBAS", "request changeNip " + recoverNipRequest);
            this.cardManagementInteractor.J(recoverNipRequest);
        }
    }

    public void requestAmount(String str, double d6, String str2) {
        showLoading();
        if (getMvpView() != null) {
            RequestAmountRequest requestAmountRequest = new RequestAmountRequest();
            requestAmountRequest.setIdCard(e5.b.c(str));
            requestAmountRequest.setAmount(Double.valueOf(d6));
            requestAmountRequest.setComment(str2);
            this.cardManagementInteractor.K(requestAmountRequest);
        }
    }

    public void requestCancellation(String str, String str2, int i6) {
        showLoading();
        if (getMvpView() != null) {
            RequestCancellationRequest requestCancellationRequest = new RequestCancellationRequest();
            requestCancellationRequest.setIdCard(e5.b.c(str));
            requestCancellationRequest.setComment(str2);
            requestCancellationRequest.setCauseType(i6);
            this.cardManagementInteractor.L(requestCancellationRequest);
        }
    }

    public void setNip(String str, String str2, String str3, String str4) {
        showLoading();
        if (getMvpView() != null) {
            SetNipRequest setNipRequest = new SetNipRequest();
            setNipRequest.setIdCard(e5.b.c(str));
            setNipRequest.setNewNIP(str2);
            this.cardManagementInteractor.P(setNipRequest, str3, e5.b.c(str4));
        }
    }

    public void unasignCard(String str) {
        showLoading();
        if (getMvpView() != null) {
            UnasignCardRequest unasignCardRequest = new UnasignCardRequest();
            unasignCardRequest.setIdCard(e5.b.c(str));
            this.cardManagementInteractor.V(unasignCardRequest);
        }
    }
}
