package company.codeman.efectivale.connection.interactors.listener;

import company.codeman.efectivale.connection.interactors.beans.responses.BalanceInfoResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface MovementsInteractorListener$balanceInfo {
    void onGetBalanceInfoError(Exception exc);

    void onGetBalanceInfoSuccess(String str, BalanceInfoResponse balanceInfoResponse);
}
