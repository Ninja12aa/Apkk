package company.codeman.efectivale.connection.interactors.beans.requests;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class BlockCardRequest extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<BlockCardRequest> CREATOR = new Parcelable.Creator<BlockCardRequest>() { // from class: company.codeman.efectivale.connection.interactors.beans.requests.BlockCardRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockCardRequest createFromParcel(Parcel parcel) {
            return new BlockCardRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockCardRequest[] newArray(int i6) {
            return new BlockCardRequest[i6];
        }
    };
    private String idCard;
    private int status;

    public BlockCardRequest() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public int getStatus() {
        return this.status;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setStatus(int i6) {
        this.status = i6;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.idCard);
        parcel.writeInt(this.status);
    }

    protected BlockCardRequest(Parcel parcel) {
        this.idCard = parcel.readString();
        this.status = parcel.readInt();
    }
}
