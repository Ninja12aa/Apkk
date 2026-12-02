package t4;

import android.util.Log;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.entities.ReceiptsEntity;
import company.codeman.efectivale.connection.interactors.beans.requests.UploadFileRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.UploadFileResponse;
import company.codeman.efectivale.connection.interactors.listener.ReceiptsInteractorListener$uploadFile;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class k2 {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f15149a;

    /* renamed from: b, reason: collision with root package name */
    private ReceiptsEntity f15150b;

    /* renamed from: c, reason: collision with root package name */
    private ReceiptsInteractorListener$uploadFile f15151c;

    public k2(ReceiptsEntity receiptsEntity) {
        this.f15150b = receiptsEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(UploadFileResponse uploadFileResponse) {
        Log.e("PRUEBAS", "uploadFile Response " + uploadFileResponse);
        ReceiptsInteractorListener$uploadFile receiptsInteractorListener$uploadFile = this.f15151c;
        if (receiptsInteractorListener$uploadFile != null) {
            receiptsInteractorListener$uploadFile.onUploadFileSuccess(uploadFileResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Throwable th) {
        Log.e("PRUEBAS", "uploadFile Error " + th);
        ReceiptsInteractorListener$uploadFile receiptsInteractorListener$uploadFile = this.f15151c;
        if (receiptsInteractorListener$uploadFile != null) {
            if (th instanceof IOException) {
                receiptsInteractorListener$uploadFile.onUploadFileError(new EfectivaleNetworkException("Network error", th));
                return;
            }
            if (th instanceof EfectivaleHttpException) {
                receiptsInteractorListener$uploadFile.onUploadFileError((EfectivaleHttpException) th);
            } else if (th instanceof EfectivaleException) {
                receiptsInteractorListener$uploadFile.onUploadFileError((EfectivaleException) th);
            } else {
                receiptsInteractorListener$uploadFile.onUploadFileError((EfectivaleException) th);
            }
        }
    }

    public void e(ReceiptsInteractorListener$uploadFile receiptsInteractorListener$uploadFile) {
        this.f15151c = receiptsInteractorListener$uploadFile;
    }

    public void f(UploadFileRequest uploadFileRequest, String str) {
        Log.e("PRUEBAS", "uploadFile Request " + uploadFileRequest + " \n " + str);
        this.f15149a = this.f15150b.uploadFile("efectivale_android_dev", EfectivaleApplication.d().c().getIdUser(), EfectivaleApplication.d().c().getAccessToken(), str, uploadFileRequest).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: t4.i2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                k2.this.c((UploadFileResponse) obj);
            }
        }, new Consumer() { // from class: t4.j2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                k2.this.d((Throwable) obj);
            }
        });
    }
}
