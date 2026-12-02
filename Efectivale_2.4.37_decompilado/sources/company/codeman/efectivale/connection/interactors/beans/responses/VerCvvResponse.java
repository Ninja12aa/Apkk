package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseResponse;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class VerCvvResponse extends BaseResponse {
    private BodyDataVerCvv data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class BodyDataVerCvv {
        private String card;
        private int cliente;
        private String codigo;
        private int consignatario;
        private String fechaExpiracion;
        private String llaveSesion;
        private String nipdinamico;
        private int segundosExpiracion;

        public BodyDataVerCvv() {
        }

        public String getCard() {
            return this.card;
        }

        public int getCliente() {
            return this.cliente;
        }

        public String getCodigo() {
            return this.codigo;
        }

        public int getConsignatario() {
            return this.consignatario;
        }

        public String getFechaExpiracion() {
            return this.fechaExpiracion;
        }

        public String getLlaveSesion() {
            return this.llaveSesion;
        }

        public String getNipdinamico() {
            return this.nipdinamico;
        }

        public int getSegundosExpiracion() {
            return this.segundosExpiracion;
        }

        public void setCard(String str) {
            this.card = str;
        }

        public void setCliente(int i6) {
            this.cliente = i6;
        }

        public void setCodigo(String str) {
            this.codigo = str;
        }

        public void setConsignatario(int i6) {
            this.consignatario = i6;
        }

        public void setFechaExpiracion(String str) {
            this.fechaExpiracion = str;
        }

        public void setLlaveSesion(String str) {
            this.llaveSesion = str;
        }

        public void setNipdinamico(String str) {
            this.nipdinamico = str;
        }

        public void setSegundosExpiracion(int i6) {
            this.segundosExpiracion = i6;
        }
    }

    public BodyDataVerCvv getData() {
        return this.data;
    }

    public void setData(BodyDataVerCvv bodyDataVerCvv) {
        this.data = bodyDataVerCvv;
    }
}
