package company.codeman.efectivale.connection.entities.net;

import company.codeman.efectivale.connection.entities.ReceiptsEntity;
import company.codeman.efectivale.connection.entities.net.NetReceiptsEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.UploadFileRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.UploadFileResponse;
import company.codeman.efectivale.connection.services.ReceiptsService;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import retrofit2.Response;
import u4.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class NetReceiptsEntity implements ReceiptsEntity {
    private ReceiptsService receiptsService;

    public NetReceiptsEntity(ReceiptsService receiptsService) {
        this.receiptsService = receiptsService;
    }

    public static /* synthetic */ ObservableSource a(Response response) {
        if (response.isSuccessful()) {
            return Observable.just((UploadFileResponse) response.body());
        }
        return Observable.error(c.a(response));
    }

    @Override // company.codeman.efectivale.connection.entities.ReceiptsEntity
    public Observable<UploadFileResponse> uploadFile(String str, String str2, String str3, String str4, UploadFileRequest uploadFileRequest) {
        return this.receiptsService.uploadFile(str, str2, str3, str4, uploadFileRequest).flatMap(new Function() { // from class: s4.z
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return NetReceiptsEntity.a((Response) obj);
            }
        });
    }
}
