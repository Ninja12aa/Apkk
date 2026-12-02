package W2;

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: W2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0646e {

    /* renamed from: a, reason: collision with root package name */
    public final M2.u f4834a;

    public C0646e(M2.u uVar) {
        v2.v.g(uVar);
        this.f4834a = uVar;
    }

    public final String a() {
        try {
            M2.s sVar = (M2.s) this.f4834a;
            Parcel n6 = sVar.n(sVar.o(), 2);
            String readString = n6.readString();
            n6.recycle();
            return readString;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public final boolean equals(Object obj) {
        boolean z3 = false;
        if (!(obj instanceof C0646e)) {
            return false;
        }
        try {
            M2.u uVar = this.f4834a;
            M2.u uVar2 = ((C0646e) obj).f4834a;
            M2.s sVar = (M2.s) uVar;
            Parcel o6 = sVar.o();
            M2.o.d(o6, uVar2);
            Parcel n6 = sVar.n(o6, 17);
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
            M2.s sVar = (M2.s) this.f4834a;
            Parcel n6 = sVar.n(sVar.o(), 18);
            int readInt = n6.readInt();
            n6.recycle();
            return readInt;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
