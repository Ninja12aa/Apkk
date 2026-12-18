package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class SetNewPasswordRequest extends BaseBean {
    private String currentPassword;
    private String newPassword;

    public String getCurrentPassword() {
        return this.currentPassword;
    }

    public String getNewPassword() {
        return this.newPassword;
    }

    public void setCurrentPassword(String str) {
        this.currentPassword = str;
    }

    public void setNewPassword(String str) {
        this.newPassword = str;
    }
}
