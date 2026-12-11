package U2;

import X2.AbstractC0264j;
import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import java.util.List;
import k3.C1498k;

/* loaded from: classes.dex */
public final class g extends b3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1498k f3147a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f3148b;

    public g(l lVar, C1498k c1498k) {
        this.f3147a = c1498k;
        this.f3148b = lVar;
    }

    @Override // b3.c
    public final void b(LocationResult locationResult) {
        C1498k c1498k = this.f3147a;
        List list = locationResult.f7988S;
        int size = list.size();
        c1498k.d(size == 0 ? null : (Location) list.get(size - 1));
        try {
            this.f3148b.y(AbstractC0264j.b(this, "GetCurrentLocation"), false, new C1498k());
        } catch (RemoteException unused) {
        }
    }
}
