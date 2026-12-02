package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseRequest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class AddCardRequest extends BaseRequest {
    private String cardNumber;
    private int cardType;
    private String employeNumber;
    private String expiryDate;
    private String nipVerify;
    private String pin;
    private String tarjeta;
    private int tipotarjeta;

    public String getCardNumber() {
        return this.cardNumber;
    }

    public int getCardType() {
        return this.cardType;
    }

    public String getEmployeNumber() {
        return this.employeNumber;
    }

    public String getExpiryDate() {
        return this.expiryDate;
    }

    public String getNipVerify() {
        return this.nipVerify;
    }

    public String getPin() {
        return this.pin;
    }

    public String getTarjeta() {
        return this.tarjeta;
    }

    public int getTipotarjeta() {
        return this.tipotarjeta;
    }

    public void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public void setCardType(int i6) {
        this.cardType = i6;
    }

    public void setEmployeNumber(String str) {
        this.employeNumber = str;
    }

    public void setExpiryDate(String str) {
        this.expiryDate = str;
    }

    public void setNipVerify(String str) {
        this.nipVerify = str;
    }

    public void setPin(String str) {
        this.pin = str;
    }

    public void setTarjeta(String str) {
        this.tarjeta = str;
    }

    public void setTipotarjeta(int i6) {
        this.tipotarjeta = i6;
    }
}
