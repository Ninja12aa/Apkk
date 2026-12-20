package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import E.InterfaceC0569j;
import E.InterfaceC0570k;
import F.C0617b;
import F.InterfaceC0616a;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: Camera2Backend.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B;\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/camera/camera2/pipe/compat/K;", "Landroidx/camera/camera2/pipe/b;", "Landroidx/camera/camera2/pipe/compat/Q$d;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/compat/o0;", "camera2DeviceCache", "Landroidx/camera/camera2/pipe/compat/x0;", "camera2MetadataCache", "Landroidx/camera/camera2/pipe/compat/s0;", "camera2DeviceManager", "LF/a;", "camera2CameraControllerComponent", "Landroid/content/Context;", "cameraPipeContext", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/compat/o0;Landroidx/camera/camera2/pipe/compat/x0;Landroidx/camera/camera2/pipe/compat/s0;LF/a;Landroid/content/Context;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class K implements androidx.camera.camera2.pipe.b, Q.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G.y f12577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1389o0 f12578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C1406x0 f12579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final InterfaceC1396s0 f12580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final InterfaceC0616a f12581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Object f12582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f12583g;

    /* JADX INFO: compiled from: Camera2Backend.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2Backend", f = "Camera2Backend.kt", l = {111, 129}, m = "isConfigSupported-NpXggIU", v = 1)
    public static final class a extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CameraGraph.a f12584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p016b0.d f12585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f12586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f12587d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12589f;

        public a(p045cd.b<? super a> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12587d = obj;
            this.f12589f |= Integer.MIN_VALUE;
            return K.this.b(null, this);
        }
    }

    public K(@NotNull G.y threads, @NotNull C1389o0 camera2DeviceCache, @NotNull C1406x0 camera2MetadataCache, @NotNull InterfaceC1396s0 camera2DeviceManager, @NotNull InterfaceC0616a camera2CameraControllerComponent, @NotNull Context cameraPipeContext) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(camera2DeviceCache, "camera2DeviceCache");
        Intrinsics.checkNotNullParameter(camera2MetadataCache, "camera2MetadataCache");
        Intrinsics.checkNotNullParameter(camera2DeviceManager, "camera2DeviceManager");
        Intrinsics.checkNotNullParameter(camera2CameraControllerComponent, "camera2CameraControllerComponent");
        Intrinsics.checkNotNullParameter(cameraPipeContext, "cameraPipeContext");
        this.f12577a = threads;
        this.f12578b = camera2DeviceCache;
        this.f12579c = camera2MetadataCache;
        this.f12580d = camera2DeviceManager;
        this.f12581e = camera2CameraControllerComponent;
        this.f12582f = new Object();
        this.f12583g = new LinkedHashSet();
    }

    @Override // androidx.camera.camera2.pipe.b
    @NotNull
    public final androidx.camera.camera2.pipe.g a(@NotNull String cameraId) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        return this.f12579c.a(cameraId);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0175  */
    /* JADX WARN: Code duplicated, block: B:63:0x017c  */
    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    /* JADX WARN: Code duplicated, block: B:68:0x018f  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0189 A[SYNTHETIC] */
    @Override // androidx.camera.camera2.pipe.b
    @Nullable
    public final Object b(@NotNull CameraGraph.a aVar, @NotNull p045cd.b<? super androidx.camera.camera2.pipe.o> bVar) {
        a aVar2;
        String str;
        p016b0.d dVar;
        CameraGraph.a aVar3;
        SessionConfiguration sessionConfig;
        boolean zEquals;
        OutputConfiguration outputConfiguration;
        InterfaceC1400u0 interfaceC1400u0;
        CaptureRequest.Builder builderA;
        Integer num;
        Object key;
        Object value;
        CaptureRequest.Key key2;
        CameraGraph.a aVar4 = aVar;
        if (bVar instanceof a) {
            aVar2 = (a) bVar;
            int i10 = aVar2.f12589f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f12589f = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(bVar);
            }
        } else {
            aVar2 = new a(bVar);
        }
        Object objB = aVar2.f12587d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f12589f;
        C1389o0 c1389o0 = this.f12578b;
        int i12 = 1;
        boolean z10 = false;
        if (i11 != 0) {
            if (i11 == 1) {
                aVar4 = aVar2.f12584a;
                kotlin.q.b(objB);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sessionConfig = C0.e.h(aVar2.f12586c);
                dVar = aVar2.f12585b;
                aVar3 = aVar2.f12584a;
                kotlin.q.b(objB);
            }
            interfaceC1400u0 = (InterfaceC1400u0) objB;
            if (interfaceC1400u0 != null) {
                builderA = interfaceC1400u0.a(aVar3.f12447f);
            } else {
                builderA = null;
            }
            if (builderA != null) {
                for (Map.Entry<?, Object> entry : aVar3.f12448g.entrySet()) {
                    key = entry.getKey();
                    value = entry.getValue();
                    if (key instanceof CaptureRequest.Key) {
                        key2 = (CaptureRequest.Key) key;
                    } else {
                        key2 = null;
                    }
                    if (key2 != null) {
                        builderA.set(key2, value);
                    }
                }
                CaptureRequest params = builderA.build();
                Intrinsics.checkNotNullExpressionValue(params, "build(...)");
                int i13 = C1403w.f13083a;
                Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
                Intrinsics.checkNotNullParameter(params, "params");
                sessionConfig.setSessionParameters(params);
            }
            if (dVar != null) {
                num = new Integer(dVar.a(sessionConfig).f16184a);
            } else {
                num = null;
            }
            if (num != null) {
                return androidx.camera.camera2.pipe.o.a(num.intValue());
            }
            androidx.camera.camera2.pipe.o.f13352b.getClass();
            return androidx.camera.camera2.pipe.o.a(0);
        }
        kotlin.q.b(objB);
        if (Build.VERSION.SDK_INT < 35) {
            androidx.camera.camera2.pipe.o.f13352b.getClass();
            return androidx.camera.camera2.pipe.o.a(0);
        }
        String str2 = aVar4.f12442a;
        aVar2.f12584a = aVar4;
        aVar2.f12589f = 1;
        objB = c1389o0.b(str2, aVar2);
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        p016b0.d dVar2 = (p016b0.d) objB;
        int i14 = aVar4.f12449h;
        CameraGraph.d.f12474b.getClass();
        if (CameraGraph.d.a(i14, 0)) {
            i12 = 0;
        } else if (!CameraGraph.d.a(i14, CameraGraph.d.f12475c)) {
            boolean zA = CameraGraph.d.a(i14, CameraGraph.d.f12476d);
            i12 = aVar4.f12449h;
            if (zA) {
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "Unsupported session mode: " + ((Object) CameraGraph.d.b(i12)));
                }
                androidx.camera.camera2.pipe.o.f13352b.getClass();
                return androidx.camera.camera2.pipe.o.a(0);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<androidx.camera.camera2.pipe.k.a> it = aVar4.f12443b.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str = aVar4.f12442a;
            if (!zHasNext) {
                break;
            }
            for (androidx.camera.camera2.pipe.s.a aVar5 : it.next().f13292a) {
                C1395s.a aVar6 = C1395s.f13051b;
                Integer numValueOf = Integer.valueOf(aVar5.f13368b);
                androidx.camera.camera2.pipe.s.d.f13383a.getClass();
                androidx.camera.camera2.pipe.s.d dVar3 = androidx.camera.camera2.pipe.s.d.f13387e;
                String str3 = aVar5.f13369c;
                if (str3 == null) {
                    zEquals = z10;
                } else {
                    int i15 = C0575p.f1441b;
                    zEquals = str3.equals(str);
                }
                Iterator<androidx.camera.camera2.pipe.k.a> it2 = it;
                C1395s c1395sA = C1395s.a.a(aVar6, null, numValueOf, dVar3, aVar5.f13370d, aVar5.f13371e, aVar5.f13372f, aVar5.f13373g, aVar5.f13375i, aVar5.f13367a, false, 0, !zEquals ? str3 : null, 1536);
                if (c1395sA != null && (outputConfiguration = (OutputConfiguration) c1395sA.l(p174kotlin.jvm.internal.J.f31221a.b(OutputConfiguration.class))) != null) {
                    linkedHashSet.add(outputConfiguration);
                }
                it = it2;
                z10 = false;
            }
        }
        List outputs = CollectionsKt.i0(linkedHashSet);
        int i16 = E.f12543a;
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        SessionConfiguration sessionConfigurationC = Bc.b.c(i12, outputs);
        aVar2.f12584a = aVar4;
        aVar2.f12585b = dVar2;
        aVar2.f12586c = sessionConfigurationC;
        aVar2.f12589f = 2;
        Object objC = c1389o0.c(str, aVar2);
        if (objC == coroutineSingletons) {
            return coroutineSingletons;
        }
        dVar = dVar2;
        objB = objC;
        aVar3 = aVar4;
        sessionConfig = sessionConfigurationC;
        interfaceC1400u0 = (InterfaceC1400u0) objB;
        if (interfaceC1400u0 != null) {
            builderA = interfaceC1400u0.a(aVar3.f12447f);
        } else {
            builderA = null;
        }
        if (builderA != null) {
            while (r2.hasNext()) {
                key = entry.getKey();
                value = entry.getValue();
                if (key instanceof CaptureRequest.Key) {
                    key2 = (CaptureRequest.Key) key;
                } else {
                    key2 = null;
                }
                if (key2 != null) {
                    builderA.set(key2, value);
                }
            }
            CaptureRequest params2 = builderA.build();
            Intrinsics.checkNotNullExpressionValue(params2, "build(...)");
            int i17 = C1403w.f13083a;
            Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
            Intrinsics.checkNotNullParameter(params2, "params");
            sessionConfig.setSessionParameters(params2);
        }
        if (dVar != null) {
            num = new Integer(dVar.a(sessionConfig).f16184a);
        } else {
            num = null;
        }
        if (num != null) {
            return androidx.camera.camera2.pipe.o.a(num.intValue());
        }
        androidx.camera.camera2.pipe.o.f13352b.getClass();
        return androidx.camera.camera2.pipe.o.a(0);
    }

    @Override // androidx.camera.camera2.pipe.b
    @Nullable
    public final Set<Set<C0575p>> c() {
        C1389o0 c1389o0 = this.f12578b;
        if (Build.VERSION.SDK_INT < 30) {
            c1389o0.getClass();
            return EmptySet.f31178a;
        }
        synchronized (c1389o0.f13019f) {
        }
        CameraManager cameraManager = c1389o0.f13014a.get();
        try {
            Intrinsics.c(cameraManager);
            int i10 = C1407y.f13108a;
            Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
            Set<Set> concurrentCameraIds = cameraManager.getConcurrentCameraIds();
            Intrinsics.checkNotNullExpressionValue(concurrentCameraIds, "getConcurrentCameraIds(...)");
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "Loaded ConcurrentCameraIdsSet " + concurrentCameraIds);
            }
            ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(concurrentCameraIds, 10));
            for (Set<String> set : concurrentCameraIds) {
                ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(set, 10));
                for (String str : set) {
                    C0575p.b(str);
                    arrayList2.add(C0575p.a(str));
                }
                arrayList.add(CollectionsKt.l0(arrayList2));
            }
            return CollectionsKt.l0(arrayList);
        } catch (CameraAccessException e10) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to query CameraManager#getConcurrentStreamingCameraIds", e10);
            }
            return null;
        }
    }

    @Override // androidx.camera.camera2.pipe.b
    @NotNull
    public final void d() {
        Intrinsics.checkNotNullParameter("CXCP-Camera2", "value");
    }

    @Override // androidx.camera.camera2.pipe.b
    @NotNull
    public final InterfaceC0570k e(@NotNull InterfaceC0569j cameraContext, @NotNull androidx.camera.camera2.pipe.e graphId, @NotNull CameraGraph.a graphConfig, @NotNull H.p graphListener, @NotNull androidx.camera.camera2.pipe.v streamGraph, @NotNull E.T surfaceTracker) {
        Intrinsics.checkNotNullParameter(cameraContext, "cameraContext");
        Intrinsics.checkNotNullParameter(graphId, "graphId");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(surfaceTracker, "surfaceTracker");
        InterfaceC0616a interfaceC0616a = this.f12581e;
        C0617b c0617b = new C0617b(this, graphId, graphConfig, graphListener, (H.y) streamGraph, surfaceTracker, this);
        F.p pVar = (F.p) interfaceC0616a;
        pVar.getClass();
        Q q10 = new F.q(pVar.f1856a, c0617b).f1867k.get();
        synchronized (this.f12582f) {
            this.f12583g.add(q10);
        }
        return q10;
    }

    @Override // androidx.camera.camera2.pipe.b
    @NotNull
    public final InterfaceC3325e<List<C0575p>> f() {
        return this.f12578b.f13024k;
    }

    @Override // androidx.camera.camera2.pipe.b
    @Nullable
    public final ArrayList g() {
        ArrayList arrayList;
        C1389o0 c1389o0 = this.f12578b;
        synchronized (c1389o0.f13019f) {
            arrayList = c1389o0.f13020g;
        }
        return arrayList != null ? arrayList : c1389o0.d();
    }

    @Override // androidx.camera.camera2.pipe.compat.Q.d
    public final void h(@NotNull InterfaceC0570k cameraController) {
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", cameraController + " finalized");
        }
        synchronized (this.f12582f) {
            this.f12583g.remove(cameraController);
        }
    }

    @Override // androidx.camera.camera2.pipe.b
    @NotNull
    public final p316te.N i() {
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Camera2Backend#shutdownAsync");
        }
        p316te.H.b(this.f12578b.f13018e);
        return C3279g.d(this.f12577a.f2390a, null, null, new L(this, null), 3);
    }
}
