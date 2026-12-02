package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BaseAutorizedRequest extends BaseRequest implements Parcelable {
    public static final Parcelable.Creator<BaseAutorizedRequest> CREATOR = new Parcelable.Creator<BaseAutorizedRequest>() { // from class: company.codeman.efectivale.base.BaseAutorizedRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseAutorizedRequest createFromParcel(Parcel parcel) {
            return new BaseAutorizedRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseAutorizedRequest[] newArray(int i6) {
            return new BaseAutorizedRequest[i6];
        }
    };
    private String phone;
    private String sToken;

    public BaseAutorizedRequest() {
    }

    @Override // company.codeman.efectivale.base.BaseRequest, company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getsToken() {
        return this.sToken;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public void setsToken(String str) {
        this.sToken = str;
    }

    @Override // company.codeman.efectivale.base.BaseRequest, company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.phone);
        parcel.writeString(this.sToken);
    }

    protected BaseAutorizedRequest(Parcel parcel) {
        super(parcel);
        this.phone = parcel.readString();
        this.sToken = parcel.readString();
    }
}
