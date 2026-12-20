package Q5;

import android.os.RemoteException;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1025m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.D f6246a;

    public C1025m(I5.D d10) {
        C3247p.h(d10);
        this.f6246a = d10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1025m)) {
            return false;
        }
        try {
            return this.f6246a.R1(((C1025m) obj).f6246a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final int hashCode() {
        try {
            return this.f6246a.a();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
