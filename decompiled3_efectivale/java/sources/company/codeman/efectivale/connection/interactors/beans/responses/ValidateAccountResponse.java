package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.DataUser;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class ValidateAccountResponse extends BaseResponse {
    private DataUser data;

    public DataUser getData() {
        return this.data;
    }

    public void setData(DataUser dataUser) {
        this.data = dataUser;
    }
}
