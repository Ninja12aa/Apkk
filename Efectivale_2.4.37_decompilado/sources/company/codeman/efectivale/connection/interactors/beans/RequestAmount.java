package company.codeman.efectivale.connection.interactors.beans;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class RequestAmount extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<RequestAmount> CREATOR = new Parcelable.Creator<RequestAmount>() { // from class: company.codeman.efectivale.connection.interactors.beans.RequestAmount.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestAmount createFromParcel(Parcel parcel) {
            return new RequestAmount(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestAmount[] newArray(int i6) {
            return new RequestAmount[i6];
        }
    };
    private float amount;
    private String comment;
    private String date;
    private int idRequestAmount;

    public RequestAmount() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAmount() {
        return this.amount;
    }

    public String getComment() {
        return this.comment;
    }

    public String getDate() {
        return this.date;
    }

    public int getIdRequestAmount() {
        return this.idRequestAmount;
    }

    public void setAmount(float f6) {
        this.amount = f6;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setIdRequestAmount(int i6) {
        this.idRequestAmount = i6;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.idRequestAmount);
        parcel.writeFloat(this.amount);
        parcel.writeString(this.date);
        parcel.writeString(this.comment);
    }

    protected RequestAmount(Parcel parcel) {
        this.idRequestAmount = parcel.readInt();
        this.amount = parcel.readFloat();
        this.date = parcel.readString();
        this.comment = parcel.readString();
    }
}
