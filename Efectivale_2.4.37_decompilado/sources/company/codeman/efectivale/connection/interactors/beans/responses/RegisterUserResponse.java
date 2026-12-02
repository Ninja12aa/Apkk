package company.codeman.efectivale.connection.interactors.beans.responses;

import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
