package U2;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* loaded from: classes.dex */
public final class k extends R2.b implements b3.o {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f3152e = 0;

    /* renamed from: d, reason: collision with root package name */
    public final j f3153d;

    public k(j jVar) {
        super("com.google.android.gms.location.ILocationCallback", 2);
        this.f3153d = jVar;
    }

    @Override // R2.b
    public final boolean L(Parcel parcel, int i5) {
        j jVar = this.f3153d;
        if (i5 == 1) {
            LocationResult locationResult = (LocationResult) AbstractC0183c.a(parcel, LocationResult.CREATOR);
            AbstractC0183c.c(parcel);
            jVar.zza().c(new C0184d(1, locationResult));
            return true;
        }
        if (i5 != 2) {
            if (i5 != 3) {
                return false;
            }
            M();
            return true;
        }
        LocationAvailability locationAvailability = (LocationAvailability) AbstractC0183c.a(parcel, LocationAvailability.CREATOR);
        AbstractC0183c.c(parcel);
        jVar.zza().c(new C0184d(2, locationAvailability));
        return true;
    }

    public final void M() {
        this.f3153d.zza().c(new C0184d(3, this));
    }
}
