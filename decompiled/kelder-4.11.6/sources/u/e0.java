package u;

import B.C0007b0;
import D.AbstractC0097o;
import D.C0087j;
import D.InterfaceC0110v;
import D.Q0;
import X2.AbstractC0329u;
import X2.K3;
import Y2.AbstractC0545u0;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import w.AbstractC1811a;
import y.C1887a;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: d, reason: collision with root package name */
    public w0 f11949d;

    /* renamed from: e, reason: collision with root package name */
    public w0 f11950e;

    /* renamed from: f, reason: collision with root package name */
    public Q0 f11951f;

    /* renamed from: i, reason: collision with root package name */
    public int f11954i;
    public androidx.concurrent.futures.n j;

    /* renamed from: k, reason: collision with root package name */
    public androidx.concurrent.futures.k f11955k;

    /* renamed from: o, reason: collision with root package name */
    public final C0007b0 f11959o;

    /* renamed from: p, reason: collision with root package name */
    public final i1.n f11960p;

    /* renamed from: q, reason: collision with root package name */
    public final C1887a f11961q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f11962r;

    /* renamed from: a, reason: collision with root package name */
    public final Object f11946a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f11947b = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f11952g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public List f11953h = Collections.EMPTY_LIST;

    /* renamed from: l, reason: collision with root package name */
    public HashMap f11956l = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final K.b f11957m = new K.b(4);

    /* renamed from: n, reason: collision with root package name */
    public final K.b f11958n = new K.b(5);

    /* renamed from: c, reason: collision with root package name */
    public final C1764d0 f11948c = new C1764d0(this);

    public e0(i1.n nVar, B.D d4, boolean z2) {
        this.f11954i = 1;
        this.f11954i = 2;
        this.f11960p = nVar;
        this.f11959o = new C0007b0(d4.b(CaptureNoResponseQuirk.class));
        this.f11961q = new C1887a(d4, 2);
        this.f11962r = z2;
    }

    public static C1752D b(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback c1752d;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0097o abstractC0097o = (AbstractC0097o) it.next();
            if (abstractC0097o == null) {
                c1752d = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Y2.B0.a(abstractC0097o, arrayList2);
                c1752d = arrayList2.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList2.get(0) : new C1752D(arrayList2);
            }
            arrayList.add(c1752d);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new C1752D(arrayList);
    }

    public static HashMap c(HashMap hashMap, HashMap hashMap2) {
        HashMap hashMap3 = new HashMap();
        for (Integer num : hashMap.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) hashMap.get(num)).iterator();
            if (it.hasNext()) {
                SurfaceUtil.a((Surface) hashMap2.get(((C0087j) it.next()).f1123a));
                AbstractC1760b0.b();
                throw null;
            }
            B5.a.c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: 0, streamInfos size: " + arrayList.size());
        }
        return hashMap3;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w.i iVar = (w.i) it.next();
            if (!arrayList2.contains(iVar.f12266a.e())) {
                arrayList2.add(iVar.f12266a.e());
                arrayList3.add(iVar);
            }
        }
        return arrayList3;
    }

    public static HashMap g(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0087j c0087j = (C0087j) it.next();
            if (c0087j.f1126d > 0 && c0087j.f1124b.isEmpty()) {
                int i5 = c0087j.f1126d;
                List list = (List) hashMap.get(Integer.valueOf(i5));
                if (list == null) {
                    list = new ArrayList();
                    hashMap.put(Integer.valueOf(i5), list);
                }
                list.add(c0087j);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (Integer num : hashMap.keySet()) {
            num.getClass();
            if (((List) hashMap.get(num)).size() >= 2) {
                hashMap2.put(num, (List) hashMap.get(num));
            }
        }
        return hashMap2;
    }

    public final void a() {
        synchronized (this.f11946a) {
            try {
                int j = AbstractC1781v.j(this.f11954i);
                if (j == 0) {
                    throw new IllegalStateException("close() should not be possible in state: ".concat(AbstractC1781v.l(this.f11954i)));
                }
                if (j != 1) {
                    if (j == 2) {
                        v0.e.f(this.f11949d, "The Opener shouldn't null in state:".concat(AbstractC1781v.l(this.f11954i)));
                        this.f11949d.q();
                    } else if (j == 3 || j == 4) {
                        v0.e.f(this.f11949d, "The Opener shouldn't null in state:".concat(AbstractC1781v.l(this.f11954i)));
                        this.f11949d.q();
                        this.f11954i = 6;
                        this.f11959o.f();
                        this.f11951f = null;
                    }
                }
                this.f11954i = 8;
            } finally {
            }
        }
    }

    public final void d() {
        if (this.f11954i == 8) {
            B5.a.b("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f11954i = 8;
        this.f11950e = null;
        androidx.concurrent.futures.k kVar = this.f11955k;
        if (kVar != null) {
            kVar.b(null);
            this.f11955k = null;
        }
    }

    public final w.i e(C0087j c0087j, HashMap hashMap, String str) {
        long j;
        Surface surface = (Surface) hashMap.get(c0087j.f1123a);
        v0.e.f(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        w.i iVar = new w.i(c0087j.f1126d, surface);
        w.k kVar = iVar.f12266a;
        if (str != null) {
            kVar.i(str);
        } else {
            kVar.i(null);
        }
        int i5 = c0087j.f1125c;
        if (i5 == 0) {
            kVar.h(1);
        } else if (i5 == 1) {
            kVar.h(2);
        }
        List list = c0087j.f1124b;
        if (!list.isEmpty()) {
            kVar.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) hashMap.get((D.X) it.next());
                v0.e.f(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                kVar.a(surface2);
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33) {
            i1.n nVar = this.f11960p;
            nVar.getClass();
            v0.e.g(i6 >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
            DynamicRangeProfiles b2 = ((w.c) nVar.f9994T).b();
            if (b2 != null) {
                B.E e6 = c0087j.f1127e;
                Long a3 = AbstractC1811a.a(e6, b2);
                if (a3 != null) {
                    j = a3.longValue();
                    kVar.g(j);
                    return iVar;
                }
                B5.a.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + e6);
            }
        }
        j = 1;
        kVar.g(j);
        return iVar;
    }

    public final boolean h() {
        boolean z2;
        synchronized (this.f11946a) {
            int i5 = this.f11954i;
            z2 = i5 == 5 || i5 == 4;
        }
        return z2;
    }

    public final int i(ArrayList arrayList) {
        C1770j c1770j;
        ArrayList arrayList2;
        boolean z2;
        InterfaceC0110v interfaceC0110v;
        synchronized (this.f11946a) {
            try {
                if (this.f11954i != 5) {
                    B5.a.b("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (arrayList.isEmpty()) {
                    return -1;
                }
                try {
                    c1770j = new C1770j(1);
                    arrayList2 = new ArrayList();
                    B5.a.b("CaptureSession", "Issuing capture request.");
                    Iterator it = arrayList.iterator();
                    z2 = false;
                    while (it.hasNext()) {
                        D.O o6 = (D.O) it.next();
                        if (Collections.unmodifiableList(o6.f952a).isEmpty()) {
                            B5.a.b("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator it2 = Collections.unmodifiableList(o6.f952a).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    D.X x6 = (D.X) it2.next();
                                    if (!this.f11952g.containsKey(x6)) {
                                        B5.a.b("CaptureSession", "Skipping capture request with invalid surface: " + x6);
                                        break;
                                    }
                                } else {
                                    if (o6.f954c == 2) {
                                        z2 = true;
                                    }
                                    D.N n4 = new D.N(o6);
                                    if (o6.f954c == 5 && (interfaceC0110v = o6.f959h) != null) {
                                        n4.f947h = interfaceC0110v;
                                    }
                                    Q0 q0 = this.f11951f;
                                    if (q0 != null) {
                                        n4.c(q0.f976g.f953b);
                                    }
                                    n4.c(o6.f953b);
                                    D.O d4 = n4.d();
                                    w0 w0Var = this.f11950e;
                                    w0Var.f12131g.getClass();
                                    CaptureRequest c6 = AbstractC0545u0.c(d4, ((CameraCaptureSession) ((n2.g) w0Var.f12131g.f9994T).f11324T).getDevice(), this.f11952g, false, this.f11961q);
                                    if (c6 == null) {
                                        B5.a.b("CaptureSession", "Skipping issuing request without surface.");
                                        return -1;
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it3 = o6.f956e.iterator();
                                    while (it3.hasNext()) {
                                        Y2.B0.a((AbstractC0097o) it3.next(), arrayList3);
                                    }
                                    c1770j.a(c6, arrayList3);
                                    arrayList2.add(c6);
                                }
                            }
                        }
                    }
                } catch (CameraAccessException e6) {
                    B5.a.c("CaptureSession", "Unable to access camera: " + e6.getMessage());
                    Thread.dumpStack();
                }
                if (arrayList2.isEmpty()) {
                    B5.a.b("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                    return -1;
                }
                if (this.f11957m.d(arrayList2, z2)) {
                    this.f11950e.r();
                    c1770j.f11995c = new C1762c0(this);
                }
                if (this.f11958n.c(arrayList2, z2)) {
                    c1770j.a((CaptureRequest) arrayList2.get(arrayList2.size() - 1), Collections.singletonList(new C1752D(this)));
                }
                return this.f11950e.i(arrayList2, c1770j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(List list) {
        synchronized (this.f11946a) {
            try {
                switch (AbstractC1781v.j(this.f11954i)) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: ".concat(AbstractC1781v.l(this.f11954i)));
                    case 1:
                    case 2:
                    case 3:
                        this.f11947b.addAll(list);
                        break;
                    case 4:
                        this.f11947b.addAll(list);
                        this.f11959o.b().addListener(new com.facebook.appevents.b(17, this), AbstractC0329u.a());
                        break;
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } finally {
            }
        }
    }

    public final int k(Q0 q0) {
        synchronized (this.f11946a) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (q0 == null) {
                B5.a.b("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            }
            if (this.f11954i != 5) {
                B5.a.b("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return -1;
            }
            D.O o6 = q0.f976g;
            if (Collections.unmodifiableList(o6.f952a).isEmpty()) {
                B5.a.b("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    this.f11950e.r();
                } catch (CameraAccessException e6) {
                    B5.a.c("CaptureSession", "Unable to access camera: " + e6.getMessage());
                    Thread.dumpStack();
                }
                return -1;
            }
            try {
                B5.a.b("CaptureSession", "Issuing request for session.");
                w0 w0Var = this.f11950e;
                w0Var.f12131g.getClass();
                CaptureRequest c6 = AbstractC0545u0.c(o6, ((CameraCaptureSession) ((n2.g) w0Var.f12131g.f9994T).f11324T).getDevice(), this.f11952g, true, this.f11961q);
                if (c6 == null) {
                    B5.a.b("CaptureSession", "Skipping issuing empty request for session.");
                    return -1;
                }
                return this.f11950e.o(c6, this.f11959o.a(b(o6.f956e, new CameraCaptureSession.CaptureCallback[0])));
            } catch (CameraAccessException e7) {
                B5.a.c("CaptureSession", "Unable to access camera: " + e7.getMessage());
                Thread.dumpStack();
            }
            throw th;
        }
    }

    public final ListenableFuture l(Q0 q0, CameraDevice cameraDevice, w0 w0Var) {
        ListenableFuture p6;
        synchronized (this.f11946a) {
            try {
                if (AbstractC1781v.j(this.f11954i) != 1) {
                    B5.a.c("CaptureSession", "Open not allowed in state: ".concat(AbstractC1781v.l(this.f11954i)));
                    return new H.n(1, new IllegalStateException("open() should not allow the state: ".concat(AbstractC1781v.l(this.f11954i))));
                }
                this.f11954i = 3;
                ArrayList arrayList = new ArrayList(q0.b());
                this.f11953h = arrayList;
                this.f11949d = w0Var;
                synchronized (w0Var.f12139p) {
                    w0Var.f12140q = arrayList;
                    p6 = w0Var.p(arrayList);
                }
                H.d a3 = H.d.a(p6);
                D.Y y6 = new D.Y(this, q0, cameraDevice, 11);
                G.k kVar = this.f11949d.f12128d;
                a3.getClass();
                H.b j = H.l.j(a3, y6, kVar);
                H.l.a(j, new i1.n(14, this), this.f11949d.f12128d);
                return H.l.f(j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ListenableFuture m() {
        synchronized (this.f11946a) {
            try {
                switch (AbstractC1781v.j(this.f11954i)) {
                    case 0:
                        throw new IllegalStateException("release() should not be possible in state: ".concat(AbstractC1781v.l(this.f11954i)));
                    case 2:
                        v0.e.f(this.f11949d, "The Opener shouldn't null in state:".concat(AbstractC1781v.l(this.f11954i)));
                        this.f11949d.q();
                    case 1:
                        this.f11954i = 8;
                        return H.n.f1756U;
                    case 4:
                    case 5:
                        w0 w0Var = this.f11950e;
                        if (w0Var != null) {
                            w0Var.j();
                        }
                    case 3:
                        this.f11954i = 7;
                        this.f11959o.f();
                        v0.e.f(this.f11949d, "The Opener shouldn't null in state:".concat(AbstractC1781v.l(this.f11954i)));
                        if (this.f11949d.q()) {
                            d();
                            return H.n.f1756U;
                        }
                    case 6:
                        if (this.j == null) {
                            this.j = K3.a(new C1762c0(this));
                        }
                        return this.j;
                    default:
                        return H.n.f1756U;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(Q0 q0) {
        synchronized (this.f11946a) {
            try {
                switch (AbstractC1781v.j(this.f11954i)) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: ".concat(AbstractC1781v.l(this.f11954i)));
                    case 1:
                    case 2:
                    case 3:
                        this.f11951f = q0;
                        break;
                    case 4:
                        this.f11951f = q0;
                        if (q0 != null) {
                            if (!this.f11952g.keySet().containsAll(q0.b())) {
                                B5.a.c("CaptureSession", "Does not have the proper configured lists");
                                return;
                            } else {
                                B5.a.b("CaptureSession", "Attempting to submit CaptureRequest after setting");
                                k(this.f11951f);
                                break;
                            }
                        } else {
                            return;
                        }
                    case 5:
                    case 6:
                    case 7:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } finally {
            }
        }
    }
}
