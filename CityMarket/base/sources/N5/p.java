package N5;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        WorkSource workSource = new WorkSource();
        ClientIdentity clientIdentity = null;
        boolean zM = false;
        int iS = 0;
        int iS2 = 0;
        boolean zM2 = false;
        long jT = -1;
        float fP = 0.0f;
        int iS3 = Integer.MAX_VALUE;
        long jT2 = Long.MAX_VALUE;
        long jT3 = Long.MAX_VALUE;
        long jT4 = 0;
        long jT5 = 600000;
        long jT6 = 3600000;
        int iS4 = 102;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS4 = p291s5.b.s(parcel, i10);
                    break;
                case 2:
                    jT6 = p291s5.b.t(parcel, i10);
                    break;
                case 3:
                    jT5 = p291s5.b.t(parcel, i10);
                    break;
                case 4:
                case 14:
                default:
                    p291s5.b.w(parcel, i10);
                    break;
                case 5:
                    jT2 = p291s5.b.t(parcel, i10);
                    break;
                case 6:
                    iS3 = p291s5.b.s(parcel, i10);
                    break;
                case 7:
                    fP = p291s5.b.p(parcel, i10);
                    break;
                case '\b':
                    jT4 = p291s5.b.t(parcel, i10);
                    break;
                case '\t':
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case '\n':
                    jT3 = p291s5.b.t(parcel, i10);
                    break;
                case 11:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case '\f':
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case '\r':
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case 15:
                    zM2 = p291s5.b.m(parcel, i10);
                    break;
                case 16:
                    workSource = (WorkSource) p291s5.b.f(parcel, i10, WorkSource.CREATOR);
                    break;
                case 17:
                    clientIdentity = (ClientIdentity) p291s5.b.f(parcel, i10, ClientIdentity.CREATOR);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new LocationRequest(iS4, jT6, jT5, jT4, jT2, jT3, iS3, fP, zM, jT, iS, iS2, zM2, workSource, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
