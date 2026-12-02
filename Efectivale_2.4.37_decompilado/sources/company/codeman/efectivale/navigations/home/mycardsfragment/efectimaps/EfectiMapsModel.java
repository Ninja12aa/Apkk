package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Station;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class EfectiMapsModel extends BaseBean {
    public static final Parcelable.Creator<EfectiMapsModel> CREATOR = new Parcelable.Creator<EfectiMapsModel>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EfectiMapsModel createFromParcel(Parcel parcel) {
            return new EfectiMapsModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EfectiMapsModel[] newArray(int i6) {
            return new EfectiMapsModel[i6];
        }
    };
    private String idCard;
    private String latitude;
    private String longitude;
    private List<Station> stations;
    private int tag;

    public EfectiMapsModel() {
    }

    public String getIdCard() {
        return this.idCard;
    }

    public String getLatitude() {
        return this.latitude;
    }

    public String getLongitude() {
        return this.longitude;
    }

    public List<Station> getStations() {
        return this.stations;
    }

    public int getTag() {
        return this.tag;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setLatitude(String str) {
        this.latitude = str;
    }

    public void setLongitude(String str) {
        this.longitude = str;
    }

    public void setStations(List<Station> list) {
        this.stations = list;
    }

    public void setTag(int i6) {
        this.tag = i6;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.idCard);
        parcel.writeString(this.latitude);
        parcel.writeString(this.longitude);
        parcel.writeInt(this.tag);
        parcel.writeTypedList(this.stations);
    }

    protected EfectiMapsModel(Parcel parcel) {
        super(parcel);
        this.idCard = parcel.readString();
        this.latitude = parcel.readString();
        this.longitude = parcel.readString();
        this.tag = parcel.readInt();
        this.stations = parcel.createTypedArrayList(Station.CREATOR);
    }
}
