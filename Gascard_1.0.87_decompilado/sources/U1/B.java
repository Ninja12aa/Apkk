package U1;

import B.AbstractC0025m0;
import H.W;
import H.Y;
import M1.T;
import O2.AbstractC0161a6;
import O2.G5;
import O2.O0;
import O2.O7;
import android.hardware.camera2.CameraDevice;
import android.os.Bundle;
import c1.C0769a;
import d3.InterfaceFutureC0908a;
import io.sentry.AbstractC1179t;
import io.sentry.C1174q;
import io.sentry.C1177s;
import io.sentry.DataCategory;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.transport.RateLimiter;
import io.sentry.z1;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import m0.AbstractC1394c;
import t1.C1696b;
import t1.C1699e;
import u.f0;
import u.o0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class B implements M1.K, a0.k, K.a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Object f4297H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4298L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f4299M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f4300Q;

    public /* synthetic */ B(ILogger iLogger, String str, AbstractC1179t abstractC1179t, File file) {
        this.f4298L = iLogger;
        this.f4297H = str;
        this.f4299M = abstractC1179t;
        this.f4300Q = file;
    }

    public void a() {
        ILogger iLogger = (ILogger) this.f4298L;
        String str = (String) this.f4297H;
        final AbstractC1179t abstractC1179t = (AbstractC1179t) this.f4299M;
        File file = (File) this.f4300Q;
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        iLogger.r(sentryLevel, "Started processing cached files from %s", str);
        z1 z1Var = abstractC1179t.f10335d;
        ILogger iLogger2 = abstractC1179t.f10333b;
        try {
            iLogger2.r(sentryLevel, "Processing dir. %s", file.getAbsolutePath());
            File[] listFiles = file.listFiles(new FilenameFilter() { // from class: io.sentry.r
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str2) {
                    return AbstractC1179t.this.a(str2);
                }
            });
            if (listFiles == null) {
                iLogger2.r(SentryLevel.ERROR, "Cache dir %s is null or is not a directory.", file.getAbsolutePath());
            } else {
                iLogger2.r(sentryLevel, "Processing %d items from cache dir %s", Integer.valueOf(listFiles.length), file.getAbsolutePath());
                int length = listFiles.length;
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        break;
                    }
                    File file2 = listFiles[i7];
                    if (!file2.isFile()) {
                        iLogger2.r(SentryLevel.DEBUG, "File %s is not a File.", file2.getAbsolutePath());
                    } else {
                        String absolutePath = file2.getAbsolutePath();
                        if (z1Var.contains(absolutePath)) {
                            iLogger2.r(SentryLevel.DEBUG, "File '%s' has already been processed so it will not be processed again.", absolutePath);
                        } else {
                            RateLimiter rateLimiter = abstractC1179t.f10332a.getRateLimiter();
                            if (rateLimiter != null && rateLimiter.b(DataCategory.All)) {
                                iLogger2.r(SentryLevel.INFO, "DirectoryProcessor, rate limiting active.", new Object[i6]);
                                break;
                            } else {
                                iLogger2.r(SentryLevel.DEBUG, "Processing file: %s", absolutePath);
                                abstractC1179t.b(file2, io.sentry.util.a.f(new C1177s(abstractC1179t.f10334c, abstractC1179t.f10333b, absolutePath, z1Var)));
                                Thread.sleep(100L);
                            }
                        }
                    }
                    i7++;
                    i6 = 0;
                }
            }
        } catch (InterruptedException e5) {
            Thread.currentThread().interrupt();
            iLogger2.C(SentryLevel.INFO, e5, "Thread interrupted during processing '%s'", file.getAbsolutePath());
        } catch (Throwable th) {
            iLogger2.C(SentryLevel.ERROR, th, "Failed processing '%s'", file.getAbsolutePath());
        }
        iLogger.r(SentryLevel.DEBUG, "Finished processing cached files from %s", str);
    }

    @Override // K.a
    public InterfaceFutureC0908a apply(Object obj) {
        o0 o0Var = (o0) this.f4297H;
        CameraDevice cameraDevice = (CameraDevice) this.f4298L;
        w.s sVar = (w.s) this.f4299M;
        List list = (List) this.f4300Q;
        if (o0Var.f13360v.f2191a) {
            Iterator it = o0Var.f13341b.j().iterator();
            while (it.hasNext()) {
                ((o0) it.next()).i();
            }
        }
        o0Var.k("start openCaptureSession");
        synchronized (o0Var.f13340a) {
            try {
                if (o0Var.f13351m) {
                    return new K.k(1, new CancellationException("Opener is disabled"));
                }
                f0 f0Var = o0Var.f13341b;
                synchronized (f0Var.f13240L) {
                    ((LinkedHashSet) f0Var.f13243X).add(o0Var);
                }
                a0.m a6 = AbstractC0161a6.a(new B(o0Var, list, new C1174q(cameraDevice, o0Var.f13342c), sVar));
                o0Var.f13347h = a6;
                io.flutter.plugins.googlemaps.r rVar = new io.flutter.plugins.googlemaps.r(o0Var);
                a6.a(new K.h(a6, 0, rVar), O0.a());
                return K.i.d(o0Var.f13347h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // M1.K
    public void c(Bundle bundle) {
        String str;
        String str2 = (String) this.f4297H;
        z zVar = (z) this.f4299M;
        io.flutter.plugin.common.a aVar = ((C0769a) this.f4300Q).f6411a;
        String str3 = (String) this.f4298L;
        io.flutter.plugins.googlemaps.r rVar = zVar.f4423b;
        if (bundle != null) {
            String string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
            String string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            if (string != null) {
                t1.n nVar = new t1.n(AbstractC0025m0.m(string, ": ", string2));
                if (!R1.a.b(zVar)) {
                    try {
                        ScheduledExecutorService scheduledExecutorService = z.f4421d;
                        Bundle b6 = D.b(str2);
                        b6.putString("2_result", t.ERROR.a());
                        b6.putString("5_error_message", nVar.toString());
                        rVar.J("fb_mobile_login_status_complete", b6);
                    } catch (Throwable th) {
                        R1.a.a(th, zVar);
                    }
                }
                aVar.c("FAILED", nVar.getMessage(), null);
                return;
            }
            String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date n6 = T.n(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string4 = bundle.getString("signed request");
            String string5 = bundle.getString("graph_domain");
            Date n7 = T.n(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string4 != null && string4.length() != 0) {
                str = G5.d(string4);
            } else {
                str = null;
            }
            if (string3 != null && string3.length() != 0 && stringArrayList != null && !stringArrayList.isEmpty() && str != null && str.length() != 0) {
                C1696b c1696b = new C1696b(string3, str3, str, stringArrayList, null, null, null, n6, null, n7, string5);
                C1699e.f12940f.d().c(c1696b, true);
                O7.a();
                if (!R1.a.b(zVar)) {
                    try {
                        ScheduledExecutorService scheduledExecutorService2 = z.f4421d;
                        Bundle b7 = D.b(str2);
                        b7.putString("2_result", t.SUCCESS.a());
                        rVar.J("fb_mobile_login_status_complete", b7);
                    } catch (Throwable th2) {
                        R1.a.a(th2, zVar);
                    }
                }
                aVar.a(new P.n(c1696b));
                return;
            }
            zVar.a(str2);
            aVar.c("CANCELLED", "User has cancelled login with facebook", null);
            return;
        }
        zVar.a(str2);
        aVar.c("CANCELLED", "User has cancelled login with facebook", null);
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        boolean z3;
        String str;
        o0 o0Var = (o0) this.f4297H;
        List list = (List) this.f4298L;
        C1174q c1174q = (C1174q) this.f4299M;
        w.s sVar = (w.s) this.f4300Q;
        synchronized (o0Var.f13340a) {
            synchronized (o0Var.f13340a) {
                synchronized (o0Var.f13340a) {
                    try {
                        List list2 = o0Var.f13349k;
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                ((Y) it.next()).b();
                            }
                            o0Var.f13349k = null;
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (!list.isEmpty()) {
                    int i6 = 0;
                    do {
                        try {
                            ((Y) list.get(i6)).d();
                            i6++;
                        } catch (W e5) {
                            for (int i7 = i6 - 1; i7 >= 0; i7--) {
                                ((Y) list.get(i7)).b();
                            }
                            throw e5;
                        }
                    } while (i6 < list.size());
                }
                o0Var.f13349k = list;
            }
            if (o0Var.f13348i == null) {
                z3 = true;
            }
            AbstractC1394c.f("The openCaptureSessionCompleter can only set once!", z3);
            o0Var.f13348i = iVar;
            ((v.k) c1174q.f10241H).a(sVar);
            str = "openCaptureSession[session=" + o0Var + "]";
        }
        return str;
    }

    public /* synthetic */ B(String str, z zVar, C0769a c0769a, String str2) {
        this.f4297H = str;
        this.f4299M = zVar;
        this.f4300Q = c0769a;
        this.f4298L = str2;
    }

    public /* synthetic */ B(o0 o0Var, Object obj, Object obj2, Object obj3) {
        this.f4297H = o0Var;
        this.f4298L = obj;
        this.f4299M = obj2;
        this.f4300Q = obj3;
    }
}
