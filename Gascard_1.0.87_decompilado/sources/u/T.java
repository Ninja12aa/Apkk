package u;

import H.AbstractC0089n;
import H.C0081j;
import H.C0111y0;
import H.G0;
import H.InterfaceC0104v;
import O2.AbstractC0161a6;
import O2.AbstractC0173b8;
import O2.AbstractC0379w5;
import O2.O0;
import O2.V7;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.core.impl.utils.SurfaceUtil;
import d3.InterfaceFutureC0908a;
import io.sentry.C1174q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m0.AbstractC1394c;
import w.AbstractC1854a;
import y.C1908a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T implements U {

    /* renamed from: c, reason: collision with root package name */
    public final S f13151c;

    /* renamed from: d, reason: collision with root package name */
    public o0 f13152d;

    /* renamed from: e, reason: collision with root package name */
    public o0 f13153e;

    /* renamed from: f, reason: collision with root package name */
    public G0 f13154f;

    /* renamed from: i, reason: collision with root package name */
    public Q f13157i;
    public Q j;

    /* renamed from: k, reason: collision with root package name */
    public a0.m f13158k;

    /* renamed from: l, reason: collision with root package name */
    public a0.i f13159l;

    /* renamed from: m, reason: collision with root package name */
    public HashMap f13160m;

    /* renamed from: n, reason: collision with root package name */
    public final N.b f13161n;

    /* renamed from: o, reason: collision with root package name */
    public final N.b f13162o;

    /* renamed from: p, reason: collision with root package name */
    public final R4.s f13163p;

    /* renamed from: q, reason: collision with root package name */
    public final w.c f13164q;

    /* renamed from: r, reason: collision with root package name */
    public final C1908a f13165r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f13166s;

    /* renamed from: a, reason: collision with root package name */
    public final Object f13149a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13150b = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f13155g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public List f13156h = Collections.EMPTY_LIST;

    public T(w.c cVar, C0111y0 c0111y0, boolean z3) {
        Q q6 = Q.UNINITIALIZED;
        this.f13157i = q6;
        this.j = q6;
        this.f13160m = new HashMap();
        this.f13161n = new N.b(2);
        this.f13162o = new N.b(3);
        p(Q.INITIALIZED);
        this.f13164q = cVar;
        this.f13151c = new S(this);
        this.f13163p = new R4.s(c0111y0.a(CaptureNoResponseQuirk.class));
        this.f13165r = new C1908a(c0111y0, 1);
        this.f13166s = z3;
    }

    public static C1739C c(List list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        CameraCaptureSession.CaptureCallback c1739c;
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0089n abstractC0089n = (AbstractC0089n) it.next();
            if (abstractC0089n == null) {
                c1739c = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                AbstractC0173b8.a(abstractC0089n, arrayList2);
                if (arrayList2.size() == 1) {
                    c1739c = (CameraCaptureSession.CaptureCallback) arrayList2.get(0);
                } else {
                    c1739c = new C1739C(arrayList2);
                }
            }
            arrayList.add(c1739c);
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new C1739C(arrayList);
    }

    public static HashMap d(HashMap hashMap, HashMap hashMap2) {
        HashMap hashMap3 = new HashMap();
        for (Integer num : hashMap.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) hashMap.get(num)).iterator();
            if (!it.hasNext()) {
                E1.x.c("CaptureSession", "Skips to create instances for multi-resolution output. imageFormat: 0, streamInfos size: " + arrayList.size());
            } else {
                SurfaceUtil.a((Surface) hashMap2.get(((C0081j) it.next()).f1331a));
                throw null;
            }
        }
        return hashMap3;
    }

    public static ArrayList g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w.h hVar = (w.h) it.next();
            if (!arrayList2.contains(hVar.f13858a.e())) {
                arrayList2.add(hVar.f13858a.e());
                arrayList3.add(hVar);
            }
        }
        return arrayList3;
    }

    public static HashMap h(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0081j c0081j = (C0081j) it.next();
            int i6 = c0081j.f1334d;
            if (i6 > 0 && c0081j.f1332b.isEmpty()) {
                List list = (List) hashMap.get(Integer.valueOf(i6));
                if (list == null) {
                    list = new ArrayList();
                    hashMap.put(Integer.valueOf(i6), list);
                }
                list.add(c0081j);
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

    public final int a(ArrayList arrayList, C1750j c1750j) {
        List<CaptureRequest> list;
        C1750j c1750j2 = new C1750j(1);
        Iterator it = arrayList.iterator();
        int i6 = -1;
        while (it.hasNext()) {
            CaptureRequest captureRequest = (CaptureRequest) it.next();
            o0 o0Var = this.f13153e;
            Objects.requireNonNull(o0Var);
            io.flutter.plugin.editing.a aVar = o0Var.f13346g;
            aVar.getClass();
            CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) ((io.sentry.util.q) aVar.f7823L).f10417L;
            if (cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession) {
                list = ((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession).createHighSpeedRequestList(captureRequest);
            } else {
                list = Collections.EMPTY_LIST;
            }
            Iterator<CaptureRequest> it2 = list.iterator();
            while (it2.hasNext()) {
                c1750j2.a(it2.next(), Collections.singletonList(new g0(captureRequest, c1750j)));
            }
            o0 o0Var2 = this.f13153e;
            CameraCaptureSession.CaptureCallback b6 = o0Var2.f13359u.b(c1750j2);
            AbstractC1394c.e("Need to call openCaptureSession before using this API.", o0Var2.f13346g);
            io.flutter.plugin.editing.a aVar2 = o0Var2.f13346g;
            i6 = ((io.sentry.util.q) aVar2.f7823L).q(list, o0Var2.f13343d, b6);
        }
        return i6;
    }

    public final void b() {
        synchronized (this.f13149a) {
            try {
                int ordinal = this.j.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal == 6 || ordinal == 7) {
                                AbstractC1394c.e("The Opener shouldn't null in state:" + this.j, this.f13152d);
                                this.f13152d.p();
                                p(Q.CLOSED);
                                this.f13163p.f();
                                this.f13154f = null;
                            }
                        } else {
                            AbstractC1394c.e("The Opener shouldn't null in state:" + this.j, this.f13152d);
                            this.f13152d.p();
                        }
                    }
                    p(Q.RELEASED);
                } else {
                    throw new IllegalStateException("close() should not be possible in state: " + this.j);
                }
            } finally {
            }
        }
    }

    public final void e() {
        Q q6 = this.j;
        Q q7 = Q.RELEASED;
        if (q6 == q7) {
            E1.x.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        p(q7);
        this.f13153e = null;
        a0.i iVar = this.f13159l;
        if (iVar != null) {
            iVar.a(null);
            this.f13159l = null;
        }
    }

    public final w.h f(C0081j c0081j, HashMap hashMap, String str) {
        long j;
        H.Y y2 = c0081j.f1331a;
        List list = c0081j.f1332b;
        Surface surface = (Surface) hashMap.get(y2);
        AbstractC1394c.e("Surface in OutputConfig not found in configuredSurfaceMap.", surface);
        w.h hVar = new w.h(c0081j.f1334d, surface);
        w.j jVar = hVar.f13858a;
        if (str != null) {
            jVar.i(str);
        } else {
            jVar.i(null);
        }
        int i6 = c0081j.f1333c;
        boolean z3 = true;
        if (i6 == 0) {
            jVar.h(1);
        } else if (i6 == 1) {
            jVar.h(2);
        }
        if (!list.isEmpty()) {
            jVar.b();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Surface surface2 = (Surface) hashMap.get((H.Y) it.next());
                AbstractC1394c.e("Surface in OutputConfig not found in configuredSurfaceMap.", surface2);
                jVar.a(surface2);
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            w.c cVar = this.f13164q;
            cVar.getClass();
            if (i7 < 33) {
                z3 = false;
            }
            AbstractC1394c.f("DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.", z3);
            DynamicRangeProfiles b6 = ((w.b) cVar.f13853a).b();
            if (b6 != null) {
                B.E e5 = c0081j.f1335e;
                Long a6 = AbstractC1854a.a(e5, b6);
                if (a6 == null) {
                    E1.x.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + e5);
                } else {
                    j = a6.longValue();
                    jVar.g(j);
                    return hVar;
                }
            }
        }
        j = 1;
        jVar.g(j);
        return hVar;
    }

    public final boolean i() {
        boolean z3;
        synchronized (this.f13149a) {
            try {
                Q q6 = this.j;
                if (q6 != Q.OPENED && q6 != Q.OPENING) {
                    z3 = false;
                }
                z3 = true;
            } finally {
            }
        }
        return z3;
    }

    public final void j(ArrayList arrayList) {
        C1750j c1750j;
        ArrayList arrayList2;
        boolean z3;
        InterfaceC0104v interfaceC0104v;
        synchronized (this.f13149a) {
            try {
                if (this.j != Q.OPENED) {
                    E1.x.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                try {
                    c1750j = new C1750j(1);
                    arrayList2 = new ArrayList();
                    E1.x.a("CaptureSession", "Issuing capture request.");
                    Iterator it = arrayList.iterator();
                    z3 = false;
                    while (it.hasNext()) {
                        H.S s6 = (H.S) it.next();
                        if (Collections.unmodifiableList(s6.f1219a).isEmpty()) {
                            E1.x.a("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator it2 = Collections.unmodifiableList(s6.f1219a).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    H.Y y2 = (H.Y) it2.next();
                                    if (!this.f13155g.containsKey(y2)) {
                                        E1.x.a("CaptureSession", "Skipping capture request with invalid surface: " + y2);
                                        break;
                                    }
                                } else {
                                    if (s6.f1221c == 2) {
                                        z3 = true;
                                    }
                                    B.w0 w0Var = new B.w0(s6);
                                    if (s6.f1221c == 5 && (interfaceC0104v = s6.f1225g) != null) {
                                        w0Var.f331Z = interfaceC0104v;
                                    }
                                    G0 g02 = this.f13154f;
                                    if (g02 != null) {
                                        w0Var.c(g02.f1167g.f1220b);
                                    }
                                    w0Var.c(s6.f1220b);
                                    H.S d6 = w0Var.d();
                                    o0 o0Var = this.f13153e;
                                    o0Var.f13346g.getClass();
                                    CaptureRequest d7 = V7.d(d6, ((CameraCaptureSession) ((io.sentry.util.q) o0Var.f13346g.f7823L).f10417L).getDevice(), this.f13155g, false, this.f13165r);
                                    if (d7 == null) {
                                        E1.x.a("CaptureSession", "Skipping issuing request without surface.");
                                        return;
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it3 = s6.f1222d.iterator();
                                    while (it3.hasNext()) {
                                        AbstractC0173b8.a((AbstractC0089n) it3.next(), arrayList3);
                                    }
                                    c1750j.a(d7, arrayList3);
                                    arrayList2.add(d7);
                                }
                            }
                        }
                    }
                } catch (CameraAccessException e5) {
                    E1.x.c("CaptureSession", "Unable to access camera: " + e5.getMessage());
                    Thread.dumpStack();
                }
                if (!arrayList2.isEmpty()) {
                    if (this.f13161n.c(arrayList2, z3)) {
                        o0 o0Var2 = this.f13153e;
                        AbstractC1394c.e("Need to call openCaptureSession before using this API.", o0Var2.f13346g);
                        ((CameraCaptureSession) ((io.sentry.util.q) o0Var2.f13346g.f7823L).f10417L).stopRepeating();
                        c1750j.f13259c = new P(this);
                    }
                    if (this.f13162o.b(arrayList2, z3)) {
                        c1750j.a((CaptureRequest) arrayList2.get(arrayList2.size() - 1), Collections.singletonList(new C1739C(this)));
                    }
                    G0 g03 = this.f13154f;
                    if (g03 != null && g03.f1168h == 1) {
                        a(arrayList2, c1750j);
                        return;
                    }
                    o0 o0Var3 = this.f13153e;
                    CameraCaptureSession.CaptureCallback b6 = o0Var3.f13359u.b(c1750j);
                    AbstractC1394c.e("Need to call openCaptureSession before using this API.", o0Var3.f13346g);
                    ((io.sentry.util.q) o0Var3.f13346g.f7823L).q(arrayList2, o0Var3.f13343d, b6);
                    return;
                }
                E1.x.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000b. Please report as an issue. */
    public final void k(List list) {
        synchronized (this.f13149a) {
            try {
                switch (this.j.ordinal()) {
                    case 0:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.j);
                    case 1:
                    case 4:
                    case 5:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                    case 2:
                    case 3:
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f13150b.addAll(list);
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f13150b.addAll(list);
                        this.f13163p.c().a(new androidx.lifecycle.G(28, this), O0.a());
                        break;
                }
            } finally {
            }
        }
    }

    public final void l(G0 g02) {
        List<CaptureRequest> list;
        synchronized (this.f13149a) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (g02 == null) {
                E1.x.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return;
            }
            if (this.j != Q.OPENED) {
                E1.x.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return;
            }
            H.S s6 = g02.f1167g;
            if (Collections.unmodifiableList(s6.f1219a).isEmpty()) {
                E1.x.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    o0 o0Var = this.f13153e;
                    AbstractC1394c.e("Need to call openCaptureSession before using this API.", o0Var.f13346g);
                    ((CameraCaptureSession) ((io.sentry.util.q) o0Var.f13346g.f7823L).f10417L).stopRepeating();
                } catch (CameraAccessException e5) {
                    E1.x.c("CaptureSession", "Unable to access camera: " + e5.getMessage());
                    Thread.dumpStack();
                }
                return;
            }
            try {
                E1.x.a("CaptureSession", "Issuing request for session.");
                o0 o0Var2 = this.f13153e;
                o0Var2.f13346g.getClass();
                CaptureRequest d6 = V7.d(s6, ((CameraCaptureSession) ((io.sentry.util.q) o0Var2.f13346g.f7823L).f10417L).getDevice(), this.f13155g, true, this.f13165r);
                if (d6 == null) {
                    E1.x.a("CaptureSession", "Skipping issuing empty request for session.");
                    return;
                }
                CameraCaptureSession.CaptureCallback b6 = this.f13163p.b(c(s6.f1222d, new CameraCaptureSession.CaptureCallback[0]));
                if (g02.f1168h == 1) {
                    io.flutter.plugin.editing.a aVar = this.f13153e.f13346g;
                    aVar.getClass();
                    CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) ((io.sentry.util.q) aVar.f7823L).f10417L;
                    if (cameraCaptureSession instanceof CameraConstrainedHighSpeedCaptureSession) {
                        list = ((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSession).createHighSpeedRequestList(d6);
                    } else {
                        list = Collections.EMPTY_LIST;
                    }
                    o0 o0Var3 = this.f13153e;
                    AbstractC1394c.e("Need to call openCaptureSession before using this API.", o0Var3.f13346g);
                    ((io.sentry.util.q) o0Var3.f13346g.f7823L).y(list, o0Var3.f13343d, b6);
                    return;
                }
                this.f13153e.n(d6, b6);
                return;
            } catch (CameraAccessException e6) {
                E1.x.c("CaptureSession", "Unable to access camera: " + e6.getMessage());
                Thread.dumpStack();
                return;
            }
            throw th;
        }
    }

    public final InterfaceFutureC0908a m(G0 g02, CameraDevice cameraDevice, o0 o0Var) {
        InterfaceFutureC0908a o6;
        synchronized (this.f13149a) {
            try {
                if (this.j.ordinal() != 2) {
                    E1.x.c("CaptureSession", "Open not allowed in state: " + this.j);
                    return new K.k(1, new IllegalStateException("open() should not allow the state: " + this.j));
                }
                p(Q.GET_SURFACE);
                ArrayList arrayList = new ArrayList(g02.b());
                this.f13156h = arrayList;
                this.f13152d = o0Var;
                synchronized (o0Var.f13354p) {
                    o0Var.f13355q = arrayList;
                    o6 = o0Var.o(arrayList);
                }
                K.b g6 = K.i.g(K.d.b(o6), new H.Z(this, g02, cameraDevice, 10), this.f13152d.f13343d);
                g6.a(new K.h(g6, 0, new C1174q(this)), this.f13152d.f13343d);
                return K.i.d(g6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0011. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x0078, B:12:0x0015, B:14:0x0019, B:15:0x001f, B:17:0x0044, B:18:0x0048, B:20:0x004c, B:21:0x0057, B:22:0x0059, B:24:0x005b, B:25:0x0073, B:26:0x007c, B:27:0x008f), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:4:0x0009, B:6:0x0011, B:8:0x0078, B:12:0x0015, B:14:0x0019, B:15:0x001f, B:17:0x0044, B:18:0x0048, B:20:0x004c, B:21:0x0057, B:22:0x0059, B:24:0x005b, B:25:0x0073, B:26:0x007c, B:27:0x008f), top: B:3:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceFutureC0908a n() {
        synchronized (this.f13149a) {
            try {
                int ordinal = this.j.ordinal();
                if (ordinal != 0) {
                    switch (ordinal) {
                        case 2:
                            p(Q.RELEASED);
                            return K.k.f1612M;
                        case 3:
                            AbstractC1394c.e("The Opener shouldn't null in state:" + this.j, this.f13152d);
                            this.f13152d.p();
                            p(Q.RELEASED);
                            return K.k.f1612M;
                        case 4:
                            if (this.f13158k == null) {
                                this.f13158k = AbstractC0161a6.a(new P(this));
                            }
                            return this.f13158k;
                        case 5:
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            o0 o0Var = this.f13153e;
                            if (o0Var != null) {
                                o0Var.i();
                            }
                            p(Q.RELEASING);
                            this.f13163p.f();
                            AbstractC1394c.e("The Opener shouldn't null in state:" + this.j, this.f13152d);
                            if (this.f13152d.p()) {
                                e();
                                return K.k.f1612M;
                            }
                            if (this.f13158k == null) {
                            }
                            return this.f13158k;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            p(Q.RELEASING);
                            this.f13163p.f();
                            AbstractC1394c.e("The Opener shouldn't null in state:" + this.j, this.f13152d);
                            if (this.f13152d.p()) {
                            }
                            if (this.f13158k == null) {
                            }
                            return this.f13158k;
                        default:
                            return K.k.f1612M;
                    }
                }
                throw new IllegalStateException("release() should not be possible in state: " + this.j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(G0 g02) {
        synchronized (this.f13149a) {
            try {
                switch (this.j.ordinal()) {
                    case 0:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.j);
                    case 1:
                    case 4:
                    case 5:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                    case 2:
                    case 3:
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        this.f13154f = g02;
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        this.f13154f = g02;
                        if (g02 == null) {
                            return;
                        }
                        if (!this.f13155g.keySet().containsAll(g02.b())) {
                            E1.x.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            E1.x.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            l(this.f13154f);
                            break;
                        }
                }
            } finally {
            }
        }
    }

    public final void p(Q q6) {
        if (q6.ordinal() > this.f13157i.ordinal()) {
            this.f13157i = q6;
        }
        this.j = q6;
        if (AbstractC0379w5.b() && this.f13157i.ordinal() >= Q.GET_SURFACE.ordinal()) {
            AbstractC0379w5.c(q6.ordinal(), "CX:C2State[" + String.format("CaptureSession@%x", Integer.valueOf(hashCode())) + "]");
        }
    }
}
