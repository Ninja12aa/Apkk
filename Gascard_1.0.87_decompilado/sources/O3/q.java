package O3;

import O2.AbstractBinderC0194e;
import O2.AbstractC0383x;
import O2.C0164b;
import O2.C0174c;
import O2.C0184d;
import O2.C0214g;
import O2.C8;
import O2.D7;
import O2.EnumC0251j6;
import O2.InterfaceC0204f;
import O2.Y0;
import P2.AbstractC0462g;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.Image;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import io.sentry.C1174q;
import java.util.ArrayList;
import k4.C1373a;
import q4.C1623b;
import u4.AbstractC1814a;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements u4.g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3249a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3250b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3251c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3252d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3253e;

    /* JADX WARN: Type inference failed for: r0v0, types: [O2.b, java.lang.Object] */
    public q(Context context, C1623b c1623b, C8 c8) {
        ?? obj = new Object();
        this.f3251c = obj;
        this.f3250b = context;
        obj.f2756H = c1623b.f12478a;
        this.f3252d = c8;
    }

    @Override // u4.g
    public ArrayList a(C1853a c1853a) {
        D7[] d7Arr;
        if (((C0174c) this.f3253e) == null) {
            c();
        }
        C0174c c0174c = (C0174c) this.f3253e;
        if (c0174c != null) {
            C0214g c0214g = new C0214g(c1853a.f13839c, c1853a.f13840d, 0, AbstractC0462g.a(c1853a.f13841e), 0L);
            try {
                int i6 = c1853a.f13842f;
                if (i6 != -1) {
                    if (i6 != 17) {
                        if (i6 != 35) {
                            if (i6 == 842094169) {
                                d7Arr = c0174c.s(new F2.b(E2.a.b(c1853a)), c0214g);
                            } else {
                                throw new C1373a("Unsupported image format: " + c1853a.f13842f, 3);
                            }
                        } else {
                            Image.Plane[] b6 = c1853a.b();
                            v2.v.g(b6);
                            c0214g.f2920H = b6[0].getRowStride();
                            d7Arr = c0174c.s(new F2.b(b6[0].getBuffer()), c0214g);
                        }
                    } else {
                        d7Arr = c0174c.s(new F2.b(null), c0214g);
                    }
                } else {
                    F2.b bVar = new F2.b(c1853a.f13837a);
                    Parcel o6 = c0174c.o();
                    int i7 = AbstractC0383x.f3125a;
                    o6.writeStrongBinder(bVar);
                    o6.writeInt(1);
                    c0214g.writeToParcel(o6, 0);
                    Parcel p6 = c0174c.p(o6, 2);
                    D7[] d7Arr2 = (D7[]) p6.createTypedArray(D7.CREATOR);
                    p6.recycle();
                    d7Arr = d7Arr2;
                }
                ArrayList arrayList = new ArrayList();
                for (D7 d7 : d7Arr) {
                    arrayList.add(new s4.g(new C1174q(d7)));
                }
                return arrayList;
            } catch (RemoteException e5) {
                throw new C1373a("Failed to detect with legacy barcode detector", e5);
            }
        }
        throw new C1373a("Error initializing the legacy barcode scanner.", 14);
    }

    @Override // u4.g
    public void b() {
        C0174c c0174c = (C0174c) this.f3253e;
        if (c0174c != null) {
            try {
                c0174c.r(c0174c.o(), 3);
            } catch (RemoteException e5) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e5);
            }
            this.f3253e = null;
        }
    }

    @Override // u4.g
    public boolean c() {
        IInterface aVar;
        C8 c8 = (C8) this.f3252d;
        Context context = (Context) this.f3250b;
        if (((C0174c) this.f3253e) == null) {
            try {
                IBinder b6 = G2.f.c(context, G2.f.f1093b, "com.google.android.gms.vision.dynamite").b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                int i6 = AbstractBinderC0194e.f2792f;
                if (b6 == null) {
                    aVar = null;
                } else {
                    IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface instanceof InterfaceC0204f) {
                        aVar = (InterfaceC0204f) queryLocalInterface;
                    } else {
                        aVar = new H2.a(b6, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", 5);
                    }
                }
                C0174c s6 = ((C0184d) aVar).s(new F2.b(context), (C0164b) this.f3251c);
                this.f3253e = s6;
                if (s6 == null && !this.f3249a) {
                    Log.d("LegacyBarcodeScanner", "Request optional module download.");
                    s2.d[] dVarArr = o4.h.f12206a;
                    N2.b bVar = N2.d.f2212L;
                    Object[] objArr = {"barcode"};
                    Y0.a(1, objArr);
                    o4.h.a(context, new N2.g(1, objArr));
                    this.f3249a = true;
                    AbstractC1814a.b(c8, EnumC0251j6.OPTIONAL_MODULE_NOT_AVAILABLE);
                    throw new C1373a("Waiting for the barcode module to be downloaded. Please wait.", 14);
                }
                AbstractC1814a.b(c8, EnumC0251j6.NO_ERROR);
                return false;
            } catch (G2.b e5) {
                throw new C1373a("Failed to load deprecated vision dynamite module.", e5);
            } catch (RemoteException e6) {
                throw new C1373a("Failed to create legacy barcode detector.", e6);
            }
        }
        return false;
    }

    public synchronized void d() {
        try {
            if (this.f3249a) {
                return;
            }
            Boolean f2 = f();
            this.f3252d = f2;
            if (f2 == null) {
                p pVar = new p(this);
                this.f3251c = pVar;
                ((w3.k) ((E3.c) this.f3250b)).b(pVar);
            }
            this.f3249a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean e() {
        boolean z3;
        boolean z4;
        try {
            d();
            Boolean bool = (Boolean) this.f3252d;
            if (bool != null) {
                z4 = bool.booleanValue();
            } else {
                t3.f fVar = ((FirebaseMessaging) this.f3253e).f7089a;
                fVar.a();
                M3.a aVar = (M3.a) fVar.f13057g.get();
                synchronized (aVar) {
                    z3 = aVar.f2117d;
                }
                z4 = z3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z4;
    }

    public Boolean f() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        t3.f fVar = ((FirebaseMessaging) this.f3253e).f7089a;
        fVar.a();
        Context context = fVar.f13051a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public q(String str, String str2, String str3, String str4, boolean z3) {
        this.f3250b = str == null ? "libapp.so" : str;
        this.f3251c = str2 == null ? "flutter_assets" : str2;
        this.f3253e = str4;
        this.f3252d = str3 == null ? "" : str3;
        this.f3249a = z3;
    }

    public q(FirebaseMessaging firebaseMessaging, E3.c cVar) {
        this.f3253e = firebaseMessaging;
        this.f3250b = cVar;
    }
}
