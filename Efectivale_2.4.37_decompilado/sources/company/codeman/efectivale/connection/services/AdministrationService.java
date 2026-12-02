package company.codeman.efectivale.connection.services;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeCardStatusRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeParametersRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RefundAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ResetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SearchCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import io.reactivex.Observable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface AdministrationService {
    @POST("administration/v2/assignAmount")
    Observable<Response<BaseResponse>> assignAmount(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body AssignAmountRequest assignAmountRequest);

    @POST("administration/v2/changeCardStatus")
    Observable<Response<BaseResponse>> changeCardStatus(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body ChangeCardStatusRequest changeCardStatusRequest);

    @POST("administration/v2/changeParameters")
    Observable<Response<BaseResponse>> changeParameters(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body ChangeParametersRequest changeParametersRequest);

    @GET("administration/v2/getCards")
    Observable<Response<GetCardsResponse>> getCards(@Query("cardType") int i6, @Query("page") int i7, @Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3);

    @GET("administration/v2/getLastTransactions")
    Observable<Response<LastTransactionsResponse>> getLastTransactions(@Query("cardType") String str, @Query("idCard") String str2, @Header("api-key") String str3, @Header("idUser") String str4, @Header("accessToken") String str5);

    @GET("administration/v2/getParameters")
    Observable<Response<GetParametersResponse>> getParameters(@Query("cardType") String str, @Query("idCard") String str2, @Header("api-key") String str3, @Header("idUser") String str4, @Header("accessToken") String str5);

    @POST("administration/v2/refundAmount")
    Observable<Response<BaseResponse>> refundAmount(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body RefundAmountRequest refundAmountRequest);

    @POST("administration/v2/resetNip")
    Observable<Response<BaseResponse>> resetNip(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body ResetNipRequest resetNipRequest);

    @POST("administration/v2/searchCard")
    Observable<Response<GetCardsResponse>> searchCard(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body SearchCardRequest searchCardRequest);
}
