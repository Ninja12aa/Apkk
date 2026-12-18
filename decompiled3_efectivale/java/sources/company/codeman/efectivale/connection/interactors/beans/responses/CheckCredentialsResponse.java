package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class CheckCredentialsResponse extends BaseResponse {
    public boolean muestraTerminos;

    public boolean isMuestraTerminos() {
        return this.muestraTerminos;
    }

    public void setMuestraTerminos(boolean z6) {
        this.muestraTerminos = z6;
    }
}
