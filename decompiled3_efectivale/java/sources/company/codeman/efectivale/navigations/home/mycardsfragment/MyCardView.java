package company.codeman.efectivale.navigations.home.mycardsfragment;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
