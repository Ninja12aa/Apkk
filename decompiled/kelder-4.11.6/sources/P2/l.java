package P2;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class l extends R2.a {
    public final O2.a O(O2.b bVar, String str, int i5, O2.b bVar2) {
        Parcel K5 = K();
        T2.h.b(K5, bVar);
        K5.writeString(str);
        K5.writeInt(i5);
        T2.h.b(K5, bVar2);
        Parcel e6 = e(K5, 2);
        O2.a M5 = O2.b.M(e6.readStrongBinder());
        e6.recycle();
        return M5;
    }

    public final O2.a P(O2.b bVar, String str, int i5, O2.b bVar2) {
        Parcel K5 = K();
        T2.h.b(K5, bVar);
        K5.writeString(str);
        K5.writeInt(i5);
        T2.h.b(K5, bVar2);
        Parcel e6 = e(K5, 3);
        O2.a M5 = O2.b.M(e6.readStrongBinder());
        e6.recycle();
        return M5;
    }
}
