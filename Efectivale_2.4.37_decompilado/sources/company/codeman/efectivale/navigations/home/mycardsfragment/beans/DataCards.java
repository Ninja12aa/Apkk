package company.codeman.efectivale.navigations.home.mycardsfragment.beans;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Promociones;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class DataCards implements Parcelable {
    public static final Parcelable.Creator<DataCards> CREATOR = new Parcelable.Creator<DataCards>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataCards createFromParcel(Parcel parcel) {
            return new DataCards(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataCards[] newArray(int i6) {
            return new DataCards[i6];
        }
    };
    private float balance;
    private String cardNumber;
    private int cardType;
    private int cliente;
    private int consignatario;
    private int encabezadoPromo;
    private String idCard;
    private String image;
    private int index;
    private int invitacionGadgets;
    private int invitacionProtect;
    private boolean isHideBalance;
    private String maskCard;
    protected String maskCardTag;
    private boolean muestraGadgets;
    private boolean muestraPrograma;
    private boolean muestraProtect;
    private String placas;
    private String precioGadgets;
    private String precioLetraGadgets;
    private String precioLetraPrograma;
    private String precioLetraProtect;
    private String precioPrograma;
    private String precioProtect;
    private List<Promociones> promociones;
    private int status;
    protected int statusBlock;
    private int statusDelete;
    protected int statusSuspe;
    private Promociones.terminos terminos;
    private boolean tieneGadgets;
    private boolean tienePrograma;
    private boolean tieneProtect;

    /* JADX INFO: Access modifiers changed from: protected */
    public DataCards(Parcel parcel) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        this.idCard = parcel.readString();
        this.maskCard = parcel.readString();
        this.cardNumber = parcel.readString();
        this.balance = parcel.readFloat();
        this.image = parcel.readString();
        this.cardType = parcel.readInt();
        this.status = parcel.readInt();
        this.statusDelete = parcel.readInt();
        this.index = parcel.readInt();
        this.cliente = parcel.readInt();
        this.consignatario = parcel.readInt();
        this.placas = parcel.readString();
        this.maskCardTag = parcel.readString();
        this.statusBlock = parcel.readInt();
        this.statusSuspe = parcel.readInt();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.muestraPrograma = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.tienePrograma = z7;
        this.encabezadoPromo = parcel.readInt();
        this.precioPrograma = parcel.readString();
        this.precioLetraPrograma = parcel.readString();
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.muestraProtect = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.tieneProtect = z9;
        this.invitacionProtect = parcel.readInt();
        this.precioProtect = parcel.readString();
        this.precioLetraProtect = parcel.readString();
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.muestraGadgets = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.tieneGadgets = z11;
        this.invitacionGadgets = parcel.readInt();
        this.precioGadgets = parcel.readString();
        this.precioLetraGadgets = parcel.readString();
        this.isHideBalance = parcel.readByte() != 0;
        this.promociones = parcel.createTypedArrayList(Promociones.CREATOR);
        this.terminos = (Promociones.terminos) parcel.readParcelable(Promociones.terminos.class.getClassLoader());
    }

    public void assignAmount(Double d6) {
        this.balance = (float) (this.balance + d6.doubleValue());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getBalance() {
        return this.balance;
    }

    public String getCardNumber() {
        return this.cardNumber;
    }

    public int getCardType() {
        return this.cardType;
    }

    public int getCliente() {
        return this.cliente;
    }

    public int getConsignatario() {
        return this.consignatario;
    }

    public int getEncabezadoPromo() {
        return this.encabezadoPromo;
    }

    public boolean getHideBalance() {
        return this.isHideBalance;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public String getImage() {
        return this.image;
    }

    public int getIndex() {
        return this.index;
    }

    public int getInvitacionGadgets() {
        return this.invitacionGadgets;
    }

    public int getInvitacionProtect() {
        return this.invitacionProtect;
    }

    public String getMaskCard() {
        return this.maskCard;
    }

    public String getMaskCardTag() {
        return this.maskCardTag;
    }

    public String getPlacas() {
        return this.placas;
    }

    public String getPrecioGadgets() {
        return this.precioGadgets;
    }

    public String getPrecioLetraGadgets() {
        return this.precioLetraGadgets;
    }

    public String getPrecioLetraProtect() {
        return this.precioLetraProtect;
    }

    public String getPrecioProtect() {
        return this.precioProtect;
    }

    public String getProgramaPrecio() {
        return this.precioPrograma;
    }

    public String getProgramaPrecioLetra() {
        return this.precioLetraPrograma;
    }

    public List<Promociones> getPromociones() {
        return this.promociones;
    }

    public int getStatus() {
        return this.status;
    }

    public int getStatusBlock() {
        return this.statusBlock;
    }

    public int getStatusDelete() {
        return this.statusDelete;
    }

    public int getStatusSuspe() {
        return this.statusSuspe;
    }

    public Promociones.terminos getTerminos() {
        return this.terminos;
    }

    public boolean isMuestraGadgets() {
        return this.muestraGadgets;
    }

    public boolean isMuestraPrograma() {
        return this.muestraPrograma;
    }

    public boolean isMuestraProtect() {
        return this.muestraProtect;
    }

    public boolean isTieneGadgets() {
        return this.tieneGadgets;
    }

    public boolean isTienePrograma() {
        return this.tienePrograma;
    }

    public boolean isTieneProtect() {
        return this.tieneProtect;
    }

    public void refundAmount(Double d6) {
        this.balance = (float) (this.balance - d6.doubleValue());
    }

    public void setBalance(float f6) {
        this.balance = f6;
    }

    public void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public void setCardType(int i6) {
        this.cardType = i6;
    }

    public void setCliente(int i6) {
        this.cliente = i6;
    }

    public void setConsignatario(int i6) {
        this.consignatario = i6;
    }

    public void setEncabezadoPromo(int i6) {
        this.encabezadoPromo = i6;
    }

    public void setHideBalance(boolean z6) {
        this.isHideBalance = z6;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setIndex(int i6) {
        this.index = i6;
    }

    public void setInvitacionGadgets(int i6) {
        this.invitacionGadgets = i6;
    }

    public void setInvitacionProtect(int i6) {
        this.invitacionProtect = i6;
    }

    public void setMaskCard(String str) {
        this.maskCard = str;
    }

    public void setMaskCardTag(String str) {
        this.maskCardTag = str;
    }

    public void setMuestraGadgets(boolean z6) {
        this.muestraGadgets = z6;
    }

    public void setMuestraPrograma(boolean z6) {
        this.muestraPrograma = z6;
    }

    public void setMuestraProtect(boolean z6) {
        this.muestraProtect = z6;
    }

    public void setPlacas(String str) {
        this.placas = str;
    }

    public void setPrecioGadgets(String str) {
        this.precioGadgets = str;
    }

    public void setPrecioLetraGadgets(String str) {
        this.precioLetraGadgets = str;
    }

    public void setPrecioLetraProtect(String str) {
        this.precioLetraProtect = str;
    }

    public void setPrecioProtect(String str) {
        this.precioProtect = str;
    }

    public void setProgramaPrecio(String str) {
        this.precioPrograma = str;
    }

    public void setProgramaPrecioLetra(String str) {
        this.precioLetraPrograma = str;
    }

    public void setPromociones(List<Promociones> list) {
        this.promociones = list;
    }

    public void setStatus(int i6) {
        this.status = i6;
    }

    public void setStatusBlock(int i6) {
        this.statusBlock = i6;
    }

    public void setStatusDelete(int i6) {
        this.statusDelete = i6;
    }

    public void setStatusSuspe(int i6) {
        this.statusSuspe = i6;
    }

    public void setTerminos(Promociones.terminos terminosVar) {
        this.terminos = terminosVar;
    }

    public void setTieneGadgets(boolean z6) {
        this.tieneGadgets = z6;
    }

    public void setTienePrograma(boolean z6) {
        this.tienePrograma = z6;
    }

    public void setTieneProtect(boolean z6) {
        this.tieneProtect = z6;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.idCard);
        parcel.writeString(this.maskCard);
        parcel.writeString(this.cardNumber);
        parcel.writeFloat(this.balance);
        parcel.writeString(this.image);
        parcel.writeInt(this.cardType);
        parcel.writeInt(this.status);
        parcel.writeInt(this.statusDelete);
        parcel.writeInt(this.index);
        parcel.writeInt(this.cliente);
        parcel.writeInt(this.consignatario);
        parcel.writeString(this.placas);
        parcel.writeString(this.maskCardTag);
        parcel.writeInt(this.statusBlock);
        parcel.writeInt(this.statusSuspe);
        parcel.writeByte(this.muestraPrograma ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tienePrograma ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.encabezadoPromo);
        parcel.writeString(this.precioPrograma);
        parcel.writeString(this.precioLetraPrograma);
        parcel.writeByte(this.muestraProtect ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tieneProtect ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.invitacionProtect);
        parcel.writeString(this.precioProtect);
        parcel.writeString(this.precioLetraProtect);
        parcel.writeByte(this.muestraGadgets ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tieneGadgets ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.invitacionGadgets);
        parcel.writeString(this.precioGadgets);
        parcel.writeString(this.precioLetraGadgets);
        parcel.writeByte(this.isHideBalance ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.promociones);
        parcel.writeParcelable(this.terminos, i6);
    }
}
