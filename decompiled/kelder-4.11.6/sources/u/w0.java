package u;

import B.C0007b0;
import X2.AbstractC0329u;
import X2.K3;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import y.C1888b;

/* loaded from: classes.dex */
public final class w0 extends s0 {

    /* renamed from: b, reason: collision with root package name */
    public final o0 f12126b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f12127c;

    /* renamed from: d, reason: collision with root package name */
    public final G.k f12128d;

    /* renamed from: e, reason: collision with root package name */
    public final G.e f12129e;

    /* renamed from: f, reason: collision with root package name */
    public C1764d0 f12130f;

    /* renamed from: g, reason: collision with root package name */
    public i1.n f12131g;

    /* renamed from: h, reason: collision with root package name */
    public androidx.concurrent.futures.n f12132h;

    /* renamed from: i, reason: collision with root package name */
    public androidx.concurrent.futures.k f12133i;
    public H.d j;

    /* renamed from: o, reason: collision with root package name */
    public final G.e f12138o;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f12140q;

    /* renamed from: r, reason: collision with root package name */
    public H.p f12141r;

    /* renamed from: s, reason: collision with root package name */
    public final C1888b f12142s;

    /* renamed from: t, reason: collision with root package name */
    public final i1.n f12143t;

    /* renamed from: u, reason: collision with root package name */
    public final C0007b0 f12144u;

    /* renamed from: v, reason: collision with root package name */
    public final K.b f12145v;

    /* renamed from: a, reason: collision with root package name */
    public final Object f12125a = new Object();

    /* renamed from: k, reason: collision with root package name */
    public List f12134k = null;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12135l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12136m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12137n = false;

    /* renamed from: p, reason: collision with root package name */
    public final Object f12139p = new Object();

    /* renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f12146w = new AtomicBoolean(false);

    public w0(B.D d4, B.D d6, o0 o0Var, G.k kVar, G.e eVar, Handler handler) {
        this.f12126b = o0Var;
        this.f12127c = handler;
        this.f12128d = kVar;
        this.f12129e = eVar;
        this.f12142s = new C1888b(d4, d6);
        this.f12144u = new C0007b0(d4.b(CaptureSessionStuckQuirk.class) || d4.b(IncorrectCaptureStateQuirk.class));
        this.f12143t = new i1.n(d6, 25);
        this.f12145v = new K.b(d6, 3);
        this.f12138o = eVar;
    }

    @Override // u.s0
    public final void a(w0 w0Var) {
        Objects.requireNonNull(this.f12130f);
        this.f12130f.a(w0Var);
    }

    @Override // u.s0
    public final void b(w0 w0Var) {
        Objects.requireNonNull(this.f12130f);
        this.f12130f.b(w0Var);
    }

    @Override // u.s0
    public final void c(w0 w0Var) {
        androidx.concurrent.futures.n nVar;
        synchronized (this.f12139p) {
            this.f12142s.a(this.f12140q);
        }
        l("onClosed()");
        synchronized (this.f12125a) {
            try {
                if (this.f12135l) {
                    nVar = null;
                } else {
                    this.f12135l = true;
                    v0.e.f(this.f12132h, "Need to call openCaptureSession before using this API.");
                    nVar = this.f12132h;
                }
            } finally {
            }
        }
        synchronized (this.f12125a) {
            try {
                List list = this.f12134k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((D.X) it.next()).b();
                    }
                    this.f12134k = null;
                }
            } finally {
            }
        }
        this.f12144u.f();
        if (nVar != null) {
            nVar.addListener(new t0(this, w0Var, 1), AbstractC0329u.a());
        }
    }

    @Override // u.s0
    public final void d(w0 w0Var) {
        w0 w0Var2;
        Objects.requireNonNull(this.f12130f);
        synchronized (this.f12125a) {
            try {
                List list = this.f12134k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((D.X) it.next()).b();
                    }
                    this.f12134k = null;
                }
            } finally {
            }
        }
        this.f12144u.f();
        o0 o0Var = this.f12126b;
        Iterator it2 = o0Var.g().iterator();
        while (it2.hasNext() && (w0Var2 = (w0) it2.next()) != this) {
            synchronized (w0Var2.f12125a) {
                try {
                    List list2 = w0Var2.f12134k;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            ((D.X) it3.next()).b();
                        }
                        w0Var2.f12134k = null;
                    }
                } finally {
                }
            }
            w0Var2.f12144u.f();
        }
        synchronized (o0Var.f12062b) {
            ((LinkedHashSet) o0Var.f12065e).remove(this);
        }
        this.f12130f.d(w0Var);
    }

    @Override // u.s0
    public final void e(w0 w0Var) {
        ArrayList arrayList;
        w0 w0Var2;
        w0 w0Var3;
        w0 w0Var4;
        l("Session onConfigured()");
        i1.n nVar = this.f12143t;
        o0 o0Var = this.f12126b;
        synchronized (o0Var.f12062b) {
            arrayList = new ArrayList((LinkedHashSet) o0Var.f12065e);
        }
        ArrayList e6 = this.f12126b.e();
        if (((CaptureSessionOnClosedNotCalledQuirk) nVar.f9994T) != null) {
            LinkedHashSet<w0> linkedHashSet = new LinkedHashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext() && (w0Var4 = (w0) it.next()) != w0Var) {
                linkedHashSet.add(w0Var4);
            }
            for (w0 w0Var5 : linkedHashSet) {
                w0Var5.getClass();
                w0Var5.d(w0Var5);
            }
        }
        Objects.requireNonNull(this.f12130f);
        o0 o0Var2 = this.f12126b;
        synchronized (o0Var2.f12062b) {
            ((LinkedHashSet) o0Var2.f12063c).add(this);
            ((LinkedHashSet) o0Var2.f12065e).remove(this);
        }
        Iterator it2 = o0Var2.g().iterator();
        while (it2.hasNext() && (w0Var3 = (w0) it2.next()) != this) {
            synchronized (w0Var3.f12125a) {
                try {
                    List list = w0Var3.f12134k;
                    if (list != null) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            ((D.X) it3.next()).b();
                        }
                        w0Var3.f12134k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            w0Var3.f12144u.f();
        }
        this.f12130f.e(w0Var);
        if (((CaptureSessionOnClosedNotCalledQuirk) nVar.f9994T) != null) {
            LinkedHashSet<w0> linkedHashSet2 = new LinkedHashSet();
            Iterator it4 = e6.iterator();
            while (it4.hasNext() && (w0Var2 = (w0) it4.next()) != w0Var) {
                linkedHashSet2.add(w0Var2);
            }
            for (w0 w0Var6 : linkedHashSet2) {
                w0Var6.getClass();
                w0Var6.c(w0Var6);
            }
        }
    }

    @Override // u.s0
    public final void f(w0 w0Var) {
        Objects.requireNonNull(this.f12130f);
        this.f12130f.f(w0Var);
    }

    @Override // u.s0
    public final void g(w0 w0Var) {
        androidx.concurrent.futures.n nVar;
        synchronized (this.f12125a) {
            try {
                if (this.f12137n) {
                    nVar = null;
                } else {
                    this.f12137n = true;
                    v0.e.f(this.f12132h, "Need to call openCaptureSession before using this API.");
                    nVar = this.f12132h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVar != null) {
            nVar.addListener(new t0(this, w0Var, 0), AbstractC0329u.a());
        }
    }

    @Override // u.s0
    public final void h(w0 w0Var, Surface surface) {
        Objects.requireNonNull(this.f12130f);
        this.f12130f.h(w0Var, surface);
    }

    public final int i(ArrayList arrayList, C1770j c1770j) {
        CameraCaptureSession.CaptureCallback a3 = this.f12144u.a(c1770j);
        v0.e.f(this.f12131g, "Need to call openCaptureSession before using this API.");
        return ((n2.g) this.f12131g.f9994T).e(arrayList, this.f12128d, a3);
    }

    public final void j() {
        if (!this.f12146w.compareAndSet(false, true)) {
            l("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f12145v.f2180S) {
            try {
                l("Call abortCaptures() before closing session.");
                v0.e.f(this.f12131g, "Need to call openCaptureSession before using this API.");
                ((CameraCaptureSession) ((n2.g) this.f12131g.f9994T).f11324T).abortCaptures();
            } catch (Exception e6) {
                l("Exception when calling abortCaptures()" + e6);
            }
        }
        l("Session call close()");
        this.f12144u.b().addListener(new u0(this, 1), this.f12128d);
    }

    public final void k(CameraCaptureSession cameraCaptureSession) {
        if (this.f12131g == null) {
            this.f12131g = new i1.n(cameraCaptureSession, this.f12127c);
        }
    }

    public final void l(String str) {
        B5.a.b("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    public final boolean m() {
        boolean z2;
        synchronized (this.f12125a) {
            z2 = this.f12132h != null;
        }
        return z2;
    }

    public final ListenableFuture n(CameraDevice cameraDevice, w.t tVar, List list) {
        ListenableFuture f6;
        synchronized (this.f12139p) {
            try {
                ArrayList e6 = this.f12126b.e();
                ArrayList arrayList = new ArrayList();
                Iterator it = e6.iterator();
                while (it.hasNext()) {
                    w0 w0Var = (w0) it.next();
                    arrayList.add(K3.a(new H.e(w0Var.f12144u.b(), w0Var.f12138o, 1500L, 0)));
                }
                H.p i5 = H.l.i(arrayList);
                this.f12141r = i5;
                H.d a3 = H.d.a(i5);
                v0 v0Var = new v0(this, cameraDevice, tVar, list);
                G.k kVar = this.f12128d;
                a3.getClass();
                f6 = H.l.f(H.l.j(a3, v0Var, kVar));
            } catch (Throwable th) {
                throw th;
            }
        }
        return f6;
    }

    public final int o(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        CameraCaptureSession.CaptureCallback a3 = this.f12144u.a(captureCallback);
        v0.e.f(this.f12131g, "Need to call openCaptureSession before using this API.");
        return ((n2.g) this.f12131g.f9994T).t(captureRequest, this.f12128d, a3);
    }

    public final ListenableFuture p(ArrayList arrayList) {
        synchronized (this.f12125a) {
            try {
                if (this.f12136m) {
                    return new H.n(1, new CancellationException("Opener is disabled"));
                }
                H.d a3 = H.d.a(U1.b.c(arrayList, this.f12128d, this.f12129e));
                A.f fVar = new A.f(25, this, arrayList);
                G.k kVar = this.f12128d;
                a3.getClass();
                H.b j = H.l.j(a3, fVar, kVar);
                this.j = j;
                return H.l.f(j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q() {
        boolean z2;
        synchronized (this.f12139p) {
            try {
                if (m()) {
                    this.f12142s.a(this.f12140q);
                } else {
                    H.p pVar = this.f12141r;
                    if (pVar != null) {
                        pVar.cancel(true);
                    }
                }
                try {
                    synchronized (this.f12125a) {
                        try {
                            if (!this.f12136m) {
                                H.d dVar = this.j;
                                r1 = dVar != null ? dVar : null;
                                this.f12136m = true;
                            }
                            z2 = !m();
                        } finally {
                        }
                    }
                } finally {
                    if (r1 != null) {
                        r1.cancel(true);
                    }
                }
            } finally {
            }
        }
        return z2;
    }

    public final void r() {
        v0.e.f(this.f12131g, "Need to call openCaptureSession before using this API.");
        ((CameraCaptureSession) ((n2.g) this.f12131g.f9994T).f11324T).stopRepeating();
    }

    public final i1.n s() {
        this.f12131g.getClass();
        return this.f12131g;
    }
}
