package H;

import E.A;
import E.C0560a;
import E.C0561b;
import E.C0562c;
import E.G;
import E.O;
import G.C;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import androidx.camera.camera2.pipe.CameraGraph;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p316te.M;

/* JADX INFO: compiled from: CameraGraphSessionImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LH/d;", "Landroidx/camera/camera2/pipe/CameraGraph$e;", "LG/C;", "token", "LH/o;", "graphProcessor", "LH/h;", "controller3A", "Landroidx/camera/camera2/pipe/internal/h;", "frameCaptureQueue", "Landroidx/camera/camera2/pipe/internal/d;", Constants.PARAMETERS, "Landroidx/camera/camera2/pipe/internal/e;", "listeners", "<init>", "(LG/C;LH/o;LH/h;Landroidx/camera/camera2/pipe/internal/h;Landroidx/camera/camera2/pipe/internal/d;Landroidx/camera/camera2/pipe/internal/e;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements CameraGraph.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C f2538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final o f2539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final h f2540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.d f2541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.e f2542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2543f;

    public d(@NotNull C token, @NotNull o graphProcessor, @NotNull h controller3A, @NotNull androidx.camera.camera2.pipe.internal.h frameCaptureQueue, @NotNull androidx.camera.camera2.pipe.internal.d parameters, @NotNull androidx.camera.camera2.pipe.internal.e listeners) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(graphProcessor, "graphProcessor");
        Intrinsics.checkNotNullParameter(controller3A, "controller3A");
        Intrinsics.checkNotNullParameter(frameCaptureQueue, "frameCaptureQueue");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.f2538a = token;
        this.f2539b = graphProcessor;
        this.f2540c = controller3A;
        this.f2541d = parameters;
        this.f2542e = listeners;
        this.f2543f = e.f2544a.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [H.o] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.camera.camera2.pipe.CameraGraph.e
    @Nullable
    public final C3304t E0(final boolean z10, final boolean z11, int i10, long j10) {
        if (this.f2538a.a()) {
            throw new IllegalStateException(("Cannot call lock3AForCapture on " + this + " after close.").toString());
        }
        h hVar = this.f2540c;
        hVar.getClass();
        Object obj = h.f2562q;
        Object obj2 = z10 ? obj : h.f2561p;
        Function1 function1 = new Function1() { // from class: H.g
            /* JADX WARN: Code duplicated, block: B:11:0x003e  */
            /* JADX WARN: Code duplicated, block: B:28:0x008d  */
            /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
            @Override // p174kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                boolean zB;
                boolean z12;
                boolean zContains;
                E.y frameMetadata = (E.y) obj3;
                List<Integer> list = h.f2551f;
                Intrinsics.checkNotNullParameter(frameMetadata, "frameMetadata");
                CaptureResult.Key CONTROL_AF_MODE = CaptureResult.CONTROL_AF_MODE;
                Intrinsics.checkNotNullExpressionValue(CONTROL_AF_MODE, "CONTROL_AF_MODE");
                Integer num = (Integer) frameMetadata.f0(CONTROL_AF_MODE);
                if (num != null) {
                    int iIntValue = num.intValue();
                    C0561b.a aVar = C0561b.f1391b;
                    if (iIntValue == 0) {
                        zB = true;
                    } else if (z10) {
                        CaptureResult.Key CONTROL_AF_STATE = CaptureResult.CONTROL_AF_STATE;
                        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_STATE, "CONTROL_AF_STATE");
                        Object objF0 = frameMetadata.f0(CONTROL_AF_STATE);
                        List<Integer> list2 = h.f2556k;
                        if (objF0 != null) {
                            zB = list2.contains(objF0);
                        } else {
                            zB = true;
                        }
                    } else if (iIntValue == 3 || iIntValue == 4) {
                        List<Integer> list3 = h.f2553h;
                        CaptureResult.Key CONTROL_AF_STATE2 = CaptureResult.CONTROL_AF_STATE;
                        Intrinsics.checkNotNullExpressionValue(CONTROL_AF_STATE2, "CONTROL_AF_STATE");
                        zB = CollectionsKt.B(list3, frameMetadata.f0(CONTROL_AF_STATE2));
                    } else {
                        zB = true;
                    }
                } else {
                    zB = false;
                }
                CaptureResult.Key CONTROL_AE_MODE = CaptureResult.CONTROL_AE_MODE;
                Intrinsics.checkNotNullExpressionValue(CONTROL_AE_MODE, "CONTROL_AE_MODE");
                Integer num2 = (Integer) frameMetadata.f0(CONTROL_AE_MODE);
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    C0560a.C0017a c0017a = C0560a.f1387b;
                    if (iIntValue2 != 0) {
                        CaptureResult.Key CONTROL_AE_STATE = CaptureResult.CONTROL_AE_STATE;
                        Intrinsics.checkNotNullExpressionValue(CONTROL_AE_STATE, "CONTROL_AE_STATE");
                        Object objF1 = frameMetadata.f0(CONTROL_AE_STATE);
                        if (!(objF1 != null ? h.f2557l.contains(objF1) : true)) {
                            z12 = false;
                        }
                    }
                    z12 = true;
                } else {
                    z12 = false;
                }
                CaptureResult.Key CONTROL_AWB_MODE = CaptureResult.CONTROL_AWB_MODE;
                Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_MODE, "CONTROL_AWB_MODE");
                Integer num3 = (Integer) frameMetadata.f0(CONTROL_AWB_MODE);
                int iIntValue3 = num3 != null ? num3.intValue() : 0;
                C0562c.a aVar2 = C0562c.f1395b;
                boolean z13 = z11;
                if (z13 && num3 == null) {
                    zContains = false;
                } else if (!z13 || iIntValue3 == 0) {
                    zContains = true;
                } else {
                    CaptureResult.Key CONTROL_AWB_STATE = CaptureResult.CONTROL_AWB_STATE;
                    Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_STATE, "CONTROL_AWB_STATE");
                    Object objF2 = frameMetadata.f0(CONTROL_AWB_STATE);
                    List<Integer> list4 = h.f2558m;
                    if (objF2 != null) {
                        zContains = list4.contains(objF2);
                    } else {
                        zContains = true;
                    }
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "lock3AForCapture state " + ((Object) A.b(frameMetadata.M0())) + ": meetsAeCondition = " + z12 + ", meetsAfCondition = " + zB + ", meetsAwbCondition = " + zContains);
                }
                return Boolean.valueOf(z12 && zB && zContains);
            }
        };
        ?? r10 = hVar.f2572a;
        androidx.camera.camera2.pipe.t tVarS = r10.s();
        C3304t c3304t = h.f2563r;
        ?? r11 = obj;
        if (tVarS == null) {
            return c3304t;
        }
        if (obj2 != null) {
            r11 = obj2;
        }
        Iterator it = r11.entrySet().iterator();
        while (it.hasNext()) {
            Intrinsics.a(((Map.Entry) it.next()).getValue(), 1);
        }
        v listener = new v((Function1<? super E.y, Boolean>) function1, Integer.valueOf(i10), Long.valueOf(j10));
        t tVar = hVar.f2575d;
        tVar.h(listener);
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "lock3AForCapture - sending a request to trigger ae precapture metering and af.");
        }
        if (r10.u(r11)) {
            r10.t(hVar.f2574c.a());
            return listener.f2663d;
        }
        Intrinsics.checkNotNullParameter(listener, "listener");
        tVar.f2659a.remove(listener);
        return c3304t;
    }

    @Override // androidx.camera.camera2.pipe.CameraGraph.e
    public final void I0(@NotNull androidx.camera.camera2.pipe.t request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!this.f2538a.a()) {
            this.f2539b.r(request);
            return;
        }
        throw new IllegalStateException(("Cannot call startRepeating on " + this + " after close.").toString());
    }

    @Override // androidx.camera.camera2.pipe.CameraGraph.e
    @Nullable
    public final C3304t P(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Function1 function1, int i10, long j10) {
        Function1 function1A;
        Map mapF;
        if (this.f2538a.a()) {
            throw new IllegalStateException(("Cannot call unlock3A on " + this + " after close.").toString());
        }
        Long l9 = new Long(j10);
        h hVar = this.f2540c;
        hVar.getClass();
        androidx.camera.camera2.pipe.g.f13131T2.getClass();
        Boolean bool4 = !androidx.camera.camera2.pipe.g.a.a(hVar.f2573b) ? null : bool2;
        Boolean bool5 = Boolean.TRUE;
        if (!Intrinsics.a(bool, bool5) && !Intrinsics.a(bool4, bool5) && !Intrinsics.a(bool3, bool5)) {
            O.a.f1351b.getClass();
            return C3279g.a(new O(0, null, null));
        }
        o oVar = hVar.f2572a;
        androidx.camera.camera2.pipe.t tVarS = oVar.s();
        C3304t c3304t = h.f2563r;
        if (tVarS != null) {
            if (Intrinsics.a(bool4, bool5)) {
                G.i.f2339a.getClass();
                boolean z10 = G.i.f2340b;
                if (z10) {
                    Log.d("CXCP", "unlock3A - sending a request to unlock af first.");
                }
                if (oVar.u(h.f2560o)) {
                    s.b(hVar.f2574c, null, null, null, null, null, null, null, null, Boolean.FALSE, null, 767);
                } else if (z10) {
                    Log.d("CXCP", "unlock3A - failed to send a request to unlock af first.");
                }
            }
            if (function1 == null) {
                boolean zA = Intrinsics.a(bool, bool5);
                boolean zA2 = Intrinsics.a(bool4, bool5);
                boolean zA3 = Intrinsics.a(bool3, bool5);
                if (zA || zA2 || zA3) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (zA) {
                        linkedHashMap.put(CaptureResult.CONTROL_AE_STATE, h.f2564s);
                    }
                    if (zA2) {
                        linkedHashMap.put(CaptureResult.CONTROL_AF_STATE, h.f2565t);
                    }
                    if (zA3) {
                        linkedHashMap.put(CaptureResult.CONTROL_AWB_STATE, h.f2566u);
                    }
                    mapF = linkedHashMap;
                } else {
                    mapF = I.f();
                }
                function1A = w.a(mapF);
            } else {
                function1A = function1;
            }
            v vVar = new v((Function1<? super E.y, Boolean>) function1A, Integer.valueOf(i10), l9);
            hVar.f2575d.h(vVar);
            Boolean bool6 = Intrinsics.a(bool, bool5) ? Boolean.FALSE : null;
            Boolean bool7 = Intrinsics.a(bool3, bool5) ? Boolean.FALSE : null;
            if (bool6 != null || bool7 != null) {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "unlock3A - updating graph state, aeLock=" + bool6 + ", awbLock=" + bool7);
                }
                s.b(hVar.f2574c, null, null, null, null, null, null, null, bool6, null, bool7, 383);
            }
            oVar.t(hVar.f2574c.a());
            return vVar.f2663d;
        }
        return c3304t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [H.o] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.camera.camera2.pipe.CameraGraph.e
    @Nullable
    public final C3304t U(boolean z10) {
        if (this.f2538a.a()) {
            throw new IllegalStateException(("Cannot call unlock3APostCapture on " + this + " after close.").toString());
        }
        h hVar = this.f2540c;
        ?? r10 = hVar.f2572a;
        androidx.camera.camera2.pipe.t tVarS = r10.s();
        C3304t c3304t = h.f2563r;
        if (tVarS == null) {
            return c3304t;
        }
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            Log.d("CXCP", "unlock3APostCapture - sending a request to reset af and ae precapture metering.");
        }
        if (!r10.u(z10 ? h.f2571z : h.f2570y)) {
            return c3304t;
        }
        v vVar = z10 ? new v(h.f2550A, (Integer) null, (Long) null, 6, (DefaultConstructorMarker) null) : new v(I.f(), (Integer) null, (Long) null, 6, (DefaultConstructorMarker) null);
        hVar.f2575d.h(vVar);
        r10.t(hVar.f2574c.a());
        return vVar.f2663d;
    }

    @Override // E.InterfaceC0571l
    @NotNull
    public final M<O> b(@Nullable C0560a c0560a, @Nullable C0561b c0561b, @Nullable C0562c c0562c, @Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3) {
        if (!this.f2538a.a()) {
            return h.b(this.f2540c, c0560a, c0561b, c0562c, null, list, list2, list3, 8);
        }
        throw new IllegalStateException(("Cannot call update3A on " + this + " after close.").toString());
    }

    @Override // E.InterfaceC0571l
    @NotNull
    public final C3304t c() {
        if (this.f2538a.a()) {
            throw new IllegalStateException(("Cannot call setTorchOn on " + this + " after close.").toString());
        }
        h hVar = this.f2540c;
        C0560a c0560a = hVar.f2574c.f2658a.value.f2667a;
        C0560a.f1387b.getClass();
        int i10 = C0560a.f1388c;
        C0560a c0560aA = ((c0560a != null && c0560a.f1390a == i10) || (c0560a != null && c0560a.f1390a == 0)) ? null : C0560a.a(i10);
        E.v.f1453b.getClass();
        return h.b(hVar, c0560aA, null, null, E.v.a(E.v.f1454c), null, null, null, 118);
    }

    @Override // androidx.camera.camera2.pipe.CameraGraph.e
    @Nullable
    public final Object c1(@Nullable List list, @Nullable List list2, @Nullable List list3, @Nullable G g10, @Nullable G g11, @Nullable G g12, @Nullable C0560a c0560a, @Nullable Function1 function1, @Nullable Function1 function2, int i10, long j10, long j11, @NotNull p077ed.c cVar) {
        if (!this.f2538a.a()) {
            return this.f2540c.a(list, list2, list3, g10, g11, g12, c0560a, function1, function2, i10, new Long(j10), new Long(j11), cVar);
        }
        throw new IllegalStateException(("Cannot call lock3A on " + this + " after close.").toString());
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f2541d.f13202c) {
        }
        synchronized (this.f2542e.f13205c) {
        }
        this.f2538a.release();
    }

    @Override // E.InterfaceC0571l
    @NotNull
    public final C3304t e(@Nullable C0560a c0560a) {
        if (this.f2538a.a()) {
            throw new IllegalStateException(("Cannot call setTorchOff on " + this + " after close.").toString());
        }
        h hVar = this.f2540c;
        hVar.getClass();
        E.v.f1453b.getClass();
        return h.b(hVar, c0560a, null, null, E.v.a(0), null, null, null, 118);
    }

    @Override // androidx.camera.camera2.pipe.CameraGraph.e
    public final void q(@NotNull List<androidx.camera.camera2.pipe.t> requests) {
        Intrinsics.checkNotNullParameter(requests, "requests");
        if (this.f2538a.a()) {
            throw new IllegalStateException(("Cannot call submit on " + this + " after close.").toString());
        }
        if (requests.isEmpty()) {
            throw new IllegalStateException("Cannot call submit with an empty list of Requests!");
        }
        this.f2539b.q(requests);
    }

    @Override // androidx.camera.camera2.pipe.CameraGraph.e
    public final void stopRepeating() {
        if (!this.f2538a.a()) {
            this.f2539b.r(null);
            return;
        }
        throw new IllegalStateException(("Cannot call stopRepeating on " + this + " after close.").toString());
    }

    @NotNull
    public final String toString() {
        return "CameraGraph.Session-" + this.f2543f;
    }
}
