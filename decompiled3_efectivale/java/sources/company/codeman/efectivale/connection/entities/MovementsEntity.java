package company.codeman.efectivale.connection.entities;

import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import io.reactivex.Observable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface MovementsEntity {
    Observable<CheckCredentialsResponse> acceptProgramaLealtad(String str, LoginRequest loginRequest);

    Observable<BalanceInfoResponse> balanceInfo(String str, String str2, String str3, String str4);

    Observable<TransactionsResponse> transactions(String str, String str2, String str3, String str4, String str5, String str6);
}
