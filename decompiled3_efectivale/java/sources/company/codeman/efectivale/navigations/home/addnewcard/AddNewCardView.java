package company.codeman.efectivale.navigations.home.addnewcard;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface AddNewCardView extends BaseViewMVP {
    void onErrorAddNewCard(String str);

    void onSuccessAddNewCard(AddCardResponse addCardResponse);
}
