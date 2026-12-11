package u;

import X2.AbstractC0329u;
import X2.K3;
import android.hardware.camera2.CameraDevice;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import v.C1802k;

/* loaded from: classes.dex */
public final /* synthetic */ class v0 implements androidx.concurrent.futures.l, H.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ w0 f12118S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ w.t f12119T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ List f12120U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f12121V;

    public /* synthetic */ v0(w0 w0Var, CameraDevice cameraDevice, w.t tVar, List list) {
        this.f12118S = w0Var;
        this.f12121V = cameraDevice;
        this.f12119T = tVar;
        this.f12120U = list;
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        w0 w0Var = this.f12118S;
        CameraDevice cameraDevice = (CameraDevice) this.f12121V;
        w.t tVar = this.f12119T;
        List list = this.f12120U;
        if (w0Var.f12145v.f2180S) {
            Iterator it = w0Var.f12126b.e().iterator();
            while (it.hasNext()) {
                ((w0) it.next()).j();
            }
        }
        w0Var.l("start openCaptureSession");
        synchronized (w0Var.f12125a) {
            try {
                if (w0Var.f12136m) {
                    return new H.n(1, new CancellationException("Opener is disabled"));
                }
                o0 o0Var = w0Var.f12126b;
                synchronized (o0Var.f12062b) {
                    ((LinkedHashSet) o0Var.f12065e).add(w0Var);
                }
                androidx.concurrent.futures.n a3 = K3.a(new v0(w0Var, list, new i1.n(cameraDevice, w0Var.f12127c), tVar));
                w0Var.f12132h = a3;
                H.l.a(a3, new i1.n(15, w0Var), AbstractC0329u.a());
                return H.l.f(w0Var.f12132h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        String str;
        w0 w0Var = this.f12118S;
        List list = this.f12120U;
        i1.n nVar = (i1.n) this.f12121V;
        w.t tVar = this.f12119T;
        synchronized (w0Var.f12125a) {
            synchronized (w0Var.f12125a) {
                synchronized (w0Var.f12125a) {
                    try {
                        List list2 = w0Var.f12134k;
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                ((D.X) it.next()).b();
                            }
                            w0Var.f12134k = null;
                        }
                    } finally {
                    }
                }
                if (!list.isEmpty()) {
                    int i5 = 0;
                    do {
                        try {
                            ((D.X) list.get(i5)).d();
                            i5++;
                        } catch (D.W e6) {
                            for (int i6 = i5 - 1; i6 >= 0; i6--) {
                                ((D.X) list.get(i6)).b();
                            }
                            throw e6;
                        }
                    } while (i5 < list.size());
                }
                w0Var.f12134k = list;
            }
            v0.e.g(w0Var.f12133i == null, "The openCaptureSessionCompleter can only set once!");
            w0Var.f12133i = kVar;
            ((C1802k) nVar.f9994T).a(tVar);
            str = "openCaptureSession[session=" + w0Var + "]";
        }
        return str;
    }

    public /* synthetic */ v0(w0 w0Var, List list, i1.n nVar, w.t tVar) {
        this.f12118S = w0Var;
        this.f12120U = list;
        this.f12121V = nVar;
        this.f12119T = tVar;
    }
}
