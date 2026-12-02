package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class RecoverNipRequest extends BaseBean {
    private String idCard;
    private String password;

    public String getIdCard() {
        return this.idCard;
    }

    public String getPassword() {
        return this.password;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }
}
