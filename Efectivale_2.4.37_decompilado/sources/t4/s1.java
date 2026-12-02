package t4;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.entities.CardManagementEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.AddCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.BlockCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RecoverNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestCancellationRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.UnasignCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.BlockCardResponse;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$addNewCard;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$blockCard;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$changeNip;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$recoverNip;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestAmount;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$requestCancellation;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$setNip;
import company.codeman.efectivale.connection.interactors.listener.CardManagementInteractorListener$unasignCard;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class s1 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15184a;

    /* renamed from: b, reason: collision with root package name */
    private CardManagementEntity f15185b;

    /* renamed from: c, reason: collision with root package name */
    private CardManagementInteractorListener$addNewCard f15186c;

    /* renamed from: d, reason: collision with root package name */
    private CardManagementInteractorListener$blockCard f15187d;

    /* renamed from: e, reason: collision with root package name */
    private CardManagementInteractorListener$recoverNip f15188e;

    /* renamed from: f, reason: collision with root package name */
    private CardManagementInteractorListener$changeNip f15189f;

    /* renamed from: g, reason: collision with root package name */
    private CardManagementInteractorListener$requestAmount f15190g;

    /* renamed from: h, reason: collision with root package name */
    private CardManagementInteractorListener$requestCancellation f15191h;

    /* renamed from: i, reason: collision with root package name */
    private CardManagementInteractorListener$setNip f15192i;

    /* renamed from: j, reason: collision with root package name */
    private CardManagementInteractorListener$unasignCard f15193j;

    public s1(CardManagementEntity cardManagementEntity) {
        this.f15185b = cardManagementEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th) {
        Log.e("PRUEBAS", "recoverNip Error " + th);
        CardManagementInteractorListener$recoverNip cardManagementInteractorListener$recoverNip = this.f15188e;
        if (cardManagementInteractorListener$recoverNip != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$recoverNip.onRecoverNipError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$recoverNip.onRecoverNipError((EfectivaleHttpException) th);
            } else {
                cardManagementInteractorListener$recoverNip.onRecoverNipError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(BaseResponse baseResponse) {
        Log.e("PRUEBAS", "requestAmount Response " + baseResponse);
        CardManagementInteractorListener$requestAmount cardManagementInteractorListener$requestAmount = this.f15190g;
        if (cardManagementInteractorListener$requestAmount != null) {
            cardManagementInteractorListener$requestAmount.onRequestAmountSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th) {
        Log.e("PRUEBAS", "requestAmount Error " + th);
        CardManagementInteractorListener$requestAmount cardManagementInteractorListener$requestAmount = this.f15190g;
        if (cardManagementInteractorListener$requestAmount != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$requestAmount.onRequestAmountError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$requestAmount.onRequestAmountError((EfectivaleHttpException) th);
            } else {
                cardManagementInteractorListener$requestAmount.onRequestAmountError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(BaseResponse baseResponse) {
        Log.e("PRUEBAS", "requestCancellation Response " + baseResponse);
        CardManagementInteractorListener$requestCancellation cardManagementInteractorListener$requestCancellation = this.f15191h;
        if (cardManagementInteractorListener$requestCancellation != null) {
            cardManagementInteractorListener$requestCancellation.onRequestCancellationSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th) {
        Log.e("PRUEBAS", "requestCancellation Error " + th);
        CardManagementInteractorListener$requestCancellation cardManagementInteractorListener$requestCancellation = this.f15191h;
        if (cardManagementInteractorListener$requestCancellation != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$requestCancellation.onRequestCancellationError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$requestCancellation.onRequestCancellationError((EfectivaleHttpException) th);
            } else {
                cardManagementInteractorListener$requestCancellation.onRequestCancellationError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(BaseResponse baseResponse) {
        Log.e("PRUEBAS", "setNip Response " + baseResponse);
        CardManagementInteractorListener$setNip cardManagementInteractorListener$setNip = this.f15192i;
        if (cardManagementInteractorListener$setNip != null) {
            cardManagementInteractorListener$setNip.onSetNipSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th) {
        Log.e("PRUEBAS", "setNip Error " + th);
        CardManagementInteractorListener$setNip cardManagementInteractorListener$setNip = this.f15192i;
        if (cardManagementInteractorListener$setNip != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$setNip.onSetNipError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$setNip.onSetNipError((EfectivaleHttpException) th);
            } else {
                cardManagementInteractorListener$setNip.onSetNipError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(BaseResponse baseResponse) {
        CardManagementInteractorListener$unasignCard cardManagementInteractorListener$unasignCard = this.f15193j;
        if (cardManagementInteractorListener$unasignCard != null) {
            cardManagementInteractorListener$unasignCard.onUnasignCardSuccess(baseResponse);
            Objects.toString(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th) {
        CardManagementInteractorListener$unasignCard cardManagementInteractorListener$unasignCard = this.f15193j;
        if (cardManagementInteractorListener$unasignCard != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$unasignCard.onUnasignCardError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$unasignCard.onUnasignCardError((EfectivaleHttpException) th);
            } else {
                cardManagementInteractorListener$unasignCard.onUnasignCardError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(AddCardResponse addCardResponse) {
        Log.e("PRUEBAS", "addNewCard Response " + addCardResponse);
        CardManagementInteractorListener$addNewCard cardManagementInteractorListener$addNewCard = this.f15186c;
        if (cardManagementInteractorListener$addNewCard != null) {
            cardManagementInteractorListener$addNewCard.onAddNewCardSuccess(addCardResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th) {
        Log.e("PRUEBAS", "addNewCard Error " + th);
        CardManagementInteractorListener$addNewCard cardManagementInteractorListener$addNewCard = this.f15186c;
        if (cardManagementInteractorListener$addNewCard != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$addNewCard.onAddNewCardError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$addNewCard.onAddNewCardError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                cardManagementInteractorListener$addNewCard.onAddNewCardError((EfectivaleException) th);
            } else {
                cardManagementInteractorListener$addNewCard.onAddNewCardError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(BlockCardResponse blockCardResponse) {
        Log.e("PRUEBAS", "blockCard Response " + blockCardResponse);
        CardManagementInteractorListener$blockCard cardManagementInteractorListener$blockCard = this.f15187d;
        if (cardManagementInteractorListener$blockCard != null) {
            cardManagementInteractorListener$blockCard.onBlockCardSuccess(blockCardResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th) {
        Log.e("PRUEBAS", "blockCard Error " + th);
        CardManagementInteractorListener$blockCard cardManagementInteractorListener$blockCard = this.f15187d;
        if (cardManagementInteractorListener$blockCard != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$blockCard.onBlockCardError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$blockCard.onBlockCardError((EfectivaleHttpException) th);
            } else {
                cardManagementInteractorListener$blockCard.onBlockCardError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(BaseResponse baseResponse) {
        Log.e("PRUEBAS", "changeNip Response " + baseResponse);
        CardManagementInteractorListener$changeNip cardManagementInteractorListener$changeNip = this.f15189f;
        if (cardManagementInteractorListener$changeNip != null) {
            cardManagementInteractorListener$changeNip.onChangeNipSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th) {
        Log.e("PRUEBAS", "changeNip Error " + th);
        CardManagementInteractorListener$changeNip cardManagementInteractorListener$changeNip = this.f15189f;
        if (cardManagementInteractorListener$changeNip != null) {
            if (th instanceof IOException) {
                cardManagementInteractorListener$changeNip.onChangeNipError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                cardManagementInteractorListener$changeNip.onChangeNipError((EfectivaleHttpException) th);
            } else {
                cardManagementInteractorListener$changeNip.onChangeNipError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(BaseResponse baseResponse) {
        Log.e("PRUEBAS", "recoverNip Response " + baseResponse);
        CardManagementInteractorListener$recoverNip cardManagementInteractorListener$recoverNip = this.f15188e;
        if (cardManagementInteractorListener$recoverNip != null) {
            cardManagementInteractorListener$recoverNip.onRecoverNipSuccess(baseResponse);
        }
    }

    public void J(RecoverNipRequest recoverNipRequest) {
        Log.e("PRUEBAS", "recoverNip Request " + recoverNipRequest);
        this.f15184a = this.f15185b.recoverNip("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), recoverNipRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.f1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.z((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.g1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.A((Throwable) obj);
            }
        });
    }

    public void K(RequestAmountRequest requestAmountRequest) {
        Log.e("PRUEBAS", "requestAmount Request " + requestAmountRequest);
        this.f15184a = this.f15185b.requestAmount("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), requestAmountRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.q1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.B((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.r1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.C((Throwable) obj);
            }
        });
    }

    public void L(RequestCancellationRequest requestCancellationRequest) {
        Log.e("PRUEBAS", "requestCancellation Request " + requestCancellationRequest);
        this.f15184a = this.f15185b.requestCancellation("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), requestCancellationRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.o1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.D((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.p1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.E((Throwable) obj);
            }
        });
    }

    public void M(CardManagementInteractorListener$addNewCard cardManagementInteractorListener$addNewCard) {
        this.f15186c = cardManagementInteractorListener$addNewCard;
    }

    public void N(CardManagementInteractorListener$blockCard cardManagementInteractorListener$blockCard) {
        this.f15187d = cardManagementInteractorListener$blockCard;
    }

    public void O(CardManagementInteractorListener$changeNip cardManagementInteractorListener$changeNip) {
        this.f15189f = cardManagementInteractorListener$changeNip;
    }

    public void P(SetNipRequest setNipRequest, String str, String str2) {
        Log.e("PRUEBAS", "setNip Request " + setNipRequest + " \n " + str + " \n " + str2);
        this.f15184a = this.f15185b.setNip("efectivale_android_dev", str2, str, setNipRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.c1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.F((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.j1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.G((Throwable) obj);
            }
        });
    }

    public void Q(CardManagementInteractorListener$setNip cardManagementInteractorListener$setNip) {
        this.f15192i = cardManagementInteractorListener$setNip;
    }

    public void R(CardManagementInteractorListener$recoverNip cardManagementInteractorListener$recoverNip) {
        this.f15188e = cardManagementInteractorListener$recoverNip;
    }

    public void S(CardManagementInteractorListener$requestAmount cardManagementInteractorListener$requestAmount) {
        this.f15190g = cardManagementInteractorListener$requestAmount;
    }

    public void T(CardManagementInteractorListener$requestCancellation cardManagementInteractorListener$requestCancellation) {
        this.f15191h = cardManagementInteractorListener$requestCancellation;
    }

    public void U(CardManagementInteractorListener$unasignCard cardManagementInteractorListener$unasignCard) {
        this.f15193j = cardManagementInteractorListener$unasignCard;
    }

    public void V(UnasignCardRequest unasignCardRequest) {
        this.f15184a = this.f15185b.unasignCard("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), unasignCardRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.k1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.H((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.l1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.I((Throwable) obj);
            }
        });
    }

    public void q(AddCardRequest addCardRequest) {
        Log.e("PRUEBAS", "addNewCard Request" + addCardRequest);
        this.f15184a = this.f15185b.addCard("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), addCardRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.m1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.t((AddCardResponse) obj);
            }
        }, new Consumer() { // from class: t4.n1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.u((Throwable) obj);
            }
        });
    }

    public void r(BlockCardRequest blockCardRequest) {
        Log.e("PRUEBAS", "blockCard Request " + blockCardRequest);
        this.f15184a = this.f15185b.blockCard("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), blockCardRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.d1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.v((BlockCardResponse) obj);
            }
        }, new Consumer() { // from class: t4.e1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.w((Throwable) obj);
            }
        });
    }

    public void s(ChangeNipRequest changeNipRequest) {
        Log.e("PRUEBAS", "changeNip Request " + changeNipRequest);
        this.f15184a = this.f15185b.changeNip("efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken()), changeNipRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.h1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.x((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.i1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                s1.this.y((Throwable) obj);
            }
        });
    }
}
