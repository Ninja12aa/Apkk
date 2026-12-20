package Q5;

import android.os.RemoteException;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1032u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.j f6292a;

    public C1032u(I5.j jVar) {
        C3247p.h(jVar);
        this.f6292a = jVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1032u)) {
            return false;
        }
        try {
            return this.f6292a.z3(((C1032u) obj).f6292a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final int hashCode() {
        try {
            return this.f6292a.a();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
