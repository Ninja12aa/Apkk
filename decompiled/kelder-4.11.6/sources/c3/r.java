package c3;

import F2.C;
import X2.AbstractC0263i4;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import d3.C1274a;
import e3.x;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f6542a = false;

    /* renamed from: b, reason: collision with root package name */
    public static q f6543b = q.f6539S;

    /* renamed from: c, reason: collision with root package name */
    public static C1274a f6544c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f6545d = 0;

    public static synchronized int a(Context context, q qVar, t tVar) {
        synchronized (r.class) {
            C.i(context, "Context is null");
            Log.d("r", "preferredRenderer: ".concat(String.valueOf(qVar)));
            if (!f6542a) {
                try {
                    d3.f a3 = d3.e.a(context, qVar);
                    try {
                        C1274a O5 = a3.O();
                        C.h(O5);
                        f6544c = O5;
                        V2.u Q4 = a3.Q();
                        if (AbstractC0263i4.f3939a == null) {
                            C.i(Q4, "delegate must not be null");
                            AbstractC0263i4.f3939a = Q4;
                        }
                        int i5 = 1;
                        f6542a = true;
                        if (qVar != null) {
                            int ordinal = qVar.ordinal();
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    throw new RuntimeException(null, null);
                                }
                                i5 = 2;
                            }
                        } else {
                            i5 = 0;
                        }
                        try {
                            Parcel f6 = a3.f(a3.K(), 9);
                            int readInt = f6.readInt();
                            f6.recycle();
                            if (readInt == 2) {
                                f6543b = q.f6540T;
                            }
                            O2.b bVar = new O2.b(context);
                            Parcel K5 = a3.K();
                            V2.r.d(K5, bVar);
                            K5.writeInt(i5);
                            a3.M(K5, 10);
                        } catch (RemoteException e6) {
                            Log.e("r", "Failed to retrieve renderer type or log initialization.", e6);
                        }
                        Log.d("r", "loadedRenderer: ".concat(String.valueOf(f6543b)));
                        if (tVar != null) {
                            tVar.onMapsSdkInitialized(f6543b);
                        }
                    } catch (RemoteException e7) {
                        throw new x(e7);
                    }
                } catch (C2.h e8) {
                    return e8.f823S;
                }
            } else if (tVar != null) {
                tVar.onMapsSdkInitialized(f6543b);
            }
        }
        return 0;
    }

    public static C1274a b() {
        C1274a c1274a = f6544c;
        C.i(c1274a, "CameraUpdateFactory is not initialized");
        return c1274a;
    }
}
