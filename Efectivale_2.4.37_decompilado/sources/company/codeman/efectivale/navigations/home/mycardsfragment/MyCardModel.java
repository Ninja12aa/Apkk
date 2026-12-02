package company.codeman.efectivale.navigations.home.mycardsfragment;

import android.os.Parcel;
import android.os.Parcelable;
import company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyCardModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<MyCardModel> CREATOR = new Parcelable.Creator<MyCardModel>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.MyCardModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyCardModel createFromParcel(Parcel parcel) {
            return new MyCardModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyCardModel[] newArray(int i6) {
            return new MyCardModel[i6];
        }
    };
    private List<DataCards> dataCardsList;
    private boolean isTypeLoading;
    private HashMap<String, TransactionsResponse> responseHashMap;

    public MyCardModel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DataCards> getDataCardsList() {
        return this.dataCardsList;
    }

    public HashMap<String, TransactionsResponse> getResponseHashMap() {
        return this.responseHashMap;
    }

    public boolean isTypeLoading() {
        return this.isTypeLoading;
    }

    public void setDataCardsList(List<DataCards> list) {
        this.dataCardsList = list;
    }

    public void setResponseHashMap(HashMap<String, TransactionsResponse> hashMap) {
        this.responseHashMap = hashMap;
    }

    public void setTypeLoading(boolean z6) {
        this.isTypeLoading = z6;
    }

    public String toString() {
        return new j4.d().b().r(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeTypedList(this.dataCardsList);
        parcel.writeByte(this.isTypeLoading ? (byte) 1 : (byte) 0);
        HashMap<String, TransactionsResponse> hashMap = this.responseHashMap;
        if (hashMap != null) {
            parcel.writeInt(hashMap.size());
            for (Map.Entry<String, TransactionsResponse> entry : this.responseHashMap.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeParcelable(entry.getValue(), i6);
            }
            return;
        }
        parcel.writeInt(0);
    }

    protected MyCardModel(Parcel parcel) {
        this.dataCardsList = parcel.createTypedArrayList(DataCards.CREATOR);
        this.isTypeLoading = parcel.readByte() != 0;
        int readInt = parcel.readInt();
        this.responseHashMap = new HashMap<>(readInt);
        for (int i6 = 0; i6 < readInt; i6++) {
            this.responseHashMap.put(parcel.readString(), (TransactionsResponse) parcel.readParcelable(TransactionsResponse.class.getClassLoader()));
        }
    }
}
