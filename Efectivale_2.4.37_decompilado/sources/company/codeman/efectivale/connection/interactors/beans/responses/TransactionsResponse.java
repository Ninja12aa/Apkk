package company.codeman.efectivale.connection.interactors.beans.responses;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataTransactionsCard;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class TransactionsResponse extends BaseResponse implements Parcelable {
    public static final Parcelable.Creator<TransactionsResponse> CREATOR = new Parcelable.Creator<TransactionsResponse>() { // from class: company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransactionsResponse createFromParcel(Parcel parcel) {
            return new TransactionsResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransactionsResponse[] newArray(int i6) {
            return new TransactionsResponse[i6];
        }
    };
    private BodyDataTransactions data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class BodyDataTransactions extends BaseBean implements Parcelable {
        public static final Parcelable.Creator<BodyDataTransactions> CREATOR = new Parcelable.Creator<BodyDataTransactions>() { // from class: company.codeman.efectivale.connection.interactors.beans.responses.TransactionsResponse.BodyDataTransactions.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BodyDataTransactions createFromParcel(Parcel parcel) {
                return new BodyDataTransactions(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BodyDataTransactions[] newArray(int i6) {
                return new BodyDataTransactions[i6];
            }
        };
        private List<DataTransactionsCard> transactions;

        public BodyDataTransactions() {
        }

        @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public List<DataTransactionsCard> getTransactions() {
            return this.transactions;
        }

        public void setTransactions(List<DataTransactionsCard> list) {
            this.transactions = list;
        }

        @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeTypedList(this.transactions);
        }

        protected BodyDataTransactions(Parcel parcel) {
            this.transactions = parcel.createTypedArrayList(DataTransactionsCard.CREATOR);
        }
    }

    public TransactionsResponse() {
    }

    @Override // company.codeman.efectivale.base.BaseResponse, company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BodyDataTransactions getData() {
        return this.data;
    }

    public void setData(BodyDataTransactions bodyDataTransactions) {
        this.data = bodyDataTransactions;
    }

    @Override // company.codeman.efectivale.base.BaseResponse, company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeParcelable(this.data, i6);
    }

    protected TransactionsResponse(Parcel parcel) {
        super(parcel);
        this.data = (BodyDataTransactions) parcel.readParcelable(BodyDataTransactions.class.getClassLoader());
    }
}
