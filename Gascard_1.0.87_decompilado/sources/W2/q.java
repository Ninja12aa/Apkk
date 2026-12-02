package W2;

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final M2.f f4886a;

    public q(M2.f fVar) {
        v2.v.g(fVar);
        this.f4886a = fVar;
    }

    public final String a() {
        try {
            M2.d dVar = (M2.d) this.f4886a;
            Parcel n6 = dVar.n(dVar.o(), 2);
            String readString = n6.readString();
            n6.recycle();
            return readString;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean equals(Object obj) {
        boolean z3 = false;
        if (!(obj instanceof q)) {
            return false;
        }
        try {
            M2.f fVar = this.f4886a;
            M2.f fVar2 = ((q) obj).f4886a;
            M2.d dVar = (M2.d) fVar;
            Parcel o6 = dVar.o();
            M2.o.d(o6, fVar2);
            Parcel n6 = dVar.n(o6, 19);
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
            M2.d dVar = (M2.d) this.f4886a;
            Parcel n6 = dVar.n(dVar.o(), 20);
            int readInt = n6.readInt();
            n6.recycle();
            return readInt;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
