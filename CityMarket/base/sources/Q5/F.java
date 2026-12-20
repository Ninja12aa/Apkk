package Q5;

import android.os.RemoteException;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.p f6213a;

    public F(I5.p pVar) {
        C3247p.h(pVar);
        this.f6213a = pVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        try {
            return this.f6213a.d2(((F) obj).f6213a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final int hashCode() {
        try {
            return this.f6213a.zzf();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
