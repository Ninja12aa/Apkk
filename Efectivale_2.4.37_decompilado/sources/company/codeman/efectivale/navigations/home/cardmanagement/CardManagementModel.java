package company.codeman.efectivale.navigations.home.cardmanagement;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class CardManagementModel extends BaseBean {
    public static final Parcelable.Creator<CardManagementModel> CREATOR = new Parcelable.Creator<CardManagementModel>() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.CardManagementModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CardManagementModel createFromParcel(Parcel parcel) {
            CardManagementModel.cardManagementModelInstance = new CardManagementModel(parcel);
            return CardManagementModel.cardManagementModelInstance;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CardManagementModel[] newArray(int i6) {
            return new CardManagementModel[i6];
        }
    };
    private static CardManagementModel cardManagementModelInstance;
    private DataCards dataCards;

    public CardManagementModel() {
    }

    public static CardManagementModel getInstance() {
        if (cardManagementModelInstance == null) {
            cardManagementModelInstance = new CardManagementModel();
        }
        return cardManagementModelInstance;
    }

    public DataCards getDataCards() {
        return this.dataCards;
    }

    public void setDataCards(DataCards dataCards) {
        this.dataCards = dataCards;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeParcelable(this.dataCards, i6);
    }

    protected CardManagementModel(Parcel parcel) {
        super(parcel);
        this.dataCards = (DataCards) parcel.readParcelable(DataCards.class.getClassLoader());
    }
}
