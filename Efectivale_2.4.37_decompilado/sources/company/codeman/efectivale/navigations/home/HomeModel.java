package company.codeman.efectivale.navigations.home;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class HomeModel extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<HomeModel> CREATOR = new Parcelable.Creator<HomeModel>() { // from class: company.codeman.efectivale.navigations.home.HomeModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HomeModel createFromParcel(Parcel parcel) {
            return new HomeModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HomeModel[] newArray(int i6) {
            return new HomeModel[i6];
        }
    };
    private static HomeModel homeModelInstance;
    private List<Integer> cardTypes;
    private int filterSelected;
    private boolean showLogin;

    public HomeModel() {
        this.cardTypes = new ArrayList();
    }

    public static HomeModel getInstance() {
        if (homeModelInstance == null) {
            homeModelInstance = new HomeModel();
        }
        return homeModelInstance;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Integer> getCardTypes() {
        return this.cardTypes;
    }

    public int getFilterSelected() {
        return this.filterSelected;
    }

    public boolean isShowLogin() {
        return this.showLogin;
    }

    public void setCardTypes(List<Integer> list) {
        this.cardTypes = list;
    }

    public void setFilterSelected(int i6) {
        this.filterSelected = i6;
    }

    public void setShowLogin(boolean z6) {
        this.showLogin = z6;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.filterSelected);
        parcel.writeByte(this.showLogin ? (byte) 1 : (byte) 0);
        parcel.writeList(this.cardTypes);
    }

    protected HomeModel(Parcel parcel) {
        super(parcel);
        this.cardTypes = new ArrayList();
        this.filterSelected = parcel.readInt();
        this.showLogin = parcel.readByte() != 0;
        ArrayList arrayList = new ArrayList();
        this.cardTypes = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
    }
}
