package r2;

import O2.AbstractC0323q8;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12500a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f12500a) {
            case 0:
                int t6 = AbstractC0323q8.t(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < t6) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        AbstractC0323q8.s(parcel, readInt);
                    } else {
                        intent = (Intent) AbstractC0323q8.d(parcel, readInt, Intent.CREATOR);
                    }
                }
                AbstractC0323q8.i(parcel, t6);
                return new C1634a(intent);
            default:
                return new g(parcel.readStrongBinder());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f12500a) {
            case 0:
                return new C1634a[i6];
            default:
                return new g[i6];
        }
    }
}
