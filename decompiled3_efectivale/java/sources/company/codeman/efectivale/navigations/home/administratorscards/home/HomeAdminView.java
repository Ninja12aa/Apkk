package company.codeman.efectivale.navigations.home.administratorscards.home;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface HomeAdminView extends BaseViewMVP {
    void onErrorGetCards(String str);

    void onSearchCardError(String str);

    void onSearchCardSuccess(GetCardsResponse getCardsResponse);

    void onSuccessGetCards(GetCardsResponse getCardsResponse);

    void showPullToRefreshLoading();

    void showScrollProgress();
}
