package company.codeman.efectivale.connection.services;

import company.codeman.efectivale.connection.interactors.beans.requests.UploadFileRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.UploadFileResponse;
import io.reactivex.Observable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface ReceiptsService {
    @POST("receipts/v2/uploadFile")
    Observable<Response<UploadFileResponse>> uploadFile(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Header("idReceipt") String str4, @Body UploadFileRequest uploadFileRequest);
}
