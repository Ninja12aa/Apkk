package company.codeman.efectivale.navigations.home.administratorscards.beans;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.connection.interactors.beans.RequestAmount;
import company.codeman.efectivale.connection.interactors.beans.RequestCancellation;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class GetCards extends DataCards {
    public static final Parcelable.Creator<GetCards> CREATOR = new Parcelable.Creator<GetCards>() { // from class: company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetCards createFromParcel(Parcel parcel) {
            return new GetCards(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetCards[] newArray(int i6) {
            return new GetCards[i6];
        }
    };
    private String name;
    private RequestAmount requestAmount;
    private RequestCancellation requestCancellation;
    private int type;

    protected GetCards(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.type = parcel.readInt();
        this.requestAmount = (RequestAmount) parcel.readParcelable(RequestAmount.class.getClassLoader());
        this.requestCancellation = (RequestCancellation) parcel.readParcelable(RequestCancellation.class.getClassLoader());
    }

    public String getName() {
        return this.name;
    }

    public RequestAmount getRequestAmount() {
        return this.requestAmount;
    }

    public RequestCancellation getRequestCancellation() {
        return this.requestCancellation;
    }

    public int getType() {
        return this.type;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRequestAmount(RequestAmount requestAmount) {
        this.requestAmount = requestAmount;
    }

    public void setRequestCancellation(RequestCancellation requestCancellation) {
        this.requestCancellation = requestCancellation;
    }

    public void setType(int i6) {
        this.type = i6;
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.requestAmount, i6);
        parcel.writeParcelable(this.requestCancellation, i6);
    }
}
