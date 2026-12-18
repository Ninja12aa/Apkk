package company.codeman.efectivale.connection.entities;

import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.interactors.beans.requests.AssignAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeCardStatusRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeParametersRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.RefundAmountRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.ResetNipRequest;
import company.codeman.efectivale.connection.interactors.beans.requests.SearchCardRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import io.reactivex.Observable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface AdministrationEntity {
    Observable<BaseResponse> assignAmount(String str, String str2, String str3, AssignAmountRequest assignAmountRequest);

    Observable<BaseResponse> changeCardParameters(String str, String str2, String str3, ChangeParametersRequest changeParametersRequest);

    Observable<BaseResponse> changeCardStatus(String str, String str2, String str3, ChangeCardStatusRequest changeCardStatusRequest);

    Observable<GetCardsResponse> getCards(int i6, int i7, String str, String str2, String str3);

    Observable<LastTransactionsResponse> getLastTransactions(String str, String str2, String str3, String str4, String str5);

    Observable<GetParametersResponse> getParameters(String str, String str2, String str3, String str4, String str5);

    Observable<BaseResponse> refundAmount(String str, String str2, String str3, RefundAmountRequest refundAmountRequest);

    Observable<BaseResponse> resetNip(String str, String str2, String str3, ResetNipRequest resetNipRequest);

    Observable<GetCardsResponse> searchCard(String str, String str2, String str3, SearchCardRequest searchCardRequest);
}
