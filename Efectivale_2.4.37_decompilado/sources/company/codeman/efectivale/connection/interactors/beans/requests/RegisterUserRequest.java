package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class RegisterUserRequest {
    private String activationCode;
    private String activationToken;
    private String email;
    private String idUser;
    private String lastName;
    private String name;
    private String newPass;
    private String phone;
    private String suburb;
    private String zipCode;

    public String getActivationCode() {
        return this.activationCode;
    }

    public String getActivationToken() {
        return this.activationToken;
    }

    public String getEmail() {
        return this.email;
    }

    public String getIdUser() {
        return this.idUser;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getName() {
        return this.name;
    }

    public String getNewPass() {
        return this.newPass;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getSuburb() {
        return this.suburb;
    }

    public String getZipCode() {
        return this.zipCode;
    }

    public void setActivationCode(String str) {
        this.activationCode = str;
    }

    public void setActivationToken(String str) {
        this.activationToken = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setIdUser(String str) {
        this.idUser = str;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNewPass(String str) {
        this.newPass = str;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setSuburb(String str) {
        this.suburb = str;
    }

    public void setZipCode(String str) {
        this.zipCode = str;
    }
}
