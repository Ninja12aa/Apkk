package company.codeman.efectivale.navigations.home.administratorscards.home;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface HomeAdminView extends BaseViewMVP {
    void onErrorGetCards(String str);

    void onSearchCardError(String str);

    void onSearchCardSuccess(GetCardsResponse getCardsResponse);

    void onSuccessGetCards(GetCardsResponse getCardsResponse);

    void showPullToRefreshLoading();

    void showScrollProgress();
}
