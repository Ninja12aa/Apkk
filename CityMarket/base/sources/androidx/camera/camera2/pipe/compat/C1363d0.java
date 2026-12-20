package androidx.camera.camera2.pipe.compat;

import G.C0628f;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Handler;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CaptureSequenceProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018Ba\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/camera/camera2/pipe/compat/d0;", "Landroidx/camera/camera2/pipe/m;", "Landroid/hardware/camera2/CaptureRequest;", "Landroidx/camera/camera2/pipe/compat/c0;", "Landroidx/camera/camera2/pipe/compat/C0;", "session", "LG/y;", "threads", "LE/N;", "template", "", "LE/Q;", "Landroid/view/Surface;", "streamToSurfaceMap", "LE/H;", "outputToSurfaceMap", "Landroidx/camera/camera2/pipe/v;", "streamGraph", "LE/S;", "strictMode", "", "awaitRepeatingRequestOnDisconnect", "<init>", "(Landroidx/camera/camera2/pipe/compat/C0;LG/y;ILjava/util/Map;Ljava/util/Map;Landroidx/camera/camera2/pipe/v;LE/S;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1363d0 implements androidx.camera.camera2.pipe.m<CaptureRequest, C1360c0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0 f12838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G.y f12839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<E.Q, Surface> f12841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<E.H, Surface> f12842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.v f12843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final E.S f12844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f12845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final Object f12847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public C1360c0 f12849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.media.c f12850m;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.d0$a */
    /* JADX INFO: compiled from: Camera2CaptureSequenceProcessor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/compat/d0$a;", "", "<init>", "()V", "", "WAIT_FOR_REPEATING_TIMEOUT_MS", "J", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private C1363d0(C0 session, G.y threads, int i10, Map<E.Q, ? extends Surface> streamToSurfaceMap, Map<E.H, ? extends Surface> outputToSurfaceMap, androidx.camera.camera2.pipe.v streamGraph, E.S strictMode, boolean z10) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(streamToSurfaceMap, "streamToSurfaceMap");
        Intrinsics.checkNotNullParameter(outputToSurfaceMap, "outputToSurfaceMap");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(strictMode, "strictMode");
        this.f12838a = session;
        this.f12839b = threads;
        this.f12840c = i10;
        this.f12841d = streamToSurfaceMap;
        this.f12842e = outputToSurfaceMap;
        this.f12843f = streamGraph;
        this.f12844g = strictMode;
        this.f12845h = z10;
        this.f12846i = C1372g0.f12900a.b();
        this.f12847j = new Object();
        androidx.camera.camera2.pipe.media.c cVarA = null;
        if (!streamGraph.c().isEmpty()) {
            androidx.camera.camera2.pipe.p pVar = (androidx.camera.camera2.pipe.p) CollectionsKt.I(streamGraph.c());
            Surface inputSurface = session.getInputSurface();
            if (inputSurface == null) {
                throw new IllegalStateException("inputSurface is required to create instance of imageWriter.");
            }
            try {
                androidx.camera.camera2.pipe.media.c.a aVar = androidx.camera.camera2.pipe.media.c.f13322d;
                int f2697a = pVar.getF2697a();
                int f2698b = pVar.getF2698b();
                E.P pA = E.P.a(pVar.getF2699c());
                Handler handlerA = threads.a();
                aVar.getClass();
                cVarA = androidx.camera.camera2.pipe.media.c.a.a(inputSurface, f2697a, f2698b, pA, handlerA);
            } catch (RuntimeException e10) {
                G.i.f2339a.getClass();
                if (G.i.f2343e) {
                    Log.e("CXCP", "Failed to create ImageWriter for session " + this.f12838a + "! Reprocessing will not be supported!", e10);
                }
            }
            if (cVarA != null) {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Created ImageWriter " + cVarA + " for session " + this.f12838a);
                }
            }
        }
        this.f12850m = cVarA;
    }

    public /* synthetic */ C1363d0(C0 c10, G.y yVar, int i10, Map map, Map map2, androidx.camera.camera2.pipe.v vVar, E.S s10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c10, yVar, i10, map, map2, vVar, s10, (i11 & 128) != 0 ? false : z10, null);
    }

    public /* synthetic */ C1363d0(C0 c10, G.y yVar, int i10, Map map, Map map2, androidx.camera.camera2.pipe.v vVar, E.S s10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c10, yVar, i10, map, map2, vVar, s10, z10);
    }

    public static final void a(C1363d0 c1363d0, C1360c0 c1360c0) {
        c1363d0.getClass();
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Waiting for the last repeating request sequence: " + c1360c0);
        }
        if (((Unit) c1363d0.f12839b.b(2000L, new C1366e0(c1360c0, null))) == null && G.i.f2343e) {
            Log.e("CXCP", c1363d0 + "#close: awaitStarted on last repeating request timed out, lastSingleRepeatingRequestSequence = " + c1360c0);
        }
    }

    public final void b() {
        C1360c0 c1360c0;
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(this + "#disconnect");
            synchronized (this.f12847j) {
                try {
                    if (this.f12848k) {
                        c1360c0 = null;
                    } else {
                        this.f12848k = true;
                        androidx.camera.camera2.pipe.media.c cVar = this.f12850m;
                        if (cVar != null) {
                            cVar.close();
                        }
                        Surface inputSurface = this.f12838a.getInputSurface();
                        if (inputSurface != null) {
                            inputSurface.release();
                        }
                        c1360c0 = this.f12849l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f12845h && c1360c0 != null) {
                a(this, c1360c0);
            }
            Unit unit = Unit.f31176a;
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // androidx.camera.camera2.pipe.m
    public final void i() {
        synchronized (this.f12847j) {
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", this + "#abortCaptures");
                }
                this.f12838a.i();
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f A[Catch: all -> 0x0036, TryCatch #0 {, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0017, B:14:0x003b, B:16:0x0044, B:18:0x004a, B:20:0x004f, B:22:0x0053, B:23:0x0055, B:24:0x0062, B:25:0x006f, B:27:0x0073, B:28:0x007c), top: B:33:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[Catch: all -> 0x0036, TryCatch #0 {, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0017, B:14:0x003b, B:16:0x0044, B:18:0x004a, B:20:0x004f, B:22:0x0053, B:23:0x0055, B:24:0x0062, B:25:0x006f, B:27:0x0073, B:28:0x007c), top: B:33:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x000a, B:6:0x000e, B:8:0x0017, B:14:0x003b, B:16:0x0044, B:18:0x004a, B:20:0x004f, B:22:0x0053, B:23:0x0055, B:24:0x0062, B:25:0x006f, B:27:0x0073, B:28:0x007c), top: B:33:0x000a }] */
    @Override // androidx.camera.camera2.pipe.m
    public final Integer j(androidx.camera.camera2.pipe.l lVar) {
        Integer numQ0;
        C1360c0 captureSequence = (C1360c0) lVar;
        Intrinsics.checkNotNullParameter(captureSequence, "captureSequence");
        synchronized (this.f12847j) {
            if (this.f12848k) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", this + " disconnected. " + captureSequence + " won't be submitted");
                }
                return null;
            }
            if (captureSequence.f12823c.size() == 1) {
                C0 c10 = this.f12838a;
                if (c10 instanceof D0) {
                    if (captureSequence.f12822b) {
                        numQ0 = this.f12838a.x0(captureSequence.f12823c, captureSequence);
                    } else {
                        numQ0 = this.f12838a.Q0(captureSequence.f12823c, captureSequence);
                    }
                } else if (captureSequence.f12822b) {
                    if (this.f12845h) {
                        this.f12849l = captureSequence;
                    }
                    numQ0 = c10.H(captureSequence.f12823c.get(0), captureSequence);
                } else {
                    numQ0 = c10.H0(captureSequence.f12823c.get(0), captureSequence);
                }
            } else if (captureSequence.f12822b) {
                numQ0 = this.f12838a.x0(captureSequence.f12823c, captureSequence);
            } else {
                numQ0 = this.f12838a.Q0(captureSequence.f12823c, captureSequence);
            }
            return numQ0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:273:0x062b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cf  */
    @Override // androidx.camera.camera2.pipe.m
    public final C1360c0 k(boolean z10, List requests, Map defaultParameters, Map graphParameters, Map requiredParameters, H.q.b sequenceListener, List listeners) throws Exception {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z11;
        char c10;
        boolean z12;
        CaptureRequest.Builder builderM;
        Iterator it;
        boolean z13;
        boolean z14;
        boolean z15;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z16;
        Iterator it2;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        C1363d0 c1363d0 = this;
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(defaultParameters, "defaultParameters");
        Intrinsics.checkNotNullParameter(graphParameters, "graphParameters");
        Intrinsics.checkNotNullParameter(requiredParameters, "requiredParameters");
        Intrinsics.checkNotNullParameter(sequenceListener, "sequenceListener");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        ArrayList arrayList5 = new ArrayList(requests.size());
        ArrayList arrayList6 = new ArrayList(requests.size());
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        C0 c11 = c1363d0.f12838a;
        List list = requests;
        if (list.isEmpty()) {
            throw new IllegalStateException("build(...) should never be called with an empty request list!");
        }
        if (!(c11 instanceof D0)) {
            arrayList = arrayList6;
            arrayList2 = arrayList5;
            z11 = true;
            break;
        }
        Iterator it3 = requests.iterator();
        Boolean bool = null;
        Boolean bool2 = null;
        while (true) {
            if (!it3.hasNext()) {
                arrayList = arrayList6;
                arrayList2 = arrayList5;
                z11 = true;
                break;
            }
            androidx.camera.camera2.pipe.t tVar = (androidx.camera.camera2.pipe.t) it3.next();
            Iterator it4 = it3;
            List<E.Q> list2 = tVar.f13402a;
            arrayList = arrayList6;
            boolean z24 = list2 instanceof Collection;
            arrayList2 = arrayList5;
            androidx.camera.camera2.pipe.v vVar = c1363d0.f12843f;
            if (z24 && list2.isEmpty()) {
                z19 = false;
                break;
            }
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z19 = false;
                    break;
                }
                ((E.Q) it5.next()).getClass();
                ArrayList f2696j = vVar.getF2696j();
                if (f2696j != null && f2696j.isEmpty()) {
                    it2 = it5;
                    z18 = false;
                    break;
                }
                Iterator it6 = f2696j.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        it2 = it5;
                        z18 = false;
                        break;
                    }
                    androidx.camera.camera2.pipe.s sVar = (androidx.camera.camera2.pipe.s) it6.next();
                    it2 = it5;
                    androidx.camera.camera2.pipe.s.f f2721h = sVar.getF2721h();
                    androidx.camera.camera2.pipe.s.f.f13391b.getClass();
                    if (f2721h == null ? false : androidx.camera.camera2.pipe.s.f.b(f2721h.f13394a, androidx.camera.camera2.pipe.s.f.f13392c)) {
                        z17 = true;
                    } else {
                        androidx.camera.camera2.pipe.s.g f2723j = sVar.getF2723j();
                        androidx.camera.camera2.pipe.s.g.f13395b.getClass();
                        if ((f2723j == null ? false : androidx.camera.camera2.pipe.s.g.b(f2723j.f13397a, 0L)) || sVar.getF2723j() == null) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                    }
                    if (z17) {
                        z18 = true;
                        break;
                    }
                    it5 = it2;
                }
                if (z18) {
                    z19 = true;
                    break;
                }
                it5 = it2;
            }
            Boolean boolValueOf = Boolean.valueOf(z19);
            if (bool != null && !bool.equals(boolValueOf)) {
                G.i.f2339a.getClass();
                if (G.i.f2343e) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request must both have a preview stream use case or hint. Previous request contains preview stream use case or hint: " + bool.booleanValue() + ". Current request contains preview stream use case or hint: " + z19 + '.');
                }
            }
            List<E.Q> list3 = tVar.f13402a;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it7 = list3.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        z22 = false;
                        break;
                    }
                    ((E.Q) it7.next()).getClass();
                    ArrayList f2696j2 = vVar.getF2696j();
                    if (f2696j2 != null && f2696j2.isEmpty()) {
                        z21 = false;
                        break;
                    }
                    Iterator it8 = f2696j2.iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            z21 = false;
                            break;
                        }
                        androidx.camera.camera2.pipe.s sVar2 = (androidx.camera.camera2.pipe.s) it8.next();
                        androidx.camera.camera2.pipe.s.f f2721h2 = sVar2.getF2721h();
                        androidx.camera.camera2.pipe.s.f.f13391b.getClass();
                        if (f2721h2 == null ? false : androidx.camera.camera2.pipe.s.f.b(f2721h2.f13394a, androidx.camera.camera2.pipe.s.f.f13393d)) {
                            z20 = true;
                        } else {
                            androidx.camera.camera2.pipe.s.g f2723j2 = sVar2.getF2723j();
                            androidx.camera.camera2.pipe.s.g.f13395b.getClass();
                            if (f2723j2 == null ? false : androidx.camera.camera2.pipe.s.g.b(f2723j2.f13397a, androidx.camera.camera2.pipe.s.g.f13396c)) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                        }
                        if (z20) {
                            z21 = true;
                            break;
                        }
                    }
                    if (z21) {
                        z22 = true;
                        break;
                    }
                }
            } else {
                z22 = false;
                break;
            }
            Boolean boolValueOf2 = Boolean.valueOf(z22);
            if (bool2 != null && !bool2.equals(boolValueOf2)) {
                G.i.f2339a.getClass();
                if (G.i.f2343e) {
                    Log.e("CXCP", "The previous high speed request and the current high speed request do not have the same video stream use case. Previous request contains video stream use case: " + bool2.booleanValue() + ". Current request contains video stream use case: " + z22 + '.');
                }
            }
            ArrayList f2696j3 = vVar.getF2696j();
            if (f2696j3 != null && f2696j3.isEmpty()) {
                z23 = true;
                break;
            }
            Iterator it9 = f2696j3.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    z23 = true;
                    break;
                }
                if (!((androidx.camera.camera2.pipe.s) it9.next()).o()) {
                    z23 = false;
                    break;
                }
            }
            if (!z23) {
                G.i.f2339a.getClass();
                if (G.i.f2343e) {
                    Log.e("CXCP", "HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are " + vVar.getF2696j());
                }
                z11 = false;
                break;
            }
            bool2 = boolValueOf2;
            bool = boolValueOf;
            it3 = it4;
            arrayList6 = arrayList;
            arrayList5 = arrayList2;
        }
        if (!z11) {
            return null;
        }
        if (list.isEmpty()) {
            throw new IllegalStateException("build(...) should never be called with an empty request list!");
        }
        Iterator it10 = requests.iterator();
        while (true) {
            c10 = '!';
            if (!it10.hasNext()) {
                z12 = true;
                break;
            }
            androidx.camera.camera2.pipe.t tVar2 = (androidx.camera.camera2.pipe.t) it10.next();
            Iterator<E.Q> it11 = tVar2.f13402a.iterator();
            boolean z25 = false;
            while (it11.hasNext()) {
                int i10 = it11.next().f1385a;
                if (!arrayMap3.containsKey(E.Q.a(i10))) {
                    Surface surface = c1363d0.f12841d.get(E.Q.a(i10));
                    if (surface != null) {
                        arrayMap.put(surface, E.Q.a(i10));
                        arrayMap3.put(E.Q.a(i10), surface);
                        androidx.camera.camera2.pipe.k kVarA = c1363d0.f12843f.a(i10);
                        if (kVarA == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        for (androidx.camera.camera2.pipe.s sVar3 : kVarA.f13290b) {
                            Surface surface2 = c1363d0.f12842e.get(E.H.a(sVar3.getF2714a()));
                            if (surface2 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayMap2.put(surface2, E.H.a(sVar3.getF2714a()));
                        }
                    } else {
                        continue;
                    }
                }
                z25 = true;
            }
            if (!z25) {
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "  Failed to bind any surfaces for " + tVar2 + '!');
                }
                z12 = false;
                break;
            }
            if (!z25) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!z12) {
            return null;
        }
        Iterator it12 = requests.iterator();
        while (it12.hasNext()) {
            androidx.camera.camera2.pipe.t tVar3 = (androidx.camera.camera2.pipe.t) it12.next();
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "Building CaptureRequest for " + tVar3);
            }
            E.N n10 = tVar3.f13406e;
            int i11 = n10 != null ? n10.f1348a : c1363d0.f12840c;
            E.E e10 = tVar3.f13407f;
            C0 c12 = c1363d0.f12838a;
            if (e10 != null) {
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) e10.f1331b.l(p174kotlin.jvm.internal.J.f31221a.b(TotalCaptureResult.class));
                if (totalCaptureResult == null) {
                    throw new IllegalStateException(("Failed to unwrap FrameInfo " + e10.f1331b + " as TotalCaptureResult").toString());
                }
                builderM = c12.getF12817a().o(totalCaptureResult);
            } else {
                builderM = c12.getF12817a().M(i11);
            }
            if (builderM == null) {
                if (e10 != null) {
                    if (G.i.f2341c) {
                        Log.i("CXCP", "Failed to create a ReprocessingCaptureRequest.Builder from " + e10.f1331b + c10);
                    }
                } else if (G.i.f2341c) {
                    Log.i("CXCP", "Failed to create a CaptureRequest.Builder from " + ((Object) E.N.c(i11)) + c10);
                }
                builderM = null;
            }
            if (builderM == null) {
                return null;
            }
            H0.f12566a.getClass();
            androidx.camera.camera2.pipe.q.a<Object> aVar = H0.f12568c;
            Object obj = requiredParameters.get(aVar);
            if (obj == null) {
                obj = defaultParameters.get(aVar);
            }
            builderM.setTag(obj);
            int size = tVar3.f13402a.size();
            boolean z26 = false;
            for (int i12 = 0; i12 < size; i12++) {
                Surface surface3 = (Surface) arrayMap3.get(tVar3.f13402a.get(i12));
                if (surface3 != null) {
                    builderM.addTarget(surface3);
                    z26 = true;
                }
            }
            if (!z26) {
                throw new IllegalStateException("Check failed.");
            }
            E.E e11 = tVar3.f13407f;
            if (e11 == null) {
                androidx.camera.camera2.pipe.u.c(builderM, defaultParameters);
                androidx.camera.camera2.pipe.u.c(builderM, graphParameters);
                androidx.camera.camera2.pipe.u.c(builderM, tVar3.f13403b);
                androidx.camera.camera2.pipe.u.c(builderM, requiredParameters);
            } else {
                if (c1363d0.f12850m == null) {
                    G.i.f2339a.getClass();
                    if (!G.i.f2343e) {
                        return null;
                    }
                    Log.e("CXCP", "Failed to queue request to ImageWriter - No ImageWriter available!");
                    return null;
                }
                androidx.camera.camera2.pipe.media.o image = e11.f1330a;
                synchronized (c1363d0.f12847j) {
                    if (c1363d0.f12848k) {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", c1363d0 + " disconnected. " + image + " can't be queued to " + c1363d0.f12850m);
                        }
                        return null;
                    }
                    Unit unit = Unit.f31176a;
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "Queuing image " + image + " for reprocessing to ImageWriter " + c1363d0.f12850m);
                    }
                    androidx.camera.camera2.pipe.media.c cVar = c1363d0.f12850m;
                    cVar.getClass();
                    Intrinsics.checkNotNullParameter(image, "image");
                    try {
                        Image image2 = (Image) image.l(p174kotlin.jvm.internal.J.f31221a.b(Image.class));
                        if (image2 == null) {
                            if (G.i.f2342d) {
                                Log.w("CXCP", "Failed to unwrap image wrapper " + image);
                            }
                            z16 = false;
                        } else {
                            cVar.f13323a.queueInputImage(image2);
                            z16 = true;
                        }
                    } catch (Throwable th) {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", "Failed to queue image to " + cVar + " due to error " + th.getMessage() + ". Ignoring failure and closing " + image);
                        }
                        image.close();
                    }
                    if (!z16) {
                        G.i.f2339a.getClass();
                        if (!G.i.f2340b) {
                            return null;
                        }
                        Log.d("CXCP", "Failed to queue image " + image + " for reprocessing to ImageWriter " + c1363d0.f12850m);
                        return null;
                    }
                    androidx.camera.camera2.pipe.u.c(builderM, tVar3.f13403b);
                }
            }
            long jB = C1372g0.f12902c.b();
            CaptureRequest captureRequestBuild = builderM.build();
            Intrinsics.checkNotNullExpressionValue(captureRequestBuild, "build(...)");
            C0 c13 = c1363d0.f12838a;
            if (c13 instanceof D0) {
                List<CaptureRequest> listT0 = ((D0) c13).t0(captureRequestBuild);
                if (listT0 == null) {
                    return null;
                }
                List<E.Q> list4 = tVar3.f13402a;
                if ((list4 instanceof Collection) && list4.isEmpty()) {
                    arrayMap3 = arrayMap3;
                    z15 = false;
                    break;
                }
                Iterator it13 = list4.iterator();
                while (true) {
                    if (!it13.hasNext()) {
                        arrayMap3 = arrayMap3;
                        z15 = false;
                        break;
                    }
                    ((E.Q) it13.next()).getClass();
                    ArrayList f2696j4 = c1363d0.f12843f.getF2696j();
                    if (f2696j4 != null && f2696j4.isEmpty()) {
                        it = it13;
                        arrayMap3 = arrayMap3;
                        z14 = false;
                        break;
                    }
                    Iterator it14 = f2696j4.iterator();
                    while (true) {
                        if (!it14.hasNext()) {
                            it = it13;
                            arrayMap3 = arrayMap3;
                            z14 = false;
                            break;
                        }
                        androidx.camera.camera2.pipe.s sVar4 = (androidx.camera.camera2.pipe.s) it14.next();
                        androidx.camera.camera2.pipe.s.f f2721h3 = sVar4.getF2721h();
                        androidx.camera.camera2.pipe.s.f.f13391b.getClass();
                        it = it13;
                        Iterator it15 = it14;
                        if (f2721h3 == null ? false : androidx.camera.camera2.pipe.s.f.b(f2721h3.f13394a, androidx.camera.camera2.pipe.s.f.f13393d)) {
                            z13 = true;
                        } else {
                            androidx.camera.camera2.pipe.s.g f2723j3 = sVar4.getF2723j();
                            androidx.camera.camera2.pipe.s.g.f13395b.getClass();
                            if (f2723j3 == null ? false : androidx.camera.camera2.pipe.s.g.b(f2723j3.f13397a, androidx.camera.camera2.pipe.s.g.f13396c)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                        }
                        if (z13) {
                            z14 = true;
                            break;
                        }
                        it13 = it;
                        it14 = it15;
                        arrayMap3 = arrayMap3;
                    }
                    if (z14) {
                        z15 = true;
                        break;
                    }
                    it13 = it;
                    arrayMap3 = arrayMap3;
                }
                if (z15) {
                    arrayList3 = arrayList;
                    arrayList4 = arrayList2;
                    int size2 = listT0.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        int i14 = i13;
                        ArrayList arrayList7 = arrayList4;
                        ArrayList arrayList8 = arrayList3;
                        A0 a10 = new A0(c1363d0.f12838a, listT0.get(i13), defaultParameters, graphParameters, requiredParameters, arrayMap3, i11, z10, tVar3, jB, null);
                        arrayList8.add(listT0.get(i14));
                        arrayList7.add(a10);
                        i13 = i14 + 1;
                        c1363d0 = this;
                        arrayList4 = arrayList7;
                        arrayList3 = arrayList8;
                        size2 = size2;
                        i11 = i11;
                        tVar3 = tVar3;
                    }
                    c1363d0 = this;
                } else {
                    A0 a11 = new A0(c1363d0.f12838a, listT0.get(0), defaultParameters, graphParameters, requiredParameters, arrayMap3, i11, z10, tVar3, jB, null);
                    arrayList3 = arrayList;
                    arrayList3.add(listT0.get(0));
                    arrayList4 = arrayList2;
                    arrayList4.add(a11);
                }
                arrayList2 = arrayList4;
                arrayList = arrayList3;
            } else {
                arrayMap3 = arrayMap3;
                arrayMap2 = arrayMap2;
                arrayMap = arrayMap;
                ArrayList arrayList9 = arrayList2;
                A0 a12 = new A0(c13, captureRequestBuild, defaultParameters, graphParameters, requiredParameters, arrayMap3, i11, z10, tVar3, jB, null);
                arrayList.add(captureRequestBuild);
                arrayList9.add(a12);
                c1363d0 = this;
                arrayList2 = arrayList9;
            }
            arrayMap3 = arrayMap3;
            arrayMap2 = arrayMap2;
            arrayMap = arrayMap;
            c10 = '!';
        }
        return new C1360c0(this.f12838a.getF12817a().getF12853c(), z10, arrayList, arrayList2, listeners, sequenceListener, arrayMap, arrayMap2, this.f12843f, this.f12844g, null);
    }

    @Override // androidx.camera.camera2.pipe.m
    @Nullable
    public final Unit shutdown() {
        b();
        return Unit.f31176a;
    }

    @Override // androidx.camera.camera2.pipe.m
    public final void stopRepeating() {
        synchronized (this.f12847j) {
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", this + "#stopRepeating");
                }
                this.f12838a.stopRepeating();
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final String toString() {
        return "Camera2CaptureSequenceProcessor-" + this.f12846i;
    }
}
