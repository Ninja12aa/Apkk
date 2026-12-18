package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class SetNipRequest extends BaseBean {
    private String idCard;
    private String newNIP;

    public String getIdCard() {
        return this.idCard;
    }

    public String getNewNIP() {
        return this.newNIP;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setNewNIP(String str) {
        this.newNIP = str;
    }
}
