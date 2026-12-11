package U2;

import X2.AbstractC0270k;
import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import k3.C1498k;

/* loaded from: classes.dex */
public final class f extends R2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1498k f3146e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i5, C1498k c1498k) {
        super("com.google.android.gms.location.internal.ISettingsCallbacks", 2);
        this.f3145d = i5;
        switch (i5) {
            case 1:
                this.f3146e = c1498k;
                super("com.google.android.gms.location.internal.ILocationStatusCallback", 2);
                break;
            default:
                this.f3146e = c1498k;
                break;
        }
    }

    @Override // R2.b
    public final boolean L(Parcel parcel, int i5) {
        switch (this.f3145d) {
            case 0:
                if (i5 == 1) {
                    b3.h hVar = (b3.h) AbstractC0183c.a(parcel, b3.h.CREATOR);
                    AbstractC0183c.c(parcel);
                    Status status = hVar.f6369S;
                    b3.g gVar = new b3.g();
                    gVar.f6368a = hVar;
                    AbstractC0270k.a(status, gVar, this.f3146e);
                    break;
                }
                break;
            default:
                if (i5 == 1) {
                    Status status2 = (Status) AbstractC0183c.a(parcel, Status.CREATOR);
                    Location location = (Location) AbstractC0183c.a(parcel, Location.CREATOR);
                    AbstractC0183c.c(parcel);
                    AbstractC0270k.a(status2, location, this.f3146e);
                    break;
                }
                break;
        }
        return true;
    }
}
