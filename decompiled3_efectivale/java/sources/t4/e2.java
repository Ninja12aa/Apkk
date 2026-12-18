package t4;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.base.DataUser;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleUnknownHttpException;
import company.codeman.efectivale.connection.entities.MovementsEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$balanceInfo;
import company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$programalealtad;
import company.codeman.efectivale.connection.interactors.listener.MovementsInteractorListener$transactions;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e2 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15102a;

    /* renamed from: b, reason: collision with root package name */
    private MovementsEntity f15103b;

    /* renamed from: c, reason: collision with root package name */
    private MovementsInteractorListener$balanceInfo f15104c;

    /* renamed from: d, reason: collision with root package name */
    private MovementsInteractorListener$transactions f15105d;

    /* renamed from: e, reason: collision with root package name */
    private MovementsInteractorListener$programalealtad f15106e;

    public e2(MovementsEntity movementsEntity) {
        this.f15103b = movementsEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(CheckCredentialsResponse checkCredentialsResponse) {
        if (this.f15106e != null) {
            Log.e("PRUEBAS", "acceptTerminos Response " + checkCredentialsResponse);
            this.f15106e.onSuccessAceptaPrograma(checkCredentialsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Throwable th) {
        MovementsInteractorListener$programalealtad movementsInteractorListener$programalealtad = this.f15106e;
        if (movementsInteractorListener$programalealtad != null) {
            if (th instanceof IOException) {
                movementsInteractorListener$programalealtad.onErrorAceptaPrograma(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                movementsInteractorListener$programalealtad.onErrorAceptaPrograma((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                movementsInteractorListener$programalealtad.onErrorAceptaPrograma((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(String str, BalanceInfoResponse balanceInfoResponse) {
        Objects.toString(balanceInfoResponse);
        MovementsInteractorListener$balanceInfo movementsInteractorListener$balanceInfo = this.f15104c;
        if (movementsInteractorListener$balanceInfo != null) {
            movementsInteractorListener$balanceInfo.onGetBalanceInfoSuccess(str, balanceInfoResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(Throwable th) {
        Log.e("PRUEBAS", "balanceInfo Error " + th.toString());
        MovementsInteractorListener$balanceInfo movementsInteractorListener$balanceInfo = this.f15104c;
        if (movementsInteractorListener$balanceInfo != null) {
            if (th instanceof IOException) {
                movementsInteractorListener$balanceInfo.onGetBalanceInfoError(new EfectivaleException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                movementsInteractorListener$balanceInfo.onGetBalanceInfoError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                movementsInteractorListener$balanceInfo.onGetBalanceInfoError((EfectivaleException) th);
            } else {
                movementsInteractorListener$balanceInfo.onGetBalanceInfoError(new EfectivaleUnknownHttpException("Unknown exception", th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str, TransactionsResponse transactionsResponse) {
        Objects.toString(transactionsResponse);
        MovementsInteractorListener$transactions movementsInteractorListener$transactions = this.f15105d;
        if (movementsInteractorListener$transactions != null) {
            movementsInteractorListener$transactions.onGetTransactionsSuccess(str, transactionsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Throwable th) {
        Log.e("PRUEBAS", "transactions Error " + th);
        MovementsInteractorListener$transactions movementsInteractorListener$transactions = this.f15105d;
        if (movementsInteractorListener$transactions != null) {
            if (th instanceof IOException) {
                movementsInteractorListener$transactions.onGetTransactionsError(new EfectivaleException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                movementsInteractorListener$transactions.onGetTransactionsError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                movementsInteractorListener$transactions.onGetTransactionsError((EfectivaleException) th);
            } else {
                movementsInteractorListener$transactions.onGetTransactionsError(new EfectivaleUnknownHttpException("Unknown exception", th));
            }
        }
    }

    public void g(LoginRequest loginRequest) {
        this.f15102a = this.f15103b.acceptProgramaLealtad("efectivale_android_dev", loginRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.c2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                e2.this.i((CheckCredentialsResponse) obj);
            }
        }, new Consumer() { // from class: t4.d2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                e2.this.j((Throwable) obj);
            }
        });
    }

    public void h(final String str) {
        this.f15102a = this.f15103b.balanceInfo("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), e5.b.c(str)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.y1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                e2.this.k(str, (BalanceInfoResponse) obj);
            }
        }, new Consumer() { // from class: t4.z1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                e2.this.l((Throwable) obj);
            }
        });
    }

    public void o(MovementsInteractorListener$balanceInfo movementsInteractorListener$balanceInfo) {
        this.f15104c = movementsInteractorListener$balanceInfo;
    }

    public void p(MovementsInteractorListener$programalealtad movementsInteractorListener$programalealtad) {
        this.f15106e = movementsInteractorListener$programalealtad;
    }

    public void q(MovementsInteractorListener$transactions movementsInteractorListener$transactions) {
        this.f15105d = movementsInteractorListener$transactions;
    }

    public void r(final String str) {
        if (str != null) {
            DataUser c7 = EfectivaleApplication.d().c();
            if (c7 != null && c7.getUser() != null) {
                this.f15102a = this.f15103b.transactions(e5.b.c(str), "", "", "efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken())).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.a2
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        e2.this.m(str, (TransactionsResponse) obj);
                    }
                }, new Consumer() { // from class: t4.b2
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        e2.this.n((Throwable) obj);
                    }
                });
            } else {
                MovementsInteractorListener$transactions movementsInteractorListener$transactions = this.f15105d;
                if (movementsInteractorListener$transactions != null) {
                    movementsInteractorListener$transactions.onGetTransactionsError(new EfectivaleException("Sesión expirada"));
                }
            }
        }
    }
}
