package p227o5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        boolean zM5 = false;
        String strG = null;
        IBinder iBinderR = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = b.g(parcel, i10);
                    break;
                case 2:
                    zM = b.m(parcel, i10);
                    break;
                case 3:
                    zM2 = b.m(parcel, i10);
                    break;
                case 4:
                    iBinderR = b.r(parcel, i10);
                    break;
                case 5:
                    zM3 = b.m(parcel, i10);
                    break;
                case 6:
                    zM4 = b.m(parcel, i10);
                    break;
                case 7:
                default:
                    b.w(parcel, i10);
                    break;
                case '\b':
                    zM5 = b.m(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new A(strG, zM, zM2, iBinderR, zM3, zM4, zM5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new A[i10];
    }
}
