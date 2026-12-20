package H;

import E.E;
import E.L;
import G.C0628f;
import android.hardware.camera2.CameraAccessException;
import android.os.Trace;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.C1360c0;
import androidx.camera.camera2.pipe.compat.C1364d1;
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
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphRequestProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0007B#\b\u0002\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LH/q;", "", "Landroidx/camera/camera2/pipe/m;", "Landroidx/camera/camera2/pipe/l;", "captureSequenceProcessor", "<init>", "(Landroidx/camera/camera2/pipe/m;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f2650f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.m<Object, androidx.camera.camera2.pipe.l<Object>> f2651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p300se.a f2653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f2654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final b f2655e;

    /* JADX INFO: compiled from: GraphRequestProcessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH/q$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: GraphRequestProcessor.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"H/q$b", "Landroidx/camera/camera2/pipe/l$a;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.camera.camera2.pipe.l.a {
        public b() {
        }

        @Override // androidx.camera.camera2.pipe.l.a
        public final void a(C1360c0 captureSequence) {
            Intrinsics.checkNotNullParameter(captureSequence, "captureSequence");
            if (captureSequence.f12822b) {
                return;
            }
            q qVar = q.this;
            synchronized (qVar.f2654d) {
                qVar.f2654d.remove(captureSequence);
            }
        }
    }

    private q(androidx.camera.camera2.pipe.m<? extends Object, androidx.camera.camera2.pipe.l<Object>> mVar) {
        this.f2651a = mVar;
        this.f2652b = r.f2657a.b();
        this.f2653c = p300se.b.a(false);
        this.f2654d = new ArrayList();
        this.f2655e = new b();
    }

    public /* synthetic */ q(androidx.camera.camera2.pipe.m mVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar);
    }

    public final void a() {
        List<androidx.camera.camera2.pipe.l> listI0;
        synchronized (this.f2654d) {
            listI0 = CollectionsKt.i0(this.f2654d);
            this.f2654d.clear();
        }
        for (androidx.camera.camera2.pipe.l lVar : listI0) {
            int i10 = androidx.camera.camera2.pipe.n.f13351a;
            C0628f c0628f = C0628f.f2334a;
            Trace.beginSection("InvokeInternalListeners");
            int size = lVar.a().size();
            for (int i11 = 0; i11 < size; i11++) {
                L l9 = lVar.a().get(i11);
                int size2 = lVar.e().size();
                for (int i12 = 0; i12 < size2; i12++) {
                    lVar.e().get(i12).M(l9.getF11729c());
                }
            }
            C0628f c0628f2 = C0628f.f2334a;
            Trace.endSection();
            Trace.beginSection("InvokeRequestListeners");
            int size3 = lVar.a().size();
            for (int i13 = 0; i13 < size3; i13++) {
                L l10 = lVar.a().get(i13);
                int size4 = l10.getF11729c().f13405d.size();
                for (int i14 = 0; i14 < size4; i14++) {
                    l10.getF11729c().f13405d.get(i14).M(l10.getF11729c());
                }
            }
            C0628f c0628f3 = C0628f.f2334a;
            Trace.endSection();
        }
        this.f2651a.i();
    }

    @Nullable
    public final Object c(@NotNull p077ed.c cVar) {
        Unit unitShutdown;
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "Closing " + this);
        }
        return (this.f2653c.a() && (unitShutdown = this.f2651a.shutdown()) == CoroutineSingletons.COROUTINE_SUSPENDED) ? unitShutdown : Unit.f31176a;
    }

    public final boolean d(boolean z10, @NotNull List<androidx.camera.camera2.pipe.t> requests, @NotNull Map<?, ? extends Object> defaultParameters, @NotNull Map<?, ? extends Object> graphParameters, @NotNull Map<?, ? extends Object> requiredParameters, @NotNull List<? extends androidx.camera.camera2.pipe.t.a> listeners) throws Exception {
        boolean z11;
        boolean z12;
        androidx.camera.camera2.pipe.media.o f1330a;
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(defaultParameters, "defaultParameters");
        Intrinsics.checkNotNullParameter(graphParameters, "graphParameters");
        Intrinsics.checkNotNullParameter(requiredParameters, "requiredParameters");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        if (this.f2653c.b()) {
            G.i.f2339a.getClass();
            if (G.i.a()) {
                Log.w("CXCP", "Failed to submit " + requests + ": " + this + " is closed.");
            }
            return false;
        }
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection("CXCP#buildCaptureSequence");
            C1360c0 c1360c0K = this.f2651a.k(z10, requests, defaultParameters, graphParameters, requiredParameters, this.f2655e, listeners);
            Trace.endSection();
            if (c1360c0K == null) {
                List<androidx.camera.camera2.pipe.t> list = requests;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((androidx.camera.camera2.pipe.t) it.next()).f13407f != null) {
                            for (androidx.camera.camera2.pipe.t tVar : requests) {
                                E e10 = tVar.f13407f;
                                if (e10 != null && (f1330a = e10.getF1330a()) != null) {
                                    f1330a.close();
                                    Unit unit = Unit.f31176a;
                                }
                                Iterator<androidx.camera.camera2.pipe.t.a> it2 = tVar.a().iterator();
                                while (it2.hasNext()) {
                                    it2.next().M(tVar);
                                }
                            }
                            return true;
                        }
                    }
                }
                G.i.f2339a.getClass();
                if (G.i.a()) {
                    Log.w("CXCP", "Failed to submit " + requests + ": " + this + " failed to build CaptureSequence.");
                }
                return false;
            }
            if (this.f2653c.b()) {
                G.i.f2339a.getClass();
                if (G.i.a()) {
                    Log.w("CXCP", "Failed to submit " + requests + ": " + this + " is closed.");
                }
                return false;
            }
            if (!c1360c0K.getF12822b()) {
                synchronized (this.f2654d) {
                    this.f2654d.add(c1360c0K);
                }
            }
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", this + " submitting " + c1360c0K);
                }
                int i10 = androidx.camera.camera2.pipe.n.f13351a;
                Trace.beginSection("InvokeInternalListeners");
                int size = c1360c0K.a().size();
                for (int i11 = 0; i11 < size; i11++) {
                    L l9 = c1360c0K.a().get(i11);
                    int size2 = c1360c0K.e().size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        c1360c0K.e().get(i12).k(l9);
                    }
                }
                C0628f c0628f2 = C0628f.f2334a;
                Trace.endSection();
                Trace.beginSection("InvokeRequestListeners");
                int size3 = c1360c0K.a().size();
                for (int i13 = 0; i13 < size3; i13++) {
                    L l10 = c1360c0K.a().get(i13);
                    int size4 = l10.getF11729c().a().size();
                    for (int i14 = 0; i14 < size4; i14++) {
                        l10.getF11729c().a().get(i14).k(l10);
                    }
                }
                C0628f c0628f3 = C0628f.f2334a;
                Trace.endSection();
                synchronized (c1360c0K) {
                    if (this.f2653c.b()) {
                        G.i.f2339a.getClass();
                        if (G.i.a()) {
                            Log.w("CXCP", "Failed to submit " + c1360c0K + ": " + this + " is closed.");
                        }
                        if (!c1360c0K.getF12822b()) {
                            synchronized (this.f2654d) {
                                this.f2654d.remove(c1360c0K);
                            }
                            int i15 = androidx.camera.camera2.pipe.n.f13351a;
                            Trace.beginSection("InvokeInternalListeners");
                            int size5 = c1360c0K.a().size();
                            for (int i16 = 0; i16 < size5; i16++) {
                                L l11 = c1360c0K.a().get(i16);
                                int size6 = c1360c0K.e().size();
                                for (int i17 = 0; i17 < size6; i17++) {
                                    c1360c0K.e().get(i17).M(l11.getF11729c());
                                }
                            }
                            C0628f c0628f4 = C0628f.f2334a;
                            Trace.endSection();
                            Trace.beginSection("InvokeRequestListeners");
                            int size7 = c1360c0K.a().size();
                            for (int i18 = 0; i18 < size7; i18++) {
                                L l12 = c1360c0K.a().get(i18);
                                int size8 = l12.getF11729c().a().size();
                                for (int i19 = 0; i19 < size8; i19++) {
                                    l12.getF11729c().a().get(i19).M(l12.getF11729c());
                                }
                            }
                            C0628f c0628f5 = C0628f.f2334a;
                            Trace.endSection();
                        }
                        return false;
                    }
                    try {
                        Trace.beginSection("CXCP#submit(CaptureSequence)");
                        Integer numJ = this.f2651a.j(c1360c0K);
                        int iIntValue = numJ != null ? numJ.intValue() : -1;
                        c1360c0K.m(iIntValue);
                        Trace.endSection();
                        if (iIntValue != -1) {
                            int i20 = androidx.camera.camera2.pipe.n.f13351a;
                            Trace.beginSection("InvokeInternalListeners");
                            int size9 = c1360c0K.a().size();
                            for (int i21 = 0; i21 < size9; i21++) {
                                L l13 = c1360c0K.a().get(i21);
                                int size10 = c1360c0K.e().size();
                                for (int i22 = 0; i22 < size10; i22++) {
                                    c1360c0K.e().get(i22).L(l13);
                                }
                            }
                            C0628f c0628f6 = C0628f.f2334a;
                            Trace.endSection();
                            Trace.beginSection("InvokeRequestListeners");
                            int size11 = c1360c0K.a().size();
                            for (int i23 = 0; i23 < size11; i23++) {
                                L l14 = c1360c0K.a().get(i23);
                                int size12 = l14.getF11729c().a().size();
                                for (int i24 = 0; i24 < size12; i24++) {
                                    l14.getF11729c().a().get(i24).L(l14);
                                }
                            }
                            C0628f c0628f7 = C0628f.f2334a;
                            Trace.endSection();
                            try {
                                G.i.f2339a.getClass();
                                if (G.i.f2340b) {
                                    Log.d("CXCP", this + " submitted " + c1360c0K);
                                }
                                z12 = true;
                            } catch (CameraAccessException | C1364d1 unused) {
                                return false;
                            } catch (Throwable th) {
                                th = th;
                                z11 = true;
                                if (!z11 && !c1360c0K.getF12822b()) {
                                    synchronized (this.f2654d) {
                                        this.f2654d.remove(c1360c0K);
                                    }
                                    int i25 = androidx.camera.camera2.pipe.n.f13351a;
                                    C0628f c0628f8 = C0628f.f2334a;
                                    Trace.beginSection("InvokeInternalListeners");
                                    int size13 = c1360c0K.a().size();
                                    for (int i26 = 0; i26 < size13; i26++) {
                                        L l15 = c1360c0K.a().get(i26);
                                        int size14 = c1360c0K.e().size();
                                        for (int i27 = 0; i27 < size14; i27++) {
                                            c1360c0K.e().get(i27).M(l15.getF11729c());
                                        }
                                    }
                                    C0628f c0628f9 = C0628f.f2334a;
                                    Trace.endSection();
                                    Trace.beginSection("InvokeRequestListeners");
                                    int size15 = c1360c0K.a().size();
                                    for (int i28 = 0; i28 < size15; i28++) {
                                        L l16 = c1360c0K.a().get(i28);
                                        int size16 = l16.getF11729c().a().size();
                                        for (int i29 = 0; i29 < size16; i29++) {
                                            l16.getF11729c().a().get(i29).M(l16.getF11729c());
                                        }
                                    }
                                    C0628f c0628f10 = C0628f.f2334a;
                                    Trace.endSection();
                                }
                                throw th;
                            }
                        } else {
                            G.i.f2339a.getClass();
                            if (G.i.a()) {
                                Log.w("CXCP", "Failed to submit " + c1360c0K + ": " + this + " received -1 from submit.");
                            }
                            z12 = false;
                        }
                        if (!z12 && !c1360c0K.getF12822b()) {
                            synchronized (this.f2654d) {
                                this.f2654d.remove(c1360c0K);
                            }
                            int i30 = androidx.camera.camera2.pipe.n.f13351a;
                            Trace.beginSection("InvokeInternalListeners");
                            int size17 = c1360c0K.a().size();
                            for (int i31 = 0; i31 < size17; i31++) {
                                L l17 = c1360c0K.a().get(i31);
                                int size18 = c1360c0K.e().size();
                                for (int i32 = 0; i32 < size18; i32++) {
                                    c1360c0K.e().get(i32).M(l17.getF11729c());
                                }
                            }
                            C0628f c0628f11 = C0628f.f2334a;
                            Trace.endSection();
                            Trace.beginSection("InvokeRequestListeners");
                            int size19 = c1360c0K.a().size();
                            for (int i33 = 0; i33 < size19; i33++) {
                                L l18 = c1360c0K.a().get(i33);
                                int size20 = l18.getF11729c().a().size();
                                for (int i34 = 0; i34 < size20; i34++) {
                                    l18.getF11729c().a().get(i34).M(l18.getF11729c());
                                }
                            }
                            C0628f c0628f12 = C0628f.f2334a;
                            Trace.endSection();
                        }
                        return z12;
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (CameraAccessException unused2) {
                if (c1360c0K.getF12822b()) {
                    return false;
                }
                synchronized (this.f2654d) {
                    this.f2654d.remove(c1360c0K);
                    int i35 = androidx.camera.camera2.pipe.n.f13351a;
                    C0628f c0628f13 = C0628f.f2334a;
                    Trace.beginSection("InvokeInternalListeners");
                    int size21 = c1360c0K.a().size();
                    for (int i36 = 0; i36 < size21; i36++) {
                        L l19 = c1360c0K.a().get(i36);
                        int size22 = c1360c0K.e().size();
                        for (int i37 = 0; i37 < size22; i37++) {
                            c1360c0K.e().get(i37).M(l19.getF11729c());
                        }
                    }
                    C0628f c0628f14 = C0628f.f2334a;
                    Trace.endSection();
                    Trace.beginSection("InvokeRequestListeners");
                    int size23 = c1360c0K.a().size();
                    for (int i38 = 0; i38 < size23; i38++) {
                        L l20 = c1360c0K.a().get(i38);
                        int size24 = l20.getF11729c().a().size();
                        for (int i39 = 0; i39 < size24; i39++) {
                            l20.getF11729c().a().get(i39).M(l20.getF11729c());
                        }
                    }
                    C0628f c0628f15 = C0628f.f2334a;
                    Trace.endSection();
                    return false;
                }
            } catch (C1364d1 unused3) {
                if (c1360c0K.getF12822b()) {
                    return false;
                }
                synchronized (this.f2654d) {
                    this.f2654d.remove(c1360c0K);
                    int i40 = androidx.camera.camera2.pipe.n.f13351a;
                    C0628f c0628f16 = C0628f.f2334a;
                    Trace.beginSection("InvokeInternalListeners");
                    int size25 = c1360c0K.a().size();
                    for (int i41 = 0; i41 < size25; i41++) {
                        L l21 = c1360c0K.a().get(i41);
                        int size26 = c1360c0K.e().size();
                        for (int i42 = 0; i42 < size26; i42++) {
                            c1360c0K.e().get(i42).M(l21.getF11729c());
                        }
                    }
                    C0628f c0628f17 = C0628f.f2334a;
                    Trace.endSection();
                    Trace.beginSection("InvokeRequestListeners");
                    int size27 = c1360c0K.a().size();
                    for (int i43 = 0; i43 < size27; i43++) {
                        L l22 = c1360c0K.a().get(i43);
                        int size28 = l22.getF11729c().a().size();
                        for (int i44 = 0; i44 < size28; i44++) {
                            l22.getF11729c().a().get(i44).M(l22.getF11729c());
                        }
                    }
                    C0628f c0628f18 = C0628f.f2334a;
                    Trace.endSection();
                    return false;
                }
            } catch (Throwable th3) {
                th = th3;
                z11 = false;
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    @NotNull
    public final String toString() {
        return "GraphRequestProcessor-" + this.f2652b;
    }
}
