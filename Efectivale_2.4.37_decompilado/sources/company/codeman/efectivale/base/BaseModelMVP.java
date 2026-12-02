package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class BaseModelMVP extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<BaseModelMVP> CREATOR = new Parcelable.Creator<BaseModelMVP>() { // from class: company.codeman.efectivale.base.BaseModelMVP.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseModelMVP createFromParcel(Parcel parcel) {
            return new BaseModelMVP(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseModelMVP[] newArray(int i6) {
            return new BaseModelMVP[i6];
        }
    };

    public BaseModelMVP() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected BaseModelMVP(Parcel parcel) {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
    }
}
