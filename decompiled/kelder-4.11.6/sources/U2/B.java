package U2;

import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class B extends R2.b implements C {
    public B() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", 2);
    }

    @Override // R2.b
    public final boolean L(Parcel parcel, int i5) {
        if (i5 != 1) {
            if (i5 != 2) {
                return false;
            }
            a();
            return true;
        }
        z zVar = (z) AbstractC0183c.a(parcel, z.CREATOR);
        AbstractC0183c.c(parcel);
        H(zVar);
        return true;
    }
}
