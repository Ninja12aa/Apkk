package W2;

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final M2.i f4898a;

    public s(M2.i iVar) {
        v2.v.g(iVar);
        this.f4898a = iVar;
    }

    public final String a() {
        try {
            M2.g gVar = (M2.g) this.f4898a;
            Parcel n6 = gVar.n(gVar.o(), 2);
            String readString = n6.readString();
            n6.recycle();
            return readString;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean equals(Object obj) {
        boolean z3 = false;
        if (!(obj instanceof s)) {
            return false;
        }
        try {
            M2.i iVar = this.f4898a;
            M2.i iVar2 = ((s) obj).f4898a;
            M2.g gVar = (M2.g) iVar;
            Parcel o6 = gVar.o();
            M2.o.d(o6, iVar2);
            Parcel n6 = gVar.n(o6, 15);
            if (n6.readInt() != 0) {
                z3 = true;
            }
            n6.recycle();
            return z3;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final int hashCode() {
        try {
            M2.g gVar = (M2.g) this.f4898a;
            Parcel n6 = gVar.n(gVar.o(), 16);
            int readInt = n6.readInt();
            n6.recycle();
            return readInt;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
