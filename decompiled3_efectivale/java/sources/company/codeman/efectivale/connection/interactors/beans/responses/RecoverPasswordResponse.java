package company.codeman.efectivale.connection.interactors.beans.responses;

import company.codeman.efectivale.base.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class RecoverPasswordResponse extends BaseResponse {
    private List<String> passwordHistory = new ArrayList();

    public List<String> getPasswordHistory() {
        return this.passwordHistory;
    }

    public void setPasswordHistory(List<String> list) {
        this.passwordHistory = list;
    }
}
