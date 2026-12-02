package Z1;

import B.AbstractC0025m0;
import C3.d;
import O2.F6;
import Q3.c;
import a2.AbstractC0660a;
import a2.C0661b;
import a2.C0662c;
import a2.C0663d;
import a2.C0664e;
import a2.C0665f;
import a2.C0666g;
import a2.C0667h;
import a2.C0668i;
import a2.C0669j;
import a2.k;
import a2.l;
import a2.n;
import a2.o;
import a2.q;
import a2.r;
import a2.s;
import a2.t;
import a2.u;
import a2.v;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import b2.h;
import c2.InterfaceC0775f;
import io.sentry.SentryEvent;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import k2.InterfaceC1369a;
import u.f0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements InterfaceC0775f {

    /* renamed from: a, reason: collision with root package name */
    public final c f5326a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f5327b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f5328c;

    /* renamed from: d, reason: collision with root package name */
    public final URL f5329d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC1369a f5330e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1369a f5331f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5332g;

    public b(Context context, InterfaceC1369a interfaceC1369a, InterfaceC1369a interfaceC1369a2) {
        d dVar = new d();
        C0662c c0662c = C0662c.f5404a;
        dVar.b(o.class, c0662c);
        dVar.b(C0668i.class, c0662c);
        C0665f c0665f = C0665f.f5417a;
        dVar.b(s.class, c0665f);
        dVar.b(l.class, c0665f);
        C0663d c0663d = C0663d.f5406a;
        dVar.b(q.class, c0663d);
        dVar.b(C0669j.class, c0663d);
        C0661b c0661b = C0661b.f5392a;
        dVar.b(AbstractC0660a.class, c0661b);
        dVar.b(C0667h.class, c0661b);
        C0664e c0664e = C0664e.f5409a;
        dVar.b(r.class, c0664e);
        dVar.b(k.class, c0664e);
        C0666g c0666g = C0666g.f5425a;
        dVar.b(v.class, c0666g);
        dVar.b(n.class, c0666g);
        dVar.f708Q = true;
        this.f5326a = new c(5, dVar);
        this.f5328c = context;
        this.f5327b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f5329d = b(a.f5320c);
        this.f5330e = interfaceC1369a2;
        this.f5331f = interfaceC1369a;
        this.f5332g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e5) {
            throw new IllegalArgumentException(AbstractC0025m0.C("Invalid url: ", str), e5);
        }
    }

    public final h a(h hVar) {
        int type;
        int subtype;
        NetworkInfo activeNetworkInfo = this.f5327b.getActiveNetworkInfo();
        f0 c6 = hVar.c();
        int i6 = Build.VERSION.SDK_INT;
        HashMap hashMap = (HashMap) c6.f13244Y;
        if (hashMap != null) {
            hashMap.put("sdk-version", String.valueOf(i6));
            c6.a("model", Build.MODEL);
            c6.a("hardware", Build.HARDWARE);
            c6.a("device", Build.DEVICE);
            c6.a("product", Build.PRODUCT);
            c6.a("os-uild", Build.ID);
            c6.a("manufacturer", Build.MANUFACTURER);
            c6.a(SentryEvent.JsonKeys.FINGERPRINT, Build.FINGERPRINT);
            Calendar.getInstance();
            long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
            HashMap hashMap2 = (HashMap) c6.f13244Y;
            if (hashMap2 != null) {
                hashMap2.put("tz-offset", String.valueOf(offset));
                if (activeNetworkInfo == null) {
                    type = u.NONE.b();
                } else {
                    type = activeNetworkInfo.getType();
                }
                HashMap hashMap3 = (HashMap) c6.f13244Y;
                if (hashMap3 != null) {
                    hashMap3.put("net-type", String.valueOf(type));
                    int i7 = -1;
                    if (activeNetworkInfo == null) {
                        subtype = t.UNKNOWN_MOBILE_SUBTYPE.b();
                    } else {
                        subtype = activeNetworkInfo.getSubtype();
                        if (subtype == -1) {
                            subtype = t.COMBINED.b();
                        } else if (t.a(subtype) == null) {
                            subtype = 0;
                        }
                    }
                    HashMap hashMap4 = (HashMap) c6.f13244Y;
                    if (hashMap4 != null) {
                        hashMap4.put("mobile-subtype", String.valueOf(subtype));
                        c6.a("country", Locale.getDefault().getCountry());
                        c6.a("locale", Locale.getDefault().getLanguage());
                        Context context = this.f5328c;
                        c6.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
                        try {
                            i7 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                        } catch (PackageManager.NameNotFoundException e5) {
                            F6.b("CctTransportBackend", "Unable to find version code for package", e5);
                        }
                        c6.a("application_build", Integer.toString(i7));
                        return c6.d();
                    }
                    throw new IllegalStateException("Property \"autoMetadata\" has not been set");
                }
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }
}
