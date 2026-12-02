package company.codeman.efectivale.connection.interactors.beans.responses;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class AddCardResponse extends BaseResponse implements Parcelable {
    public static final Parcelable.Creator<AddCardResponse> CREATOR = new Parcelable.Creator<AddCardResponse>() { // from class: company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddCardResponse createFromParcel(Parcel parcel) {
            return new AddCardResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddCardResponse[] newArray(int i6) {
            return new AddCardResponse[i6];
        }
    };
    private BodyDataAddCard data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Keep
    /* loaded from: classes.dex */
    public static class BodyDataAddCard extends DataCards implements Parcelable {
        public static final Parcelable.Creator<BodyDataAddCard> CREATOR = new Parcelable.Creator<BodyDataAddCard>() { // from class: company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse.BodyDataAddCard.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BodyDataAddCard createFromParcel(Parcel parcel) {
                return new BodyDataAddCard(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BodyDataAddCard[] newArray(int i6) {
                return new BodyDataAddCard[i6];
            }
        };
        private String requestAmount;
        private String requestCancellation;

        protected BodyDataAddCard(Parcel parcel) {
            super(parcel);
            this.requestAmount = parcel.readString();
            this.requestCancellation = parcel.readString();
        }

        @Override // company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getRequestAmount() {
            return this.requestAmount;
        }

        public String getRequestCancellation() {
            return this.requestCancellation;
        }

        public void setRequestAmount(String str) {
            this.requestAmount = str;
        }

        public void setRequestCancellation(String str) {
            this.requestCancellation = str;
        }

        @Override // company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeString(this.requestAmount);
            parcel.writeString(this.requestCancellation);
        }
    }

    protected AddCardResponse(Parcel parcel) {
        super(parcel);
        this.data = (BodyDataAddCard) parcel.readParcelable(BodyDataAddCard.class.getClassLoader());
    }

    @Override // company.codeman.efectivale.base.BaseResponse, company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BodyDataAddCard getData() {
        return this.data;
    }

    public void setData(BodyDataAddCard bodyDataAddCard) {
        this.data = bodyDataAddCard;
    }

    @Override // company.codeman.efectivale.base.BaseResponse, company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeParcelable(this.data, i6);
    }
}
