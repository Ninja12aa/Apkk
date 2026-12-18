package company.codeman.efectivale.navigations.access.loginadmin;

import company.codeman.efectivale.base.BaseViewMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginAdminResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface LoginAdminView extends BaseViewMVP {
    void onErrorLoginAdmin(String str);

    void onSuccessLoginAdmin(LoginAdminResponse loginAdminResponse);
}
