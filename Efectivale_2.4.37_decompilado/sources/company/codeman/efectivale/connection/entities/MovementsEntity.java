package company.codeman.efectivale.connection.entities;

import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import io.reactivex.Observable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface MovementsEntity {
    Observable<CheckCredentialsResponse> acceptProgramaLealtad(String str, LoginRequest loginRequest);

    Observable<BalanceInfoResponse> balanceInfo(String str, String str2, String str3, String str4);

    Observable<TransactionsResponse> transactions(String str, String str2, String str3, String str4, String str5, String str6);
}
