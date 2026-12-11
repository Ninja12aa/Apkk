package e3;

import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: e3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1311f {

    /* renamed from: a, reason: collision with root package name */
    public final V2.x f8645a;

    public C1311f(V2.x xVar) {
        F2.C.h(xVar);
        this.f8645a = xVar;
    }

    public final String a() {
        try {
            V2.v vVar = (V2.v) this.f8645a;
            Parcel f6 = vVar.f(vVar.K(), 2);
            String readString = f6.readString();
            f6.recycle();
            return readString;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1311f)) {
            return false;
        }
        try {
            V2.x xVar = this.f8645a;
            V2.x xVar2 = ((C1311f) obj).f8645a;
            V2.v vVar = (V2.v) xVar;
            Parcel K5 = vVar.K();
            V2.r.d(K5, xVar2);
            Parcel f6 = vVar.f(K5, 17);
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final int hashCode() {
        try {
            V2.v vVar = (V2.v) this.f8645a;
            Parcel f6 = vVar.f(vVar.K(), 18);
            int readInt = f6.readInt();
            f6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
