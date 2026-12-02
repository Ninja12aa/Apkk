package company.codeman.efectivale.connection.entities.net;

import company.codeman.efectivale.connection.entities.MovementsEntity;
import company.codeman.efectivale.connection.entities.net.NetMovementsEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import company.codeman.efectivale.connection.services.MovementsService;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import retrofit2.Response;
import u4.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NetMovementsEntity implements MovementsEntity {
    private MovementsService movementsService;

    public NetMovementsEntity(MovementsService movementsService) {
        this.movementsService = movementsService;
    }

    public static /* synthetic */ ObservableSource a(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((CheckCredentialsResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource b(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((BalanceInfoResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    public static /* synthetic */ ObservableSource c(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((TransactionsResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    @Override // company.codeman.efectivale.connection.entities.MovementsEntity
    public Observable<CheckCredentialsResponse> acceptProgramaLealtad(String str, LoginRequest loginRequest) {
        return this.movementsService.acceptProgramaLealtad(str, loginRequest).flatMap(new Function() { // from class: s4.x
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetMovementsEntity.a((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.MovementsEntity
    public Observable<BalanceInfoResponse> balanceInfo(String str, String str2, String str3, String str4) {
        return this.movementsService.balanceInfo(str, str2, str3, str4).flatMap(new Function() { // from class: s4.w
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetMovementsEntity.b((Response) obj);
            }
        });
    }

    @Override // company.codeman.efectivale.connection.entities.MovementsEntity
    public Observable<TransactionsResponse> transactions(String str, String str2, String str3, String str4, String str5, String str6) {
        return this.movementsService.transactions(str, str2, str3, str4, str5, str6).flatMap(new Function() { // from class: s4.y
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetMovementsEntity.c((Response) obj);
            }
        });
    }
}
