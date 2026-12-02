package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.w;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class VerCvvViewModel extends w implements Parcelable {
    public static final Parcelable.Creator<VerCvvViewModel> CREATOR = new Parcelable.Creator<VerCvvViewModel>() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvViewModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerCvvViewModel createFromParcel(Parcel parcel) {
            return new VerCvvViewModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerCvvViewModel[] newArray(int i6) {
            return new VerCvvViewModel[i6];
        }
    };
    private static VerCvvViewModel cardManagementModelInstance;
    private DataCards dataCards;

    public VerCvvViewModel() {
    }

    public static VerCvvViewModel getInstance() {
        if (cardManagementModelInstance == null) {
            cardManagementModelInstance = new VerCvvViewModel();
        }
        return cardManagementModelInstance;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DataCards getDataCards() {
        return this.dataCards;
    }

    public void setDataCards(DataCards dataCards) {
        this.dataCards = dataCards;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.dataCards, i6);
    }

    protected VerCvvViewModel(Parcel parcel) {
        this.dataCards = (DataCards) parcel.readParcelable(DataCards.class.getClassLoader());
    }
}
