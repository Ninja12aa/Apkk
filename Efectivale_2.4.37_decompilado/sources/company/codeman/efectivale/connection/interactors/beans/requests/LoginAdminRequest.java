package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.Device;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class LoginAdminRequest extends BaseBean {
    private String cliente;
    private String consignatario;
    private Device deviceInfo;
    private String password;
    private String user;

    public String getCliente() {
        return this.cliente;
    }

    public String getConsignatario() {
        return this.consignatario;
    }

    public Device getDeviceInfo() {
        return this.deviceInfo;
    }

    public String getPassword() {
        return this.password;
    }

    public String getUser() {
        return this.user;
    }

    public void setCliente(String str) {
        this.cliente = str;
    }

    public void setConsignatario(String str) {
        this.consignatario = str;
    }

    public void setDeviceInfo(Device device) {
        this.deviceInfo = device;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUser(String str) {
        this.user = str;
    }
}
