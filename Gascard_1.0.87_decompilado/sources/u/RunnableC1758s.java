package u;

import B.C0031t;
import O2.K7;
import P2.AbstractC0486k;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.media.ImageWriter;
import android.os.Bundle;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.widget.EditText;
import io.sentry.C1162k;
import io.sentry.C1174q;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import n4.C1488c;
import o4.C1501b;
import t1.C1696b;
import t5.AbstractC1729h;
import t5.AbstractC1730i;
import u1.AbstractC1773h;
import u1.AbstractC1774i;
import u1.C1767b;
import u1.C1770e;
import u1.C1776k;
import u1.C1777l;
import u1.C1788w;
import u1.EnumC1775j;
import u1.EnumC1780o;
import v.C1821a;
import x3.ThreadFactoryC1888a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1758s implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13375H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f13376L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f13377M;

    public /* synthetic */ RunnableC1758s(Object obj, int i6, Object obj2) {
        this.f13375H = i6;
        this.f13376L = obj;
        this.f13377M = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable, B.w, java.lang.Exception] */
    @Override // java.lang.Runnable
    public final void run() {
        C1777l c1777l;
        String str = null;
        int i6 = 0;
        switch (this.f13375H) {
            case 0:
                Surface surface = (Surface) this.f13376L;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f13377M;
                surface.release();
                surfaceTexture.release();
                return;
            case 1:
                B.n0 n0Var = (B.n0) this.f13376L;
                a0.i iVar = (a0.i) this.f13377M;
                try {
                    String[] c6 = ((v.p) n0Var.f277f).c();
                    G5.i.e("getCameraIdList(...)", c6);
                    ArrayList arrayList = new ArrayList(c6.length);
                    int length = c6.length;
                    while (i6 < length) {
                        String str2 = c6[i6];
                        G5.i.c(str2);
                        arrayList.add(new C0031t(AbstractC1730i.e(str2), null));
                        i6++;
                    }
                    Log.d("Camera2PresenceSrc", "[FetchData] Refreshed camera list: " + AbstractC1729h.q(arrayList, null, null, null, null, 63));
                    n0Var.l(arrayList, null);
                    iVar.a(arrayList);
                    return;
                } catch (C1821a e5) {
                    Log.e("Camera2PresenceSrc", "[FetchData] Failed to get camera list for refresh.", e5);
                    ?? exc = new Exception(e5);
                    n0Var.l(null, exc);
                    iVar.b(exc);
                    return;
                }
            case 2:
                B.w0 w0Var = (B.w0) this.f13376L;
                io.sentry.util.q qVar = (io.sentry.util.q) this.f13377M;
                w0Var.f();
                ((AtomicBoolean) qVar.f10418M).set(false);
                ImageWriter imageWriter = (ImageWriter) qVar.f10417L;
                if (imageWriter != null) {
                    imageWriter.close();
                    return;
                }
                return;
            case 3:
                C1767b c1767b = (C1767b) this.f13376L;
                C1770e c1770e = (C1770e) this.f13377M;
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        G5.i.f("$accessTokenAppId", c1767b);
                        C1488c c1488c = AbstractC1773h.f13450a;
                        synchronized (c1488c) {
                            C1788w d6 = c1488c.d(c1767b);
                            if (d6 != null) {
                                d6.a(c1770e);
                            }
                        }
                        String str3 = C1776k.f13454c;
                        if (C1501b.l() != EnumC1775j.EXPLICIT_ONLY && AbstractC1773h.f13450a.c() > 100) {
                            AbstractC1773h.d(EnumC1780o.EVENT_THRESHOLD);
                            return;
                        } else {
                            if (AbstractC1773h.f13452c == null) {
                                AbstractC1773h.f13452c = AbstractC1773h.f13451b.schedule(AbstractC1773h.f13453d, 15L, TimeUnit.SECONDS);
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, AbstractC1773h.class);
                        return;
                    }
                }
                return;
            case 4:
                C1767b c1767b2 = (C1767b) this.f13376L;
                C1788w c1788w = (C1788w) this.f13377M;
                if (!R1.a.b(AbstractC1773h.class)) {
                    try {
                        AbstractC1774i.b(c1767b2, c1788w);
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, AbstractC1773h.class);
                        return;
                    }
                }
                return;
            case 5:
                Context context = (Context) this.f13376L;
                C1776k c1776k = (C1776k) this.f13377M;
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i7 = 0;
                for (int i8 = 0; i8 < 11; i8++) {
                    String str4 = strArr[i8];
                    String str5 = strArr2[i8];
                    try {
                        Class.forName(str4);
                        bundle.putInt(str5, 1);
                        i7 |= 1 << i8;
                    } catch (ClassNotFoundException unused) {
                    }
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                if (sharedPreferences.getInt("kitsBitmask", 0) != i7) {
                    sharedPreferences.edit().putInt("kitsBitmask", i7).apply();
                    c1776k.g("fb_sdk_initialize", bundle);
                    return;
                }
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                View view = (View) this.f13376L;
                v1.d dVar = (v1.d) this.f13377M;
                if (!R1.a.b(v1.d.class)) {
                    try {
                        if (view instanceof EditText) {
                            dVar.b(view);
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        R1.a.a(th3, v1.d.class);
                        return;
                    }
                }
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Integer num = (Integer) this.f13376L;
                List list = (List) this.f13377M;
                if (!AbstractC1729h.l(w1.q.f13939a, num) && AbstractC1729h.l(w1.q.f13940b, num)) {
                    if (w1.q.f13943e >= 5) {
                        w1.q.b().clear();
                        w1.q.f13943e = 0;
                        return;
                    } else {
                        w1.q.b().addAll(0, list);
                        w1.q.f13943e++;
                        return;
                    }
                }
                return;
            case 8:
                w3.p pVar = (w3.p) this.f13376L;
                H3.a aVar = (H3.a) this.f13377M;
                if (pVar.f13979b == w3.p.f13977d) {
                    synchronized (pVar) {
                        c1777l = pVar.f13978a;
                        pVar.f13978a = null;
                        pVar.f13979b = aVar;
                    }
                    c1777l.getClass();
                    return;
                }
                throw new IllegalStateException("provide() can be called only once.");
            case 9:
                w3.n nVar = (w3.n) this.f13376L;
                H3.a aVar2 = (H3.a) this.f13377M;
                synchronized (nVar) {
                    try {
                        if (nVar.f13975b == null) {
                            nVar.f13974a.add(aVar2);
                        } else {
                            nVar.f13975b.add(aVar2.get());
                        }
                    } finally {
                    }
                }
                return;
            case 10:
                String str6 = (String) this.f13376L;
                Bundle bundle2 = (Bundle) this.f13377M;
                if (!R1.a.b(x1.c.class)) {
                    try {
                        new C1776k(t1.s.a(), (String) null).d(str6, bundle2);
                        return;
                    } catch (Throwable th4) {
                        R1.a.a(th4, x1.c.class);
                        return;
                    }
                }
                return;
            case 11:
                x1.j jVar = (x1.j) this.f13376L;
                C1162k c1162k = (C1162k) this.f13377M;
                if (!R1.a.b(x1.j.class)) {
                    try {
                        try {
                            Timer timer = jVar.f14039c;
                            if (timer != null) {
                                timer.cancel();
                            }
                            jVar.f14040d = null;
                            Timer timer2 = new Timer();
                            timer2.scheduleAtFixedRate(c1162k, 0L, 1000L);
                            jVar.f14039c = timer2;
                            return;
                        } catch (Exception e6) {
                            Log.e(x1.j.f14036e, "Error scheduling indexing job", e6);
                            return;
                        }
                    } catch (Throwable th5) {
                        R1.a.a(th5, x1.j.class);
                        return;
                    }
                }
                return;
            case 12:
                String str7 = (String) this.f13376L;
                x1.j jVar2 = (x1.j) this.f13377M;
                if (!R1.a.b(x1.j.class)) {
                    try {
                        byte[] bytes = str7.getBytes(O5.a.f3301a);
                        G5.i.e("this as java.lang.String).getBytes(charset)", bytes);
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            G5.i.e("hash", messageDigest);
                            messageDigest.update(bytes);
                            byte[] digest = messageDigest.digest();
                            StringBuilder sb = new StringBuilder();
                            G5.i.e("digest", digest);
                            int length2 = digest.length;
                            while (i6 < length2) {
                                byte b6 = digest[i6];
                                sb.append(Integer.toHexString((b6 >> 4) & 15));
                                sb.append(Integer.toHexString(b6 & 15));
                                i6++;
                            }
                            str = sb.toString();
                            G5.i.e("builder.toString()", str);
                        } catch (NoSuchAlgorithmException unused2) {
                        }
                        Date date = C1696b.f12919e0;
                        C1696b b7 = K7.b();
                        if (str == null || !str.equals(jVar2.f14040d)) {
                            String str8 = x1.j.f14036e;
                            jVar2.b(AbstractC0486k.a(str7, b7, t1.s.b()), str);
                            return;
                        }
                        return;
                    } catch (Throwable th6) {
                        R1.a.a(th6, x1.j.class);
                        return;
                    }
                }
                return;
            case 13:
                ThreadFactoryC1888a threadFactoryC1888a = (ThreadFactoryC1888a) this.f13376L;
                Runnable runnable = (Runnable) this.f13377M;
                Process.setThreadPriority(threadFactoryC1888a.f14047c);
                StrictMode.ThreadPolicy threadPolicy = threadFactoryC1888a.f14048d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            default:
                Callable callable = (Callable) this.f13376L;
                x3.h hVar = (x3.h) ((C1174q) this.f13377M).f10241H;
                try {
                    hVar.j(callable.call());
                    return;
                } catch (Exception e7) {
                    hVar.k(e7);
                    return;
                }
        }
    }
}
