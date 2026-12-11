package e3;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final V2.l f8717a;

    public v(V2.l lVar) {
        F2.C.h(lVar);
        this.f8717a = lVar;
    }

    public final String a() {
        try {
            V2.j jVar = (V2.j) this.f8717a;
            Parcel f6 = jVar.f(jVar.K(), 2);
            String readString = f6.readString();
            f6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        try {
            V2.l lVar = this.f8717a;
            V2.l lVar2 = ((v) obj).f8717a;
            V2.j jVar = (V2.j) lVar;
            Parcel K5 = jVar.K();
            V2.r.d(K5, lVar2);
            Parcel f6 = jVar.f(K5, 15);
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final int hashCode() {
        try {
            V2.j jVar = (V2.j) this.f8717a;
            Parcel f6 = jVar.f(jVar.K(), 16);
            int readInt = f6.readInt();
            f6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
