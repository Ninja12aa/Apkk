package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class ActivateAccountRequest {
    private String email;
    private String pin;

    public String getEmail() {
        return this.email;
    }

    public String getPin() {
        return this.pin;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setPin(String str) {
        this.pin = str;
    }
}
