package company.codeman.efectivale.connection.interactors.beans.responses;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class GetCardsResponse extends BaseResponse {
    public static final Parcelable.Creator<GetCardsResponse> CREATOR = new Parcelable.Creator<GetCardsResponse>() { // from class: company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetCardsResponse createFromParcel(Parcel parcel) {
            return new GetCardsResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetCardsResponse[] newArray(int i6) {
            return new GetCardsResponse[i6];
        }
    };
    public GetCardsResponseBody data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class GetCardsResponseBody extends BaseBean implements Parcelable {
        public static final Parcelable.Creator<GetCardsResponseBody> CREATOR = new Parcelable.Creator<GetCardsResponseBody>() { // from class: company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse.GetCardsResponseBody.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public GetCardsResponseBody createFromParcel(Parcel parcel) {
                return new GetCardsResponseBody(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public GetCardsResponseBody[] newArray(int i6) {
                return new GetCardsResponseBody[i6];
            }
        };
        private Double accountBalance;
        private List<GetCards> cardsAdmin;
        private List<GetCards> searchCards;

        protected GetCardsResponseBody(Parcel parcel) {
            if (parcel.readByte() == 0) {
                this.accountBalance = null;
            } else {
                this.accountBalance = Double.valueOf(parcel.readDouble());
            }
            Parcelable.Creator<GetCards> creator = GetCards.CREATOR;
            this.cardsAdmin = parcel.createTypedArrayList(creator);
            this.searchCards = parcel.createTypedArrayList(creator);
        }

        @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Double getAccountBalance() {
            return this.accountBalance;
        }

        public List<GetCards> getCardsAdmin() {
            return this.cardsAdmin;
        }

        public List<GetCards> getSearchCards() {
            return this.searchCards;
        }

        public void setAccountBalance(Double d6) {
            this.accountBalance = d6;
        }

        public void setCardsAdmin(List<GetCards> list) {
            this.cardsAdmin = list;
        }

        public void setSearchCards(List<GetCards> list) {
            this.searchCards = this.searchCards;
        }

        @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            if (this.accountBalance == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeDouble(this.accountBalance.doubleValue());
            }
            parcel.writeTypedList(this.cardsAdmin);
            parcel.writeTypedList(this.searchCards);
        }
    }

    public GetCardsResponse() {
    }

    public GetCardsResponseBody getData() {
        return this.data;
    }

    public void setData(GetCardsResponseBody getCardsResponseBody) {
        this.data = getCardsResponseBody;
    }

    @Override // company.codeman.efectivale.base.BaseResponse, company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeParcelable(this.data, i6);
    }

    public GetCardsResponse(Parcel parcel) {
        super(parcel);
        this.data = (GetCardsResponseBody) parcel.readParcelable(GetCardsResponseBody.class.getClassLoader());
    }
}
