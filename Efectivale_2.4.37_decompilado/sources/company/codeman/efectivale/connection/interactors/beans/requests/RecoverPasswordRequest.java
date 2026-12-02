package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
