package s4;

import android.os.Parcel;
import android.os.Parcelable;
import o3.s;

/* renamed from: s4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1237a implements Parcelable {
    public static final Parcelable.Creator<AbstractC1237a> CREATOR = new s(19);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        C1238b c1238b = (C1238b) this;
        parcel.writeParcelable(c1238b.f16025a, 0);
        parcel.writeInt(c1238b.f16026b ? 1 : 0);
    }
}
