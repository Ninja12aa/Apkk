package company.codeman.efectivale.base;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class BaseModelEmpty extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<BaseModelEmpty> CREATOR = new Parcelable.Creator<BaseModelEmpty>() { // from class: company.codeman.efectivale.base.BaseModelEmpty.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseModelEmpty createFromParcel(Parcel parcel) {
            return new BaseModelEmpty(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BaseModelEmpty[] newArray(int i6) {
            return new BaseModelEmpty[i6];
        }
    };

    public BaseModelEmpty() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseModelEmpty(Parcel parcel) {
        super(parcel);
    }
}
