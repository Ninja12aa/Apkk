package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Station;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class DataUser extends BaseBean {
    public static final Parcelable.Creator<DataUser> CREATOR = new Parcelable.Creator<DataUser>() { // from class: company.codeman.efectivale.base.DataUser.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataUser createFromParcel(Parcel parcel) {
            return new DataUser(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataUser[] newArray(int i6) {
            return new DataUser[i6];
        }
    };
    private String accessToken;
    private BillingInformation billData;
    private List<Integer> cardTypes;
    private String idUser;
    private boolean muestraTerminos;
    private List<Station> stations;
    private int statusAccount;
    private User user;

    public DataUser() {
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public BillingInformation getBillData() {
        return this.billData;
    }

    public List<Integer> getCardTypes() {
        return this.cardTypes;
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

    public User getUser() {
        return this.user;
    }

    public boolean isMuestraTerminosApp() {
        return this.muestraTerminos;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setBillData(BillingInformation billingInformation) {
        this.billData = billingInformation;
    }

    public void setCardTypes(List<Integer> list) {
        this.cardTypes = list;
    }

    public void setIdUser(String str) {
        this.idUser = str;
    }

    public void setMuestraTerminosApp(boolean z6) {
        this.muestraTerminos = z6;
    }

    public void setStations(List<Station> list) {
        this.stations = list;
    }

    public void setStatusAccount(int i6) {
        this.statusAccount = i6;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.idUser);
        parcel.writeString(this.accessToken);
        parcel.writeParcelable(this.user, i6);
        parcel.writeParcelable(this.billData, i6);
        parcel.writeInt(this.statusAccount);
        parcel.writeTypedList(this.stations);
        parcel.writeList(this.cardTypes);
        parcel.writeByte(this.muestraTerminos ? (byte) 1 : (byte) 0);
    }

    protected DataUser(Parcel parcel) {
        super(parcel);
        this.idUser = parcel.readString();
        this.accessToken = parcel.readString();
        this.user = (User) parcel.readParcelable(User.class.getClassLoader());
        this.billData = (BillingInformation) parcel.readParcelable(BillingInformation.class.getClassLoader());
        this.statusAccount = parcel.readInt();
        this.stations = parcel.createTypedArrayList(Station.CREATOR);
        ArrayList arrayList = new ArrayList();
        this.cardTypes = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
        this.muestraTerminos = parcel.readByte() != 0;
    }
}
