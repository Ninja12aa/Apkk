package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof;

import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseModelEmpty;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleHttpException;
import company.codeman.efectivale.connection.beans.exception.EfectivaleNetworkException;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignReceiptRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.UploadFileRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.UploadFileResponse;
import company.codeman.efectivale.connection.interactors.listener.ExpensesInteractorListener$assignReceipt;
import company.codeman.efectivale.connection.interactors.listener.ReceiptsInteractorListener$uploadFile;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.beans.AssignReceiptData;
import io.appflate.droidmvp.SimpleDroidMVPPresenter;
import java.util.List;
import javax.inject.Inject;
import t4.k2;
import t4.v1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AttachProofPresenter extends SimpleDroidMVPPresenter<AttachProofView, BaseModelEmpty> implements ReceiptsInteractorListener$uploadFile, ExpensesInteractorListener$assignReceipt {
    private v1 expensesInteractor;
    private k2 receiptsInteractor;

    @Inject
    public AttachProofPresenter(k2 k2Var, v1 v1Var) {
        this.receiptsInteractor = k2Var;
        this.expensesInteractor = v1Var;
        k2Var.e(this);
        this.expensesInteractor.f(this);
    }

    public void assignReceipt(List<AssignReceiptData> list, int i6) {
        if (getMvpView() != null) {
            AssignReceiptRequest assignReceiptRequest = new AssignReceiptRequest();
            assignReceiptRequest.setReceiptToAdd(list);
            assignReceiptRequest.setIdTransacion(i6);
            this.expensesInteractor.c(assignReceiptRequest);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.ExpensesInteractorListener$assignReceipt
    public void onAssignReceiptError(EfectivaleException efectivaleException) {
        if (getMvpView() != null) {
            if (efectivaleException instanceof EfectivaleNetworkException) {
                getMvpView().onErrorAssignReceipt(EfectivaleApplication.d().getString(R.string.error_network_short));
                return;
            }
            if (efectivaleException instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) efectivaleException;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorAssignReceipt(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onErrorAssignReceipt(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            getMvpView().onErrorAssignReceipt(efectivaleException.getError().getBody().getMessage());
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.ExpensesInteractorListener$assignReceipt
    public void onAssignReceiptSuccess(BaseResponse baseResponse) {
        if (getMvpView() != null) {
            getMvpView().onSuccessAssignReceipt(baseResponse);
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.ReceiptsInteractorListener$uploadFile
    public void onUploadFileError(Exception exc) {
        if (getMvpView() != null) {
            if (exc instanceof EfectivaleNetworkException) {
                getMvpView().onErrorUploadFile(EfectivaleApplication.d().getString(R.string.error_network_short));
                return;
            }
            if (exc instanceof EfectivaleHttpException) {
                EfectivaleHttpException efectivaleHttpException = (EfectivaleHttpException) exc;
                if (efectivaleHttpException.getResponseCode() == 500) {
                    getMvpView().onErrorUploadFile(EfectivaleApplication.d().getString(R.string.service_error_server));
                    return;
                } else {
                    if (efectivaleHttpException.getResponseCode() == 503) {
                        getMvpView().onErrorUploadFile(EfectivaleApplication.d().getString(R.string.service_error_charles));
                        return;
                    }
                    return;
                }
            }
            if (exc instanceof EfectivaleException) {
                getMvpView().onErrorUploadFile(((EfectivaleException) exc).getError().getBody().getMessage());
            } else {
                getMvpView().onErrorUploadFile(EfectivaleApplication.d().getString(R.string.service_error));
            }
        }
    }

    @Override // company.codeman.efectivale.connection.interactors.listener.ReceiptsInteractorListener$uploadFile
    public void onUploadFileSuccess(UploadFileResponse uploadFileResponse) {
        if (getMvpView() != null) {
            getMvpView().onSuccessUploadFile(uploadFileResponse);
        }
    }

    public void uploadFile(String str, boolean z6, String str2, String str3, float f6) {
        if (getMvpView() != null) {
            UploadFileRequest uploadFileRequest = new UploadFileRequest();
            uploadFileRequest.setImgData(str);
            uploadFileRequest.setGenerateReceipt(z6);
            uploadFileRequest.setDescription(str3);
            uploadFileRequest.setAmount(f6);
            if (str2 != null) {
                this.receiptsInteractor.f(uploadFileRequest, str2);
            } else {
                this.receiptsInteractor.f(uploadFileRequest, null);
            }
        }
    }
}
