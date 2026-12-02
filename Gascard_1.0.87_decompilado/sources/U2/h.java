package U2;

import M2.o;
import M2.r;
import O2.I5;
import O2.Q5;
import R4.s;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f4426a = false;

    /* renamed from: b, reason: collision with root package name */
    public static g f4427b = g.LEGACY;

    public static synchronized int a(Context context, g gVar, s sVar) {
        synchronized (h.class) {
            v.h("Context is null", context);
            Log.d("h", "preferredRenderer: ".concat(String.valueOf(gVar)));
            if (f4426a) {
                if (sVar != null) {
                    sVar.e(f4427b);
                }
            } else {
                try {
                    V2.f a6 = V2.e.a(context, gVar);
                    try {
                        V2.a s6 = a6.s();
                        v.g(s6);
                        I5.f2425a = s6;
                        r u6 = a6.u();
                        if (Q5.f2572a == null) {
                            v.h("delegate must not be null", u6);
                            Q5.f2572a = u6;
                        }
                        int i6 = 1;
                        f4426a = true;
                        if (gVar != null) {
                            int ordinal = gVar.ordinal();
                            if (ordinal != 0) {
                                if (ordinal == 1) {
                                    i6 = 2;
                                } else {
                                    throw new RuntimeException(null, null);
                                }
                            }
                        } else {
                            i6 = 0;
                        }
                        try {
                            Parcel n6 = a6.n(a6.o(), 9);
                            int readInt = n6.readInt();
                            n6.recycle();
                            if (readInt == 2) {
                                f4427b = g.LATEST;
                            }
                            F2.b bVar = new F2.b(context);
                            Parcel o6 = a6.o();
                            o.d(o6, bVar);
                            o6.writeInt(i6);
                            a6.r(o6, 10);
                        } catch (RemoteException e5) {
                            Log.e("h", "Failed to retrieve renderer type or log initialization.", e5);
                        }
                        Log.d("h", "loadedRenderer: ".concat(String.valueOf(f4427b)));
                        if (sVar != null) {
                            sVar.e(f4427b);
                        }
                    } catch (RemoteException e6) {
                        throw new RuntimeException(e6);
                    }
                } catch (s2.g e7) {
                    return e7.f12780H;
                }
            }
        }
        return 0;
    }
}
