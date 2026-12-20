package Q5;

import android.os.RemoteException;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1034w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5.m f6304a;

    public C1034w(I5.m mVar) {
        C3247p.h(mVar);
        this.f6304a = mVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1034w)) {
            return false;
        }
        try {
            return this.f6304a.P(((C1034w) obj).f6304a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public final int hashCode() {
        try {
            return this.f6304a.zzh();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
