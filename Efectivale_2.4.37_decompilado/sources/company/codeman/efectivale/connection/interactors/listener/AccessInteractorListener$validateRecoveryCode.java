package company.codeman.efectivale.connection.interactors.listener;

import company.codeman.efectivale.connection.beans.exception.EfectivaleException;
import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface AccessInteractorListener$validateRecoveryCode {
    void f(EfectivaleException efectivaleException);

    void onValidateReccoveryCodeSuccess(RecoverPasswordResponse recoverPasswordResponse);
}
