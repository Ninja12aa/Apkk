package company.codeman.efectivale.connection.services;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignReceiptRequest;
import io.reactivex.Observable;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface ExpensesService {
    @POST("expenses/v2/assignReceipt")
    Observable<Response<BaseResponse>> assignReceipt(@Header("api-key") String str, @Header("idUser") String str2, @Header("accessToken") String str3, @Body AssignReceiptRequest assignReceiptRequest);
}
