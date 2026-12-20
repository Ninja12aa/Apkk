package H;

import E.C0560a;
import E.C0561b;
import E.C0562c;
import E.C0575p;
import E.H;
import E.InterfaceC0570k;
import E.N;
import E.O;
import E.P;
import E.Q;
import G.C;
import G.C0628f;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.F;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p316te.A0;
import p316te.B;
import p316te.C3305t0;
import p316te.G;
import p316te.InterfaceC3301r0;
import p316te.M;

/* JADX INFO: compiled from: CameraGraphImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u008b\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LH/b;", "Landroidx/camera/camera2/pipe/CameraGraph;", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "Landroidx/camera/camera2/pipe/g;", "metadata", "LH/o;", "graphProcessor", "LH/l;", "graphListener", "LH/y;", "streamGraph", "LH/z;", "surfaceGraph", "LE/k;", "cameraController", "Landroidx/camera/camera2/pipe/internal/k;", "frameDistributor", "Landroidx/camera/camera2/pipe/internal/h;", "frameCaptureQueue", "Landroidx/camera/camera2/pipe/compat/F;", "audioRestrictionController", "Landroidx/camera/camera2/pipe/e;", "id", "Landroidx/camera/camera2/pipe/internal/d;", Constants.PARAMETERS, "Landroidx/camera/camera2/pipe/internal/e;", "listeners", "Landroidx/camera/camera2/pipe/internal/q;", "sessionLock", "Lte/G;", "graphScope", "LH/h;", "controller3A", "<init>", "(Landroidx/camera/camera2/pipe/CameraGraph$a;Landroidx/camera/camera2/pipe/g;LH/o;LH/l;LH/y;LH/z;LE/k;Landroidx/camera/camera2/pipe/internal/k;Landroidx/camera/camera2/pipe/internal/h;Landroidx/camera/camera2/pipe/compat/F;Landroidx/camera/camera2/pipe/e;Landroidx/camera/camera2/pipe/internal/d;Landroidx/camera/camera2/pipe/internal/e;Landroidx/camera/camera2/pipe/internal/q;Lte/G;LH/h;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements CameraGraph {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f2511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final l f2512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final y f2513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final z f2514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final InterfaceC0570k f2515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.k f2516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.h f2517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final F f2518h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.e f2519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.d f2520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.e f2521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.q f2522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final G f2523m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final h f2524n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final p300se.a f2525o;

    /* JADX INFO: compiled from: CameraGraphImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lte/G;", "Lte/M;", "LE/O;", "<anonymous>", "(Lte/G;)Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.graph.CameraGraphImpl$update3A$1", f = "CameraGraphImpl.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<G, p045cd.b<? super M<? extends O>>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C0560a f2527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C0561b f2528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0562c f2529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f2530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f2531f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ List<MeteringRectangle> f2532g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0560a c0560a, C0561b c0561b, C0562c c0562c, List<MeteringRectangle> list, List<MeteringRectangle> list2, List<MeteringRectangle> list3, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f2527b = c0560a;
            this.f2528c = c0561b;
            this.f2529d = c0562c;
            this.f2530e = list;
            this.f2531f = list2;
            this.f2532g = list3;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return b.this.new a(this.f2527b, this.f2528c, this.f2529d, this.f2530e, this.f2531f, this.f2532g, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super M<? extends O>> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            return h.b(b.this.f2524n, this.f2527b, this.f2528c, this.f2529d, null, this.f2530e, this.f2531f, this.f2532g, 8);
        }
    }

    public b(@NotNull CameraGraph.a graphConfig, @NotNull androidx.camera.camera2.pipe.g metadata, @NotNull o graphProcessor, @NotNull l graphListener, @NotNull y streamGraph, @NotNull z surfaceGraph, @NotNull InterfaceC0570k cameraController, @NotNull androidx.camera.camera2.pipe.internal.k frameDistributor, @NotNull androidx.camera.camera2.pipe.internal.h frameCaptureQueue, @NotNull F audioRestrictionController, @NotNull androidx.camera.camera2.pipe.e id2, @NotNull androidx.camera.camera2.pipe.internal.d parameters, @NotNull androidx.camera.camera2.pipe.internal.e listeners, @NotNull androidx.camera.camera2.pipe.internal.q sessionLock, @NotNull G graphScope, @NotNull h controller3A) {
        CameraGraph.a graphConfig2;
        int i10;
        String str;
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(graphProcessor, "graphProcessor");
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(surfaceGraph, "surfaceGraph");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(frameDistributor, "frameDistributor");
        Intrinsics.checkNotNullParameter(frameCaptureQueue, "frameCaptureQueue");
        Intrinsics.checkNotNullParameter(audioRestrictionController, "audioRestrictionController");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(sessionLock, "sessionLock");
        Intrinsics.checkNotNullParameter(graphScope, "graphScope");
        Intrinsics.checkNotNullParameter(controller3A, "controller3A");
        this.f2511a = graphProcessor;
        this.f2512b = graphListener;
        this.f2513c = streamGraph;
        this.f2514d = surfaceGraph;
        this.f2515e = cameraController;
        this.f2516f = frameDistributor;
        this.f2517g = frameCaptureQueue;
        this.f2518h = audioRestrictionController;
        this.f2519i = id2;
        this.f2520j = parameters;
        this.f2521k = listeners;
        this.f2522l = sessionLock;
        this.f2523m = graphScope;
        this.f2524n = controller3A;
        int i11 = 0;
        this.f2525o = p300se.b.a(false);
        G.i.f2339a.getClass();
        if (G.i.f2341c) {
            C0628f.f2334a.getClass();
            Intrinsics.checkNotNullParameter(metadata, "metadata");
            graphConfig2 = graphConfig;
            Intrinsics.checkNotNullParameter(graphConfig2, "graphConfig");
            Intrinsics.checkNotNullParameter(this, "cameraGraph");
            graphConfig.getClass();
            CameraCharacteristics.Key LENS_FACING = CameraCharacteristics.LENS_FACING;
            Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
            Integer num = (Integer) metadata.l0(LENS_FACING);
            String str2 = "External";
            String str3 = "Unknown";
            if (num != null && num.intValue() == 0) {
                str = "Front";
                i10 = 1;
            } else {
                if (num == null) {
                    i10 = 1;
                } else {
                    i10 = 1;
                    if (num.intValue() == 1) {
                        str = "Back";
                    }
                }
                str = (num != null && num.intValue() == 2) ? "External" : "Unknown";
            }
            CameraCharacteristics.Key INFO_SUPPORTED_HARDWARE_LEVEL = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
            Intrinsics.checkNotNullExpressionValue(INFO_SUPPORTED_HARDWARE_LEVEL, "INFO_SUPPORTED_HARDWARE_LEVEL");
            Integer num2 = (Integer) metadata.l0(INFO_SUPPORTED_HARDWARE_LEVEL);
            if (num2 != null && num2.intValue() == 0) {
                str2 = "Limited";
            } else if (num2 != null && num2.intValue() == i10) {
                str2 = "Full";
            } else if (num2 != null && num2.intValue() == 2) {
                str2 = "Legacy";
            } else if (num2 != null && num2.intValue() == 3) {
                str2 = "Level 3";
            } else if (num2 == null || num2.intValue() != 4) {
                str2 = "Unknown";
            }
            CameraGraph.d.f12474b.getClass();
            int i12 = CameraGraph.d.f12475c;
            int i13 = graphConfig2.f12449h;
            if (CameraGraph.d.a(i13, i12)) {
                str3 = "High Speed";
            } else if (CameraGraph.d.a(i13, 0)) {
                str3 = "Normal";
            } else if (CameraGraph.d.a(i13, CameraGraph.d.f12476d)) {
                str3 = "Extension";
            }
            CameraCharacteristics.Key REQUEST_AVAILABLE_CAPABILITIES = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
            Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_CAPABILITIES, "REQUEST_AVAILABLE_CAPABILITIES");
            int[] iArr = (int[]) metadata.l0(REQUEST_AVAILABLE_CAPABILITIES);
            String str4 = (iArr == null || !C2978n.o(iArr, 11)) ? "Physical" : "Logical";
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this);
            sb3.append(" (Camera ");
            String str5 = graphConfig2.f12442a;
            sb3.append(str5);
            sb3.append(")\n");
            sb2.append(sb3.toString());
            StringBuilder sb4 = new StringBuilder("  Facing:    ");
            Dc.a.q(sb4, str, " (", str4, ", ");
            sb4.append(str2);
            sb4.append(")\n");
            sb2.append(sb4.toString());
            sb2.append("  Mode:      " + str3 + '\n');
            sb2.append("Outputs:\n");
            Iterator it = streamGraph.f2695i.iterator();
            while (true) {
                String str6 = "\n";
                int i14 = 12;
                if (!it.hasNext()) {
                    if (!this.f2513c.c().isEmpty()) {
                        sb2.append("Inputs:\n");
                        for (androidx.camera.camera2.pipe.p pVar : this.f2513c.c()) {
                            sb2.append(" ");
                            sb2.append(StringsKt.J(12, E.F.a(pVar.getF2697a())));
                            sb2.append(StringsKt.J(12, P.d(pVar.getF2699c())));
                            sb2.append(StringsKt.J(12, String.valueOf(pVar.getF2698b())));
                            sb2.append("\n");
                        }
                    }
                    sb2.append("Session Template: " + N.b(graphConfig2.f12447f) + '\n');
                    C0628f.f2334a.getClass();
                    C0628f.a(sb2, "Session Parameters", graphConfig2.f12448g);
                    sb2.append("Default Template: " + N.b(graphConfig2.f12450i) + '\n');
                    C0628f.a(sb2, "Default Parameters", graphConfig2.f12451j);
                    C0628f.a(sb2, "Required Parameters", graphConfig2.f12454m);
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Log.i("CXCP", string);
                    break;
                }
                int i15 = i11;
                for (Object obj : ((androidx.camera.camera2.pipe.k) it.next()).f13290b) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        p174kotlin.collections.p.l();
                        throw null;
                    }
                    androidx.camera.camera2.pipe.s sVar = (androidx.camera.camera2.pipe.s) obj;
                    sb2.append("  ");
                    sb2.append(StringsKt.J(i14, i15 == 0 ? Q.b(sVar.h().f13289a) : ""));
                    sb2.append(StringsKt.J(i14, H.b(sVar.getF2714a())));
                    String string2 = sVar.getF2715b().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    sb2.append(StringsKt.J(i14, string2));
                    sb2.append(StringsKt.J(16, P.c(sVar.getF2716c())));
                    androidx.camera.camera2.pipe.s.c cVarJ = sVar.getF2718e();
                    if (cVarJ != null) {
                        sb2.append(" [" + ((Object) androidx.camera.camera2.pipe.s.c.b(cVarJ.f13382a)) + ']');
                    }
                    androidx.camera.camera2.pipe.s.h hVarM = sVar.getF2719f();
                    if (hVarM != null) {
                        sb2.append(" [" + ((Object) androidx.camera.camera2.pipe.s.h.b(hVarM.f13401a)) + ']');
                    }
                    androidx.camera.camera2.pipe.s.b bVarL = sVar.getF2720g();
                    if (bVarL != null) {
                        sb2.append(" [" + ((Object) androidx.camera.camera2.pipe.s.b.b(bVarL.f13380a)) + ']');
                    }
                    androidx.camera.camera2.pipe.s.f fVarI = sVar.getF2721h();
                    if (fVarI != null) {
                        StringBuilder sb5 = new StringBuilder(" [");
                        sb5.append((Object) ("StreamUseCase(value=" + fVarI.f13394a + ')'));
                        sb5.append(']');
                        sb2.append(sb5.toString());
                    }
                    androidx.camera.camera2.pipe.s.g gVarK = sVar.getF2723j();
                    if (gVarK != null) {
                        StringBuilder sb6 = new StringBuilder(" [");
                        sb6.append((Object) ("StreamUseHint(value=" + gVarK.f13397a + ')'));
                        sb6.append(']');
                        sb2.append(sb6.toString());
                    }
                    String strC = sVar.getF2717d();
                    int i17 = C0575p.f1441b;
                    if (!Intrinsics.a(strC, str5)) {
                        sb2.append(" [");
                        sb2.append(C0575p.a(sVar.getF2717d()));
                        sb2.append("]");
                    }
                    String str7 = str6;
                    sb2.append(str7);
                    str6 = str7;
                    i15 = i16;
                    i11 = 0;
                    i14 = 12;
                }
            }
        } else {
            graphConfig2 = graphConfig;
        }
        int i18 = graphConfig2.f12449h;
        CameraGraph.d.f12474b.getClass();
        if (CameraGraph.d.a(i18, CameraGraph.d.f12475c)) {
            if (this.f2513c.f2696j.isEmpty()) {
                throw new IllegalArgumentException("Cannot create a HIGH_SPEED CameraGraph without outputs.");
            }
            if (this.f2513c.f2696j.size() > 2) {
                throw new IllegalArgumentException(("Cannot create a HIGH_SPEED CameraGraph with more than two outputs. Configured outputs are " + this.f2513c.f2696j).toString());
            }
            ArrayList arrayList = this.f2513c.f2696j;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!((androidx.camera.camera2.pipe.s) it2.next()).o()) {
                        throw new IllegalArgumentException(("HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are " + this.f2513c.f2696j).toString());
                    }
                }
            }
        }
        List<androidx.camera.camera2.pipe.p.a> list = graphConfig2.f12445d;
        if (list != null) {
            if (list.isEmpty()) {
                throw new IllegalArgumentException("At least one InputConfiguration is required for reprocessing");
            }
            if (Build.VERSION.SDK_INT < 31 && list.size() > 1) {
                throw new IllegalArgumentException("Multi resolution reprocessing not supported under Android S");
            }
        }
        if (this.f2513c.f2693g.isEmpty()) {
            return;
        }
        this.f2514d.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.camera.camera2.pipe.d
    @Nullable
    public final Object X0(@NotNull p077ed.c cVar) {
        H.a aVar;
        if (cVar instanceof H.a) {
            aVar = (H.a) cVar;
            int i10 = aVar.f2510c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f2510c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new H.a(this, cVar);
            }
        } else {
            aVar = new H.a(this, cVar);
        }
        Object objB = aVar.f2508a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f2510c;
        if (i11 == 0) {
            kotlin.q.b(objB);
            aVar.f2510c = 1;
            objB = this.f2522l.b(aVar);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(objB);
        }
        return new d((C) objB, this.f2511a, this.f2524n, this.f2517g, this.f2520j, this.f2521k);
    }

    @Override // E.InterfaceC0571l
    @NotNull
    public final M<O> b(@Nullable C0560a c0560a, @Nullable C0561b c0561b, @Nullable C0562c c0562c, @Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3) {
        c action = new c(new a(c0560a, c0561b, c0562c, list, list2, list3, null), null);
        androidx.camera.camera2.pipe.internal.q qVar = this.f2522l;
        qVar.getClass();
        G scope = this.f2523m;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(action, "action");
        androidx.camera.camera2.pipe.internal.p pVar = new androidx.camera.camera2.pipe.internal.p(qVar, action, null);
        C3305t0 c3305t0 = new C3305t0((InterfaceC3301r0) scope.getF15310b().j(InterfaceC3301r0.f36340i3));
        CoroutineContext coroutineContextK = scope.getF15310b().k(c3305t0);
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        androidx.camera.camera2.pipe.internal.n nVar = new androidx.camera.camera2.pipe.internal.n(pVar, null);
        CoroutineContext coroutineContextB = B.b(scope, coroutineContextK);
        M<O> a10 = coroutineStart.isLazy() ? new A0<>(coroutineContextB, nVar) : new p316te.N<>(coroutineContextB, true);
        coroutineStart.invoke(nVar, a10, a10);
        a10.L(new A3.g(c3305t0, 7));
        return a10;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f2525o.a()) {
            C0628f c0628f = C0628f.f2334a;
            Trace.beginSection(this + "#close");
            G.i.f2339a.getClass();
            if (G.i.f2341c) {
                Log.i("CXCP", "Closing " + this);
            }
            this.f2511a.close();
            this.f2515e.close();
            this.f2516f.close();
            this.f2517g.close();
            this.f2514d.close();
            this.f2513c.close();
            this.f2518h.c(this);
            p316te.H.b(this.f2523m);
            Trace.endSection();
        }
    }

    @Override // androidx.camera.camera2.pipe.d
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final y getF2513c() {
        return this.f2513c;
    }

    @Override // androidx.camera.camera2.pipe.d
    public final void p(boolean z10) {
        this.f2515e.p(z10);
    }

    @Override // androidx.camera.camera2.pipe.d
    public final void start() {
        if (this.f2525o.b()) {
            throw new IllegalStateException(("Cannot start " + this + " after calling close()").toString());
        }
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(this + "#start");
        G.i.f2339a.getClass();
        if (G.i.f2341c) {
            Log.i("CXCP", "Starting " + this);
        }
        this.f2512b.d();
        this.f2515e.start();
        Trace.endSection();
    }

    @NotNull
    public final String toString() {
        return this.f2519i.f13129a;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x014e  */
    @Override // androidx.camera.camera2.pipe.d
    public final void v0(int i10, @Nullable Surface surface) throws Exception {
        AutoCloseable autoCloseable;
        String str;
        C0628f c0628f = C0628f.f2334a;
        Trace.beginSection(((Object) Q.b(i10)) + "#setSurface");
        if (surface != null && !surface.isValid()) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", this + "#setSurface: " + surface + " is invalid");
            }
        }
        z zVar = this.f2514d;
        if (zVar.f2729d.keySet().contains(Q.a(i10))) {
            throw new IllegalStateException(("Cannot configure surface for " + ((Object) Q.b(i10)) + ", it is permanently assigned to " + zVar.f2729d.get(Q.a(i10))).toString());
        }
        synchronized (zVar.f2730e) {
            if (!zVar.f2734i) {
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    if (surface != null) {
                        str = "Configured " + ((Object) Q.b(i10)) + " with " + surface;
                    } else {
                        str = "Removed surface for " + ((Object) Q.b(i10));
                    }
                    Log.i("CXCP", str);
                }
                if (surface == null) {
                    Surface surface2 = (Surface) zVar.f2731f.remove(Q.a(i10));
                    if (!zVar.f2733h || surface2 == null) {
                        autoCloseable = null;
                    } else {
                        autoCloseable = (AutoCloseable) zVar.f2732g.remove(surface2);
                    }
                } else {
                    Surface surface3 = (Surface) zVar.f2731f.get(Q.a(i10));
                    zVar.f2731f.put(Q.a(i10), surface);
                    if (!zVar.f2733h || Intrinsics.a(surface3, surface)) {
                        autoCloseable = null;
                    } else {
                        if (zVar.f2732g.containsKey(surface)) {
                            throw new IllegalStateException(("Surface (" + surface + ") is already in use!").toString());
                        }
                        autoCloseable = (AutoCloseable) p174kotlin.jvm.internal.P.c(zVar.f2732g).remove(surface3);
                        zVar.f2732g.put(surface, zVar.f2728c.a(surface));
                    }
                }
                zVar.c();
                if (autoCloseable != null) {
                    autoCloseable.close();
                }
            } else if (surface != null) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Refusing to configure " + ((Object) Q.b(i10)) + " with " + surface + " after close!");
                }
            }
        }
        Trace.endSection();
    }
}
