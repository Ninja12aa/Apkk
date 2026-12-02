package company.codeman.efectivale.navigations.home.cardmanagement;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.BlockCardResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface CardManagementView extends BaseViewMVP {
    void onBlockCardError(String str);

    void onBlockCardSuccess(BlockCardResponse blockCardResponse);

    void onChangeNipError(String str);

    void onChangeNipSuccess(BaseResponse baseResponse);

    void onRecoverNipError(String str);

    void onRecoverNipSuccess(BaseResponse baseResponse);

    void onRequestAmountError(String str);

    void onRequestAmountSuccess(BaseResponse baseResponse);

    void onRequestCancellationError(String str);

    void onRequestCancellationSuccess(BaseResponse baseResponse);

    void onSetNipError(String str);

    void onSetNipSuccess(BaseResponse baseResponse);

    void onUnasignCardError(String str);

    void onUnasignCardSuccess(BaseResponse baseResponse);
}
