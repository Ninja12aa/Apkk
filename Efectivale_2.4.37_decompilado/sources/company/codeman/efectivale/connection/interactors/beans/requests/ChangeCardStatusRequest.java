package company.codeman.efectivale.connection.interactors.beans.requests;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class ChangeCardStatusRequest extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<ChangeCardStatusRequest> CREATOR = new Parcelable.Creator<ChangeCardStatusRequest>() { // from class: company.codeman.efectivale.connection.interactors.beans.requests.ChangeCardStatusRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangeCardStatusRequest createFromParcel(Parcel parcel) {
            return new ChangeCardStatusRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangeCardStatusRequest[] newArray(int i6) {
            return new ChangeCardStatusRequest[i6];
        }
    };
    private int cardType;
    private int cliente;
    private int consignatario;
    private String idCard;
    private int status;

    public ChangeCardStatusRequest() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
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

    public String getIdCard() {
        return this.idCard;
    }

    public int getStatus() {
        return this.status;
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

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setStatus(int i6) {
        this.status = i6;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.cardType);
        parcel.writeString(this.idCard);
        parcel.writeInt(this.status);
        parcel.writeInt(this.cliente);
        parcel.writeInt(this.consignatario);
    }

    protected ChangeCardStatusRequest(Parcel parcel) {
        this.cardType = parcel.readInt();
        this.idCard = parcel.readString();
        this.status = parcel.readInt();
        this.cliente = parcel.readInt();
        this.consignatario = parcel.readInt();
    }
}
