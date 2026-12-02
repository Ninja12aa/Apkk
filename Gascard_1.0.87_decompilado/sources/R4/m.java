package R4;

import B.C;
import B.G;
import B.q0;
import B.t0;
import H.AbstractC0068c0;
import H.B;
import H.C0065b;
import H.C0067c;
import H.C0090n0;
import H.C0099s0;
import O2.A7;
import O2.AbstractC0379w5;
import P5.V;
import android.app.Activity;
import android.graphics.PointF;
import android.hardware.display.DisplayManager;
import android.os.Trace;
import androidx.lifecycle.InterfaceC0722u;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import q4.InterfaceC1622a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: w, reason: collision with root package name */
    public static final i f3948w = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Activity f3949a;

    /* renamed from: b, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.l f3950b;

    /* renamed from: c, reason: collision with root package name */
    public final o f3951c;

    /* renamed from: d, reason: collision with root package name */
    public final n f3952d;

    /* renamed from: e, reason: collision with root package name */
    public final e f3953e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f3954f;

    /* renamed from: g, reason: collision with root package name */
    public V.f f3955g;

    /* renamed from: h, reason: collision with root package name */
    public V.b f3956h;

    /* renamed from: i, reason: collision with root package name */
    public t0 f3957i;
    public TextureRegistry$SurfaceProducer j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC1622a f3958k;

    /* renamed from: l, reason: collision with root package name */
    public List f3959l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3960m;

    /* renamed from: n, reason: collision with root package name */
    public l f3961n;

    /* renamed from: o, reason: collision with root package name */
    public ExecutorService f3962o;

    /* renamed from: p, reason: collision with root package name */
    public List f3963p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3964q;

    /* renamed from: r, reason: collision with root package name */
    public S4.c f3965r;

    /* renamed from: s, reason: collision with root package name */
    public long f3966s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3967t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f3968u;

    /* renamed from: v, reason: collision with root package name */
    public final g f3969v;

    public m(Activity activity, io.flutter.embedding.engine.renderer.l lVar, o oVar, n nVar, e eVar) {
        V v6 = new V(1, f3948w, i.class, "defaultBarcodeScannerFactory", "defaultBarcodeScannerFactory(Lcom/google/mlkit/vision/barcode/BarcodeScannerOptions;)Lcom/google/mlkit/vision/barcode/BarcodeScanner;", 0, 0, 1);
        G5.i.f("textureRegistry", lVar);
        this.f3949a = activity;
        this.f3950b = lVar;
        this.f3951c = oVar;
        this.f3952d = nVar;
        this.f3953e = eVar;
        this.f3954f = v6;
        try {
            C0090n0 p6 = C0090n0.p(A7.a());
            new F3.f(p6);
            p6.r(C.f89Z, 6);
            V.f fVar = V.f.f4553b;
            C c6 = new C(C0099s0.c(p6));
            Trace.beginSection(AbstractC0379w5.d("CX:configureInstance"));
            try {
                V.f.f4553b.f4554a.e(c6);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (IllegalStateException unused) {
        }
        this.f3962o = Executors.newSingleThreadExecutor();
        this.f3965r = S4.c.NO_DUPLICATES;
        this.f3966s = 250L;
        this.f3969v = new g(this);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [B.q0, java.lang.Object] */
    public final void a(float f2, float f6) {
        V.b bVar = this.f3956h;
        if (bVar != null) {
            if (0.0f <= f2 && f2 <= 1.0f && 0.0f <= f6 && f6 <= 1.0f) {
                PointF pointF = new PointF(f2 / 1.0f, f6 / 1.0f);
                float f7 = pointF.x;
                float f8 = pointF.y;
                ?? obj = new Object();
                obj.f297a = f7;
                obj.f298b = f8;
                ((C0065b) bVar.e()).f(new G(new G((q0) obj)));
                return;
            }
            throw new IllegalArgumentException("Focus coordinates must be between 0.0 and 1.0");
        }
        throw new x();
    }

    public final void b(double d6) {
        if (d6 <= 1.0d && d6 >= 0.0d) {
            V.b bVar = this.f3956h;
            if (bVar != null) {
                B e5 = bVar.e();
                if (e5 != null) {
                    ((C0065b) e5).d((float) d6);
                    return;
                }
                return;
            }
            throw new x();
        }
        throw new w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(boolean z3) {
        H.C a6;
        if (!z3 && !this.f3968u && this.f3956h == null && this.f3957i == null) {
            throw new c();
        }
        this.f3953e.disable();
        l lVar = this.f3961n;
        Activity activity = this.f3949a;
        if (lVar != null) {
            Object systemService = activity.getApplicationContext().getSystemService("display");
            G5.i.d("null cannot be cast to non-null type android.hardware.display.DisplayManager", systemService);
            ((DisplayManager) systemService).unregisterDisplayListener(this.f3961n);
            this.f3961n = null;
        }
        G5.i.d("null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner", activity);
        InterfaceC0722u interfaceC0722u = (InterfaceC0722u) activity;
        V.b bVar = this.f3956h;
        if (bVar != null && (a6 = bVar.a()) != null) {
            H.C c6 = ((C0067c) a6).f1276b;
            c6.e().k(interfaceC0722u);
            c6.m().k(interfaceC0722u);
            ((AbstractC0068c0) a6).f1278a.n().k(interfaceC0722u);
        }
        V.f fVar = this.f3955g;
        if (fVar != null) {
            fVar.f4554a.p();
        }
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer = this.j;
        if (textureRegistry$SurfaceProducer != null) {
            textureRegistry$SurfaceProducer.release();
        }
        this.j = null;
        InterfaceC1622a interfaceC1622a = this.f3958k;
        if (interfaceC1622a != null) {
            ((u4.c) interfaceC1622a).close();
        }
        this.f3958k = null;
        this.f3959l = null;
        this.f3962o.shutdown();
        this.f3962o = Executors.newSingleThreadExecutor();
    }
}
