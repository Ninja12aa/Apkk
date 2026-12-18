package company.codeman.efectivale.navigations.home.cardmanagement;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.BlockCardResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
