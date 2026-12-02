package O2;

import W2.C0643b;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Q5 {

    /* renamed from: a, reason: collision with root package name */
    public static M2.r f2572a;

    public static C0643b a(String str) {
        v2.v.h("assetName must not be null", str);
        try {
            M2.r rVar = f2572a;
            v2.v.h("IBitmapDescriptorFactory is not initialized", rVar);
            M2.p pVar = (M2.p) rVar;
            Parcel o6 = pVar.o();
            o6.writeString(str);
            Parcel n6 = pVar.n(o6, 2);
            F2.a r6 = F2.b.r(n6.readStrongBinder());
            n6.recycle();
            return new C0643b(r6);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static C0643b b(Bitmap bitmap) {
        v2.v.h("image must not be null", bitmap);
        try {
            M2.r rVar = f2572a;
            v2.v.h("IBitmapDescriptorFactory is not initialized", rVar);
            M2.p pVar = (M2.p) rVar;
            Parcel o6 = pVar.o();
            M2.o.c(o6, bitmap);
            Parcel n6 = pVar.n(o6, 6);
            F2.a r6 = F2.b.r(n6.readStrongBinder());
            n6.recycle();
            return new C0643b(r6);
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }
}
