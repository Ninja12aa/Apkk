package p2;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzaa;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final zzaa f14334a;

    public c(zzaa zzaaVar) {
        this.f14334a = (zzaa) t1.e.m(zzaaVar);
    }

    public Object a() {
        try {
            return com.google.android.gms.dynamic.b.E0(this.f14334a.zzh());
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public void b(a aVar) {
        try {
            if (aVar == null) {
                this.f14334a.T(null);
            } else {
                this.f14334a.T(aVar.a());
            }
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public void c(Object obj) {
        try {
            this.f14334a.J(com.google.android.gms.dynamic.b.F0(obj));
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        try {
            return this.f14334a.M(((c) obj).f14334a);
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public int hashCode() {
        try {
            return this.f14334a.zzg();
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }
}
