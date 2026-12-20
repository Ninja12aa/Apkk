package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraInternal;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Range<Integer> f13977o = androidx.camera.core.impl.u.f13788a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Size f13979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f13980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CameraInternal f13981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h0.b.d f13983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0.b.a<Surface> f13984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h0.b.d f13985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h0.b.a<Void> f13986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h0.b.a<Void> f13987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f13988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C1425l f13989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public D.e f13990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.camera.core.impl.utils.executor.c f13991n;

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public class a implements R.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h0.b.a f13992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f13993b;

        public a(y0 y0Var, h0.b.a aVar, ListenableFuture listenableFuture) {
            this.f13992a = aVar;
            this.f13993b = listenableFuture;
        }

        @Override // R.c
        public final void onFailure(Throwable th) {
            if (th instanceof e) {
                D0.f.g(null, this.f13993b.cancel(false));
            } else {
                D0.f.g(null, this.f13992a.a(null));
            }
        }

        @Override // R.c
        public final void onSuccess(Void r10) {
            D0.f.g(null, this.f13992a.a(null));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public class b extends O.K {
        public b(Size size, int i10) {
            super(size, i10);
        }

        @Override // O.K
        public final ListenableFuture<Surface> f() {
            return y0.this.f13983f;
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public class c implements R.c<Surface> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ListenableFuture f13995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h0.b.a f13996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f13997c;

        public c(y0 y0Var, ListenableFuture listenableFuture, h0.b.a aVar, String str) {
            this.f13995a = listenableFuture;
            this.f13996b = aVar;
            this.f13997c = str;
        }

        @Override // R.c
        public final void onFailure(Throwable th) {
            boolean z10 = th instanceof CancellationException;
            h0.b.a aVar = this.f13996b;
            if (!z10) {
                aVar.a(null);
            } else {
                D0.f.g(null, aVar.c(new e(p246p8.a.h(this.f13997c, " cancelled.", new StringBuilder()), th)));
            }
        }

        @Override // R.c
        public final void onSuccess(Surface surface) {
            R.g.e(true, this.f13995a, R.g.f6424a, this.f13996b, androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public class d implements R.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D0.a f13998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Surface f13999b;

        public d(y0 y0Var, D0.a aVar, Surface surface) {
            this.f13998a = aVar;
            this.f13999b = surface;
        }

        @Override // R.c
        public final void onFailure(Throwable th) {
            D0.f.g("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof e);
            this.f13998a.accept(new C1424k(1, this.f13999b));
        }

        @Override // R.c
        public final void onSuccess(Void r10) {
            this.f13998a.accept(new C1424k(0, this.f13999b));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static final class e extends RuntimeException {
        public e(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class f {
        public abstract int a();

        public abstract Surface b();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class g {
        public abstract Rect a();

        public abstract int b();

        public abstract Matrix c();

        public abstract int d();

        public abstract boolean e();

        public abstract boolean f();
    }

    public y0(Size size, CameraInternal cameraInternal, F f10, Range<Integer> range, Runnable runnable) {
        this(size, cameraInternal, true, f10, 0, range, runnable);
    }

    public y0(Size size, CameraInternal cameraInternal, Runnable runnable) {
        this(size, cameraInternal, F.f13462d, f13977o, runnable);
    }

    public y0(Size size, CameraInternal cameraInternal, boolean z10, F f10, int i10, Range<Integer> range, Runnable runnable) {
        int i11 = 3;
        this.f13978a = new Object();
        this.f13979b = size;
        this.f13981d = cameraInternal;
        this.f13982e = z10;
        D0.f.a("SurfaceRequest's DynamicRange must always be fully specified.", f10.b());
        this.f13980c = f10;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference(null);
        h0.b.d dVarA = p111h0.b.a(new W7.e(atomicReference, str));
        h0.b.a<Void> aVar = (h0.b.a) atomicReference.get();
        aVar.getClass();
        this.f13987j = aVar;
        AtomicReference atomicReference2 = new AtomicReference(null);
        h0.b.d dVarA2 = p111h0.b.a(new Cc.a(i11, atomicReference2, str));
        this.f13985h = dVarA2;
        a aVar2 = new a(this, aVar, dVarA);
        androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
        R.g.a aVar3 = R.g.f6424a;
        dVarA2.c(new R.g.b(dVarA2, aVar2), bVarA);
        h0.b.a aVar4 = (h0.b.a) atomicReference2.get();
        aVar4.getClass();
        AtomicReference atomicReference3 = new AtomicReference(null);
        h0.b.d dVarA3 = p111h0.b.a(new D.e(i11, atomicReference3, str));
        this.f13983f = dVarA3;
        h0.b.a<Surface> aVar5 = (h0.b.a) atomicReference3.get();
        aVar5.getClass();
        this.f13984g = aVar5;
        b bVar = new b(size, 34);
        this.f13988k = bVar;
        ListenableFuture listenableFutureD = R.g.d(bVar.f5298e);
        dVarA3.c(new R.g.b(dVarA3, new c(this, listenableFutureD, aVar4, str)), androidx.camera.core.impl.utils.executor.a.a());
        listenableFutureD.c(new F.E(this, 12), androidx.camera.core.impl.utils.executor.a.a());
        androidx.camera.core.impl.utils.executor.b bVarA2 = androidx.camera.core.impl.utils.executor.a.a();
        AtomicReference atomicReference4 = new AtomicReference(null);
        h0.b.d dVarA4 = p111h0.b.a(new D.e(4, this, atomicReference4));
        dVarA4.c(new R.g.b(dVarA4, new z0(this, runnable)), bVarA2);
        h0.b.a<Void> aVar6 = (h0.b.a) atomicReference4.get();
        aVar6.getClass();
        this.f13986i = aVar6;
    }

    public final void a(Surface surface, Executor executor, D0.a<f> aVar) {
        if (!surface.isValid()) {
            executor.execute(new A3.c(23, aVar, surface));
            return;
        }
        if (!this.f13984g.a(surface)) {
            h0.b.d dVar = this.f13983f;
            if (!dVar.isCancelled()) {
                D0.f.g(null, dVar.f28629b.isDone());
                try {
                    dVar.get();
                    executor.execute(new A3.d(25, aVar, surface));
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    executor.execute(new A3.f(21, aVar, surface));
                    return;
                }
            }
        }
        d dVar2 = new d(this, aVar, surface);
        R.g.a aVar2 = R.g.f6424a;
        h0.b.d dVar3 = this.f13985h;
        dVar3.c(new R.g.b(dVar3, dVar2), executor);
    }

    public final void b() {
        this.f13984g.c(new O.K.b("Surface request will not complete."));
    }
}
