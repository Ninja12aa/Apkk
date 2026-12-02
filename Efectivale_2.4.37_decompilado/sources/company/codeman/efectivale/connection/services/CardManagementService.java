package company.codeman.efectivale.connection.services;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.requests.AddCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.BlockCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RecoverNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RequestCancellationRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.UnasignCardRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.VerCvvRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.BlockCardResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;
import io.reactivex.Observable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface CardManagementService {
    @POST("cardManagement/v2/verCvv")
    Observable<Response<VerCvvApiResponse>> VerCvv(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body VerCvvRequest verCvvRequest);

    @POST("cardManagement/v2/verifyCod")
    Observable<Response<VerCvvResponse>> VerifyCod(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body VerCvvRequest verCvvRequest);

    @POST("cardManagement/v2/addCard")
    Observable<Response<AddCardResponse>> addCard(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body AddCardRequest addCardRequest);

    @POST("cardManagement/v2/blockCard")
    Observable<Response<BlockCardResponse>> blockCard(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body BlockCardRequest blockCardRequest);

    @POST("cardManagement/v2/changeNIP")
    Observable<Response<BaseResponse>> changeNip(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body ChangeNipRequest changeNipRequest);

    @POST("cardManagement/v2/recoverNIP")
    Observable<Response<BaseResponse>> recoverNip(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body RecoverNipRequest recoverNipRequest);

    @POST("cardManagement/v2/requestAmount")
    Observable<Response<BaseResponse>> requestAmount(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body RequestAmountRequest requestAmountRequest);

    @POST("cardManagement/v2/requestCancellation")
    Observable<Response<BaseResponse>> requestCancellation(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body RequestCancellationRequest requestCancellationRequest);

    @POST("cardManagement/v2/setNIP")
    Observable<Response<BaseResponse>> setNIP(@Header("api-key") String str, @Header("idUser") String str2, @Header("activationToken") String str3, @Body SetNipRequest setNipRequest);

    @POST("cardManagement/v2/unasignCard")
    Observable<Response<BaseResponse>> unasignCard(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body UnasignCardRequest unasignCardRequest);
}
