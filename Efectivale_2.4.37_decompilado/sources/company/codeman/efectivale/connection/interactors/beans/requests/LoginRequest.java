package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.Device;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class LoginRequest extends BaseBean {
    private boolean acepta;
    private Device deviceInfo;
    private String email;
    private String idUser;
    private String password;
    private int programa;
    private int servicio;
    private String tarjeta;
    private String tarjetaid;
    private String telefono;
    private String user;

    public Device getDeviceInfo() {
        return this.deviceInfo;
    }

    public String getEmail() {
        return this.email;
    }

    public String getIduser() {
        return this.idUser;
    }

    public String getPassword() {
        return this.password;
    }

    public int getPrograma() {
        return this.programa;
    }

    public int getServicio() {
        return this.servicio;
    }

    public String getTarjeta() {
        return this.tarjeta;
    }

    public String getTarjetaid() {
        return this.tarjetaid;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public String getUser() {
        return this.user;
    }

    public boolean isAcepta() {
        return this.acepta;
    }

    public void setAcepta(boolean z6) {
        this.acepta = z6;
    }

    public void setDeviceInfo(Device device) {
        this.deviceInfo = device;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setIduser(String str) {
        this.idUser = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setPrograma(int i6) {
        this.programa = i6;
    }

    public void setServicio(int i6) {
        this.servicio = i6;
    }

    public void setTarjeta(String str) {
        this.tarjeta = str;
    }

    public void setTarjetaid(String str) {
        this.tarjetaid = str;
    }

    public void setTelefono(String str) {
        this.telefono = str;
    }

    public void setUser(String str) {
        this.user = str;
    }
}
