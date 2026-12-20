package p211n5;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: renamed from: n5.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3118f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                b.w(parcel, i10);
            } else {
                intent = (Intent) b.f(parcel, i10, Intent.CREATOR);
            }
        }
        b.l(parcel, iX);
        return new C3113a(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3113a[i10];
    }
}
