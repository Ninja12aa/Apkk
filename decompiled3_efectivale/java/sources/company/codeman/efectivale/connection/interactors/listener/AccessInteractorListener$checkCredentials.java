package company.codeman.efectivale.connection.interactors.listener;

import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface AccessInteractorListener$checkCredentials {
    void h(EfectivaleException efectivaleException);

    void onAcceptTerminosSuccess(CheckCredentialsResponse checkCredentialsResponse);

    void onCheckCredentialsSuccess(CheckCredentialsResponse checkCredentialsResponse);

    void u(EfectivaleException efectivaleException);
}
