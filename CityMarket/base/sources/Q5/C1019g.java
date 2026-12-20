package Q5;

import android.os.RemoteException;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1019g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.A f6232a;

    public C1019g(I5.A a10) {
        C3247p.h(a10);
        this.f6232a = a10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1019g)) {
            return false;
        }
        try {
            return this.f6232a.k3(((C1019g) obj).f6232a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final int hashCode() {
        try {
            return this.f6232a.a();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
