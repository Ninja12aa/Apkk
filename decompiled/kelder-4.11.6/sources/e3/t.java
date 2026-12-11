package e3;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final V2.i f8705a;

    public t(V2.i iVar) {
        F2.C.h(iVar);
        this.f8705a = iVar;
    }

    public final String a() {
        try {
            V2.g gVar = (V2.g) this.f8705a;
            Parcel f6 = gVar.f(gVar.K(), 2);
            String readString = f6.readString();
            f6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        try {
            V2.i iVar = this.f8705a;
            V2.i iVar2 = ((t) obj).f8705a;
            V2.g gVar = (V2.g) iVar;
            Parcel K5 = gVar.K();
            V2.r.d(K5, iVar2);
            Parcel f6 = gVar.f(K5, 19);
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final int hashCode() {
        try {
            V2.g gVar = (V2.g) this.f8705a;
            Parcel f6 = gVar.f(gVar.K(), 20);
            int readInt = f6.readInt();
            f6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
