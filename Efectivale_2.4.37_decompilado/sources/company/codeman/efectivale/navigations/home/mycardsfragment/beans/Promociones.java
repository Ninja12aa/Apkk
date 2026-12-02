package company.codeman.efectivale.navigations.home.mycardsfragment.beans;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class Promociones implements Parcelable {
    public static final Parcelable.Creator<Promociones> CREATOR = new Parcelable.Creator<Promociones>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.beans.Promociones.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Promociones createFromParcel(Parcel parcel) {
            return new Promociones(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Promociones[] newArray(int i6) {
            return new Promociones[i6];
        }
    };
    private boolean active;
    private byte[] byteimage;
    private boolean cancelada;
    private String descripcion;
    private String fechacancelacion;
    private String fechacreacion;
    private String fechafinpromocion;
    private String fechainiciopromocion;
    private String fechamodificacion;
    private int idpromocion;
    private int idusuario;
    private String imagen;
    private String nombreimagen;
    private int posicion;
    private int servicioid;
    private terminos terminos;
    private String url;

    public Promociones() {
        this.idpromocion = 0;
        this.servicioid = 0;
        this.descripcion = "";
        this.nombreimagen = "";
        this.imagen = "";
        this.fechainiciopromocion = "";
        this.fechafinpromocion = "";
        this.fechacreacion = "";
        this.fechacancelacion = "";
        this.fechamodificacion = "";
        this.idusuario = 0;
        this.active = false;
        this.cancelada = false;
        this.posicion = 0;
        this.url = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getByteimage() {
        return this.byteimage;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public String getFechacancelacion() {
        return this.fechacancelacion;
    }

    public String getFechacreacion() {
        return this.fechacreacion;
    }

    public String getFechafinpromocion() {
        return this.fechafinpromocion;
    }

    public String getFechainiciopromocion() {
        return this.fechainiciopromocion;
    }

    public String getFechamodificacion() {
        return this.fechamodificacion;
    }

    public int getIdpromocion() {
        return this.idpromocion;
    }

    public int getIdusuario() {
        return this.idusuario;
    }

    public String getImagen() {
        return this.imagen;
    }

    public String getNombreimagen() {
        return this.nombreimagen;
    }

    public int getPosicion() {
        return this.posicion;
    }

    public int getServicioid() {
        return this.servicioid;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isActive() {
        return this.active;
    }

    public boolean isCancelada() {
        return this.cancelada;
    }

    public void setActive(boolean z6) {
        this.active = z6;
    }

    public void setByteimage(byte[] bArr) {
        this.byteimage = bArr;
    }

    public void setCancelada(boolean z6) {
        this.cancelada = z6;
    }

    public void setDescripcion(String str) {
        this.descripcion = str;
    }

    public void setFechacancelacion(String str) {
        this.fechacancelacion = str;
    }

    public void setFechacreacion(String str) {
        this.fechacreacion = str;
    }

    public void setFechafinpromocion(String str) {
        this.fechafinpromocion = str;
    }

    public void setFechainiciopromocion(String str) {
        this.fechainiciopromocion = str;
    }

    public void setFechamodificacion(String str) {
        this.fechamodificacion = str;
    }

    public void setIdpromocion(int i6) {
        this.idpromocion = i6;
    }

    public void setIdusuario(int i6) {
        this.idusuario = i6;
    }

    public void setImagen(String str) {
        this.imagen = str;
    }

    public void setNombreimagen(String str) {
        this.nombreimagen = str;
    }

    public void setPosicion(int i6) {
        this.posicion = i6;
    }

    public void setServicioid(int i6) {
        this.servicioid = i6;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "Promociones{idpromocion=" + this.idpromocion + ", servicioid=" + this.servicioid + ", descripcion=" + this.descripcion + ", nombreimagen=" + this.nombreimagen + ", imagen=" + this.imagen + ", fechainiciopromocion=" + this.fechainiciopromocion + ", fechafinpromocion=" + this.fechafinpromocion + ", fechacreacion=" + this.fechacreacion + ", fechacancelacion=" + this.fechacancelacion + ", fechamodificacion=" + this.fechamodificacion + ", idusuario=" + this.idusuario + ", active=" + this.active + ", cancelada=" + this.cancelada + ", posicion=" + this.posicion + ", url=" + this.url + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.idpromocion);
        parcel.writeInt(this.servicioid);
        parcel.writeString(this.descripcion);
        parcel.writeString(this.nombreimagen);
        parcel.writeString(this.imagen);
        parcel.writeString(this.fechainiciopromocion);
        parcel.writeString(this.fechafinpromocion);
        parcel.writeString(this.fechacreacion);
        parcel.writeString(this.fechacancelacion);
        parcel.writeString(this.fechamodificacion);
        parcel.writeInt(this.idusuario);
        parcel.writeByte(this.active ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cancelada ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.posicion);
        parcel.writeString(this.url);
        parcel.writeByteArray(this.byteimage);
        parcel.writeParcelable(this.terminos, i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class terminos implements Parcelable {
        public static final Parcelable.Creator<terminos> CREATOR = new Parcelable.Creator<terminos>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.beans.Promociones.terminos.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public terminos createFromParcel(Parcel parcel) {
                return new terminos(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public terminos[] newArray(int i6) {
                return new terminos[i6];
            }
        };
        private int codRespuesta;
        private String correo;
        private String descRespauesta;
        private String encabezado;
        private String footer;
        private String ruta;
        private String telefono;
        private String textolegal;

        public terminos() {
            this.codRespuesta = 0;
            this.descRespauesta = "";
            this.ruta = "";
            this.textolegal = "";
            this.telefono = "";
            this.correo = "";
            this.encabezado = "";
            this.footer = "";
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getCodRespuesta() {
            return this.codRespuesta;
        }

        public String getCorreo() {
            return this.correo;
        }

        public String getDescRespauesta() {
            return this.descRespauesta;
        }

        public String getEncabezado() {
            return this.encabezado;
        }

        public String getFooter() {
            return this.footer;
        }

        public String getRuta() {
            return this.ruta;
        }

        public String getTelefono() {
            return this.telefono;
        }

        public String getTextoLegal() {
            return this.textolegal;
        }

        public void setCodRespuesta(int i6) {
            this.codRespuesta = i6;
        }

        public void setCorreo(String str) {
            this.correo = str;
        }

        public void setDescRespauesta(String str) {
            this.descRespauesta = str;
        }

        public void setEncabezado(String str) {
            this.encabezado = str;
        }

        public void setFooter(String str) {
            this.footer = str;
        }

        public void setRuta(String str) {
            this.ruta = str;
        }

        public void setTelefono(String str) {
            this.telefono = str;
        }

        public void setTextoLegal(String str) {
            this.textolegal = str;
        }

        public String toString() {
            return "terminos{codRespuesta=" + this.codRespuesta + ", descRespauesta=" + this.descRespauesta + ", ruta=" + this.ruta + ", textoLegal=" + this.textolegal + ", telefono=" + this.telefono + ", correo=" + this.correo + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.codRespuesta);
            parcel.writeString(this.descRespauesta);
            parcel.writeString(this.ruta);
            parcel.writeString(this.textolegal);
            parcel.writeString(this.telefono);
            parcel.writeString(this.correo);
            parcel.writeString(this.encabezado);
            parcel.writeString(this.footer);
        }

        protected terminos(Parcel parcel) {
            this.codRespuesta = 0;
            this.descRespauesta = "";
            this.ruta = "";
            this.textolegal = "";
            this.telefono = "";
            this.correo = "";
            this.encabezado = "";
            this.footer = "";
            this.codRespuesta = parcel.readInt();
            this.descRespauesta = parcel.readString();
            this.ruta = parcel.readString();
            this.textolegal = parcel.readString();
            this.telefono = parcel.readString();
            this.correo = parcel.readString();
            this.encabezado = parcel.readString();
            this.footer = parcel.readString();
        }
    }

    protected Promociones(Parcel parcel) {
        this.idpromocion = 0;
        this.servicioid = 0;
        this.descripcion = "";
        this.nombreimagen = "";
        this.imagen = "";
        this.fechainiciopromocion = "";
        this.fechafinpromocion = "";
        this.fechacreacion = "";
        this.fechacancelacion = "";
        this.fechamodificacion = "";
        this.idusuario = 0;
        this.active = false;
        this.cancelada = false;
        this.posicion = 0;
        this.url = "";
        this.idpromocion = parcel.readInt();
        this.servicioid = parcel.readInt();
        this.descripcion = parcel.readString();
        this.nombreimagen = parcel.readString();
        this.imagen = parcel.readString();
        this.fechainiciopromocion = parcel.readString();
        this.fechafinpromocion = parcel.readString();
        this.fechacreacion = parcel.readString();
        this.fechacancelacion = parcel.readString();
        this.fechamodificacion = parcel.readString();
        this.idusuario = parcel.readInt();
        this.active = parcel.readByte() != 0;
        this.cancelada = parcel.readByte() != 0;
        this.posicion = parcel.readInt();
        this.url = parcel.readString();
        this.byteimage = parcel.createByteArray();
        this.terminos = (terminos) parcel.readParcelable(terminos.class.getClassLoader());
    }
}
