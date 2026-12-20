package N5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        Status status = null;
        m mVar = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                status = (Status) p291s5.b.f(parcel, i10, Status.CREATOR);
            } else if (c10 != 2) {
                p291s5.b.w(parcel, i10);
            } else {
                mVar = (m) p291s5.b.f(parcel, i10, m.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new l(status, mVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new l[i10];
    }
}
