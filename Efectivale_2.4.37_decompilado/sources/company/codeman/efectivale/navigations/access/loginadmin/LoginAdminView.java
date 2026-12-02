package company.codeman.efectivale.navigations.access.loginadmin;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginAdminResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface LoginAdminView extends BaseViewMVP {
    void onErrorLoginAdmin(String str);

    void onSuccessLoginAdmin(LoginAdminResponse loginAdminResponse);
}
