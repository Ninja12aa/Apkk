package company.codeman.efectivale.navigations.home.mycardsfragment;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface MyCardView extends BaseViewMVP {
    void hideLoadingRefresh();

    void onErrorAceptaPrograma(String str);

    void onErrorGetBalanceInfo(BalanceInfoResponse balanceInfoResponse, String str);

    void onErrorGetTransactions(String str);

    void onSuccessAceptaPrograma(CheckCredentialsResponse checkCredentialsResponse);

    void onSuccessGetBalanceInfo(List<DataCards> list);

    void onSuccessGetTransactions(TransactionsResponse transactionsResponse);

    void showLoadingRefresh();
}
