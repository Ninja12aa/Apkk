package company.codeman.efectivale.connection.interactors.beans.requests;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class VerCvvRequest extends BaseBean {
    private String appPublicKey;
    private int cliente;
    private int consignatario;
    private int idSolicitud;
    private String nipVerify;
    private String tarjeta;
    private int tipotarjeta;
    private int versionCifrado;

    public String getAppPublicKey() {
        return this.appPublicKey;
    }

    public int getCliente() {
        return this.cliente;
    }

    public int getConsignatario() {
        return this.consignatario;
    }

    public String getIdCard() {
        return this.tarjeta;
    }

    public int getIdSolicitud() {
        return this.idSolicitud;
    }

    public String getNipVerify() {
        return this.nipVerify;
    }

    public int getTipotarjeta() {
        return this.tipotarjeta;
    }

    public int getVersionCifrado() {
        return this.versionCifrado;
    }

    public void setAppPublicKey(String str) {
        this.appPublicKey = str;
    }

    public void setCliente(int i6) {
        this.cliente = i6;
    }

    public void setConsignatario(int i6) {
        this.consignatario = i6;
    }

    public void setIdCard(String str) {
        this.tarjeta = str;
    }

    public void setIdSolicitud(int i6) {
        this.idSolicitud = i6;
    }

    public void setNipVerify(String str) {
        this.nipVerify = str;
    }

    public void setTipotarjeta(int i6) {
        this.tipotarjeta = i6;
    }

    public void setVersionCifrado(int i6) {
        this.versionCifrado = i6;
    }
}
