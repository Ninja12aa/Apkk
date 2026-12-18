package company.codeman.efectivale.navigations.access;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
