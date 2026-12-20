package H;

import E.C0577s;
import E.InterfaceC0570k;
import E.Q;
import E.T;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurfaceGraph.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LH/z;", "LE/T;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "LH/y;", "streamGraphImpl", "LYc/a;", "LE/k;", "cameraController", "LE/s;", "surfaceManager", "", "LE/Q;", "Landroidx/camera/camera2/pipe/media/m;", "imageSources", "<init>", "(LH/y;LYc/a;LE/s;Ljava/util/Map;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z implements T, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final y f2726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Yc.a<InterfaceC0570k> f2727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C0577s f2728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<Q, androidx.camera.camera2.pipe.media.m> f2729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f2730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2734i;

    /* JADX WARN: Multi-variable type inference failed */
    public z(@NotNull y streamGraphImpl, @NotNull Yc.a<InterfaceC0570k> cameraController, @NotNull C0577s surfaceManager, @NotNull Map<Q, ? extends androidx.camera.camera2.pipe.media.m> imageSources) {
        Intrinsics.checkNotNullParameter(streamGraphImpl, "streamGraphImpl");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(surfaceManager, "surfaceManager");
        Intrinsics.checkNotNullParameter(imageSources, "imageSources");
        this.f2726a = streamGraphImpl;
        this.f2727b = cameraController;
        this.f2728c = surfaceManager;
        this.f2729d = imageSources;
        this.f2730e = new Object();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : imageSources.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((androidx.camera.camera2.pipe.media.m) entry.getValue()).getF13299e());
        }
        this.f2731f = linkedHashMap;
        this.f2732g = new LinkedHashMap();
        this.f2733h = true;
    }

    @Override // E.T
    public final void a() {
        synchronized (this.f2730e) {
            try {
                if (this.f2734i) {
                    throw new IllegalStateException("Check failed.");
                }
                for (Surface surface : this.f2731f.values()) {
                    this.f2732g.put(surface, this.f2728c.a(surface));
                }
                this.f2733h = true;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E.T
    public final void b() throws Exception {
        List listI0;
        synchronized (this.f2730e) {
            this.f2733h = false;
            listI0 = CollectionsKt.i0(this.f2732g.values());
            this.f2732g.clear();
        }
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            ((AutoCloseable) it.next()).close();
        }
    }

    public final void c() {
        Map<Q, ? extends Surface> linkedHashMap;
        synchronized (this.f2730e) {
            linkedHashMap = new LinkedHashMap<>();
            loop0: for (y.c cVar : this.f2726a.f2691e) {
                for (androidx.camera.camera2.pipe.k kVar : cVar.f2713n) {
                    Surface surface = (Surface) this.f2731f.get(Q.a(kVar.f13289a));
                    if (surface == null) {
                        if (!(cVar.f2706g != null)) {
                            linkedHashMap = I.f();
                            break loop0;
                        }
                    } else {
                        linkedHashMap.put(Q.a(kVar.f13289a), surface);
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        this.f2727b.get().r(linkedHashMap);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f2730e) {
            if (this.f2734i) {
                return;
            }
            this.f2734i = true;
            this.f2731f.clear();
            List listI0 = CollectionsKt.i0(this.f2732g.values());
            this.f2732g.clear();
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                ((AutoCloseable) it.next()).close();
            }
        }
    }
}
