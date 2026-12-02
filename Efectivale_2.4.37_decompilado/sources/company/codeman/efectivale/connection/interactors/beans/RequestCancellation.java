package company.codeman.efectivale.connection.interactors.beans;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class RequestCancellation extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<RequestCancellation> CREATOR = new Parcelable.Creator<RequestCancellation>() { // from class: company.codeman.efectivale.connection.interactors.beans.RequestCancellation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestCancellation createFromParcel(Parcel parcel) {
            return new RequestCancellation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RequestCancellation[] newArray(int i6) {
            return new RequestCancellation[i6];
        }
    };
    private String comment;
    private int typeCause;

    public RequestCancellation() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getComment() {
        return this.comment;
    }

    public int getTypeCause() {
        return this.typeCause;
    }

    public void setComment(String str) {
        this.comment = str;
    }

    public void setTypeCause(int i6) {
        this.typeCause = i6;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.typeCause);
        parcel.writeString(this.comment);
    }

    protected RequestCancellation(Parcel parcel) {
        this.typeCause = parcel.readInt();
        this.comment = parcel.readString();
    }
}
