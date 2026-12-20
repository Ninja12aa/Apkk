package H;

import E.B;
import E.C;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.C1410z0;
import androidx.camera.camera2.pipe.compat.H0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.V;
import p363we.W;

/* JADX INFO: compiled from: GraphProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LH/p;", "LH/o;", "LH/l;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/e;", "cameraGraphId", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "cameraGraphConfig", "LH/t;", "graphListener3A", "", "Landroidx/camera/camera2/pipe/t$a;", "graphListeners", "Landroidx/camera/camera2/pipe/compat/z0;", "camera2Quirks", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/e;Landroidx/camera/camera2/pipe/CameraGraph$a;LH/t;Ljava/util/List;Landroidx/camera/camera2/pipe/compat/z0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p implements o, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.e f2645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f2646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final m f2647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<C> f2648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final V f2649e;

    public p(@NotNull G.y threads, @NotNull androidx.camera.camera2.pipe.e cameraGraphId, @NotNull CameraGraph.a cameraGraphConfig, @NotNull t graphListener3A, @NotNull List<androidx.camera.camera2.pipe.t.a> graphListeners, @NotNull C1410z0 camera2Quirks) {
        int iMax;
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraGraphId, "cameraGraphId");
        Intrinsics.checkNotNullParameter(cameraGraphConfig, "cameraGraphConfig");
        Intrinsics.checkNotNullParameter(graphListener3A, "graphListener3A");
        Intrinsics.checkNotNullParameter(graphListeners, "graphListeners");
        Intrinsics.checkNotNullParameter(camera2Quirks, "camera2Quirks");
        this.f2645a = cameraGraphId;
        this.f2646b = cameraGraphConfig;
        this.f2648d = cameraGraphConfig.f12453l;
        H0.f12566a.getClass();
        androidx.camera.camera2.pipe.q.a<Boolean> aVar = H0.f12569d;
        Map<?, Object> map = cameraGraphConfig.f12451j;
        Object obj = map.get(aVar);
        Boolean bool = Boolean.TRUE;
        boolean zA = Intrinsics.a(obj, bool);
        Map<?, Object> map2 = cameraGraphConfig.f12454m;
        if (zA || Intrinsics.a(map2.get(aVar), bool)) {
            G.i.f2339a.getClass();
            if (G.i.f2341c) {
                Log.i("CXCP", aVar + " is set to true, ignoring GraphState3A parameters.");
            }
        }
        camera2Quirks.getClass();
        CameraGraph.c graphConfigFlags = cameraGraphConfig.f12458q;
        Intrinsics.checkNotNullParameter(graphConfigFlags, "graphConfigFlags");
        if (camera2Quirks.f13122b.f1386a) {
            iMax = 0;
        } else {
            CameraGraph.RepeatingRequestRequirementsBeforeCapture repeatingRequestRequirementsBeforeCapture = graphConfigFlags.f12464c;
            Set<String> set = C1410z0.f13119d.get(Build.MANUFACTURER);
            int iMax2 = (set == null || !set.contains(Build.DEVICE) || Build.VERSION.SDK_INT >= 34) ? 0 : Math.max(0, 10);
            int i10 = C1410z0.b.f13123a[repeatingRequestRequirementsBeforeCapture.f12441b.ordinal()];
            iMax = repeatingRequestRequirementsBeforeCapture.f12440a;
            if (i10 == 1) {
                iMax = Math.max(iMax2, iMax);
            } else if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        f fVar = iMax != 0 ? new f(iMax) : null;
        ArrayList arrayListV = CollectionsKt.V(p174kotlin.collections.p.h(fVar), graphListeners);
        Object[] elements = {graphListener3A, fVar};
        Intrinsics.checkNotNullParameter(elements, "elements");
        m value = new m(cameraGraphId, map, map2, arrayListV, C2978n.t(elements), threads.f2390a, threads.f2397h);
        this.f2647c = value;
        if (fVar != null) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (fVar.f2547c != null) {
                throw new IllegalStateException("GraphLoop has already been set!");
            }
            fVar.f2547c = value;
            value.n(false);
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Capture processing has been disabled for " + value + " until " + fVar.f2545a + " frames have been completed.");
            }
        }
        this.f2649e = W.a(B.d.f1324b);
    }

    @Override // H.l
    public final void a() {
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " onGraphStopped");
        }
        this.f2649e.setValue(B.d.f1324b);
        this.f2647c.o(null);
        Iterator<C> it = this.f2648d.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // H.l
    public final void b() {
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " onGraphStopping");
        }
        this.f2649e.setValue(B.e.f1325b);
        this.f2647c.o(null);
        Iterator<C> it = this.f2648d.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    @Override // H.l
    public final void c(@NotNull B.a graphStateError) {
        V v10;
        Object value;
        B b10;
        Intrinsics.checkNotNullParameter(graphStateError, "graphStateError");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " onGraphError(" + graphStateError + ')');
        }
        do {
            v10 = this.f2649e;
            value = v10.getValue();
            b10 = (B) value;
        } while (!v10.j(value, ((b10 instanceof B.e) || (b10 instanceof B.d)) ? B.d.f1324b : graphStateError));
        Iterator<C> it = this.f2648d.iterator();
        while (it.hasNext()) {
            it.next().c(graphStateError);
        }
    }

    @Override // H.o
    public final void close() {
        this.f2647c.close();
    }

    @Override // H.l
    public final void d() {
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " onGraphStarting");
        }
        this.f2649e.setValue(B.c.f1323b);
        Iterator<C> it = this.f2648d.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    @Override // H.l
    public final void e(@NotNull q requestProcessor) {
        Intrinsics.checkNotNullParameter(requestProcessor, "requestProcessor");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " onGraphStarted");
        }
        this.f2649e.setValue(B.b.f1322b);
        this.f2647c.o(requestProcessor);
        Iterator<C> it = this.f2648d.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    @Override // H.l
    public final void f(@NotNull q requestProcessor) {
        Intrinsics.checkNotNullParameter(requestProcessor, "requestProcessor");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", this + " onGraphModified");
        }
        this.f2647c.f2608h.c(k.c.f2590a);
    }

    @Override // H.o
    public final boolean q(@NotNull List<androidx.camera.camera2.pipe.t> requests) {
        Object next;
        Intrinsics.checkNotNullParameter(requests, "requests");
        Iterator<T> it = requests.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((androidx.camera.camera2.pipe.t) next).f13407f == null);
        androidx.camera.camera2.pipe.t tVar = (androidx.camera.camera2.pipe.t) next;
        if (tVar == null || this.f2646b.f12445d != null) {
            m mVar = this.f2647c;
            mVar.getClass();
            Intrinsics.checkNotNullParameter(requests, "requests");
            if (mVar.f2608h.c(new k.b(requests))) {
                return true;
            }
            mVar.a(requests);
            return false;
        }
        throw new IllegalStateException(("Cannot submit " + tVar + " with input request " + tVar.f13407f + " to " + this + " because CameraGraph was not configured to support reprocessing").toString());
    }

    @Override // H.o
    public final void r(@Nullable androidx.camera.camera2.pipe.t tVar) {
        m mVar = this.f2647c;
        synchronized (mVar.f2609i) {
            try {
                androidx.camera.camera2.pipe.t tVar2 = mVar.f2612l;
                mVar.f2612l = tVar;
                if (tVar2 != null || tVar != null) {
                    if (tVar != null) {
                        mVar.f2608h.c(new k.f(tVar));
                    } else {
                        mVar.f2608h.c(k.i.f2598a);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (tVar == null) {
            int size = mVar.f2605e.size();
            for (int i10 = 0; i10 < size; i10++) {
                mVar.f2605e.get(i10).g();
            }
        }
    }

    @Override // H.o
    @Nullable
    public final androidx.camera.camera2.pipe.t s() {
        androidx.camera.camera2.pipe.t tVar;
        m mVar = this.f2647c;
        synchronized (mVar.f2609i) {
            tVar = mVar.f2612l;
        }
        return tVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @Override // H.o
    public final void t(@NotNull LinkedHashMap value) {
        Intrinsics.checkNotNullParameter(value, "parameters");
        m mVar = this.f2647c;
        mVar.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (mVar.f2609i) {
            mVar.f2614n = value;
            mVar.f2608h.c(new k.e(mVar.f2613m, value));
            Unit unit = Unit.f31176a;
        }
    }

    @NotNull
    public final String toString() {
        return "GraphProcessor(cameraGraph: " + this.f2645a + ')';
    }

    @Override // H.o
    public final boolean u(@NotNull Map<?, ? extends Object> parameters) {
        androidx.camera.camera2.pipe.t tVar;
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        m mVar = this.f2647c;
        mVar.getClass();
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        synchronized (mVar.f2609i) {
            tVar = mVar.f2612l;
        }
        if (tVar == null) {
            throw new IllegalStateException("Cannot submit parameters without an active repeating request!");
        }
        return mVar.f2608h.c(new k.j(parameters));
    }
}
