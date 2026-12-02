package u;

import H.C0111y0;
import O2.AbstractC0161a6;
import O2.E0;
import O2.O0;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import m0.AbstractC1394c;
import y.C1909b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o0 extends k0 {

    /* renamed from: b, reason: collision with root package name */
    public final f0 f13341b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f13342c;

    /* renamed from: d, reason: collision with root package name */
    public final J.i f13343d;

    /* renamed from: e, reason: collision with root package name */
    public final J.c f13344e;

    /* renamed from: f, reason: collision with root package name */
    public S f13345f;

    /* renamed from: g, reason: collision with root package name */
    public io.flutter.plugin.editing.a f13346g;

    /* renamed from: h, reason: collision with root package name */
    public a0.m f13347h;

    /* renamed from: i, reason: collision with root package name */
    public a0.i f13348i;
    public K.d j;

    /* renamed from: o, reason: collision with root package name */
    public final J.c f13353o;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f13355q;

    /* renamed from: r, reason: collision with root package name */
    public K.m f13356r;

    /* renamed from: s, reason: collision with root package name */
    public final C1909b f13357s;

    /* renamed from: t, reason: collision with root package name */
    public final io.flutter.plugin.editing.a f13358t;

    /* renamed from: u, reason: collision with root package name */
    public final R4.s f13359u;

    /* renamed from: v, reason: collision with root package name */
    public final N.b f13360v;

    /* renamed from: a, reason: collision with root package name */
    public final Object f13340a = new Object();

    /* renamed from: k, reason: collision with root package name */
    public List f13349k = null;

    /* renamed from: l, reason: collision with root package name */
    public boolean f13350l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13351m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f13352n = false;

    /* renamed from: p, reason: collision with root package name */
    public final Object f13354p = new Object();

    /* renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f13361w = new AtomicBoolean(false);

    public o0(C0111y0 c0111y0, C0111y0 c0111y02, f0 f0Var, J.i iVar, J.c cVar, Handler handler) {
        this.f13341b = f0Var;
        this.f13342c = handler;
        this.f13343d = iVar;
        this.f13344e = cVar;
        this.f13357s = new C1909b(c0111y0, c0111y02);
        this.f13359u = new R4.s(c0111y0.a(CaptureSessionStuckQuirk.class) || c0111y0.a(IncorrectCaptureStateQuirk.class));
        this.f13358t = new io.flutter.plugin.editing.a(c0111y02);
        this.f13360v = new N.b(c0111y02);
        this.f13353o = cVar;
    }

    @Override // u.k0
    public final void a(o0 o0Var) {
        Objects.requireNonNull(this.f13345f);
        this.f13345f.a(o0Var);
    }

    @Override // u.k0
    public final void b(o0 o0Var) {
        Objects.requireNonNull(this.f13345f);
        this.f13345f.b(o0Var);
    }

    @Override // u.k0
    public final void c(o0 o0Var) {
        a0.m mVar;
        synchronized (this.f13354p) {
            this.f13357s.a(this.f13355q);
        }
        k("onClosed()");
        synchronized (this.f13340a) {
            try {
                if (!this.f13350l) {
                    this.f13350l = true;
                    AbstractC1394c.e("Need to call openCaptureSession before using this API.", this.f13347h);
                    mVar = this.f13347h;
                } else {
                    mVar = null;
                }
            } finally {
            }
        }
        synchronized (this.f13340a) {
            try {
                List list = this.f13349k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((H.Y) it.next()).b();
                    }
                    this.f13349k = null;
                }
            } finally {
            }
        }
        this.f13359u.f();
        if (mVar != null) {
            mVar.f5390L.a(new l0(this, o0Var, 0), O0.a());
        }
    }

    @Override // u.k0
    public final void d(o0 o0Var) {
        o0 o0Var2;
        Objects.requireNonNull(this.f13345f);
        synchronized (this.f13340a) {
            try {
                List list = this.f13349k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((H.Y) it.next()).b();
                    }
                    this.f13349k = null;
                }
            } finally {
            }
        }
        this.f13359u.f();
        f0 f0Var = this.f13341b;
        Iterator it2 = f0Var.k().iterator();
        while (it2.hasNext() && (o0Var2 = (o0) it2.next()) != this) {
            synchronized (o0Var2.f13340a) {
                try {
                    List list2 = o0Var2.f13349k;
                    if (list2 != null) {
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            ((H.Y) it3.next()).b();
                        }
                        o0Var2.f13349k = null;
                    }
                } finally {
                }
            }
            o0Var2.f13359u.f();
        }
        synchronized (f0Var.f13240L) {
            ((LinkedHashSet) f0Var.f13243X).remove(this);
        }
        this.f13345f.d(o0Var);
    }

    @Override // u.k0
    public final void e(o0 o0Var) {
        ArrayList arrayList;
        o0 o0Var2;
        o0 o0Var3;
        o0 o0Var4;
        k("Session onConfigured()");
        io.flutter.plugin.editing.a aVar = this.f13358t;
        f0 f0Var = this.f13341b;
        synchronized (f0Var.f13240L) {
            arrayList = new ArrayList((LinkedHashSet) f0Var.f13243X);
        }
        ArrayList j = this.f13341b.j();
        if (((CaptureSessionOnClosedNotCalledQuirk) aVar.f7823L) != null) {
            LinkedHashSet<o0> linkedHashSet = new LinkedHashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext() && (o0Var4 = (o0) it.next()) != o0Var) {
                linkedHashSet.add(o0Var4);
            }
            for (o0 o0Var5 : linkedHashSet) {
                o0Var5.getClass();
                o0Var5.d(o0Var5);
            }
        }
        Objects.requireNonNull(this.f13345f);
        f0 f0Var2 = this.f13341b;
        synchronized (f0Var2.f13240L) {
            ((LinkedHashSet) f0Var2.f13241M).add(this);
            ((LinkedHashSet) f0Var2.f13243X).remove(this);
        }
        Iterator it2 = f0Var2.k().iterator();
        while (it2.hasNext() && (o0Var3 = (o0) it2.next()) != this) {
            synchronized (o0Var3.f13340a) {
                try {
                    List list = o0Var3.f13349k;
                    if (list != null) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            ((H.Y) it3.next()).b();
                        }
                        o0Var3.f13349k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            o0Var3.f13359u.f();
        }
        this.f13345f.e(o0Var);
        if (((CaptureSessionOnClosedNotCalledQuirk) aVar.f7823L) != null) {
            LinkedHashSet<o0> linkedHashSet2 = new LinkedHashSet();
            Iterator it4 = j.iterator();
            while (it4.hasNext() && (o0Var2 = (o0) it4.next()) != o0Var) {
                linkedHashSet2.add(o0Var2);
            }
            for (o0 o0Var6 : linkedHashSet2) {
                o0Var6.getClass();
                o0Var6.c(o0Var6);
            }
        }
    }

    @Override // u.k0
    public final void f(o0 o0Var) {
        Objects.requireNonNull(this.f13345f);
        this.f13345f.f(o0Var);
    }

    @Override // u.k0
    public final void g(o0 o0Var) {
        a0.m mVar;
        synchronized (this.f13340a) {
            try {
                if (!this.f13352n) {
                    this.f13352n = true;
                    AbstractC1394c.e("Need to call openCaptureSession before using this API.", this.f13347h);
                    mVar = this.f13347h;
                } else {
                    mVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (mVar != null) {
            mVar.f5390L.a(new l0(this, o0Var, 1), O0.a());
        }
    }

    @Override // u.k0
    public final void h(o0 o0Var, Surface surface) {
        Objects.requireNonNull(this.f13345f);
        this.f13345f.h(o0Var, surface);
    }

    public final void i() {
        if (!this.f13361w.compareAndSet(false, true)) {
            k("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f13360v.f2191a) {
            try {
                k("Call abortCaptures() before closing session.");
                AbstractC1394c.e("Need to call openCaptureSession before using this API.", this.f13346g);
                ((CameraCaptureSession) ((io.sentry.util.q) this.f13346g.f7823L).f10417L).abortCaptures();
            } catch (Exception e5) {
                k("Exception when calling abortCaptures()" + e5);
            }
        }
        k("Session call close()");
        this.f13359u.c().a(new n0(this, 1), this.f13343d);
    }

    public final void j(CameraCaptureSession cameraCaptureSession) {
        if (this.f13346g == null) {
            this.f13346g = new io.flutter.plugin.editing.a(cameraCaptureSession, this.f13342c);
        }
    }

    public final void k(String str) {
        E1.x.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    public final boolean l() {
        boolean z3;
        synchronized (this.f13340a) {
            if (this.f13347h != null) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    public final InterfaceFutureC0908a m(CameraDevice cameraDevice, w.s sVar, List list) {
        InterfaceFutureC0908a d6;
        synchronized (this.f13354p) {
            try {
                ArrayList j = this.f13341b.j();
                ArrayList arrayList = new ArrayList();
                Iterator it = j.iterator();
                while (it.hasNext()) {
                    o0 o0Var = (o0) it.next();
                    long j6 = 1500;
                    arrayList.add(AbstractC0161a6.a(new K.e(j6, o0Var.f13359u.c(), o0Var.f13353o)));
                }
                K.m mVar = new K.m(new ArrayList(arrayList), false, O0.a());
                this.f13356r = mVar;
                d6 = K.i.d(K.i.g(K.d.b(mVar), new U1.B(this, cameraDevice, sVar, list), this.f13343d));
            } catch (Throwable th) {
                throw th;
            }
        }
        return d6;
    }

    public final int n(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        CameraCaptureSession.CaptureCallback b6 = this.f13359u.b(captureCallback);
        AbstractC1394c.e("Need to call openCaptureSession before using this API.", this.f13346g);
        return ((io.sentry.util.q) this.f13346g.f7823L).z(captureRequest, this.f13343d, b6);
    }

    public final InterfaceFutureC0908a o(ArrayList arrayList) {
        synchronized (this.f13340a) {
            try {
                if (this.f13351m) {
                    return new K.k(1, new CancellationException("Opener is disabled"));
                }
                K.b g6 = K.i.g(K.d.b(E0.a(arrayList, this.f13343d, this.f13344e)), new m0(this, arrayList), this.f13343d);
                this.j = g6;
                return K.i.d(g6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean p() {
        boolean z3;
        synchronized (this.f13354p) {
            try {
                if (l()) {
                    this.f13357s.a(this.f13355q);
                } else {
                    K.m mVar = this.f13356r;
                    if (mVar != null) {
                        mVar.cancel(true);
                    }
                }
                K.d dVar = null;
                try {
                    synchronized (this.f13340a) {
                        try {
                            if (!this.f13351m) {
                                K.d dVar2 = this.j;
                                if (dVar2 != null) {
                                    dVar = dVar2;
                                }
                                this.f13351m = true;
                            }
                            z3 = !l();
                        } finally {
                        }
                    }
                } finally {
                    if (dVar != null) {
                        dVar.cancel(true);
                    }
                }
            } finally {
            }
        }
        return z3;
    }

    public final io.flutter.plugin.editing.a q() {
        this.f13346g.getClass();
        return this.f13346g;
    }
}
