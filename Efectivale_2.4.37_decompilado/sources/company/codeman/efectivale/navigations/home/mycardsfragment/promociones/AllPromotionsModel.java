package company.codeman.efectivale.navigations.home.mycardsfragment.promociones;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.w;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Promociones;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AllPromotionsModel extends w implements Parcelable {
    private static AllPromotionsModel AllPromotionsModelInstance;
    public static final Parcelable.Creator<AllPromotionsModel> CREATOR = new Parcelable.Creator<AllPromotionsModel>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.promociones.AllPromotionsModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AllPromotionsModel createFromParcel(Parcel parcel) {
            return new AllPromotionsModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AllPromotionsModel[] newArray(int i6) {
            return new AllPromotionsModel[i6];
        }
    };
    private DataCards dataCards;
    private List<Promociones> promotionsData;

    public AllPromotionsModel() {
    }

    public static AllPromotionsModel getInstance() {
        if (AllPromotionsModelInstance == null) {
            AllPromotionsModelInstance = new AllPromotionsModel();
        }
        return AllPromotionsModelInstance;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Promociones> filterPromotionsByType(int i6) {
        return this.promotionsData;
    }

    public List<Promociones> getAllPromotions() {
        return this.promotionsData;
    }

    public DataCards getDataCards() {
        return this.dataCards;
    }

    public int getPromotionsCount() {
        List<Promociones> list = this.promotionsData;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setDataCards(DataCards dataCards) {
        this.dataCards = dataCards;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.dataCards, i6);
        parcel.writeTypedList(this.promotionsData);
    }

    protected AllPromotionsModel(Parcel parcel) {
        this.dataCards = (DataCards) parcel.readParcelable(DataCards.class.getClassLoader());
        this.promotionsData = parcel.createTypedArrayList(Promociones.CREATOR);
    }
}
