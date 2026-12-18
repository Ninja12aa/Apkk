package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class RecoverPasswordRequest extends BaseBean {
    private String email;
    private String newPass;
    private String tokenCode;

    public String getEmail() {
        return this.email;
    }

    public String getNewPass() {
        return this.newPass;
    }

    public String getTokenCode() {
        return this.tokenCode;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setNewPass(String str) {
        this.newPass = str;
    }

    public void setTokenCode(String str) {
        this.tokenCode = str;
    }
}
