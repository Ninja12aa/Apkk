package company.codeman.efectivale.navigations.home.addnewcard;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class AddNewCardModel extends BaseBean {
    public static final Parcelable.Creator<AddNewCardModel> CREATOR = new Parcelable.Creator<AddNewCardModel>() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddNewCardModel createFromParcel(Parcel parcel) {
            return new AddNewCardModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddNewCardModel[] newArray(int i6) {
            return new AddNewCardModel[i6];
        }
    };

    public AddNewCardModel() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
    }

    protected AddNewCardModel(Parcel parcel) {
        super(parcel);
    }
}
