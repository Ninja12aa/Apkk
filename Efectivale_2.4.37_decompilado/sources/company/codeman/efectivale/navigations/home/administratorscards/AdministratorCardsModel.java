package company.codeman.efectivale.navigations.home.administratorscards;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class AdministratorCardsModel extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<AdministratorCardsModel> CREATOR = new Parcelable.Creator<AdministratorCardsModel>() { // from class: company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdministratorCardsModel createFromParcel(Parcel parcel) {
            return new AdministratorCardsModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdministratorCardsModel[] newArray(int i6) {
            return new AdministratorCardsModel[i6];
        }
    };
    private static AdministratorCardsModel modelInstance;
    private Double aBalance;
    private int cartTypeSelected;
    private int filterSelected;
    private GetCardsResponse getCardsResponse;
    private List<GetCards> getDataCardsList;
    private GetCards itemSelected;
    private int page;
    private int preSelectedCardType;
    private String querySearch;

    public AdministratorCardsModel() {
        this.getDataCardsList = new ArrayList();
    }

    public static AdministratorCardsModel getInstance() {
        if (modelInstance == null) {
            modelInstance = new AdministratorCardsModel();
        }
        return modelInstance;
    }

    public static AdministratorCardsModel getModelInstance() {
        return modelInstance;
    }

    public static void setModelInstance(AdministratorCardsModel administratorCardsModel) {
        modelInstance = administratorCardsModel;
    }

    public void clearAllData() {
        this.page = 0;
        this.cartTypeSelected = 0;
        this.filterSelected = 0;
        this.querySearch = "";
        this.aBalance = Double.valueOf(0.0d);
        List<GetCards> list = this.getDataCardsList;
        if (list != null) {
            list.clear();
        }
        this.getCardsResponse = null;
        this.itemSelected = null;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Double getAccountBalance() {
        return this.aBalance;
    }

    public int getCartTypeSelected() {
        return this.cartTypeSelected;
    }

    public int getFilterSelected() {
        return this.filterSelected;
    }

    public GetCardsResponse getGetCardsResponse() {
        return this.getCardsResponse;
    }

    public List<GetCards> getGetDataCardsList() {
        return this.getDataCardsList;
    }

    public GetCards getItemSelected() {
        return this.itemSelected;
    }

    public int getPage() {
        return this.page;
    }

    public int getPreSelectedCardType() {
        return this.preSelectedCardType;
    }

    public String getQuerySearch() {
        String str = this.querySearch;
        if (str != null) {
            return str;
        }
        return "";
    }

    public void setAccountBalance(Double d6) {
        this.aBalance = d6;
    }

    public void setCartTypeSelected(int i6) {
        int i7 = this.cartTypeSelected;
        if (i7 != i6) {
            this.preSelectedCardType = i7;
            this.cartTypeSelected = i6;
            List<GetCards> list = this.getDataCardsList;
            if (list != null) {
                list.clear();
            }
            this.getCardsResponse = null;
        }
    }

    public void setFilterSelected(int i6) {
        this.filterSelected = i6;
    }

    public void setGetCardsResponse(GetCardsResponse getCardsResponse) {
        this.getCardsResponse = getCardsResponse;
    }

    public void setGetDataCardsList(List<GetCards> list) {
        this.getDataCardsList = list;
    }

    public void setItemSelected(GetCards getCards) {
        this.itemSelected = getCards;
    }

    public void setPage(int i6) {
        this.page = i6;
    }

    public void setQuerySearch(String str) {
        this.querySearch = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.page);
        parcel.writeInt(this.cartTypeSelected);
        parcel.writeInt(this.filterSelected);
        parcel.writeString(this.querySearch);
        if (this.aBalance == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.aBalance.doubleValue());
        }
        parcel.writeParcelable(this.getCardsResponse, i6);
        parcel.writeParcelable(this.itemSelected, i6);
        parcel.writeTypedList(this.getDataCardsList);
        parcel.writeInt(this.preSelectedCardType);
    }

    protected AdministratorCardsModel(Parcel parcel) {
        super(parcel);
        this.getDataCardsList = new ArrayList();
        this.page = parcel.readInt();
        this.cartTypeSelected = parcel.readInt();
        this.filterSelected = parcel.readInt();
        this.querySearch = parcel.readString();
        if (parcel.readByte() == 0) {
            this.aBalance = null;
        } else {
            this.aBalance = Double.valueOf(parcel.readDouble());
        }
        Parcelable readParcelable = parcel.readParcelable(GetCardsResponse.class.getClassLoader());
        if (readParcelable instanceof GetCardsResponse) {
            this.getCardsResponse = (GetCardsResponse) readParcelable;
        } else {
            this.getCardsResponse = null;
        }
        this.itemSelected = (GetCards) parcel.readParcelable(GetCards.class.getClassLoader());
        this.getDataCardsList = parcel.createTypedArrayList(GetCards.CREATOR);
        this.preSelectedCardType = parcel.readInt();
    }
}
