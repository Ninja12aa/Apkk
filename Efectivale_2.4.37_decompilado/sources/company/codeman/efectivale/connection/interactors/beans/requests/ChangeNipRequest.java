package company.codeman.efectivale.connection.interactors.beans.requests;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class ChangeNipRequest extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<ChangeNipRequest> CREATOR = new Parcelable.Creator<ChangeNipRequest>() { // from class: company.codeman.efectivale.connection.interactors.beans.requests.ChangeNipRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangeNipRequest createFromParcel(Parcel parcel) {
            return new ChangeNipRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangeNipRequest[] newArray(int i6) {
            return new ChangeNipRequest[i6];
        }
    };
    private String currentNip;
    private String idCard;
    private String newNip;

    public ChangeNipRequest() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCurrentNip() {
        return this.currentNip;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public String getNewNip() {
        return this.newNip;
    }

    public void setCurrentNip(String str) {
        this.currentNip = str;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setNewNip(String str) {
        this.newNip = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.idCard);
        parcel.writeString(this.currentNip);
        parcel.writeString(this.newNip);
    }

    protected ChangeNipRequest(Parcel parcel) {
        this.idCard = parcel.readString();
        this.currentNip = parcel.readString();
        this.newNip = parcel.readString();
    }
}
