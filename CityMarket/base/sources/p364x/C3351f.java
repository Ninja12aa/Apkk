package p364x;

import B.b;
import B.d;
import B.i;
import B.k;
import E.C0575p;
import E.InterfaceC0572m;
import G.C0628f;
import G.g;
import G.w;
import O.E;
import O.F;
import O.InterfaceC0968t;
import O.InterfaceC0969u;
import S.j;
import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.C1328n;
import androidx.camera.camera2.pipe.h;
import androidx.camera.core.B;
import androidx.camera.core.C1435w;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.f0;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import dagger.internal.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.SynchronizedLazyImpl;
import kotlin.l;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p246p8.a;
import p316te.C3286j0;
import p316te.H;
import p363we.InterfaceC3325e;

/* JADX INFO: renamed from: x.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraFactoryAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lx/f;", "LO/t;", "LO/t$a;", "LZc/l;", "Landroidx/camera/camera2/pipe/h;", "lazyCameraPipe", "Landroid/content/Context;", "context", "LO/E;", "threadConfig", "Landroidx/camera/camera2/impl/n;", "camera2InteropCallbacks", "Landroidx/camera/core/w;", "availableCamerasSelector", "LS/j;", "streamSpecsCalculator", "Landroidx/camera/core/B;", "cameraXConfig", "<init>", "(LZc/l;Landroid/content/Context;LO/E;Landroidx/camera/camera2/impl/n;Landroidx/camera/core/w;LS/j;Landroidx/camera/core/B;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3351f implements InterfaceC0968t, InterfaceC0968t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final l<h> f37196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final C1435w f37197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final j f37198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final B f37199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C3349d f37200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final z f37201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public Object f37203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Object f37204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f37205j;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [x.f] */
    /* JADX WARN: Type inference failed for: r2v0, types: [Zc.l, Zc.l<? extends androidx.camera.camera2.pipe.h>, Zc.l<androidx.camera.camera2.pipe.h>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    public C3351f(@NotNull l<? extends h> lazyCameraPipe, @NotNull final Context context, @NotNull final E threadConfig, @NotNull final C1328n camera2InteropCallbacks, @Nullable C1435w c1435w, @NotNull j streamSpecsCalculator, @NotNull B cameraXConfig) throws f0 {
        ?? arrayList;
        Intrinsics.checkNotNullParameter(lazyCameraPipe, "lazyCameraPipe");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(threadConfig, "threadConfig");
        Intrinsics.checkNotNullParameter(camera2InteropCallbacks, "camera2InteropCallbacks");
        Intrinsics.checkNotNullParameter(streamSpecsCalculator, "streamSpecsCalculator");
        Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
        this.f37196a = lazyCameraPipe;
        this.f37197b = c1435w;
        this.f37198c = streamSpecsCalculator;
        this.f37199d = cameraXConfig;
        this.f37200e = new C3349d((h) lazyCameraPipe.getValue(), ((h) lazyCameraPipe.getValue()).a());
        SynchronizedLazyImpl synchronizedLazyImplB = m.b(new Function0() { // from class: x.e
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                C0628f c0628f = C0628f.f2334a;
                Trace.beginSection("CameraFactoryAdapter#appComponent");
                new w();
                int i10 = G.B.f2310a;
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                new i();
                C3351f c3351f = this;
                B.j jVar = new B.j(new b(context, threadConfig, c3351f.f37196a.getValue(), camera2InteropCallbacks, c3351f.f37200e, c3351f.f37199d));
                String str = C1306c.f12063a;
                if (h0.e(3, "CXCP")) {
                    String str2 = C1306c.f12063a;
                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                    int i11 = g.f2336b;
                    Log.d(str2, "Created CameraFactoryAdapter in ".concat(a.j(new Object[]{Double.valueOf(jElapsedRealtimeNanos2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)")));
                }
                Trace.endSection();
                return jVar;
            }
        });
        this.f37202g = synchronizedLazyImplB;
        this.f37203h = EmptySet.f31178a;
        this.f37204i = new Object();
        this.f37205j = new AtomicBoolean(false);
        List<C0575p> listB = ((B.a) synchronizedLazyImplB.getValue()).b().b(null);
        if (listB != null) {
            List<C0575p> list = listB;
            arrayList = new ArrayList(q.m(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0575p) it.next()).f1442a);
            }
        } else {
            arrayList = EmptyList.f31207a;
        }
        InterfaceC3325e<List<C0575p>> interfaceC3325eA = this.f37196a.getValue().a().a(null);
        Executor executorA = threadConfig.a();
        Intrinsics.checkNotNullExpressionValue(executorA, "getCameraExecutor(...)");
        this.f37201f = new z(interfaceC3325eA, H.a(C3286j0.a(executorA)), arrayList, context);
        e(arrayList);
    }

    @Override // O.InterfaceC0968t
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final z getF37201f() {
        return this.f37201f;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Collection] */
    @Override // O.InterfaceC0968t
    @NotNull
    public final Set<String> b() {
        synchronized (this.f37204i) {
            if (this.f37205j.get()) {
                return EmptySet.f31178a;
            }
            return new LinkedHashSet((Collection) this.f37203h);
        }
    }

    @Override // O.InterfaceC0968t.a
    @NotNull
    public final List<String> c(@NotNull List<String> cameraIds) {
        Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
        return this.f37205j.get() ? EmptyList.f31207a : CollectionsKt.i0(h(cameraIds));
    }

    @Override // O.InterfaceC0968t
    @NotNull
    public final CameraInternal d(@NotNull String cameraId) throws F {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (this.f37205j.get()) {
            throw new F("CameraFactory has been shut down.");
        }
        k kVarC = ((B.a) this.f37202g.getValue()).c();
        C0575p.b(cameraId);
        kVarC.f223b = new d(cameraId, null);
        j jVar = this.f37198c;
        jVar.getClass();
        kVarC.f224c = jVar;
        c.a(kVarC.f223b, d.class);
        c.a(kVarC.f224c, j.class);
        return (CameraInternal) new B.m(kVarC.f222a, kVarC.f223b, kVarC.f224c).f260z.get();
    }

    @Override // O.InterfaceC0970v
    public final void e(@NotNull List<String> cameraIds) throws f0 {
        Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
        if (this.f37205j.get()) {
            return;
        }
        LinkedHashSet linkedHashSetH = h(cameraIds);
        synchronized (this.f37204i) {
            try {
                if (this.f37205j.get()) {
                    return;
                }
                if (Intrinsics.a(this.f37203h, linkedHashSetH)) {
                    return;
                }
                String str = C1306c.f12063a;
                if (h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "Updated available camera list: " + this.f37203h + " -> " + linkedHashSetH);
                }
                this.f37203h = linkedHashSetH;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // O.InterfaceC0968t
    @NotNull
    public final B.a f() {
        return (B.a) this.f37202g.getValue();
    }

    @Override // O.InterfaceC0968t
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final C3349d getF37200e() {
        return this.f37200e;
    }

    public final LinkedHashSet h(List list) throws f0 {
        String strA;
        C.b.a aVar = C.b.f886a;
        SynchronizedLazyImpl synchronizedLazyImpl = this.f37202g;
        B.a cameraAppComponent = (B.a) synchronizedLazyImpl.getValue();
        List<String> availableCameraIds = CollectionsKt.i0(list);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(cameraAppComponent, "cameraAppComponent");
        Intrinsics.checkNotNullParameter(availableCameraIds, "cameraIdList");
        j streamSpecsCalculator = this.f37198c;
        Intrinsics.checkNotNullParameter(streamSpecsCalculator, "streamSpecsCalculator");
        try {
            ArrayList arrayList = new ArrayList();
            InterfaceC0572m interfaceC0572mB = cameraAppComponent.b();
            C1435w c1435w = this.f37197b;
            if (c1435w != null) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                try {
                    strA = C.b.a.a(interfaceC0572mB, c1435w.b());
                } catch (IllegalStateException e10) {
                    String str = C1306c.f12063a;
                    if (h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "Unable to get Metadata for cameraID 0 and/or 1", e10);
                    }
                    strA = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str2 : availableCameraIds) {
                    if (!Intrinsics.a(str2, strA)) {
                        k kVarC = cameraAppComponent.c();
                        C0575p.b(str2);
                        kVarC.f223b = new d(str2, defaultConstructorMarker);
                        streamSpecsCalculator.getClass();
                        kVarC.f224c = streamSpecsCalculator;
                        c.a(kVarC.f223b, d.class);
                        c.a(kVarC.f224c, j.class);
                        InterfaceC0969u interfaceC0969uP = ((CameraInternal) new B.m(kVarC.f222a, kVarC.f223b, kVarC.f224c).f260z.get()).getF37226b();
                        Intrinsics.checkNotNullExpressionValue(interfaceC0969uP, "getCameraInfoInternal(...)");
                        arrayList2.add(interfaceC0969uP);
                    }
                }
                List<InterfaceC1433u> listA = c1435w.a(arrayList2);
                Intrinsics.checkNotNullExpressionValue(listA, "filter(...)");
                for (InterfaceC1433u interfaceC1433u : listA) {
                    Intrinsics.d(interfaceC1433u, "null cannot be cast to non-null type androidx.camera.core.impl.CameraInfoInternal");
                    String strG = ((InterfaceC0969u) interfaceC1433u).g();
                    Intrinsics.checkNotNullExpressionValue(strG, "getCameraId(...)");
                    arrayList.add(strG);
                }
                availableCameraIds = arrayList;
            }
            InterfaceC0572m cameraDevices = ((B.a) synchronizedLazyImpl.getValue()).b();
            int i10 = C.a.f885a;
            Intrinsics.checkNotNullParameter(cameraDevices, "cameraDevices");
            Intrinsics.checkNotNullParameter(availableCameraIds, "availableCameraIds");
            ArrayList arrayList3 = new ArrayList();
            for (String str3 : availableCameraIds) {
                if (Intrinsics.a(str3, "0") || Intrinsics.a(str3, "1")) {
                    arrayList3.add(str3);
                } else if (C.a.a(str3, cameraDevices)) {
                    arrayList3.add(str3);
                } else {
                    String str4 = C1306c.f12063a;
                    if (h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "Camera " + str3 + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                    }
                }
            }
            return new LinkedHashSet(arrayList3);
        } catch (IllegalStateException e11) {
            String str5 = C1306c.f12063a;
            if (h0.e(6, "CXCP")) {
                Log.e(C1306c.f12063a, "Error while accessing info about cameras.", e11);
            }
            throw new f0(e11);
        }
    }

    @Override // O.InterfaceC0968t
    public final void shutdown() {
        if (this.f37205j.getAndSet(true)) {
            return;
        }
        C3349d c3349d = this.f37200e;
        c3349d.f37184a = null;
        c3349d.f37191h = false;
        synchronized (c3349d.f37186c) {
            c3349d.f37187d = null;
            EmptySet emptySet = EmptySet.f31178a;
            I.f();
            c3349d.f37188e = EmptyList.f31207a;
            c3349d.f37190g = 0;
            c3349d.f37189f.clear();
            Unit unit = Unit.f31176a;
        }
        this.f37201f.e();
        if (this.f37196a.a()) {
            this.f37196a.getValue().shutdown();
        }
    }
}
