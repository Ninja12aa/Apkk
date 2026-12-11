package e3;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final V2.o f8625a;

    public C(V2.o oVar) {
        this.f8625a = oVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C)) {
            return false;
        }
        try {
            V2.o oVar = this.f8625a;
            V2.o oVar2 = ((C) obj).f8625a;
            V2.m mVar = (V2.m) oVar;
            Parcel K5 = mVar.K();
            V2.r.d(K5, oVar2);
            Parcel f6 = mVar.f(K5, 8);
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public final int hashCode() {
        try {
            V2.m mVar = (V2.m) this.f8625a;
            Parcel f6 = mVar.f(mVar.K(), 9);
            int readInt = f6.readInt();
            f6.recycle();
            return readInt;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }
}
