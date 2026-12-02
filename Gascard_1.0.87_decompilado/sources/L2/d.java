package L2;

import O2.AbstractC0243i8;
import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d extends H2.c {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1874f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b3.j f1875g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i6, b3.j jVar) {
        super("com.google.android.gms.location.internal.ISettingsCallbacks", 3);
        this.f1874f = i6;
        switch (i6) {
            case 1:
                this.f1875g = jVar;
                super("com.google.android.gms.location.internal.ILocationStatusCallback", 3);
                return;
            default:
                this.f1875g = jVar;
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T2.d, java.lang.Object] */
    @Override // H2.c
    public final boolean q(Parcel parcel, int i6) {
        switch (this.f1874f) {
            case 0:
                if (i6 == 1) {
                    T2.e eVar = (T2.e) b.a(parcel, T2.e.CREATOR);
                    b.c(parcel);
                    Status status = eVar.f4244H;
                    ?? obj = new Object();
                    obj.f4243a = eVar;
                    AbstractC0243i8.a(status, obj, this.f1875g);
                    return true;
                }
                return false;
            default:
                if (i6 == 1) {
                    Status status2 = (Status) b.a(parcel, Status.CREATOR);
                    Location location = (Location) b.a(parcel, Location.CREATOR);
                    b.c(parcel);
                    AbstractC0243i8.a(status2, location, this.f1875g);
                    return true;
                }
                return false;
        }
    }
}
