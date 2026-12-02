package company.codeman.efectivale.connection.entities.net;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.entities.AdministrationEntity;
import company.codeman.efectivale.connection.entities.net.NetAdministrationEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeCardStatusRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeParametersRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RefundAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ResetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SearchCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import company.codeman.efectivale.connection.services.AdministrationService;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import j$.util.Objects;
import retrofit2.Response;
import u4.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NetAdministrationEntity implements AdministrationEntity {
    private AdministrationService administrationService;

    public NetAdministrationEntity(AdministrationService administrationService) {
        this.administrationService = administrationService;
    }

    public static /* synthetic */ ObservableSource a(Response response) {
        Objects.toString(response.body());
        if (response.isSuccessful()) {
            return Observable.just((GetCardsResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource b(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((LastTransactionsResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource c(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource d(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((GetCardsResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource e(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource f(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((GetParametersResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource g(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource h(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource i(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BaseResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<BaseResponse> assignAmount(String str, String str2, String str3, AssignAmountRequest assignAmountRequest) {
        return this.administrationService.assignAmount(str, str2, str3, assignAmountRequest).flatMap(new Function() { // from class: s4.b
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.i((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<BaseResponse> changeCardParameters(String str, String str2, String str3, ChangeParametersRequest changeParametersRequest) {
        return this.administrationService.changeParameters(str, str2, str3, changeParametersRequest).flatMap(new Function() { // from class: s4.e
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.h((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<BaseResponse> changeCardStatus(String str, String str2, String str3, ChangeCardStatusRequest changeCardStatusRequest) {
        return this.administrationService.changeCardStatus(str, str2, str3, changeCardStatusRequest).flatMap(new Function() { // from class: s4.i
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.c((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<GetCardsResponse> getCards(int i6, int i7, String str, String str2, String str3) {
        return this.administrationService.getCards(i6, i7, str, str2, str3).flatMap(new Function() { // from class: s4.a
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.a((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<LastTransactionsResponse> getLastTransactions(String str, String str2, String str3, String str4, String str5) {
        return this.administrationService.getLastTransactions(str, str2, str3, str4, str5).flatMap(new Function() { // from class: s4.h
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.b((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<GetParametersResponse> getParameters(String str, String str2, String str3, String str4, String str5) {
        return this.administrationService.getParameters(str, str2, str3, str4, str5).flatMap(new Function() { // from class: s4.f
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.f((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<BaseResponse> refundAmount(String str, String str2, String str3, RefundAmountRequest refundAmountRequest) {
        return this.administrationService.refundAmount(str, str2, str3, refundAmountRequest).flatMap(new Function() { // from class: s4.g
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.g((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<BaseResponse> resetNip(String str, String str2, String str3, ResetNipRequest resetNipRequest) {
        return this.administrationService.resetNip(str, str2, str3, resetNipRequest).flatMap(new Function() { // from class: s4.c
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.e((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.AdministrationEntity
    public Observable<GetCardsResponse> searchCard(String str, String str2, String str3, SearchCardRequest searchCardRequest) {
        return this.administrationService.searchCard(str, str2, str3, searchCardRequest).flatMap(new Function() { // from class: s4.d
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetAdministrationEntity.d((Response) obj);
            }
        });
    }
}
