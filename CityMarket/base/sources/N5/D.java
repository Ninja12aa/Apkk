package N5;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.internal.identity.BinderC1530f;
import com.google.android.gms.internal.identity.P;
import com.google.android.gms.internal.identity.S;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class D extends BinderC1530f implements E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f5013e = 0;

    public D() {
        super("com.google.android.gms.location.ILocationListener");
    }

    @Override // com.google.android.gms.internal.identity.BinderC1530f
    public final boolean l(int i10, Parcel parcel) {
        if (i10 == 1) {
            Location location = (Location) com.google.android.gms.internal.identity.u.a(parcel, Location.CREATOR);
            com.google.android.gms.internal.identity.u.c(parcel);
            S s10 = (S) this;
            s10.f17190f.zza().a(new P(s10, location));
        } else {
            if (i10 != 2) {
                return false;
            }
            ((S) this).zze();
        }
        return true;
    }
}
