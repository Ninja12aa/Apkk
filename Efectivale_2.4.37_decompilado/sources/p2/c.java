package p2;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzaa;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final zzaa f14337a;

    public c(zzaa zzaaVar) {
        this.f14337a = (zzaa) t1.e.m(zzaaVar);
    }

    public Object a() {
        try {
            return com.google.android.gms.dynamic.b.E0(this.f14337a.zzh());
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public void b(a aVar) {
        try {
            if (aVar == null) {
                this.f14337a.T(null);
            } else {
                this.f14337a.T(aVar.a());
            }
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public void c(Object obj) {
        try {
            this.f14337a.J(com.google.android.gms.dynamic.b.F0(obj));
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        try {
            return this.f14337a.M(((c) obj).f14337a);
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public int hashCode() {
        try {
            return this.f14337a.zzg();
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }
}
