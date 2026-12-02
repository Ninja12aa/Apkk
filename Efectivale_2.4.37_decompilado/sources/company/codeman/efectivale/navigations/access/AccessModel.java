package company.codeman.efectivale.navigations.access;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class AccessModel extends BaseBean {
    private static AccessModel accesModelInstance;
    private String email;

    public static AccessModel getInstance() {
        if (accesModelInstance == null) {
            accesModelInstance = new AccessModel();
        }
        return accesModelInstance;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }
}
