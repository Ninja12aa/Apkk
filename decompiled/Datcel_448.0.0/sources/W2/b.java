package W2;

import X2.c;
import X2.e;
import X2.f;
import X2.h;
import X2.i;
import X2.j;
import X2.k;
import X2.l;
import X2.n;
import X2.o;
import X2.q;
import X2.r;
import X2.s;
import X2.t;
import X2.u;
import X2.v;
import Z2.g;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import h3.InterfaceC0781a;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v0.C1360c;
import w0.AbstractC1404c;
import w5.d;

/* loaded from: classes.dex */
public final class b implements g {

    /* renamed from: a, reason: collision with root package name */
    public final C1360c f7261a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f7262b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f7263c;

    /* renamed from: d, reason: collision with root package name */
    public final URL f7264d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0781a f7265e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC0781a f7266f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7267g;

    public b(Context context, InterfaceC0781a interfaceC0781a, InterfaceC0781a interfaceC0781a2) {
        d dVar = new d();
        c cVar = c.f7351a;
        dVar.a(o.class, cVar);
        dVar.a(i.class, cVar);
        f fVar = f.f7364a;
        dVar.a(s.class, fVar);
        dVar.a(l.class, fVar);
        X2.d dVar2 = X2.d.f7353a;
        dVar.a(q.class, dVar2);
        dVar.a(j.class, dVar2);
        X2.b bVar = X2.b.f7340a;
        dVar.a(X2.a.class, bVar);
        dVar.a(h.class, bVar);
        e eVar = e.f7356a;
        dVar.a(r.class, eVar);
        dVar.a(k.class, eVar);
        X2.g gVar = X2.g.f7372a;
        dVar.a(v.class, gVar);
        dVar.a(n.class, gVar);
        dVar.f17320d = true;
        this.f7261a = new C1360c(dVar);
        this.f7263c = context;
        this.f7262b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f7264d = b(a.f7255c);
        this.f7265e = interfaceC0781a2;
        this.f7266f = interfaceC0781a;
        this.f7267g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e9) {
            throw new IllegalArgumentException(U4.e.h("Invalid url: ", str), e9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (((X2.t) X2.t.f7406a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Y2.h a(Y2.h hVar) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.f7262b.getActiveNetworkInfo();
        com.google.crypto.tink.internal.r c3 = hVar.c();
        int i9 = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c3.f10780e;
        if (hashMap2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap2.put("sdk-version", String.valueOf(i9));
        c3.a("model", Build.MODEL);
        c3.a("hardware", Build.HARDWARE);
        c3.a("device", Build.DEVICE);
        c3.a("product", Build.PRODUCT);
        c3.a("os-uild", Build.ID);
        c3.a("manufacturer", Build.MANUFACTURER);
        c3.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / PipesIterator.DEFAULT_QUEUE_SIZE;
        HashMap hashMap3 = (HashMap) c3.f10780e;
        if (hashMap3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i10 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = u.f7408a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c3.f10780e;
        if (hashMap4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = t.f7406a;
                subtype = 100;
            }
            hashMap = (HashMap) c3.f10780e;
            if (hashMap != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            hashMap.put("mobile-subtype", String.valueOf(subtype));
            c3.a("country", Locale.getDefault().getCountry());
            c3.a("locale", Locale.getDefault().getLanguage());
            Context context = this.f7263c;
            c3.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i10 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e9) {
                AbstractC1404c.h(e9, "CctTransportBackend", "Unable to find version code for package");
            }
            c3.a("application_build", Integer.toString(i10));
            return c3.d();
        }
        SparseArray sparseArray3 = t.f7406a;
        subtype = 0;
        hashMap = (HashMap) c3.f10780e;
        if (hashMap != null) {
        }
    }
}
