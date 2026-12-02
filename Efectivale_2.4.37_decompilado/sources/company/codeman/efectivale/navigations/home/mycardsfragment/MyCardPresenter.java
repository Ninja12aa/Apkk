package company.codeman.efectivale.navigations.home.mycardsfragment;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$balanceInfo;
import company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$programalealtad;
import company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$transactions;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import t4.h2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyCardPresenter extends SimpleDroidMVPPresenter<MyCardView, MyCardModel> implements MovementsInteractorListener$balanceInfo, MovementsInteractorListener$transactions, MovementsInteractorListener$programalealtad {
    private h2 movementsInteractor;
    private final Set<String> balanceEnCurso = new HashSet();
    private final Set<String> movimientosEnCurso = new HashSet();
    private final Set<String> refrescarMovimientos = new HashSet();

    @Inject
    public MyCardPresenter(h2 h2Var) {
        this.movementsInteractor = h2Var;
        h2Var.o(this);
        this.movementsInteractor.q(this);
        this.movementsInteractor.p(this);
    }

    private TransactionsResponse interationHasMap(HashMap<String, TransactionsResponse> hashMap, String str) {
        TransactionsResponse transactionsResponse = null;
        for (Map.Entry<String, TransactionsResponse> entry : hashMap.entrySet()) {
            if (str.equals(String.valueOf(entry.getKey()))) {
                transactionsResponse = entry.getValue();
            }
        }
        return transactionsResponse;
    }

    private void pedirBalance(String str) {
        this.refrescarMovimientos.add(str);
        if (!this.balanceEnCurso.add(str)) {
            return;
        }
        getMvpView().showLoading();
        this.movementsInteractor.h(str);
    }

    public void aceptaProgramaLealtadDP(int i6, int i7, String str, String str2, String str3, boolean z6) {
        if (getMvpView() != null) {
            LoginRequest loginRequest = new LoginRequest();
            loginRequest.setPrograma(i6);
            loginRequest.setServicio(i7);
            loginRequest.setIduser(e5.b.c(str));
            loginRequest.setTarjetaid(e5.b.c(str2));
            loginRequest.setTarjeta(e5.b.c(str3));
            loginRequest.setAcepta(z6);
            getMvpView().showLoading();
            this.movementsInteractor.g(loginRequest);
        }
    }

    public boolean cargandoMovimientos() {
        return !this.movimientosEnCurso.isEmpty();
    }

    public void getBalanceInfo(boolean z6, int i6, boolean z7) {
        TransactionsResponse transactionsResponse;
        if (getMvpView() == null) {
            return;
        }
        HashMap<String, TransactionsResponse> responseHashMap = getPresentationModel().getResponseHashMap();
        if (responseHashMap != null) {
            transactionsResponse = interationHasMap(responseHashMap, i6 + "");
        } else {
            transactionsResponse = null;
        }
        if (transactionsResponse != null && !z6 && !z7) {
            getMvpView().onSuccessGetTransactions(transactionsResponse);
        } else {
            pedirBalance(i6 + "");
        }
        getMvpView().hideLoadingRefresh();
    }

    public int getIndexOf(List<DataCards> list, String str) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (Integer.parseInt(list.get(i6).getIdCard()) == Integer.parseInt(str)) {
                return i6;
            }
        }
        return -1;
    }

    public void getTransactions(boolean z6, String str) {
        boolean z7;
        TransactionsResponse transactionsResponse;
        if (getMvpView() != null && str != null) {
            if (!this.refrescarMovimientos.remove(str) && !z6) {
                z7 = false;
            } else {
                z7 = true;
            }
            HashMap<String, TransactionsResponse> responseHashMap = getPresentationModel().getResponseHashMap();
            if (responseHashMap != null) {
                transactionsResponse = interationHasMap(responseHashMap, str);
            } else {
                transactionsResponse = null;
            }
            if (transactionsResponse != null) {
                getMvpView().onSuccessGetTransactions(transactionsResponse);
                if (!z7) {
                    return;
                }
            }
            if (this.movimientosEnCurso.add(str)) {
                if (transactionsResponse == null) {
                    getMvpView().showLoading();
                }
                this.movementsInteractor.r(str);
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$programalealtad
    public void onErrorAceptaPrograma(Exception exc) {
        if (getMvpView() != null) {
            if (getPresentationModel().getDataCardsList() == null) {
                getPresentationModel().setDataCardsList(new ArrayList());
            }
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onErrorAceptaPrograma(EfectivaleApplication.d().getString(R.string.error_network_short));
            } else if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorAceptaPrograma(EfectivaleApplication.d().getString(R.string.service_error_server));
                } else if (efectivaleHttpException.getResponseCode() == 503) {
                    getMvpView().onErrorAceptaPrograma(EfectivaleApplication.d().getString(R.string.service_error_charles));
                }
            } else {
                getMvpView().onErrorAceptaPrograma(EfectivaleApplication.d().getString(R.string.service_error));
            }
        }
        getMvpView().hideLoading();
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$balanceInfo
    public void onGetBalanceInfoError(Exception exc) {
        this.balanceEnCurso.clear();
        if (getMvpView() != null) {
            getMvpView().hideLoading();
            if (getPresentationModel().getDataCardsList() == null) {
                getPresentationModel().setDataCardsList(new ArrayList());
            }
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onErrorGetBalanceInfo(null, EfectivaleApplication.d().getString(R.string.error_network_short));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorGetBalanceInfo(null, EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onErrorGetBalanceInfo(null, EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onErrorGetBalanceInfo(null, EfectivaleApplication.d().getString(R.string.service_error));
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$balanceInfo
    public void onGetBalanceInfoSuccess(String str, BalanceInfoResponse balanceInfoResponse) {
        this.balanceEnCurso.remove(str);
        if (getMvpView() != null) {
            if (balanceInfoResponse.getCodeResponse() == 0) {
                List<DataCards> dataCardsList = getPresentationModel().getDataCardsList();
                if (dataCardsList != null) {
                    if (!str.equals("0")) {
                        int indexOf = getIndexOf(dataCardsList, str);
                        int indexOf2 = getIndexOf(balanceInfoResponse.getData().getCards(), str);
                        if (indexOf != -1 && indexOf2 != -1) {
                            if (dataCardsList.get(indexOf).getBalance() != balanceInfoResponse.getData().getCards().get(indexOf2).getBalance()) {
                                dataCardsList.get(indexOf).setBalance(balanceInfoResponse.getData().getCards().get(indexOf2).getBalance());
                            }
                            dataCardsList.get(indexOf).setStatus(balanceInfoResponse.getData().getCards().get(indexOf2).getStatus());
                            dataCardsList.get(indexOf).setMuestraPrograma(balanceInfoResponse.getData().getCards().get(indexOf2).isMuestraPrograma());
                            dataCardsList.get(indexOf).setTienePrograma(balanceInfoResponse.getData().getCards().get(indexOf2).isTienePrograma());
                            dataCardsList.get(indexOf).setEncabezadoPromo(balanceInfoResponse.getData().getCards().get(indexOf2).getEncabezadoPromo());
                            dataCardsList.get(indexOf).setProgramaPrecio(balanceInfoResponse.getData().getCards().get(indexOf2).getProgramaPrecio());
                            dataCardsList.get(indexOf).setProgramaPrecioLetra(balanceInfoResponse.getData().getCards().get(indexOf2).getProgramaPrecioLetra());
                            dataCardsList.get(indexOf).setMuestraProtect(balanceInfoResponse.getData().getCards().get(indexOf2).isMuestraProtect());
                            dataCardsList.get(indexOf).setTieneProtect(balanceInfoResponse.getData().getCards().get(indexOf2).isTieneProtect());
                            dataCardsList.get(indexOf).setInvitacionProtect(balanceInfoResponse.getData().getCards().get(indexOf2).getInvitacionProtect());
                            dataCardsList.get(indexOf).setPrecioProtect(balanceInfoResponse.getData().getCards().get(indexOf2).getPrecioProtect());
                            dataCardsList.get(indexOf).setPrecioLetraProtect(balanceInfoResponse.getData().getCards().get(indexOf2).getPrecioLetraProtect());
                            dataCardsList.get(indexOf).setMuestraGadgets(balanceInfoResponse.getData().getCards().get(indexOf2).isMuestraGadgets());
                            dataCardsList.get(indexOf).setTieneGadgets(balanceInfoResponse.getData().getCards().get(indexOf2).isTieneGadgets());
                            dataCardsList.get(indexOf).setInvitacionGadgets(balanceInfoResponse.getData().getCards().get(indexOf2).getInvitacionGadgets());
                            dataCardsList.get(indexOf).setPrecioGadgets(balanceInfoResponse.getData().getCards().get(indexOf2).getPrecioGadgets());
                            dataCardsList.get(indexOf).setPrecioLetraGadgets(balanceInfoResponse.getData().getCards().get(indexOf2).getPrecioLetraGadgets());
                            dataCardsList.get(indexOf).setPromociones(balanceInfoResponse.getData().getCards().get(indexOf2).getPromociones());
                            dataCardsList.get(indexOf).setHideBalance(balanceInfoResponse.getData().getCards().get(indexOf2).getHideBalance());
                            getPresentationModel().setDataCardsList(dataCardsList);
                            getMvpView().onSuccessGetBalanceInfo(dataCardsList);
                            return;
                        }
                        getPresentationModel().setDataCardsList(balanceInfoResponse.getData().getCards());
                        getMvpView().onSuccessGetBalanceInfo(balanceInfoResponse.getData().getCards());
                        return;
                    }
                    getPresentationModel().setDataCardsList(balanceInfoResponse.getData().getCards());
                    getMvpView().onSuccessGetBalanceInfo(balanceInfoResponse.getData().getCards());
                    return;
                }
                getPresentationModel().setDataCardsList(balanceInfoResponse.getData().getCards());
                getMvpView().onSuccessGetBalanceInfo(balanceInfoResponse.getData().getCards());
                return;
            }
            getMvpView().onErrorGetBalanceInfo(balanceInfoResponse, null);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$transactions
    public void onGetTransactionsError(Exception exc) {
        this.movimientosEnCurso.clear();
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onErrorGetTransactions(EfectivaleApplication.d().getString(R.string.error_network_short));
            } else if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorGetTransactions(EfectivaleApplication.d().getString(R.string.service_error_server));
                } else if (efectivaleHttpException.getResponseCode() == 503) {
                    getMvpView().onErrorGetTransactions(EfectivaleApplication.d().getString(R.string.service_error_charles));
                }
            } else {
                getMvpView().onErrorGetTransactions(EfectivaleApplication.d().getString(R.string.service_error));
            }
            getMvpView().hideLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$transactions
    public void onGetTransactionsSuccess(String str, TransactionsResponse transactionsResponse) {
        this.movimientosEnCurso.remove(str);
        HashMap<String, TransactionsResponse> responseHashMap = getPresentationModel().getResponseHashMap();
        if (responseHashMap == null) {
            HashMap<String, TransactionsResponse> hashMap = new HashMap<>();
            hashMap.put(str, transactionsResponse);
            getPresentationModel().setResponseHashMap(hashMap);
        } else {
            responseHashMap.put(str, transactionsResponse);
            getPresentationModel().setResponseHashMap(null);
            getPresentationModel().setResponseHashMap(responseHashMap);
        }
        if (getMvpView() != null) {
            getMvpView().onSuccessGetTransactions(transactionsResponse);
            getMvpView().hideLoading();
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$programalealtad
    public void onSuccessAceptaPrograma(CheckCredentialsResponse checkCredentialsResponse) {
        getMvpView().onSuccessAceptaPrograma(checkCredentialsResponse);
    }

    @Override // io.appflate.droidmvp.SimpleDroidMVPPresenter, io.appflate.droidmvp.DroidMVPPresenter
    public void attachView(MyCardView myCardView, MyCardModel myCardModel) {
        super.attachView((MyCardPresenter) myCardView, (MyCardView) myCardModel);
        if (EfectivaleApplication.d().e().d("KEY_UPDATE_CARD")) {
            return;
        }
        if (getPresentationModel().getDataCardsList() == null) {
            getBalanceInfo(false, 0, false);
        } else {
            getMvpView().onSuccessGetBalanceInfo(getPresentationModel().getDataCardsList());
        }
    }
}
