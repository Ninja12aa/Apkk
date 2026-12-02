package L2;

import android.os.Parcel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class u extends H2.c implements v {
    public u() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", 3);
    }

    @Override // H2.c
    public final boolean q(Parcel parcel, int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            a();
            return true;
        }
        s sVar = (s) b.a(parcel, s.CREATOR);
        b.c(parcel);
        d(sVar);
        return true;
    }
}
