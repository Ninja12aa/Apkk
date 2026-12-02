package G2;

import android.os.Parcel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends H2.a {
    public final F2.a s(F2.b bVar, String str, int i6) {
        Parcel o6 = o();
        K2.h.b(o6, bVar);
        o6.writeString(str);
        o6.writeInt(i6);
        Parcel k6 = k(o6, 2);
        F2.a r6 = F2.b.r(k6.readStrongBinder());
        k6.recycle();
        return r6;
    }

    public final F2.a t(F2.b bVar, String str, int i6) {
        Parcel o6 = o();
        K2.h.b(o6, bVar);
        o6.writeString(str);
        o6.writeInt(i6);
        Parcel k6 = k(o6, 4);
        F2.a r6 = F2.b.r(k6.readStrongBinder());
        k6.recycle();
        return r6;
    }

    public final F2.a u(F2.b bVar, String str, boolean z3, long j) {
        Parcel o6 = o();
        K2.h.b(o6, bVar);
        o6.writeString(str);
        o6.writeInt(z3 ? 1 : 0);
        o6.writeLong(j);
        Parcel k6 = k(o6, 7);
        F2.a r6 = F2.b.r(k6.readStrongBinder());
        k6.recycle();
        return r6;
    }

    public final F2.a v(F2.b bVar, String str, int i6, F2.b bVar2) {
        Parcel o6 = o();
        K2.h.b(o6, bVar);
        o6.writeString(str);
        o6.writeInt(i6);
        K2.h.b(o6, bVar2);
        Parcel k6 = k(o6, 8);
        F2.a r6 = F2.b.r(k6.readStrongBinder());
        k6.recycle();
        return r6;
    }
}
