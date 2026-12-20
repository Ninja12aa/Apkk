package N5;

import android.os.Parcel;
import com.google.android.gms.internal.identity.BinderC1530f;
import com.google.android.gms.internal.identity.L;
import com.google.android.gms.internal.identity.M;
import com.google.android.gms.internal.identity.O;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A extends BinderC1530f implements B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f5012e = 0;

    public A() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    @Override // com.google.android.gms.internal.identity.BinderC1530f
    public final boolean l(int i10, Parcel parcel) {
        if (i10 == 1) {
            LocationResult locationResult = (LocationResult) com.google.android.gms.internal.identity.u.a(parcel, LocationResult.CREATOR);
            com.google.android.gms.internal.identity.u.c(parcel);
            O o10 = (O) this;
            o10.f17187f.zza().a(new L(o10, locationResult));
        } else if (i10 == 2) {
            LocationAvailability locationAvailability = (LocationAvailability) com.google.android.gms.internal.identity.u.a(parcel, LocationAvailability.CREATOR);
            com.google.android.gms.internal.identity.u.c(parcel);
            O o11 = (O) this;
            o11.f17187f.zza().a(new M(o11, locationAvailability));
        } else {
            if (i10 != 3) {
                return false;
            }
            ((O) this).zzf();
        }
        return true;
    }
}
