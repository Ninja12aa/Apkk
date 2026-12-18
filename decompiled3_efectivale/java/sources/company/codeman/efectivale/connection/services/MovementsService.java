package company.codeman.efectivale.connection.services;

import company.codeman.efectivale.connection.interactors.beans.requests.LoginRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import io.reactivex.Observable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface MovementsService {
    @POST("access/v2/acceptTerminos")
    Observable<Response<CheckCredentialsResponse>> acceptProgramaLealtad(@Header("api-key") String str, @Body LoginRequest loginRequest);

    @GET("movements/balanceInfo")
    Observable<Response<BalanceInfoResponse>> balanceInfo(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Header("idCard") String str4);

    @GET("movements/transactions")
    Observable<Response<TransactionsResponse>> transactions(@Query("idCard") String str, @Query("startDate") String str2, @Query("endDate") String str3, @Header("api-key") String str4, @Header("idUser") String str5, @Header("accessToken") String str6);
}
