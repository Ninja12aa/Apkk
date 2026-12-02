package company.codeman.efectivale.connection.interactors.beans.responses;

import company.codeman.efectivale.base.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
