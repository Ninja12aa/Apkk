package Q5;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1029q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.g f6261a;

    public C1029q(I5.g gVar) {
        C3247p.h(gVar);
        this.f6261a = gVar;
    }

    @NonNull
    public final String a() {
        try {
            return this.f6261a.e();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @NonNull
    public final LatLng b() {
        try {
            return this.f6261a.i();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final String c() {
        try {
            return this.f6261a.j();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final void d(C1015c c1015c) {
        I5.g gVar = this.f6261a;
        try {
            if (c1015c == null) {
                gVar.B0(null);
            } else {
                gVar.B0(c1015c.f6227a);
            }
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final void e(@NonNull LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        try {
            this.f6261a.p0(latLng);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1029q)) {
            return false;
        }
        try {
            return this.f6261a.a0(((C1029q) obj).f6261a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final void f(String str) {
        try {
            this.f6261a.B(str);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final int hashCode() {
        try {
            return this.f6261a.h();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
