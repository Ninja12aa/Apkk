package t4;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.entities.CardManagementEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.VerCvvRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;
import company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$validateNip;
import company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$vercvv;
import company.codeman.efectivale.connection.interactors.listener.VerCvvInteractorListener$ververify;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.IOException;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class p2 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15171a;

    /* renamed from: b, reason: collision with root package name */
    private VerCvvInteractorListener$vercvv f15172b;

    /* renamed from: c, reason: collision with root package name */
    private VerCvvInteractorListener$ververify f15173c;

    /* renamed from: d, reason: collision with root package name */
    private VerCvvInteractorListener$validateNip f15174d;

    /* renamed from: e, reason: collision with root package name */
    private CardManagementEntity f15175e;

    @Inject
    public p2(CardManagementEntity cardManagementEntity) {
        this.f15175e = cardManagementEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(VerCvvApiResponse verCvvApiResponse) {
        Log.e("PRUEBAS", this.f15172b.toString());
        if (this.f15172b != null) {
            Log.e("PRUEBAS", "VerCvv Response Interactor: " + verCvvApiResponse);
            this.f15172b.onvercvvSuccess(verCvvApiResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Throwable th) {
        Log.e("PRUEBAS", "VerCvv Error " + th);
        VerCvvInteractorListener$vercvv verCvvInteractorListener$vercvv = this.f15172b;
        if (verCvvInteractorListener$vercvv != null) {
            if (th instanceof IOException) {
                verCvvInteractorListener$vercvv.onvercvvCardError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                verCvvInteractorListener$vercvv.onvercvvCardError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                verCvvInteractorListener$vercvv.onvercvvCardError((EfectivaleException) th);
            } else {
                verCvvInteractorListener$vercvv.onvercvvCardError(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(VerCvvResponse verCvvResponse) {
        Log.e("PRUEBAS", this.f15173c.toString());
        if (this.f15173c != null) {
            Log.e("PRUEBAS", "VerifyCod Response Interactor: " + verCvvResponse);
            this.f15173c.OnVerifyCodSuccess(verCvvResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Throwable th) {
        Log.e("PRUEBAS", "VerifyCod Error " + th);
        if (this.f15172b != null) {
            if (th instanceof IOException) {
                this.f15173c.OnVerifyCodError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                this.f15173c.OnVerifyCodError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                this.f15173c.OnVerifyCodError((EfectivaleException) th);
            } else {
                this.f15173c.OnVerifyCodError(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    public void e(VerCvvRequest verCvvRequest, String str) {
        Log.e("PRUEBAS", "VerCvv Request" + verCvvRequest);
        this.f15171a = this.f15175e.verCvv("efectivale_android_dev", e5.b.d(EfectivaleApplication.d().c().getIdUser(), str), e5.b.d(EfectivaleApplication.d().c().getAccessToken(), str), verCvvRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.n2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                p2.this.g((VerCvvApiResponse) obj);
            }
        }, new Consumer() { // from class: t4.o2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                p2.this.h((Throwable) obj);
            }
        });
    }

    public void f(VerCvvRequest verCvvRequest) {
        Log.e("PRUEBAS", "VerifyCod Request: " + verCvvRequest);
        this.f15171a = this.f15175e.verifyCod("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), verCvvRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.l2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                p2.this.i((VerCvvResponse) obj);
            }
        }, new Consumer() { // from class: t4.m2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                p2.this.j((Throwable) obj);
            }
        });
    }

    public void k(VerCvvInteractorListener$validateNip verCvvInteractorListener$validateNip) {
        this.f15174d = verCvvInteractorListener$validateNip;
    }

    public void l(VerCvvInteractorListener$vercvv verCvvInteractorListener$vercvv) {
        this.f15172b = verCvvInteractorListener$vercvv;
    }

    public void m(VerCvvInteractorListener$ververify verCvvInteractorListener$ververify) {
        this.f15173c = verCvvInteractorListener$ververify;
    }
}
