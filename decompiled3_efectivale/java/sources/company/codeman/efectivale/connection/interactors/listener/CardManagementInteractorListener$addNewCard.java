package company.codeman.efectivale.connection.interactors.listener;

import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface CardManagementInteractorListener$addNewCard {
    void onAddNewCardError(Exception exc);

    void onAddNewCardSuccess(AddCardResponse addCardResponse);
}
