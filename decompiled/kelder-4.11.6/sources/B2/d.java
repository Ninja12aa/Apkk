package B2;

import X2.AbstractC0353y;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f335a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f335a) {
            case 0:
                int s6 = AbstractC0353y.s(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < s6) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        AbstractC0353y.r(parcel, readInt);
                    } else {
                        intent = (Intent) AbstractC0353y.e(parcel, readInt, Intent.CREATOR);
                    }
                }
                AbstractC0353y.i(parcel, s6);
                return new a(intent);
            default:
                return new h(parcel.readStrongBinder());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        switch (this.f335a) {
            case 0:
                return new a[i5];
            default:
                return new h[i5];
        }
    }
}
