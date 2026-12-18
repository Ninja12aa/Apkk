package t4;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.DataUser;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleUnknownHttpException;
import company.codeman.efectivale.connection.entities.AdministrationEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeCardStatusRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeParametersRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RefundAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ResetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SearchCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$assignAmount;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardParameters;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$changeCardStatus;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getCards;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getLastTransactions;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$getParameters;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$refundAmount;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$resetNip;
import company.codeman.efectivale.connection.interactors.listener.AdministrationInteractorListener$searchCard;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b1 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15079a;

    /* renamed from: b, reason: collision with root package name */
    private AdministrationEntity f15080b;

    /* renamed from: c, reason: collision with root package name */
    private AdministrationInteractorListener$getCards f15081c;

    /* renamed from: d, reason: collision with root package name */
    private AdministrationInteractorListener$assignAmount f15082d;

    /* renamed from: e, reason: collision with root package name */
    private AdministrationInteractorListener$refundAmount f15083e;

    /* renamed from: f, reason: collision with root package name */
    private AdministrationInteractorListener$changeCardStatus f15084f;

    /* renamed from: g, reason: collision with root package name */
    private AdministrationInteractorListener$resetNip f15085g;

    /* renamed from: h, reason: collision with root package name */
    private AdministrationInteractorListener$getLastTransactions f15086h;

    /* renamed from: i, reason: collision with root package name */
    private AdministrationInteractorListener$changeCardParameters f15087i;

    /* renamed from: j, reason: collision with root package name */
    private AdministrationInteractorListener$getParameters f15088j;

    /* renamed from: k, reason: collision with root package name */
    private AdministrationInteractorListener$searchCard f15089k;

    public b1(AdministrationEntity administrationEntity) {
        this.f15080b = administrationEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(BaseResponse baseResponse) {
        AdministrationInteractorListener$changeCardParameters administrationInteractorListener$changeCardParameters = this.f15087i;
        if (administrationInteractorListener$changeCardParameters != null) {
            administrationInteractorListener$changeCardParameters.onChangeCardParametersSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th) {
        if (this.f15085g != null) {
            if (th instanceof IOException) {
                this.f15087i.onChangeCardParametersError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                this.f15087i.onChangeCardParametersError((EfectivaleHttpException) th);
            } else {
                this.f15087i.onChangeCardParametersError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(BaseResponse baseResponse) {
        AdministrationInteractorListener$changeCardStatus administrationInteractorListener$changeCardStatus = this.f15084f;
        if (administrationInteractorListener$changeCardStatus != null) {
            administrationInteractorListener$changeCardStatus.onChangeCardStatusSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th) {
        AdministrationInteractorListener$changeCardStatus administrationInteractorListener$changeCardStatus = this.f15084f;
        if (administrationInteractorListener$changeCardStatus != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$changeCardStatus.onChangeCardStatusError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$changeCardStatus.onChangeCardStatusError((EfectivaleHttpException) th);
            } else {
                administrationInteractorListener$changeCardStatus.onChangeCardStatusError((j4.l) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(GetCardsResponse getCardsResponse) {
        AdministrationInteractorListener$getCards administrationInteractorListener$getCards = this.f15081c;
        if (administrationInteractorListener$getCards != null) {
            administrationInteractorListener$getCards.onGetCardsSuccess(getCardsResponse);
        }
        Objects.toString(getCardsResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th) {
        AdministrationInteractorListener$getCards administrationInteractorListener$getCards = this.f15081c;
        if (administrationInteractorListener$getCards != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$getCards.onGetCardsError(new EfectivaleException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$getCards.onGetCardsError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                administrationInteractorListener$getCards.onGetCardsError((EfectivaleException) th);
            } else {
                administrationInteractorListener$getCards.onGetCardsError(new EfectivaleUnknownHttpException("Unknown exception", th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(LastTransactionsResponse lastTransactionsResponse) {
        AdministrationInteractorListener$getLastTransactions administrationInteractorListener$getLastTransactions = this.f15086h;
        if (administrationInteractorListener$getLastTransactions != null) {
            administrationInteractorListener$getLastTransactions.onGetLastTransactionsSuccess(lastTransactionsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th) {
        AdministrationInteractorListener$getLastTransactions administrationInteractorListener$getLastTransactions = this.f15086h;
        if (administrationInteractorListener$getLastTransactions != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$getLastTransactions.onGetLastTransactionsError(new EfectivaleException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$getLastTransactions.onGetLastTransactionsError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                administrationInteractorListener$getLastTransactions.onGetLastTransactionsError((EfectivaleException) th);
            } else {
                administrationInteractorListener$getLastTransactions.onGetLastTransactionsError(new EfectivaleException(th.getMessage(), th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(GetParametersResponse getParametersResponse) {
        AdministrationInteractorListener$getParameters administrationInteractorListener$getParameters = this.f15088j;
        if (administrationInteractorListener$getParameters != null) {
            administrationInteractorListener$getParameters.onGetParametersSuccess(getParametersResponse);
        }
        Objects.toString(getParametersResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th) {
        AdministrationInteractorListener$getParameters administrationInteractorListener$getParameters = this.f15088j;
        if (administrationInteractorListener$getParameters != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$getParameters.onGetParametersError(new EfectivaleException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$getParameters.onGetParametersError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                administrationInteractorListener$getParameters.onGetParametersError((EfectivaleException) th);
            } else {
                administrationInteractorListener$getParameters.onGetParametersError(new EfectivaleUnknownHttpException("Unknown exception", th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(BaseResponse baseResponse) {
        AdministrationInteractorListener$refundAmount administrationInteractorListener$refundAmount = this.f15083e;
        if (administrationInteractorListener$refundAmount != null) {
            administrationInteractorListener$refundAmount.onRefundAmountSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th) {
        AdministrationInteractorListener$refundAmount administrationInteractorListener$refundAmount = this.f15083e;
        if (administrationInteractorListener$refundAmount != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$refundAmount.onRefundAmountError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$refundAmount.onRefundAmountError((EfectivaleHttpException) th);
            } else {
                administrationInteractorListener$refundAmount.onRefundAmountError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(BaseResponse baseResponse) {
        AdministrationInteractorListener$resetNip administrationInteractorListener$resetNip = this.f15085g;
        if (administrationInteractorListener$resetNip != null) {
            administrationInteractorListener$resetNip.onResetNipSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th) {
        AdministrationInteractorListener$resetNip administrationInteractorListener$resetNip = this.f15085g;
        if (administrationInteractorListener$resetNip != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$resetNip.onResetNipError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$resetNip.onResetNipError((EfectivaleHttpException) th);
            } else {
                administrationInteractorListener$resetNip.onResetNipError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(GetCardsResponse getCardsResponse) {
        AdministrationInteractorListener$searchCard administrationInteractorListener$searchCard = this.f15089k;
        if (administrationInteractorListener$searchCard != null) {
            administrationInteractorListener$searchCard.onSearchCardSuccess(getCardsResponse);
        }
        Objects.toString(getCardsResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th) {
        AdministrationInteractorListener$searchCard administrationInteractorListener$searchCard = this.f15089k;
        if (administrationInteractorListener$searchCard != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$searchCard.onSearchCardError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$searchCard.onSearchCardError((EfectivaleHttpException) th);
            } else {
                administrationInteractorListener$searchCard.onSearchCardError((EfectivaleException) th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(BaseResponse baseResponse) {
        AdministrationInteractorListener$assignAmount administrationInteractorListener$assignAmount = this.f15082d;
        if (administrationInteractorListener$assignAmount != null) {
            administrationInteractorListener$assignAmount.onAssignAmountSuccess(baseResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th) {
        AdministrationInteractorListener$assignAmount administrationInteractorListener$assignAmount = this.f15082d;
        if (administrationInteractorListener$assignAmount != null) {
            if (th instanceof IOException) {
                administrationInteractorListener$assignAmount.onAssignAmountError(new EfectivaleNetworkException("Network error", th));
            } else if (th instanceof EfectivaleHttpException) {
                administrationInteractorListener$assignAmount.onAssignAmountError((EfectivaleHttpException) th);
            } else {
                administrationInteractorListener$assignAmount.onAssignAmountError((EfectivaleException) th);
            }
        }
    }

    public void Q(RefundAmountRequest refundAmountRequest) {
        this.f15079a = this.f15080b.refundAmount("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), refundAmountRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.q0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.K((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.r0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.L((Throwable) obj);
            }
        });
    }

    public void R(ResetNipRequest resetNipRequest) {
        this.f15079a = this.f15080b.resetNip("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), resetNipRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.x0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.M((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.y0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.N((Throwable) obj);
            }
        });
    }

    public void S(SearchCardRequest searchCardRequest) {
        this.f15079a = this.f15080b.searchCard("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), searchCardRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.v0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.O((GetCardsResponse) obj);
            }
        }, new Consumer() { // from class: t4.w0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.P((Throwable) obj);
            }
        });
    }

    public void T(AdministrationInteractorListener$assignAmount administrationInteractorListener$assignAmount) {
        this.f15082d = administrationInteractorListener$assignAmount;
    }

    public void U(AdministrationInteractorListener$changeCardParameters administrationInteractorListener$changeCardParameters) {
        this.f15087i = administrationInteractorListener$changeCardParameters;
    }

    public void V(AdministrationInteractorListener$changeCardStatus administrationInteractorListener$changeCardStatus) {
        this.f15084f = administrationInteractorListener$changeCardStatus;
    }

    public void W(AdministrationInteractorListener$getCards administrationInteractorListener$getCards) {
        this.f15081c = administrationInteractorListener$getCards;
    }

    public void X(AdministrationInteractorListener$getLastTransactions administrationInteractorListener$getLastTransactions) {
        this.f15086h = administrationInteractorListener$getLastTransactions;
    }

    public void Y(AdministrationInteractorListener$getParameters administrationInteractorListener$getParameters) {
        this.f15088j = administrationInteractorListener$getParameters;
    }

    public void Z(AdministrationInteractorListener$refundAmount administrationInteractorListener$refundAmount) {
        this.f15083e = administrationInteractorListener$refundAmount;
    }

    public void a0(AdministrationInteractorListener$resetNip administrationInteractorListener$resetNip) {
        this.f15085g = administrationInteractorListener$resetNip;
    }

    public void b0(AdministrationInteractorListener$searchCard administrationInteractorListener$searchCard) {
        this.f15089k = administrationInteractorListener$searchCard;
    }

    public void s(AssignAmountRequest assignAmountRequest) {
        this.f15079a = this.f15080b.assignAmount("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), assignAmountRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.z0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.y((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.a1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.z((Throwable) obj);
            }
        });
    }

    public void t(ChangeParametersRequest changeParametersRequest) {
        this.f15079a = this.f15080b.changeCardParameters("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), changeParametersRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.t0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.A((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.u0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.B((Throwable) obj);
            }
        });
    }

    public void u(ChangeCardStatusRequest changeCardStatusRequest) {
        this.f15079a = this.f15080b.changeCardStatus("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), changeCardStatusRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.j0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.C((BaseResponse) obj);
            }
        }, new Consumer() { // from class: t4.s0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.D((Throwable) obj);
            }
        });
    }

    public void v(int i6, int i7) {
        this.f15079a = this.f15080b.getCards(i6, i7, "efectivale_android_dev", e5.b.c(EfectivaleApplication.d().c().getIdUser()), e5.b.c(EfectivaleApplication.d().c().getAccessToken())).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.k0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.E((GetCardsResponse) obj);
            }
        }, new Consumer() { // from class: t4.l0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.F((Throwable) obj);
            }
        });
    }

    public void w(String str, String str2) {
        if (str != null && str2 != null) {
            DataUser c7 = EfectivaleApplication.d().c();
            if (c7 == null) {
                AdministrationInteractorListener$getLastTransactions administrationInteractorListener$getLastTransactions = this.f15086h;
                if (administrationInteractorListener$getLastTransactions != null) {
                    administrationInteractorListener$getLastTransactions.onGetLastTransactionsError(new EfectivaleException("Sesión no válida o expirada"));
                    return;
                }
                return;
            }
            this.f15079a = this.f15080b.getLastTransactions(str, str2, "efectivale_android_dev", c7.getIdUser(), c7.getAccessToken()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.m0
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    b1.this.G((LastTransactionsResponse) obj);
                }
            }, new Consumer() { // from class: t4.n0
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    b1.this.H((Throwable) obj);
                }
            });
        }
    }

    public void x(String str, String str2) {
        this.f15079a = this.f15080b.getParameters(str, str2, "efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.o0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.I((GetParametersResponse) obj);
            }
        }, new Consumer() { // from class: t4.p0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                b1.this.J((Throwable) obj);
            }
        });
    }
}
