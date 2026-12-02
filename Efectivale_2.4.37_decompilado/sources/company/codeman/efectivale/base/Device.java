package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class Device extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<Device> CREATOR = new Parcelable.Creator<Device>() { // from class: company.codeman.efectivale.base.Device.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Device createFromParcel(Parcel parcel) {
            return new Device(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Device[] newArray(int i6) {
            return new Device[i6];
        }
    };
    public String ip;
    public String model;
    public String notificationToken;
    public String so;
    public String udid;
    public String version;

    public Device() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.udid);
        parcel.writeString(this.notificationToken);
        parcel.writeString(this.so);
        parcel.writeString(this.version);
        parcel.writeString(this.model);
        parcel.writeString(this.ip);
    }

    protected Device(Parcel parcel) {
        this.udid = parcel.readString();
        this.notificationToken = parcel.readString();
        this.so = parcel.readString();
        this.version = parcel.readString();
        this.model = parcel.readString();
        this.ip = parcel.readString();
    }
}
