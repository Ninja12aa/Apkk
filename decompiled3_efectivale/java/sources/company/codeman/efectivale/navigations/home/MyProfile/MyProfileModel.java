package company.codeman.efectivale.navigations.home.MyProfile;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Keep
/* loaded from: classes.dex */
public class MyProfileModel extends BaseBean {
    public static final Parcelable.Creator<MyProfileModel> CREATOR = new Parcelable.Creator<MyProfileModel>() { // from class: company.codeman.efectivale.navigations.home.MyProfile.MyProfileModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyProfileModel createFromParcel(Parcel parcel) {
            return new MyProfileModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyProfileModel[] newArray(int i6) {
            return new MyProfileModel[i6];
        }
    };

    public MyProfileModel() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
    }

    protected MyProfileModel(Parcel parcel) {
        super(parcel);
    }
}
