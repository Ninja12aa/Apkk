package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
