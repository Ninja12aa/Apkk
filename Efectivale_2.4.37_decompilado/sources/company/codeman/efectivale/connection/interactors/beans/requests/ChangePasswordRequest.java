package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class ChangePasswordRequest extends BaseBean {
    private int action;
    private String newPassword;

    public int getAction() {
        return this.action;
    }

    public String getNewPassword() {
        return this.newPassword;
    }

    public void setAction(int i6) {
        this.action = i6;
    }

    public void setNewPassword(String str) {
        this.newPassword = str;
    }
}
