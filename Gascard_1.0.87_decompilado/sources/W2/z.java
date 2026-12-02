package W2;

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final M2.l f4922a;

    public z(M2.l lVar) {
        this.f4922a = lVar;
    }

    public final boolean equals(Object obj) {
        boolean z3 = false;
        if (!(obj instanceof z)) {
            return false;
        }
        try {
            M2.l lVar = this.f4922a;
            M2.l lVar2 = ((z) obj).f4922a;
            M2.j jVar = (M2.j) lVar;
            Parcel o6 = jVar.o();
            M2.o.d(o6, lVar2);
            Parcel n6 = jVar.n(o6, 8);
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
            M2.j jVar = (M2.j) this.f4922a;
            Parcel n6 = jVar.n(jVar.o(), 9);
            int readInt = n6.readInt();
            n6.recycle();
            return readInt;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
