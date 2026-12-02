package company.codeman.efectivale.navigations.access.login;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface LoginView extends BaseViewMVP {
    void onAcceptTerminosError(String str);

    void onAcceptTerminosSuccess(CheckCredentialsResponse checkCredentialsResponse);

    void onCheckCredentialsError(String str);

    void onCheckCredentialsSuccess(CheckCredentialsResponse checkCredentialsResponse);

    void onErrorLogin(String str);

    void onSuccessLogin(LoginResponse loginResponse);
}
