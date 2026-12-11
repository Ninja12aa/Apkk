package E2;

import B.C0028p;
import C0.C0058o;
import F2.InterfaceC0128d;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import java.util.Objects;
import u.A0;
import u.B0;
import u.C0;
import u.C1759b;
import u.C1772l;
import u.g0;
import v.C1800i;

/* loaded from: classes.dex */
public final class p implements InterfaceC0128d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1379a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1380b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1381c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1382d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1383e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1384f;

    public p(C0123d c0123d, D2.c cVar, C0120a c0120a) {
        Objects.requireNonNull(c0123d);
        this.f1384f = c0123d;
        this.f1382d = null;
        this.f1383e = null;
        this.f1379a = false;
        this.f1380b = cVar;
        this.f1381c = c0120a;
    }

    public static B0 c(C1800i c1800i) {
        Range range;
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                range = (Range) c1800i.a(key);
            } catch (AssertionError e6) {
                B5.a.i("ZoomControl", "AssertionError, fail to get camera characteristic.", e6);
                range = null;
            }
            if (range != null) {
                return new C1759b(c1800i);
            }
        }
        C0058o c0058o = new C0058o();
        c0058o.f701T = null;
        c0058o.f703V = null;
        c0058o.f700S = c1800i;
        return c0058o;
    }

    @Override // F2.InterfaceC0128d
    public void a(C2.b bVar) {
        ((C0123d) this.f1384f).f1346n.post(new H.k(this, bVar));
    }

    public void b() {
        androidx.concurrent.futures.k kVar = (androidx.concurrent.futures.k) this.f1383e;
        if (kVar != null) {
            kVar.d(new C0028p("Cancelled by another setExposureCompensationIndex()", 0));
            this.f1383e = null;
        }
        g0 g0Var = (g0) this.f1384f;
        if (g0Var != null) {
            ((C1772l) this.f1380b).y(g0Var);
            this.f1384f = null;
        }
    }

    public void d(I.b bVar) {
        Looper myLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        androidx.lifecycle.E e6 = (androidx.lifecycle.E) this.f1383e;
        if (myLooper == mainLooper) {
            e6.setValue(bVar);
        } else {
            e6.postValue(bVar);
        }
    }

    public void e(C2.b bVar) {
        n nVar = (n) ((C0123d) this.f1384f).j.get((C0120a) this.f1381c);
        if (nVar != null) {
            nVar.n(bVar);
        }
    }

    public p(C1772l c1772l, C1800i c1800i, G.k kVar, int i5) {
        switch (i5) {
            case 2:
                this.f1379a = false;
                A0 a02 = new A0(this);
                this.f1380b = c1772l;
                this.f1381c = kVar;
                B0 c6 = c(c1800i);
                this.f1384f = c6;
                C0 c02 = new C0(c6.f(), c6.j());
                this.f1382d = c02;
                c02.f();
                this.f1383e = new androidx.lifecycle.E(I.b.e(c02));
                c1772l.p(a02);
                break;
            default:
                this.f1379a = false;
                this.f1380b = c1772l;
                this.f1381c = new B4.a(c1800i);
                this.f1382d = kVar;
                break;
        }
    }
}
