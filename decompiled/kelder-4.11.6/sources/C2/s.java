package C2;

import F2.A;
import F2.B;
import F2.C;
import F2.z;
import X2.AbstractC0359z;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final n f848a;

    /* renamed from: b, reason: collision with root package name */
    public static final n f849b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile B f850c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f851d;

    /* renamed from: e, reason: collision with root package name */
    public static Context f852e;

    static {
        new n(o.N("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), 0);
        new n(o.N("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), 1);
        new n(o.N("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), 2);
        new n(o.N("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), 3);
        f848a = new n(o.N("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), 4);
        f849b = new n(o.N("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 5);
        f851d = new Object();
    }

    public static void a() {
        B zVar;
        if (f850c != null) {
            return;
        }
        C.h(f852e);
        synchronized (f851d) {
            try {
                if (f850c == null) {
                    IBinder b2 = P2.f.c(f852e, P2.f.f2861e, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                    int i5 = A.f1490d;
                    if (b2 == null) {
                        zVar = null;
                    } else {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                        zVar = queryLocalInterface instanceof B ? (B) queryLocalInterface : new z(b2, "com.google.android.gms.common.internal.IGoogleCertificatesApi", 1);
                    }
                    f850c = zVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static v b(String str, p pVar, boolean z2, boolean z6) {
        try {
            a();
            C.h(f852e);
            try {
                B b2 = f850c;
                O2.b bVar = new O2.b(f852e.getPackageManager());
                z zVar = (z) b2;
                Parcel K5 = zVar.K();
                int i5 = T2.h.f3091a;
                boolean z7 = true;
                K5.writeInt(1);
                int l6 = AbstractC0359z.l(K5, 20293);
                AbstractC0359z.h(K5, 1, str);
                AbstractC0359z.e(K5, 2, pVar);
                AbstractC0359z.k(K5, 3, 4);
                K5.writeInt(z2 ? 1 : 0);
                AbstractC0359z.k(K5, 4, 4);
                K5.writeInt(z6 ? 1 : 0);
                AbstractC0359z.m(K5, l6);
                T2.h.b(K5, bVar);
                Parcel e6 = zVar.e(K5, 5);
                if (e6.readInt() == 0) {
                    z7 = false;
                }
                e6.recycle();
                return z7 ? v.f859d : new u(new q(z2, str, pVar));
            } catch (RemoteException e7) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e7);
                return v.c("module call", e7);
            }
        } catch (P2.b e8) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e8);
            return v.c("module init: ".concat(String.valueOf(e8.getMessage())), e8);
        }
    }
}
