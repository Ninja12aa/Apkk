package company.codeman.efectivale.connection.interactors.listener;

import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface AccessInteractorListener$validateRecoveryCode {
    void f(EfectivaleException efectivaleException);

    void onValidateReccoveryCodeSuccess(RecoverPasswordResponse recoverPasswordResponse);
}
