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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface MovementsService {
    @POST("access/v2/acceptTerminos")
    Observable<Response<CheckCredentialsResponse>> acceptProgramaLealtad(@Header("api-key") String str, @Body LoginRequest loginRequest);

    @GET("movements/balanceInfo")
    Observable<Response<BalanceInfoResponse>> balanceInfo(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Header("idCard") String str4);

    @GET("movements/transactions")
    Observable<Response<TransactionsResponse>> transactions(@Query("idCard") String str, @Query("startDate") String str2, @Query("endDate") String str3, @Header("api-key") String str4, @Header("idUser") String str5, @Header("accessToken") String str6);
}
