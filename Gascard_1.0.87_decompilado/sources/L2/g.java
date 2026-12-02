package L2;

import B.C0006d;
import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends H2.c implements T2.k {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f1879g = 0;

    /* renamed from: f, reason: collision with root package name */
    public final C0006d f1880f;

    public g(C0006d c0006d) {
        super("com.google.android.gms.location.ILocationCallback", 3);
        this.f1880f = c0006d;
    }

    @Override // H2.c
    public final boolean q(Parcel parcel, int i6) {
        C0006d c0006d = this.f1880f;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                r();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) b.a(parcel, LocationAvailability.CREATOR);
            b.c(parcel);
            c0006d.m().a(new Q3.c(12, locationAvailability));
            return true;
        }
        LocationResult locationResult = (LocationResult) b.a(parcel, LocationResult.CREATOR);
        b.c(parcel);
        c0006d.m().a(new A.j(11, locationResult));
        return true;
    }

    public final void r() {
        this.f1880f.m().a(new A2.f(11, this));
    }
}
