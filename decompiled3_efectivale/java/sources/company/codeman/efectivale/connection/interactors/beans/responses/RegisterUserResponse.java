package company.codeman.efectivale.connection.interactors.beans.responses;

import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class RegisterUserResponse extends BaseResponse {
    private String activationToken;
    private int idUser;
    private String lastName;
    private String name;

    public String getActivationToken() {
        return this.activationToken;
    }

    public int getIdUser() {
        return this.idUser;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getName() {
        return this.name;
    }

    public void setActivationToken(String str) {
        this.activationToken = str;
    }

    public void setIdUser(int i6) {
        this.idUser = i6;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
