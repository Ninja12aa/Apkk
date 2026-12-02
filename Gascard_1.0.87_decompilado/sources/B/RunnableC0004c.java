package B;

import B.H0;
import H.InterfaceC0078h0;
import O2.E5;
import O3.C0422j;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f5.EnumC0992o;
import g5.C1013g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import m0.InterfaceC1392a;
import p.C1531c;
import p.C1534f;
import s5.C1678f;
import u.C1753m;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0004c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f232H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f233L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f234M;

    public /* synthetic */ RunnableC0004c(Object obj, int i6, Object obj2) {
        this.f232H = i6;
        this.f233L = obj;
        this.f234M = obj2;
    }

    private final void a() {
        Integer num;
        A2.f fVar;
        M4.i iVar = (M4.i) this.f233L;
        M4.g gVar = (M4.g) this.f234M;
        synchronized (iVar) {
            try {
                HashSet hashSet = new HashSet(iVar.f2145b);
                iVar.f2146c.remove(gVar);
                iVar.f2145b.add(gVar);
                M4.f fVar2 = gVar.f2143f;
                if (fVar2 == null || (fVar = fVar2.f2136a) == null || !((M4.e) fVar.f35L).j()) {
                    M4.f fVar3 = gVar.f2143f;
                    Integer num2 = null;
                    if (fVar3 != null) {
                        num = fVar3.a();
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        HashMap hashMap = (HashMap) iVar.f2150g;
                        M4.f fVar4 = gVar.f2143f;
                        if (fVar4 != null) {
                            num2 = fVar4.a();
                        }
                        hashMap.remove(num2);
                    }
                }
                iVar.g(gVar);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    iVar.g((M4.g) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        C0024m c0024m;
        final P.c cVar = (P.c) this.f233L;
        final H0 h0 = (H0) this.f234M;
        cVar.f3335i++;
        P.e eVar = cVar.f3327a;
        R.i.d(eVar.f3339a, true);
        R.i.c(eVar.f3341c);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(eVar.f3350m);
        surfaceTexture.setDefaultBufferSize(h0.f127b.getWidth(), h0.f127b.getHeight());
        final Surface surface = new Surface(surfaceTexture);
        J.c cVar2 = cVar.f3329c;
        A.h hVar = new A.h(cVar, 9, h0);
        synchronized (h0.f126a) {
            h0.f136l = hVar;
            h0.f137m = cVar2;
            c0024m = h0.f135k;
        }
        if (c0024m != null) {
            cVar2.execute(new A0(hVar, c0024m, 0));
        }
        h0.a(surface, cVar.f3329c, new InterfaceC1392a() { // from class: P.b
            @Override // m0.InterfaceC1392a
            public final void accept(Object obj) {
                c cVar3 = c.this;
                H0 h02 = h0;
                SurfaceTexture surfaceTexture2 = surfaceTexture;
                Surface surface2 = surface;
                synchronized (h02.f126a) {
                    h02.f136l = null;
                    h02.f137m = null;
                }
                surfaceTexture2.setOnFrameAvailableListener(null);
                surfaceTexture2.release();
                surface2.release();
                cVar3.f3335i--;
                cVar3.a();
            }
        });
        surfaceTexture.setOnFrameAvailableListener(cVar, cVar.f3330d);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7 = 2;
        int i8 = 0;
        int i9 = 1;
        Object obj = null;
        switch (this.f232H) {
            case 0:
                C0006d c0006d = (C0006d) this.f233L;
                InterfaceC0078h0 interfaceC0078h0 = (InterfaceC0078h0) this.f234M;
                c0006d.getClass();
                interfaceC0078h0.b(c0006d);
                return;
            case 1:
                A a6 = (A) this.f233L;
                a0.i iVar = (a0.i) this.f234M;
                C1753m c1753m = a6.f68g;
                C1931a c1931a = c1753m.f13316b;
                synchronized (c1931a.f14141a) {
                    c1931a.f14143c.clear();
                    c1931a.f14144d.clear();
                    c1931a.f14146f.clear();
                    c1931a.f14145e.clear();
                    c1931a.f14147g = 0;
                }
                c1753m.j.k();
                if (a6.f67f != null) {
                    Executor executor = a6.f65d;
                    if (executor instanceof r) {
                        r rVar = (r) executor;
                        synchronized (rVar.f300H) {
                            try {
                                if (!rVar.f301L.isShutdown()) {
                                    rVar.f301L.shutdown();
                                }
                            } finally {
                            }
                        }
                    }
                    a6.f67f.quit();
                }
                iVar.a(null);
                return;
            case 2:
                w0 w0Var = (w0) this.f233L;
                w0 w0Var2 = (w0) this.f234M;
                w0Var.f();
                if (w0Var2 != null) {
                    w0Var2.f();
                    return;
                }
                return;
            case 3:
                p0 p0Var = (p0) this.f233L;
                InterfaceC0078h0 interfaceC0078h02 = (InterfaceC0078h0) this.f234M;
                p0Var.getClass();
                interfaceC0078h02.b(p0Var);
                return;
            case 4:
                ((s0) this.f233L).a((H0) this.f234M);
                return;
            case 5:
                ((H.E) this.f233L).m().n().j((androidx.lifecycle.E) this.f234M);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((H.C) this.f233L).n().f((H.F) this.f234M);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                H.K k6 = (H.K) this.f233L;
                H.E e5 = (H.E) this.f234M;
                synchronized (k6.f1184a) {
                    try {
                        k6.f1186c.remove(e5);
                        if (k6.f1186c.isEmpty()) {
                            k6.f1188e.getClass();
                            k6.f1188e.a(null);
                            k6.f1188e = null;
                            k6.f1187d = null;
                        }
                    } finally {
                    }
                }
                return;
            case 8:
                H.Y y2 = (H.Y) this.f233L;
                String str = (String) this.f234M;
                try {
                    y2.f1260e.get();
                    y2.e("Surface terminated", H.Y.f1255n.decrementAndGet(), H.Y.f1254m.get());
                    return;
                } catch (Exception e6) {
                    E1.x.c("DeferrableSurface", "Unexpected surface termination for " + y2 + "\nStack Trace:\n" + str);
                    synchronized (y2.f1256a) {
                        throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", y2, Boolean.valueOf(y2.f1258c), Integer.valueOf(y2.f1257b)), e6);
                    }
                }
            case 9:
                I.h hVar = (I.h) this.f233L;
                androidx.lifecycle.B b6 = (androidx.lifecycle.B) this.f234M;
                m5.e eVar = new m5.e(i7, new I.g(i8, hVar));
                if (b6 != null) {
                    androidx.lifecycle.C c6 = new androidx.lifecycle.C(b6, eVar);
                    C1534f c1534f = hVar.f1443l;
                    C1531c d6 = c1534f.d(b6);
                    if (d6 != null) {
                        obj = d6.f12328L;
                    } else {
                        C1531c c1531c = new C1531c(b6, c6);
                        c1534f.f12337Q++;
                        C1531c c1531c2 = c1534f.f12335L;
                        if (c1531c2 == null) {
                            c1534f.f12334H = c1531c;
                            c1534f.f12335L = c1531c;
                        } else {
                            c1531c2.f12329M = c1531c;
                            c1531c.f12330Q = c1531c2;
                            c1534f.f12335L = c1531c;
                        }
                    }
                    androidx.lifecycle.C c7 = (androidx.lifecycle.C) obj;
                    if (c7 != null && c7.f5990b != eVar) {
                        throw new IllegalArgumentException("This source was already added with the different observer");
                    }
                    if (c7 == null && hVar.f5982c > 0) {
                        b6.f(c6);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("source cannot be null");
            case 10:
                A.d dVar = (A.d) this.f233L;
                CountDownLatch countDownLatch = (CountDownLatch) this.f234M;
                try {
                    dVar.run();
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 11:
                String str2 = (String) this.f233L;
                String str3 = (String) this.f234M;
                G5.i.f("$buttonText", str3);
                HashSet hashSet = K1.f.f1646X;
                K1.a.j(str2, str3, new float[0]);
                return;
            case 12:
                ((L4.b) this.f233L).f1926a.a(this.f234M);
                return;
            case 13:
                M4.g gVar = (M4.g) this.f233L;
                M4.f fVar = (M4.f) this.f234M;
                gVar.getClass();
                fVar.f2137b.run();
                gVar.f2143f = fVar;
                gVar.f2142e.run();
                return;
            case 14:
                a();
                return;
            case 15:
                ((C0422j) this.f233L).a((Intent) this.f234M);
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                O3.r rVar2 = (O3.r) this.f233L;
                b3.j jVar = (b3.j) this.f234M;
                try {
                    jVar.b(rVar2.a());
                    return;
                } catch (Exception e7) {
                    jVar.a(e7);
                    return;
                }
            case 17:
                ((O4.b) this.f233L).f3294L.b((ArrayList) this.f234M);
                return;
            case 18:
                P.c cVar = (P.c) this.f233L;
                P.m mVar = (P.m) this.f234M;
                Surface b7 = mVar.b(cVar.f3329c, new L.d(cVar, i9, mVar));
                cVar.f3327a.g(b7);
                cVar.f3334h.put(mVar, b7);
                return;
            case 19:
                b();
                return;
            case 20:
                ((InterfaceC1392a) ((AtomicReference) this.f234M).get()).accept(new C0020k((P.m) this.f233L));
                return;
            case 21:
                final Q.e eVar2 = (Q.e) this.f233L;
                H0 h0 = (H0) this.f234M;
                eVar2.f3846e++;
                Q.c cVar2 = eVar2.f3842a;
                boolean z3 = h0.f129d;
                Size size = h0.f127b;
                R.i.d(cVar2.f3339a, true);
                R.i.c(cVar2.f3341c);
                if (z3) {
                    i6 = cVar2.f3835n;
                } else {
                    i6 = cVar2.f3836o;
                }
                final SurfaceTexture surfaceTexture = new SurfaceTexture(i6);
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                h0.a(surface, eVar2.f3844c, new InterfaceC1392a() { // from class: Q.d
                    @Override // m0.InterfaceC1392a
                    public final void accept(Object obj2) {
                        e eVar3 = e.this;
                        eVar3.getClass();
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface.release();
                        eVar3.f3846e--;
                        eVar3.a();
                    }
                });
                if (z3) {
                    eVar2.f3850i = surfaceTexture;
                    return;
                } else {
                    eVar2.j = surfaceTexture;
                    surfaceTexture.setOnFrameAvailableListener(eVar2, eVar2.f3845d);
                    return;
                }
            case 22:
                Q.e eVar3 = (Q.e) this.f233L;
                P.m mVar2 = (P.m) this.f234M;
                Surface b8 = mVar2.b(eVar3.f3844c, new L.d(eVar3, i7, mVar2));
                eVar3.f3842a.g(b8);
                eVar3.f3849h.put(mVar2, b8);
                return;
            case 23:
                io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) this.f233L;
                Object obj2 = this.f234M;
                C1013g c1013g = (C1013g) bVar.f9933L;
                if (c1013g != null) {
                    c1013g.b(obj2);
                    return;
                }
                return;
            case 24:
                io.sentry.internal.debugmeta.b bVar2 = (io.sentry.internal.debugmeta.b) this.f233L;
                String str4 = (String) this.f234M;
                C1013g c1013g2 = (C1013g) bVar2.f9933L;
                if (c1013g2 != null) {
                    c1013g2.a("MOBILE_SCANNER_BARCODE_ERROR", str4);
                    return;
                }
                return;
            case 25:
                R4.e eVar4 = (R4.e) this.f233L;
                EnumC0992o enumC0992o = (EnumC0992o) this.f234M;
                C1013g c1013g3 = eVar4.f3923H;
                if (c1013g3 != null) {
                    c1013g3.b(E5.a(enumC0992o));
                    return;
                }
                return;
            case 26:
                R4.r rVar3 = (R4.r) this.f233L;
                String str5 = (String) this.f234M;
                io.flutter.plugin.common.a aVar = rVar3.f3982Z;
                if (aVar != null) {
                    aVar.c("MOBILE_SCANNER_BARCODE_ERROR", str5, null);
                }
                rVar3.f3982Z = null;
                return;
            case 27:
                io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) this.f233L;
                S4.d dVar2 = (S4.d) this.f234M;
                aVar2.a(t5.s.e(new C1678f("textureId", Long.valueOf(dVar2.f4077g)), new C1678f("size", t5.s.e(new C1678f("width", Double.valueOf(dVar2.f4071a)), new C1678f("height", Double.valueOf(dVar2.f4072b)))), new C1678f("naturalDeviceOrientation", dVar2.f4073c), new C1678f("handlesCropAndRotation", Boolean.valueOf(dVar2.f4075e)), new C1678f("sensorOrientation", Integer.valueOf(dVar2.f4074d)), new C1678f("currentTorchState", Integer.valueOf(dVar2.f4076f)), new C1678f("numberOfCameras", Integer.valueOf(dVar2.f4078h)), new C1678f("cameraDirection", dVar2.f4079i)));
                return;
            case 28:
                Exception exc = (Exception) this.f233L;
                io.flutter.plugin.common.a aVar3 = (io.flutter.plugin.common.a) this.f234M;
                if (exc instanceof R4.b) {
                    aVar3.c("MOBILE_SCANNER_ALREADY_STARTED_ERROR", "The scanner was already started.", null);
                    return;
                }
                if (exc instanceof R4.d) {
                    aVar3.c("MOBILE_SCANNER_CAMERA_ERROR", "An error occurred when opening the camera.", null);
                    return;
                } else if (exc instanceof R4.v) {
                    aVar3.c("MOBILE_SCANNER_NO_CAMERA_ERROR", "No cameras available.", null);
                    return;
                } else {
                    aVar3.c("MOBILE_SCANNER_GENERIC_ERROR", "An unknown error occurred.", null);
                    return;
                }
            default:
                R4.r rVar4 = (R4.r) this.f233L;
                List list = (List) this.f234M;
                io.flutter.plugin.common.a aVar4 = rVar4.f3982Z;
                if (aVar4 != null) {
                    aVar4.a(t5.s.e(new C1678f("name", "barcode"), new C1678f("data", list)));
                }
                rVar4.f3982Z = null;
                return;
        }
    }
}
