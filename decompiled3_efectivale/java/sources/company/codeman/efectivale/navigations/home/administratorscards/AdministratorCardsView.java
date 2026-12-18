package company.codeman.efectivale.navigations.home.administratorscards;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.SearchCardResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface AdministratorCardsView extends BaseViewMVP {
    void onAssignAmountError(String str);

    void onAssignAmountSuccess(BaseResponse baseResponse);

    void onChangeCardParametersError(String str);

    void onChangeCardParametersSuccess(BaseResponse baseResponse);

    void onChangeCardStatusError(String str);

    void onChangeCardStatusSuccess(BaseResponse baseResponse);

    void onErrorGetCards(String str);

    void onGetLastTransactionsError(String str);

    void onGetLastTransactionsSuccess(LastTransactionsResponse lastTransactionsResponse);

    void onGetParametersError(String str);

    void onGetParametersSuccess(GetParametersResponse getParametersResponse);

    void onRefundAmountError(String str);

    void onRefundAmountSuccess(BaseResponse baseResponse);

    void onResetNipError(String str);

    void onResetNipSuccess(BaseResponse baseResponse);

    void onSearchCardError(String str);

    void onSearchCardSuccess(SearchCardResponse searchCardResponse);

    void onSuccessGetCards(GetCardsResponse getCardsResponse);
}
