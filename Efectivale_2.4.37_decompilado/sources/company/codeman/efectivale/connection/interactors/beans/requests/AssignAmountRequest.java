package company.codeman.efectivale.connection.interactors.beans.requests;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class AssignAmountRequest extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<AssignAmountRequest> CREATOR = new Parcelable.Creator<AssignAmountRequest>() { // from class: company.codeman.efectivale.connection.interactors.beans.requests.AssignAmountRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AssignAmountRequest createFromParcel(Parcel parcel) {
            return new AssignAmountRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AssignAmountRequest[] newArray(int i6) {
            return new AssignAmountRequest[i6];
        }
    };
    private double amount;
    private String cardNumber;
    private int cardType;
    private String comment;
    private String idCard;
    private int idRequestAmount;
    private boolean isAuthorized;
    private int status;

    public AssignAmountRequest() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAmount() {
        return this.amount;
    }

    public String getCardNumber() {
        return this.cardNumber;
    }

    public int getCardType() {
        return this.cardType;
    }

    public String getComment() {
        return this.comment;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public int getIdRequestAmount() {
        return this.idRequestAmount;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isAuthorized() {
        return this.isAuthorized;
    }

    public void setAmount(double d6) {
        this.amount = d6;
    }

    public void setAuthorized(boolean z6) {
        this.isAuthorized = z6;
    }

    public void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public void setCardType(int i6) {
        this.cardType = i6;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setIdRequestAmount(int i6) {
        this.idRequestAmount = i6;
    }

    public void setStatus(int i6) {
        this.status = i6;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.idCard);
        parcel.writeInt(this.status);
        parcel.writeString(this.comment);
        parcel.writeDouble(this.amount);
        parcel.writeByte(this.isAuthorized ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.idRequestAmount);
        parcel.writeInt(this.cardType);
        parcel.writeString(this.cardNumber);
    }

    protected AssignAmountRequest(Parcel parcel) {
        this.idCard = parcel.readString();
        this.status = parcel.readInt();
        this.comment = parcel.readString();
        this.amount = parcel.readDouble();
        this.isAuthorized = parcel.readByte() != 0;
        this.idRequestAmount = parcel.readInt();
        this.cardType = parcel.readInt();
        this.cardNumber = parcel.readString();
    }
}
