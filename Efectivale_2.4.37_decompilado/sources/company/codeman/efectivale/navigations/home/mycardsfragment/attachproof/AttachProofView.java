package company.codeman.efectivale.navigations.home.mycardsfragment.attachproof;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.UploadFileResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface AttachProofView extends BaseViewMVP {
    void onErrorAssignReceipt(String str);

    void onErrorUploadFile(String str);

    void onSuccessAssignReceipt(BaseResponse baseResponse);

    void onSuccessUploadFile(UploadFileResponse uploadFileResponse);
}
