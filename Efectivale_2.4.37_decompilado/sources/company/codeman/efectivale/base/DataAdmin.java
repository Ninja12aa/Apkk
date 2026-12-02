package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Station;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class DataAdmin extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<DataAdmin> CREATOR = new Parcelable.Creator<DataAdmin>() { // from class: company.codeman.efectivale.base.DataAdmin.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataAdmin createFromParcel(Parcel parcel) {
            return new DataAdmin(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataAdmin[] newArray(int i6) {
            return new DataAdmin[i6];
        }
    };
    private String accessToken;
    private String idUser;
    private boolean muestraTerminos;
    private List<Station> stations;
    private int statusAccount;
    private Admin user;

    public DataAdmin() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getIdUser() {
        return this.idUser;
    }

    public List<Station> getStations() {
        return this.stations;
    }

    public int getStatusAccount() {
        return this.statusAccount;
    }

    public Admin getUser() {
        return this.user;
    }

    public boolean isMuestraTerminos() {
        return this.muestraTerminos;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setIdUser(String str) {
        this.idUser = str;
    }

    public void setMuestraTerminos(boolean z6) {
        this.muestraTerminos = z6;
    }

    public void setStations(List<Station> list) {
        this.stations = list;
    }

    public void setStatusAccount(int i6) {
        this.statusAccount = i6;
    }

    public void setUser(Admin admin) {
        this.user = admin;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.idUser);
        parcel.writeString(this.accessToken);
        parcel.writeParcelable(this.user, i6);
        parcel.writeInt(this.statusAccount);
        parcel.writeByte(this.muestraTerminos ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.stations);
    }

    protected DataAdmin(Parcel parcel) {
        this.idUser = parcel.readString();
        this.accessToken = parcel.readString();
        this.user = (Admin) parcel.readParcelable(Admin.class.getClassLoader());
        this.statusAccount = parcel.readInt();
        this.muestraTerminos = parcel.readByte() != 0;
        this.stations = parcel.createTypedArrayList(Station.CREATOR);
    }
}
