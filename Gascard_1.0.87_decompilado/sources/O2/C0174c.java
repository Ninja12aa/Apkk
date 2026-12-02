package O2;

import android.os.Parcel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0174c extends H2.a {
    public final D7[] s(F2.b bVar, C0214g c0214g) {
        Parcel o6 = o();
        int i6 = AbstractC0383x.f3125a;
        o6.writeStrongBinder(bVar);
        o6.writeInt(1);
        c0214g.writeToParcel(o6, 0);
        Parcel p6 = p(o6, 1);
        D7[] d7Arr = (D7[]) p6.createTypedArray(D7.CREATOR);
        p6.recycle();
        return d7Arr;
    }
}
