package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.VerCvvRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;
import company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$validateNip;
import company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$vercvv;
import company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$ververify;
import e5.b;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import javax.inject.Inject;
import t4.p2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class VerCvvPresenter extends SimpleDroidMVPPresenter<VerCvvView, VerCvvViewModel> implements VerCvvInteractorListener$vercvv, VerCvvInteractorListener$ververify, VerCvvInteractorListener$validateNip {
    private String mTimestampPeticionActual = "";
    private p2 verCvvInteractor;

    @Inject
    public VerCvvPresenter(p2 p2Var) {
        this.verCvvInteractor = p2Var;
        p2Var.l(this);
        this.verCvvInteractor.m(this);
        this.verCvvInteractor.k(this);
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

    public void OnValidateNipError(Exception exc) {
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onValidateNipError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onValidateNipError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onValidateNipError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onValidateNipError(exc.getMessage());
        }
    }

    public void OnValidateNipSuccess(VerCvvResponse verCvvResponse) {
        hideLoading();
        if (getMvpView() != null) {
            Log.i("PRUEBAS", "OnValidateNipSuccess Response presenter: " + verCvvResponse);
            if (verCvvResponse.getCodeResponse() == 401) {
                getMvpView().onSesionExpirada(verCvvResponse.getMessage());
            } else {
                getMvpView().onValidateNipSuccess(verCvvResponse);
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$ververify
    public void OnVerifyCodError(Exception exc) {
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onVerifyCodError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onVerifyCodError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onVerifyCodError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onVerifyCodError(exc.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$ververify
    public void OnVerifyCodSuccess(VerCvvResponse verCvvResponse) {
        hideLoading();
        if (getMvpView() != null) {
            Log.i("PRUEBAS", "verifyCod Response presenter: " + verCvvResponse);
            if (verCvvResponse.getCodeResponse() == 401) {
                getMvpView().onSesionExpirada(verCvvResponse.getMessage());
            } else {
                getMvpView().onVerifyCodSuccess(verCvvResponse);
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$vercvv
    public void onvercvvCardError(Exception exc) {
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onVerCvvError(EfectivaleApplication.d().getString(R.string.error_network));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onVerCvvError(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onVerCvvError(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onVerCvvError(exc.getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$vercvv
    public void onvercvvSuccess(VerCvvApiResponse verCvvApiResponse) {
        hideLoading();
        if (getMvpView() != null) {
            verCvvApiResponse.setTimestamp(this.mTimestampPeticionActual);
            Log.i("PRUEBAS", "VerCvv presenter: " + verCvvApiResponse);
            if (verCvvApiResponse.getCodeResponse() == 401) {
                getMvpView().onSesionExpirada(verCvvApiResponse.getMessage());
            } else {
                getMvpView().onVerCvvSuccess(verCvvApiResponse);
            }
        }
    }

    public void verCvv(String str, int i6, int i7, int i8) {
        showLoading();
        if (getMvpView() != null) {
            this.mTimestampPeticionActual = String.valueOf(System.currentTimeMillis());
            VerCvvRequest verCvvRequest = new VerCvvRequest();
            verCvvRequest.setIdCard(b.d(str, this.mTimestampPeticionActual));
            verCvvRequest.setTipotarjeta(i6);
            verCvvRequest.setCliente(i7);
            verCvvRequest.setConsignatario(i8);
            verCvvRequest.setAppPublicKey(e5.a.c());
            verCvvRequest.setVersionCifrado(2);
            this.verCvvInteractor.e(verCvvRequest, this.mTimestampPeticionActual);
        }
    }

    public void verifyCod(String str, String str2) {
        showLoading();
        if (getMvpView() != null) {
            VerCvvRequest verCvvRequest = new VerCvvRequest();
            verCvvRequest.setIdCard(b.c(str));
            verCvvRequest.setNipVerify(b.c(str2));
            this.verCvvInteractor.f(verCvvRequest);
        }
    }

    public void verCvv(String str, int i6, int i7, int i8, String str2) {
        showLoading();
        if (getMvpView() != null) {
            this.mTimestampPeticionActual = String.valueOf(System.currentTimeMillis());
            VerCvvRequest verCvvRequest = new VerCvvRequest();
            verCvvRequest.setIdCard(b.d(str, this.mTimestampPeticionActual));
            verCvvRequest.setTipotarjeta(i6);
            verCvvRequest.setCliente(i7);
            verCvvRequest.setConsignatario(i8);
            verCvvRequest.setNipVerify(b.d(str2, this.mTimestampPeticionActual));
            verCvvRequest.setAppPublicKey(e5.a.c());
            verCvvRequest.setVersionCifrado(2);
            this.verCvvInteractor.e(verCvvRequest, this.mTimestampPeticionActual);
        }
    }
}
