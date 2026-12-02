package u;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Looper;
import android.util.Range;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1752l f13406a;

    /* renamed from: b, reason: collision with root package name */
    public final J.i f13407b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f13408c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.D f13409d;

    /* renamed from: e, reason: collision with root package name */
    public final w0 f13410e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13411f = false;

    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.lifecycle.D, androidx.lifecycle.B] */
    public x0(C1752l c1752l, v.i iVar, J.i iVar2) {
        v0 v0Var = new v0(this);
        this.f13406a = c1752l;
        this.f13407b = iVar2;
        w0 a6 = a(iVar);
        this.f13410e = a6;
        y0 y0Var = new y0(a6.f(), a6.g());
        this.f13408c = y0Var;
        y0Var.f(1.0f);
        this.f13409d = new androidx.lifecycle.B(L.a.e(y0Var));
        c1752l.l(v0Var);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [u.w0, java.lang.Object, O3.y] */
    public static w0 a(v.i iVar) {
        Range range;
        CameraCharacteristics.Key key;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                range = (Range) iVar.a(key);
            } catch (AssertionError e5) {
                E1.x.n("ZoomControl", "AssertionError, fail to get camera characteristic.", e5);
                range = null;
            }
            if (range != null) {
                return new C1741a(iVar);
            }
        }
        ?? obj = new Object();
        obj.f3285L = null;
        obj.f3287Q = null;
        obj.f3284H = iVar;
        return obj;
    }

    public final void b(a0.i iVar, L.a aVar) {
        L.a e5;
        if (!this.f13411f) {
            synchronized (this.f13408c) {
                this.f13408c.f(1.0f);
                e5 = L.a.e(this.f13408c);
            }
            c(e5);
            iVar.b(new Exception("Camera is not active."));
            return;
        }
        this.f13410e.d(aVar.f1694a, iVar);
        this.f13406a.x();
    }

    public final void c(L.a aVar) {
        Looper myLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        androidx.lifecycle.D d6 = this.f13409d;
        if (myLooper == mainLooper) {
            d6.l(aVar);
        } else {
            d6.i(aVar);
        }
    }
}
