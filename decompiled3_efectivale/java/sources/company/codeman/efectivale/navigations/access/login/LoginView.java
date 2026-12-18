package company.codeman.efectivale.navigations.access.login;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface LoginView extends BaseViewMVP {
    void onAcceptTerminosError(String str);

    void onAcceptTerminosSuccess(CheckCredentialsResponse checkCredentialsResponse);

    void onCheckCredentialsError(String str);

    void onCheckCredentialsSuccess(CheckCredentialsResponse checkCredentialsResponse);

    void onErrorLogin(String str);

    void onSuccessLogin(LoginResponse loginResponse);
}
