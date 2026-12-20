package androidx.camera.camera2.impl;

import A.C0520e;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptyMap;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p395ye.C3391d;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB_\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/camera/camera2/impl/CapturePipelineImpl;", "Landroidx/camera/camera2/impl/r;", "Lx/o;", "configAdapter", "Landroidx/camera/camera2/impl/q0;", "flashControl", "Landroidx/camera/camera2/impl/P0;", "torchControl", "Landroidx/camera/camera2/impl/n1;", "videoUsageControl", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/impl/a0;", "requestListener", "LA/M;", "useTorchAsFlash", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "LYc/a;", "Landroidx/camera/camera2/impl/b1;", "useCaseCameraStateProvider", "LB/y;", "useCaseGraphContext", "<init>", "(Lx/o;Landroidx/camera/camera2/impl/q0;Landroidx/camera/camera2/impl/P0;Landroidx/camera/camera2/impl/n1;Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/impl/a0;LA/M;Landroidx/camera/camera2/impl/q;LYc/a;LB/y;)V", "PipelineTask", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapturePipelineImpl implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p364x.o f11710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1335q0 f11711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final P0 f11712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final n1 f11713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f11714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C1303a0 f11715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final A.M f11716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Yc.a<b1> f11717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final B.y f11718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f11720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11721l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public E.y f11722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final b f11723n;

    /* JADX INFO: compiled from: CapturePipeline.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/impl/CapturePipelineImpl$PipelineTask;", "", "<init>", "(Ljava/lang/String;I)V", "PRE_CAPTURE", "MAIN_CAPTURE", "POST_CAPTURE", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum PipelineTask {
        PRE_CAPTURE,
        MAIN_CAPTURE,
        POST_CAPTURE;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<PipelineTask> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CapturePipeline.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/impl/CapturePipelineImpl$a;", "", "", "Landroidx/camera/core/impl/i;", "configs", "LE/N;", "requestTemplate", "Landroidx/camera/core/impl/Config;", "sessionConfigOptions", "<init>", "(Ljava/util/List;ILandroidx/camera/core/impl/Config;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<androidx.camera.core.impl.i> f11724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final Config f11726c;

        private a(List<androidx.camera.core.impl.i> configs, int i10, Config sessionConfigOptions) {
            Intrinsics.checkNotNullParameter(configs, "configs");
            Intrinsics.checkNotNullParameter(sessionConfigOptions, "sessionConfigOptions");
            this.f11724a = configs;
            this.f11725b = i10;
            this.f11726c = sessionConfigOptions;
        }

        public /* synthetic */ a(List list, int i10, Config config, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, i10, config);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f11724a, aVar.f11724a) && this.f11725b == aVar.f11725b && Intrinsics.a(this.f11726c, aVar.f11726c);
        }

        public final int hashCode() {
            return this.f11726c.hashCode() + p183l7.h.e(this.f11725b, this.f11724a.hashCode() * 31, 31);
        }

        @NotNull
        public final String toString() {
            return "MainCaptureParams(configs=" + this.f11724a + ", requestTemplate=" + ((Object) E.N.c(this.f11725b)) + ", sessionConfigOptions=" + this.f11726c + ')';
        }
    }

    /* JADX INFO: compiled from: CapturePipeline.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/camera2/impl/CapturePipelineImpl$b", "LE/L;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements E.L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EmptyMap f11727a = p174kotlin.collections.I.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f11728b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.camera.camera2.pipe.t f11729c = new androidx.camera.camera2.pipe.t(EmptyList.f31207a, null, null, null, null, null, 62, null);

        @Override // E.L
        /* JADX INFO: renamed from: L0, reason: from getter */
        public final androidx.camera.camera2.pipe.t getF12490h() {
            return this.f11729c;
        }

        @Override // E.L
        /* JADX INFO: renamed from: S, reason: from getter */
        public final boolean getF12489g() {
            return this.f11728b;
        }

        @Override // androidx.camera.camera2.pipe.q
        public final <T> T a(androidx.camera.camera2.pipe.q.a<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // androidx.camera.camera2.pipe.q
        public final Object d(androidx.camera.camera2.pipe.q.a key, O.q0 q0Var) {
            Intrinsics.checkNotNullParameter(key, "key");
            return q0Var;
        }

        @Override // E.L
        public final Map<E.Q, Surface> f() {
            return this.f11727a;
        }

        @Override // E.U
        public final <T> T l(p174kotlin.reflect.c<T> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return null;
        }

        @Override // E.L
        /* JADX INFO: renamed from: s0 */
        public final long getF12491i() {
            return 0L;
        }
    }

    public CapturePipelineImpl(@NotNull p364x.o configAdapter, @NotNull C1335q0 flashControl, @NotNull P0 torchControl, @NotNull n1 videoUsageControl, @NotNull m1 threads, @NotNull C1303a0 requestListener, @NotNull A.M useTorchAsFlash, @NotNull InterfaceC1334q cameraProperties, @NotNull Yc.a<b1> useCaseCameraStateProvider, @NotNull B.y useCaseGraphContext) {
        Intrinsics.checkNotNullParameter(configAdapter, "configAdapter");
        Intrinsics.checkNotNullParameter(flashControl, "flashControl");
        Intrinsics.checkNotNullParameter(torchControl, "torchControl");
        Intrinsics.checkNotNullParameter(videoUsageControl, "videoUsageControl");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        Intrinsics.checkNotNullParameter(useTorchAsFlash, "useTorchAsFlash");
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(useCaseCameraStateProvider, "useCaseCameraStateProvider");
        Intrinsics.checkNotNullParameter(useCaseGraphContext, "useCaseGraphContext");
        this.f11710a = configAdapter;
        this.f11711b = flashControl;
        this.f11712c = torchControl;
        this.f11713d = videoUsageControl;
        this.f11714e = threads;
        this.f11715f = requestListener;
        this.f11716g = useTorchAsFlash;
        this.f11717h = useCaseCameraStateProvider;
        this.f11718i = useCaseGraphContext;
        this.f11719j = kotlin.m.b(new Ie.V(cameraProperties, 4));
        this.f11720k = kotlin.m.b(new C0520e(this, 9));
        this.f11721l = 1;
        this.f11723n = new b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bc, code lost:
    
        if (r1 == r3) goto L30;
     */
    /* JADX WARN: Type inference failed for: r11v0, types: [androidx.camera.camera2.impl.s] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(final androidx.camera.camera2.impl.CapturePipelineImpl r20, long r21, boolean r23, p077ed.c r24) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.impl.CapturePipelineImpl.d(androidx.camera.camera2.impl.CapturePipelineImpl, long, boolean, ed.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.camera.camera2.impl.CapturePipelineImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r10v9 */
    public static final Object e(CapturePipelineImpl capturePipelineImpl, long j10, p077ed.c cVar) throws Exception {
        P p10;
        capturePipelineImpl.getClass();
        if (cVar instanceof P) {
            p10 = (P) cVar;
            int i10 = p10.f11868e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                p10.f11868e = i10 - Integer.MIN_VALUE;
            } else {
                p10 = new P(capturePipelineImpl, cVar);
            }
        } else {
            p10 = new P(capturePipelineImpl, cVar);
        }
        Object objX0 = p10.f11866c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = p10.f11868e;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    j10 = p10.f11864a;
                    kotlin.q.b(objX0);
                } else if (i11 == 2) {
                    AutoCloseable autoCloseable = p10.f11865b;
                    kotlin.q.b(objX0);
                    capturePipelineImpl = autoCloseable;
                    p316te.M m10 = (p316te.M) objX0;
                    p172kd.a.a(capturePipelineImpl, null);
                    p10.f11865b = null;
                    p10.f11868e = 3;
                    objX0 = m10.E(p10);
                    if (objX0 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(objX0);
                }
                return objX0;
            }
            kotlin.q.b(objX0);
            CameraGraph cameraGraphA = capturePipelineImpl.f11718i.a();
            p10.f11864a = j10;
            p10.f11868e = 1;
            objX0 = cameraGraphA.X0(p10);
            if (objX0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            long j11 = j10;
            AutoCloseable autoCloseable2 = (AutoCloseable) objX0;
            p10.f11865b = autoCloseable2;
            p10.f11868e = 2;
            objX0 = CameraGraph.e.S0((CameraGraph.e) autoCloseable2, null, null, j11, p10, 29);
            capturePipelineImpl = autoCloseable2;
            if (objX0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            p316te.M m11 = (p316te.M) objX0;
            p172kd.a.a(capturePipelineImpl, null);
            p10.f11865b = null;
            p10.f11868e = 3;
            objX0 = m11.E(p10);
            if (objX0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            return objX0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p172kd.a.a(capturePipelineImpl, th);
                throw th2;
            }
        }
    }

    @Override // androidx.camera.camera2.impl.r
    @Nullable
    public final Object a(@NotNull List list, int i10, @NotNull C1302a c1302a, int i11, int i12, int i13, @NotNull p077ed.c cVar) {
        return j(p174kotlin.collections.p.g(PipelineTask.PRE_CAPTURE, PipelineTask.MAIN_CAPTURE, PipelineTask.POST_CAPTURE), i11, i13, i12, new a(list, i10, c1302a, null), cVar);
    }

    @Override // androidx.camera.camera2.impl.r
    @Nullable
    public final C1349y b(int i10, int i11, int i12) {
        return new C1349y(this, i10, i11, i12);
    }

    @Override // androidx.camera.camera2.impl.r
    public final void c(int i10) {
        this.f11721l = i10;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x014c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x014d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0158 A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:14:0x003d, B:64:0x0150, B:66:0x0158, B:67:0x015f), top: B:96:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0191  */
    /* JADX WARN: Code duplicated, block: B:83:0x019a  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c8  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [cd.b, kotlinx.coroutines.CoroutineStart, te.C] */
    /* JADX WARN: Type inference failed for: r0v16 */
    public final Object f(a aVar, long j10, int i10, List list, p077ed.c cVar) throws Exception {
        C1341u c1341u;
        a aVar2;
        int i11;
        List list2;
        CapturePipelineImpl capturePipelineImpl;
        a aVar3;
        long j11;
        int i12;
        CapturePipelineImpl capturePipelineImpl2;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        a aVar4;
        int i13;
        CapturePipelineImpl capturePipelineImpl3;
        AutoCloseable autoCloseable3;
        Throwable th;
        ?? r10;
        List listC;
        List list3 = list;
        if (cVar instanceof C1341u) {
            c1341u = (C1341u) cVar;
            int i14 = c1341u.f12356i;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c1341u.f12356i = i14 - Integer.MIN_VALUE;
            } else {
                c1341u = new C1341u(this, cVar);
            }
        } else {
            c1341u = new C1341u(this, cVar);
        }
        Object objX0 = c1341u.f12354g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = c1341u.f12356i;
        int i16 = 3;
        try {
            if (i15 == 0) {
                kotlin.q.b(objX0);
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture");
                }
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list3);
                }
                if (list3.contains(PipelineTask.PRE_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                    }
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Acquiring session for locking 3A");
                    }
                    CameraGraph cameraGraphA = this.f11718i.a();
                    c1341u.f12350c = this;
                    c1341u.f12351d = list3;
                    aVar3 = aVar;
                    c1341u.f12352e = aVar3;
                    j11 = j10;
                    c1341u.f12348a = j11;
                    i12 = i10;
                    c1341u.f12349b = i12;
                    c1341u.f12356i = 1;
                    objX0 = cameraGraphA.X0(c1341u);
                    if (objX0 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    capturePipelineImpl2 = this;
                } else {
                    aVar2 = aVar;
                    i11 = i10;
                    list2 = list3;
                    capturePipelineImpl = this;
                }
                if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                    }
                    if (aVar2 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    ArrayList arrayListO = capturePipelineImpl.o(aVar2);
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                    }
                    listC = arrayListO;
                    r10 = 0;
                } else {
                    r10 = 0;
                    listC = C2979o.c(C3279g.a(null));
                }
                if (list2.contains(PipelineTask.POST_CAPTURE)) {
                    C3279g.e(capturePipelineImpl.f11714e.f12275f, r10, r10, new C1339t(listC, r10, this, i11), 3);
                }
                return listC;
            }
            if (i15 != 1) {
                if (i15 != 2) {
                    if (i15 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i13 = c1341u.f12349b;
                    autoCloseable2 = c1341u.f12353f;
                    aVar2 = c1341u.f12352e;
                    List list4 = c1341u.f12351d;
                    capturePipelineImpl = c1341u.f12350c;
                    try {
                        kotlin.q.b(objX0);
                        list2 = list4;
                        String str2 = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(i16, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Locking 3A for capture done");
                        }
                        Unit unit = Unit.f31176a;
                        p172kd.a.a(autoCloseable2, null);
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                        }
                        i11 = i13;
                        if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                            if (androidx.camera.core.h0.e(3, "CXCP")) {
                                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                            }
                            if (aVar2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            ArrayList arrayListO2 = capturePipelineImpl.o(aVar2);
                            if (androidx.camera.core.h0.e(3, "CXCP")) {
                                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                            }
                            listC = arrayListO2;
                            r10 = 0;
                        } else {
                            r10 = 0;
                            listC = C2979o.c(C3279g.a(null));
                        }
                        if (list2.contains(PipelineTask.POST_CAPTURE)) {
                            C3279g.e(capturePipelineImpl.f11714e.f12275f, r10, r10, new C1339t(listC, r10, this, i11), 3);
                        }
                        return listC;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            p172kd.a.a(autoCloseable2, th);
                            throw th3;
                        }
                    }
                }
                i13 = c1341u.f12349b;
                autoCloseable3 = c1341u.f12353f;
                aVar4 = c1341u.f12352e;
                list2 = c1341u.f12351d;
                capturePipelineImpl3 = c1341u.f12350c;
                try {
                    kotlin.q.b(objX0);
                    c1341u.f12350c = capturePipelineImpl3;
                    c1341u.f12351d = list2;
                    c1341u.f12352e = aVar4;
                    c1341u.f12353f = autoCloseable3;
                    c1341u.f12349b = i13;
                    i16 = 3;
                    c1341u.f12356i = 3;
                    if (((p316te.M) objX0).n(c1341u) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    autoCloseable2 = autoCloseable3;
                    aVar2 = aVar4;
                    capturePipelineImpl = capturePipelineImpl3;
                    String str3 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(i16, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Locking 3A for capture done");
                    }
                    Unit unit2 = Unit.f31176a;
                    p172kd.a.a(autoCloseable2, null);
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    i11 = i13;
                    if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (aVar2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ArrayList arrayListO3 = capturePipelineImpl.o(aVar2);
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                        listC = arrayListO3;
                        r10 = 0;
                    } else {
                        r10 = 0;
                        listC = C2979o.c(C3279g.a(null));
                    }
                    if (list2.contains(PipelineTask.POST_CAPTURE)) {
                        C3279g.e(capturePipelineImpl.f11714e.f12275f, r10, r10, new C1339t(listC, r10, this, i11), 3);
                    }
                    return listC;
                } catch (Throwable th4) {
                    th = th4;
                    autoCloseable2 = autoCloseable3;
                    throw th;
                }
            }
            int i17 = c1341u.f12349b;
            j11 = c1341u.f12348a;
            aVar3 = c1341u.f12352e;
            List list5 = c1341u.f12351d;
            capturePipelineImpl2 = c1341u.f12350c;
            kotlin.q.b(objX0);
            i12 = i17;
            list3 = list5;
            CameraGraph.e eVar = (CameraGraph.e) autoCloseable;
            String str4 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Locking 3A for capture");
            }
            boolean z10 = i12 == 0;
            boolean z11 = i12 == 0;
            c1341u.f12350c = capturePipelineImpl2;
            c1341u.f12351d = list3;
            c1341u.f12352e = aVar3;
            c1341u.f12353f = autoCloseable;
            c1341u.f12349b = i12;
            c1341u.f12356i = 2;
            C3304t c3304tE0 = eVar.E0(z10, z11, 60, j11);
            if (c3304tE0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            list2 = list3;
            aVar4 = aVar3;
            i13 = i12;
            capturePipelineImpl3 = capturePipelineImpl2;
            autoCloseable3 = autoCloseable;
            objX0 = c3304tE0;
            c1341u.f12350c = capturePipelineImpl3;
            c1341u.f12351d = list2;
            c1341u.f12352e = aVar4;
            c1341u.f12353f = autoCloseable3;
            c1341u.f12349b = i13;
            i16 = 3;
            c1341u.f12356i = 3;
            if (((p316te.M) objX0).n(c1341u) == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable2 = autoCloseable3;
            aVar2 = aVar4;
            capturePipelineImpl = capturePipelineImpl3;
            String str5 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(i16, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#aePreCaptureApplyCapture: Locking 3A for capture done");
            }
            Unit unit3 = Unit.f31176a;
            p172kd.a.a(autoCloseable2, null);
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
            }
            i11 = i13;
            if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                }
                if (aVar2 != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ArrayList arrayListO4 = capturePipelineImpl.o(aVar2);
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                }
                listC = arrayListO4;
                r10 = 0;
            } else {
                r10 = 0;
                listC = C2979o.c(C3279g.a(null));
            }
            if (list2.contains(PipelineTask.POST_CAPTURE)) {
                C3279g.e(capturePipelineImpl.f11714e.f12275f, r10, r10, new C1339t(listC, r10, this, i11), 3);
            }
            return listC;
        } catch (Throwable th5) {
            th = th5;
            autoCloseable2 = autoCloseable;
            th = th;
            throw th;
        }
        autoCloseable = (AutoCloseable) objX0;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6 A[PHI: r13
      0x00a6: PHI (r13v14 java.lang.Object) = (r13v12 java.lang.Object), (r13v1 java.lang.Object) binds: [B:40:0x00a3, B:19:0x003f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(a aVar, int i10, int i11, List list, p077ed.c cVar) throws Exception {
        C1343v c1343v;
        a aVar2;
        int i12;
        List list2;
        boolean zBooleanValue;
        long j10;
        if (cVar instanceof C1343v) {
            c1343v = (C1343v) cVar;
            int i13 = c1343v.f12365f;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c1343v.f12365f = i13 - Integer.MIN_VALUE;
            } else {
                c1343v = new C1343v(this, cVar);
            }
        } else {
            c1343v = new C1343v(this, cVar);
        }
        C1343v c1343v2 = c1343v;
        Object objH = c1343v2.f12363d;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = c1343v2.f12365f;
        if (i14 == 0) {
            kotlin.q.b(objH);
            if (!((Boolean) this.f11719j.getValue()).booleanValue()) {
                c1343v2.f12365f = 4;
                objH = h(aVar, i10, list, c1343v2);
                return objH == obj ? obj : objH;
            }
            c1343v2.f12360a = aVar;
            c1343v2.f12361b = list;
            c1343v2.f12362c = i10;
            c1343v2.f12365f = 1;
            objH = m(i11, c1343v2);
            if (objH == obj) {
                return obj;
            }
            aVar2 = aVar;
            i12 = i10;
            list2 = list;
            zBooleanValue = ((Boolean) objH).booleanValue();
            if (zBooleanValue) {
                j10 = U.f11912c;
            } else {
                j10 = U.f11911b;
            }
            if (zBooleanValue) {
            }
            c1343v2.f12360a = null;
            c1343v2.f12361b = null;
            c1343v2.f12365f = 2;
            objH = f(aVar2, j10, i12, list2, c1343v2);
            if (objH == obj) {
                return obj;
            }
            return objH;
        }
        if (i14 != 1) {
            if (i14 == 2) {
                kotlin.q.b(objH);
                return objH;
            }
            if (i14 == 3) {
                kotlin.q.b(objH);
            }
            if (i14 == 4) {
                kotlin.q.b(objH);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i10 = c1343v2.f12362c;
        list = c1343v2.f12361b;
        aVar = c1343v2.f12360a;
        kotlin.q.b(objH);
        aVar2 = aVar;
        i12 = i10;
        list2 = list;
        zBooleanValue = ((Boolean) objH).booleanValue();
        if (zBooleanValue) {
            j10 = U.f11912c;
        } else {
            j10 = U.f11911b;
        }
        if (zBooleanValue && i12 != 0) {
            c1343v2.f12360a = null;
            c1343v2.f12361b = null;
            c1343v2.f12365f = 3;
            objH = h(aVar2, i12, list2, c1343v2);
            return objH == obj ? obj : objH;
        }
        c1343v2.f12360a = null;
        c1343v2.f12361b = null;
        c1343v2.f12365f = 2;
        objH = f(aVar2, j10, i12, list2, c1343v2);
        if (objH == obj) {
            return obj;
        }
        return objH;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(a aVar, int i10, List list, p077ed.c cVar) {
        C1347x c1347x;
        int i11;
        CapturePipelineImpl capturePipelineImpl;
        List listC;
        if (cVar instanceof C1347x) {
            c1347x = (C1347x) cVar;
            int i12 = c1347x.f12394g;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c1347x.f12394g = i12 - Integer.MIN_VALUE;
            } else {
                c1347x = new C1347x(this, cVar);
            }
        } else {
            c1347x = new C1347x(this, cVar);
        }
        Object obj = c1347x.f12392e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = c1347x.f12394g;
        if (i13 == 0) {
            kotlin.q.b(obj);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#defaultNoFlashCapture");
            }
            i11 = i10 == 0 ? 1 : 0;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list);
            }
            if (list.contains(PipelineTask.PRE_CAPTURE)) {
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                }
                if (i11 != 0) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#defaultNoFlashCapture: Locking 3A");
                    }
                    long j10 = U.f11911b;
                    c1347x.f12389b = this;
                    c1347x.f12390c = list;
                    c1347x.f12391d = aVar;
                    c1347x.f12388a = i11;
                    c1347x.f12394g = 1;
                    if (d(this, j10, false, c1347x) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    capturePipelineImpl = this;
                } else {
                    capturePipelineImpl = this;
                }
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                }
            } else {
                capturePipelineImpl = this;
            }
            if (list.contains(PipelineTask.MAIN_CAPTURE)) {
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                }
                if (aVar != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                listC = capturePipelineImpl.o(aVar);
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                }
            } else {
                listC = C2979o.c(C3279g.a(null));
            }
            if (list.contains(PipelineTask.POST_CAPTURE)) {
                C3279g.e(capturePipelineImpl.f11714e.f12275f, null, null, new C1345w(listC, null, i11 != 0, this), 3);
            }
            return listC;
        }
        if (i13 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i14 = c1347x.f12388a;
        a aVar2 = c1347x.f12391d;
        list = c1347x.f12390c;
        capturePipelineImpl = c1347x.f12389b;
        kotlin.q.b(obj);
        i11 = i14;
        aVar = aVar2;
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#defaultNoFlashCapture: Locking 3A done");
        }
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
        }
        if (list.contains(PipelineTask.MAIN_CAPTURE)) {
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
            }
            if (aVar != null) {
                throw new IllegalStateException("Required value was null.");
            }
            listC = capturePipelineImpl.o(aVar);
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
            }
        } else {
            listC = C2979o.c(C3279g.a(null));
        }
        if (list.contains(PipelineTask.POST_CAPTURE)) {
            C3279g.e(capturePipelineImpl.f11714e.f12275f, null, null, new C1345w(listC, null, i11 != 0, this), 3);
        }
        return listC;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0072, please report this as an issue */
    public final Object i(p077ed.c cVar) {
        C1351z c1351z;
        CapturePipelineImpl capturePipelineImpl;
        if (cVar instanceof C1351z) {
            c1351z = (C1351z) cVar;
            int i10 = c1351z.f12430d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1351z.f12430d = i10 - Integer.MIN_VALUE;
            } else {
                c1351z = new C1351z(this, cVar);
            }
        } else {
            c1351z = new C1351z(this, cVar);
        }
        Object objR = c1351z.f12428b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1351z.f12430d;
        if (i11 == 0) {
            kotlin.q.b(objR);
            if (this.f11722m == null) {
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "getFrameMetadata: waiting for result");
                }
                long j10 = U.f11910a;
                c1351z.f12427a = this;
                c1351z.f12430d = 1;
                objR = r(j10, new A3.a(5), c1351z);
                if (objR == coroutineSingletons) {
                    return coroutineSingletons;
                }
                capturePipelineImpl = this;
            }
            String str2 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "getFrameMetadata: frameMetadata = " + this.f11722m);
            }
            return this.f11722m;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        capturePipelineImpl = c1351z.f12427a;
        kotlin.q.b(objR);
        E.x xVar = (E.x) objR;
        capturePipelineImpl.f11722m = xVar != null ? xVar.getMetadata() : null;
        String str3 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "getFrameMetadata: frameMetadata = " + this.f11722m);
        }
        return this.f11722m;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed A[PHI: r0
      0x00ed: PHI (r0v21 java.lang.Object) = (r0v20 java.lang.Object), (r0v3 java.lang.Object) binds: [B:47:0x00ea, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc A[PHI: r0
      0x00fc: PHI (r0v22 java.lang.Object) = (r0v19 java.lang.Object), (r0v3 java.lang.Object) binds: [B:51:0x00f9, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(List list, int i10, int i11, int i12, a aVar, p077ed.c cVar) throws Exception {
        A a10;
        Object objA;
        int i13;
        int i14;
        a aVar2;
        List list2;
        if (cVar instanceof A) {
            a10 = (A) cVar;
            int i15 = a10.f11698g;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                a10.f11698g = i15 - Integer.MIN_VALUE;
            } else {
                a10 = new A(this, cVar);
            }
        } else {
            a10 = new A(this, cVar);
        }
        A a11 = a10;
        Object objN = a11.f11696e;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i16 = a11.f11698g;
        if (i16 != 0) {
            if (i16 == 1) {
                kotlin.q.b(objN);
            }
            if (i16 != 2) {
                if (i16 == 3) {
                    kotlin.q.b(objN);
                    return objN;
                }
                if (i16 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(objN);
                return objN;
            }
            i11 = a11.f11695d;
            i10 = a11.f11694c;
            aVar = a11.f11693b;
            list = a11.f11692a;
            kotlin.q.b(objN);
            i13 = i11;
            i14 = i10;
            aVar2 = aVar;
            list2 = list;
            if (((Boolean) objN).booleanValue()) {
                a11.f11692a = null;
                a11.f11693b = null;
                a11.f11698g = 3;
                objN = q(aVar2, i14, i13, list2, a11);
                if (objN == obj) {
                    return obj;
                }
                return objN;
            }
            a11.f11692a = null;
            a11.f11693b = null;
            a11.f11698g = 4;
            objN = g(aVar2, i14, i13, list2, a11);
            if (objN == obj) {
                return obj;
            }
            return objN;
        }
        kotlin.q.b(objN);
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#invokeCaptureTasks: tasks = " + list + ", captureMode = " + i10 + ", flashMode = " + i11 + ", flashType = " + i12);
        }
        this.f11722m = null;
        if (list.contains(PipelineTask.MAIN_CAPTURE) && aVar == null) {
            throw new IllegalStateException("Must not be null for PipelineType.MAIN_CAPTURE");
        }
        if (i11 == 3) {
            a11.f11698g = 1;
            objN = n(aVar, i10, list, a11);
            return objN == obj ? obj : objN;
        }
        a11.f11692a = list;
        a11.f11693b = aVar;
        a11.f11694c = i10;
        a11.f11695d = i11;
        a11.f11698g = 2;
        if (this.f11721l == 3 || i12 == 1) {
            objA = Boolean.TRUE;
        } else {
            objA = this.f11716g.a(new E(this, null), a11);
        }
        objN = objA;
        if (objN == obj) {
            return obj;
        }
        i13 = i11;
        i14 = i10;
        aVar2 = aVar;
        list2 = list;
        if (((Boolean) objN).booleanValue()) {
            a11.f11692a = null;
            a11.f11693b = null;
            a11.f11698g = 3;
            objN = q(aVar2, i14, i13, list2, a11);
            if (objN == obj) {
                return obj;
            }
            return objN;
        }
        a11.f11692a = null;
        a11.f11693b = null;
        a11.f11698g = 4;
        objN = g(aVar2, i14, i13, list2, a11);
        if (objN == obj) {
            return obj;
        }
        return objN;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x008e, TryCatch #2 {all -> 0x008e, blocks: (B:32:0x007b, B:34:0x0086, B:40:0x0097), top: B:58:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:14:0x002d, B:44:0x00a3, B:46:0x00ab, B:47:0x00b2), top: B:54:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object k(int i10, @NotNull p077ed.c cVar) throws Exception {
        B b10;
        AutoCloseable autoCloseable;
        Throwable th;
        AutoCloseable autoCloseable2;
        CameraGraph.e eVar;
        if (cVar instanceof B) {
            b10 = (B) cVar;
            int i11 = b10.f11703e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                b10.f11703e = i11 - Integer.MIN_VALUE;
            } else {
                b10 = new B(this, cVar);
            }
        } else {
            b10 = new B(this, cVar);
        }
        Object objX0 = b10.f11701c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = b10.f11703e;
        boolean z10 = true;
        try {
            if (i12 == 0) {
                kotlin.q.b(objX0);
                b10.f11699a = i10;
                b10.f11703e = 1;
                if (this.f11711b.g(b10) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        autoCloseable2 = b10.f11700b;
                        try {
                            kotlin.q.b(objX0);
                            String str = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(3, "CXCP")) {
                                Log.d(C1306c.f12063a, "screenFlashPostCapture: Unlocking 3A done");
                            }
                            Unit unit = Unit.f31176a;
                            p172kd.a.a(autoCloseable2, null);
                            return Unit.f31176a;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                p172kd.a.a(autoCloseable2, th);
                                throw th3;
                            }
                        }
                    }
                    i10 = b10.f11699a;
                    kotlin.q.b(objX0);
                    autoCloseable = (AutoCloseable) objX0;
                    eVar = (CameraGraph.e) autoCloseable;
                    String str2 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "screenFlashPostCapture: Unlocking 3A");
                    }
                    if (i10 == 0) {
                        z10 = false;
                    }
                    b10.f11700b = autoCloseable;
                    b10.f11703e = 3;
                    if (eVar.U(z10) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    autoCloseable2 = autoCloseable;
                    String str3 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "screenFlashPostCapture: Unlocking 3A done");
                    }
                    Unit unit2 = Unit.f31176a;
                    p172kd.a.a(autoCloseable2, null);
                    return Unit.f31176a;
                }
                i10 = b10.f11699a;
                kotlin.q.b(objX0);
            }
            eVar = (CameraGraph.e) autoCloseable;
            String str4 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "screenFlashPostCapture: Unlocking 3A");
            }
            if (i10 == 0) {
                z10 = false;
            }
            b10.f11700b = autoCloseable;
            b10.f11703e = 3;
            if (eVar.U(z10) == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable2 = autoCloseable;
            String str5 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "screenFlashPostCapture: Unlocking 3A done");
            }
            Unit unit3 = Unit.f31176a;
            p172kd.a.a(autoCloseable2, null);
            return Unit.f31176a;
        } catch (Throwable th4) {
            th = th4;
            autoCloseable2 = autoCloseable;
            throw th;
        }
        String str6 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "screenFlashPostCapture: Acquiring session for unlocking 3A");
        }
        CameraGraph cameraGraphA = this.f11718i.a();
        b10.f11699a = i10;
        b10.f11703e = 2;
        objX0 = cameraGraphA.X0(b10);
        if (objX0 == coroutineSingletons) {
            return coroutineSingletons;
        }
        autoCloseable = (AutoCloseable) objX0;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0096 A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:36:0x008b, B:38:0x0096, B:41:0x00a2, B:45:0x00aa), top: B:67:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:15:0x0036, B:53:0x00c7, B:55:0x00d1, B:56:0x00e2), top: B:63:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x00d1, please report this as an issue */
    @Nullable
    public final Object l(int i10, @NotNull p077ed.c cVar) throws Exception {
        C c10;
        int i11;
        int i12;
        AutoCloseable autoCloseable;
        Throwable th;
        AutoCloseable autoCloseable2;
        AutoCloseable autoCloseable3;
        E.O o10;
        if (cVar instanceof C) {
            c10 = (C) cVar;
            int i13 = c10.f11709e;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c10.f11709e = i13 - Integer.MIN_VALUE;
            } else {
                c10 = new C(this, cVar);
            }
        } else {
            c10 = new C(this, cVar);
        }
        Object objE0 = c10.f11707c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = c10.f11709e;
        if (i14 == 0) {
            kotlin.q.b(objE0);
            i11 = i10;
            c10.f11705a = i11;
            c10.f11709e = 1;
            if (this.f11711b.f(c10) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i14 != 1) {
                if (i14 == 2) {
                    i12 = c10.f11705a;
                    kotlin.q.b(objE0);
                    autoCloseable = (AutoCloseable) objE0;
                    try {
                        CameraGraph.e eVar = (CameraGraph.e) autoCloseable;
                        String str = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "screenFlashPreCapture: Locking 3A for capture");
                        }
                        long j10 = U.f11913d;
                        boolean z10 = i12 == 0;
                        c10.f11706b = autoCloseable;
                        c10.f11709e = 3;
                        objE0 = eVar.E0(z10, true, 60, j10);
                        if (objE0 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        autoCloseable3 = autoCloseable;
                        c10.f11706b = autoCloseable3;
                        c10.f11709e = 4;
                        objE0 = ((p316te.M) objE0).E(c10);
                        if (objE0 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        autoCloseable2 = autoCloseable3;
                        o10 = (E.O) objE0;
                        String str2 = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "screenFlashPreCapture: Locking 3A for capture done, result3A = " + o10);
                        }
                        Unit unit = Unit.f31176a;
                        p172kd.a.a(autoCloseable2, null);
                        return Unit.f31176a;
                    } catch (Throwable th2) {
                        th = th2;
                        autoCloseable2 = autoCloseable;
                        throw th;
                    }
                }
                if (i14 != 3) {
                    if (i14 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    autoCloseable2 = c10.f11706b;
                    try {
                        kotlin.q.b(objE0);
                        o10 = (E.O) objE0;
                        String str3 = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "screenFlashPreCapture: Locking 3A for capture done, result3A = " + o10);
                        }
                        Unit unit2 = Unit.f31176a;
                        p172kd.a.a(autoCloseable2, null);
                        return Unit.f31176a;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            p172kd.a.a(autoCloseable2, th);
                            throw th4;
                        }
                    }
                }
                autoCloseable3 = c10.f11706b;
                try {
                    kotlin.q.b(objE0);
                    c10.f11706b = autoCloseable3;
                    c10.f11709e = 4;
                    objE0 = ((p316te.M) objE0).E(c10);
                    if (objE0 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    autoCloseable2 = autoCloseable3;
                    o10 = (E.O) objE0;
                    String str4 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "screenFlashPreCapture: Locking 3A for capture done, result3A = " + o10);
                    }
                    Unit unit3 = Unit.f31176a;
                    p172kd.a.a(autoCloseable2, null);
                    return Unit.f31176a;
                } catch (Throwable th5) {
                    th = th5;
                    autoCloseable2 = autoCloseable3;
                    throw th;
                }
            }
            int i15 = c10.f11705a;
            kotlin.q.b(objE0);
            i11 = i15;
        }
        CameraGraph cameraGraphA = this.f11718i.a();
        c10.f11705a = i11;
        c10.f11709e = 2;
        Object objX0 = cameraGraphA.X0(c10);
        if (objX0 == coroutineSingletons) {
            return coroutineSingletons;
        }
        i12 = i11;
        objE0 = objX0;
        autoCloseable = (AutoCloseable) objE0;
        CameraGraph.e eVar2 = (CameraGraph.e) autoCloseable;
        String str5 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "screenFlashPreCapture: Locking 3A for capture");
        }
        long j11 = U.f11913d;
        boolean z11 = i12 == 0;
        c10.f11706b = autoCloseable;
        c10.f11709e = 3;
        objE0 = eVar2.E0(z11, true, 60, j11);
        if (objE0 == coroutineSingletons) {
            return coroutineSingletons;
        }
        autoCloseable3 = autoCloseable;
        c10.f11706b = autoCloseable3;
        c10.f11709e = 4;
        objE0 = ((p316te.M) objE0).E(c10);
        if (objE0 == coroutineSingletons) {
            return coroutineSingletons;
        }
        autoCloseable2 = autoCloseable3;
        o10 = (E.O) objE0;
        String str6 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "screenFlashPreCapture: Locking 3A for capture done, result3A = " + o10);
        }
        Unit unit4 = Unit.f31176a;
        p172kd.a.a(autoCloseable2, null);
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(int i10, p077ed.c cVar) {
        D d10;
        if (cVar instanceof D) {
            d10 = (D) cVar;
            int i11 = d10.f11732c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                d10.f11732c = i11 - Integer.MIN_VALUE;
            } else {
                d10 = new D(this, cVar);
            }
        } else {
            d10 = new D(this, cVar);
        }
        Object objI = d10.f11730a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = d10.f11732c;
        boolean z10 = false;
        if (i12 == 0) {
            kotlin.q.b(objI);
            if (i10 == 0) {
                d10.f11732c = 1;
                objI = i(d10);
                if (objI == obj) {
                    return obj;
                }
            } else if (i10 == 1) {
                z10 = true;
            } else if (i10 != 2 && i10 != 3) {
                throw new AssertionError(i10);
            }
            return Boolean.valueOf(z10);
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.q.b(objI);
        E.y yVar = (E.y) objI;
        if (yVar != null) {
            CaptureResult.Key CONTROL_AE_STATE = CaptureResult.CONTROL_AE_STATE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_STATE, "CONTROL_AE_STATE");
            Integer num = (Integer) yVar.f0(CONTROL_AE_STATE);
            if (num != null && num.intValue() == 4) {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(a aVar, int i10, List list, p077ed.c cVar) {
        H h10;
        CapturePipelineImpl capturePipelineImpl;
        List listC;
        if (cVar instanceof H) {
            h10 = (H) cVar;
            int i11 = h10.f11776g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                h10.f11776g = i11 - Integer.MIN_VALUE;
            } else {
                h10 = new H(this, cVar);
            }
        } else {
            h10 = new H(this, cVar);
        }
        Object obj = h10.f11774e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = h10.f11776g;
        if (i12 == 0) {
            kotlin.q.b(obj);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#screenFlashCapture");
            }
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list);
            }
            if (list.contains(PipelineTask.PRE_CAPTURE)) {
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                }
                h10.f11771b = this;
                h10.f11772c = list;
                h10.f11773d = aVar;
                h10.f11770a = i10;
                h10.f11776g = 1;
                if (l(i10, h10) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                capturePipelineImpl = this;
            } else {
                capturePipelineImpl = this;
            }
            if (list.contains(PipelineTask.MAIN_CAPTURE)) {
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                }
                if (aVar != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                listC = capturePipelineImpl.o(aVar);
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                }
            } else {
                listC = C2979o.c(C3279g.a(null));
            }
            if (list.contains(PipelineTask.POST_CAPTURE)) {
                C3279g.e(capturePipelineImpl.f11714e.f12275f, null, null, new G(listC, null, this, i10), 3);
            }
            return listC;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i10 = h10.f11770a;
        aVar = h10.f11773d;
        list = h10.f11772c;
        capturePipelineImpl = h10.f11771b;
        kotlin.q.b(obj);
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
        }
        if (list.contains(PipelineTask.MAIN_CAPTURE)) {
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
            }
            if (aVar != null) {
                throw new IllegalStateException("Required value was null.");
            }
            listC = capturePipelineImpl.o(aVar);
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
            }
        } else {
            listC = C2979o.c(C3279g.a(null));
        }
        if (list.contains(PipelineTask.POST_CAPTURE)) {
            C3279g.e(capturePipelineImpl.f11714e.f12275f, null, null, new G(listC, null, this, i10), 3);
        }
        return listC;
    }

    public final ArrayList o(a aVar) {
        String str = C1306c.f12063a;
        boolean zE = androidx.camera.core.h0.e(3, "CXCP");
        List<androidx.camera.core.impl.i> list = aVar.f11724a;
        if (zE) {
            Log.d(C1306c.f12063a, "CapturePipeline#submitRequestInternal; Submitting " + list + " with CameraPipe");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            androidx.camera.camera2.pipe.t tVarA = null;
            if (!it.hasNext()) {
                break;
            }
            androidx.camera.core.impl.i iVar = (androidx.camera.core.impl.i) it.next();
            C3304t c3304tB = C3279g.b();
            arrayList.add(c3304tB);
            try {
                tVarA = this.f11710a.a(iVar, aVar.f11725b, aVar.f11726c, C2979o.c(new J(c3304tB)));
            } catch (IllegalStateException e10) {
                String str2 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(4, "CXCP")) {
                    Log.i(C1306c.f12063a, "CapturePipeline#submitRequestInternal: configAdapter.mapToRequest failed!", e10);
                }
                c3304tB.S(new androidx.camera.core.V(2, "Capture request failed with reason " + e10.getMessage(), e10));
            }
            if (tVarA != null) {
                arrayList2.add(tVarA);
            }
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        C3279g.e(this.f11714e.f12275f, null, null, new I(null, this, arrayList, arrayList2), 3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0261  */
    /* JADX WARN: Code duplicated, block: B:102:0x0268  */
    /* JADX WARN: Code duplicated, block: B:105:0x028a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x028b  */
    /* JADX WARN: Code duplicated, block: B:109:0x029a  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:129:0x0314  */
    /* JADX WARN: Code duplicated, block: B:131:0x031b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0324  */
    /* JADX WARN: Code duplicated, block: B:135:0x032f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0338  */
    /* JADX WARN: Code duplicated, block: B:139:0x0340  */
    /* JADX WARN: Code duplicated, block: B:142:0x0352  */
    /* JADX WARN: Code duplicated, block: B:144:0x035a  */
    /* JADX WARN: Code duplicated, block: B:145:0x035c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0360  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:63:0x0188  */
    /* JADX WARN: Code duplicated, block: B:65:0x018e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x0200  */
    /* JADX WARN: Code duplicated, block: B:84:0x0222 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0223  */
    /* JADX WARN: Code duplicated, block: B:89:0x0237  */
    /* JADX WARN: Code duplicated, block: B:98:0x025d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x025f A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x0237, please report this as an issue */
    public final Object p(a aVar, int i10, long j10, List list, boolean z10, p077ed.c cVar) throws Exception {
        M m10;
        int i11;
        int i12;
        a aVar2;
        boolean z11;
        int i13;
        List list2;
        int i14;
        CapturePipelineImpl capturePipelineImpl;
        boolean z12;
        a aVar3;
        long j11;
        boolean z13;
        List list3;
        int i15;
        int i16;
        int i17;
        a aVar4;
        boolean z14;
        N n10;
        CapturePipelineImpl capturePipelineImpl2;
        Object objX0;
        int i18;
        CapturePipelineImpl capturePipelineImpl3;
        boolean z15;
        a aVar5;
        AutoCloseable autoCloseable;
        Throwable th;
        AutoCloseable autoCloseable2;
        boolean z16;
        boolean z17;
        C3304t c3304tE0;
        AutoCloseable autoCloseable3;
        List list4;
        CapturePipelineImpl capturePipelineImpl4;
        a aVar6;
        E.O o10;
        List listC;
        List list5;
        boolean z18;
        int i19 = i10;
        if (cVar instanceof M) {
            m10 = (M) cVar;
            int i20 = m10.f11843l;
            if ((i20 & Integer.MIN_VALUE) != 0) {
                m10.f11843l = i20 - Integer.MIN_VALUE;
            } else {
                m10 = new M(this, cVar);
            }
        } else {
            m10 = new M(this, cVar);
        }
        Object objE = m10.f11841j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (m10.f11843l) {
            case 0:
                kotlin.q.b(objE);
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture");
                }
                P0 p10 = this.f11712c;
                Integer numD = p10.f11873e.d();
                i11 = (numD != null && numD.intValue() == 0) ? 1 : 0;
                i12 = (i11 != 0 || i19 == 0) ? 1 : 0;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list);
                }
                if (list.contains(PipelineTask.PRE_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                    }
                    if (i11 != 0) {
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Setting torch");
                        }
                        P0.a.f11879b.getClass();
                        C3304t c3304tE = P0.e(p10, P0.a.f11881d, false, 6);
                        m10.f11837f = this;
                        m10.f11838g = list;
                        aVar3 = aVar;
                        m10.f11839h = aVar3;
                        m10.f11832a = i19;
                        j11 = j10;
                        m10.f11835d = j11;
                        z13 = z10;
                        m10.f11836e = z13;
                        m10.f11833b = i11;
                        m10.f11834c = i12;
                        m10.f11843l = 1;
                        if (c3304tE.n(m10) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        list3 = list;
                        i15 = i11;
                        capturePipelineImpl = this;
                        String str2 = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Setting torch done");
                        }
                    } else {
                        aVar3 = aVar;
                        j11 = j10;
                        z13 = z10;
                        list3 = list;
                        i15 = i11;
                        capturePipelineImpl = this;
                    }
                    if (z13) {
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A for capture");
                        }
                        CameraGraph cameraGraphA = this.f11718i.a();
                        m10.f11837f = capturePipelineImpl;
                        m10.f11838g = list3;
                        m10.f11839h = aVar3;
                        m10.f11832a = i19;
                        m10.f11835d = j11;
                        m10.f11836e = z13;
                        m10.f11833b = i15;
                        m10.f11834c = i12;
                        m10.f11843l = 2;
                        objX0 = cameraGraphA.X0(m10);
                        if (objX0 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        int i21 = i12;
                        i18 = i19;
                        i14 = i21;
                        a aVar7 = aVar3;
                        capturePipelineImpl3 = capturePipelineImpl;
                        objE = objX0;
                        z15 = z13;
                        aVar5 = aVar7;
                        autoCloseable = (AutoCloseable) objE;
                        try {
                            CameraGraph.e eVar = (CameraGraph.e) autoCloseable;
                            if (i18 == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (i18 == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            m10.f11837f = capturePipelineImpl3;
                            m10.f11838g = list3;
                            m10.f11839h = aVar5;
                            m10.f11840i = autoCloseable;
                            m10.f11832a = i18;
                            m10.f11836e = z15;
                            m10.f11833b = i15;
                            m10.f11834c = i14;
                            m10.f11843l = 3;
                            c3304tE0 = eVar.E0(z16, z17, 60, j11);
                            if (c3304tE0 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            autoCloseable3 = autoCloseable;
                            objE = c3304tE0;
                            list4 = list3;
                            m10.f11837f = capturePipelineImpl3;
                            m10.f11838g = list4;
                            m10.f11839h = aVar5;
                            m10.f11840i = autoCloseable3;
                            m10.f11832a = i18;
                            m10.f11836e = z15;
                            m10.f11833b = i15;
                            m10.f11834c = i14;
                            m10.f11843l = 4;
                            objE = ((p316te.M) objE).E(m10);
                            if (objE == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            z14 = z15;
                            i17 = i18;
                            capturePipelineImpl4 = capturePipelineImpl3;
                            autoCloseable2 = autoCloseable3;
                            aVar6 = aVar5;
                            o10 = (E.O) objE;
                            p172kd.a.a(autoCloseable2, null);
                            String str3 = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(3, "CXCP")) {
                                Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + o10);
                            }
                            capturePipelineImpl = capturePipelineImpl4;
                            aVar4 = aVar6;
                            list2 = list4;
                            z11 = true;
                            i16 = 3;
                        } catch (Throwable th2) {
                            th = th2;
                            autoCloseable2 = autoCloseable;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                p172kd.a.a(autoCloseable2, th);
                                throw th3;
                            }
                        }
                    } else if (i12 != 0) {
                        z11 = true;
                        i16 = 3;
                        i17 = i19;
                        i14 = i12;
                        aVar4 = aVar3;
                        z14 = z13;
                        list2 = list3;
                    } else if (i19 == 0) {
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A");
                        }
                        m10.f11837f = capturePipelineImpl;
                        m10.f11838g = list3;
                        m10.f11839h = aVar3;
                        m10.f11832a = i19;
                        m10.f11836e = z13;
                        m10.f11833b = i15;
                        m10.f11834c = i12;
                        m10.f11843l = 5;
                        z11 = true;
                        if (d(this, j11, true, m10) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i17 = i19;
                        capturePipelineImpl2 = capturePipelineImpl;
                        i14 = i12;
                        aVar4 = aVar3;
                        z14 = z13;
                        list2 = list3;
                        String str4 = C1306c.f12063a;
                        i16 = 3;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A done");
                        }
                        capturePipelineImpl = capturePipelineImpl2;
                    } else {
                        z11 = true;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Awaiting 3A convergence");
                        }
                        n10 = new N(this);
                        m10.f11837f = capturePipelineImpl;
                        m10.f11838g = list3;
                        m10.f11839h = aVar3;
                        m10.f11832a = i19;
                        m10.f11836e = z13;
                        m10.f11833b = i15;
                        m10.f11834c = i12;
                        m10.f11843l = 6;
                        if (r(j11, n10, m10) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i17 = i19;
                        capturePipelineImpl2 = capturePipelineImpl;
                        i14 = i12;
                        aVar4 = aVar3;
                        z14 = z13;
                        list2 = list3;
                        String str5 = C1306c.f12063a;
                        i16 = 3;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: 3A convergence waiting done");
                        }
                        capturePipelineImpl = capturePipelineImpl2;
                    }
                    if (androidx.camera.core.h0.e(i16, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    i13 = i17;
                    aVar2 = aVar4;
                    i11 = i15;
                    z12 = z14;
                } else {
                    aVar2 = aVar;
                    z11 = true;
                    i13 = i19;
                    list2 = list;
                    i14 = i12;
                    capturePipelineImpl = this;
                    z12 = z10;
                }
                if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                    }
                    if (aVar2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    listC = capturePipelineImpl.o(aVar2);
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                    }
                } else {
                    listC = C2979o.c(C3279g.a(null));
                }
                list5 = listC;
                if (list2.contains(PipelineTask.POST_CAPTURE)) {
                    C3391d c3391d = capturePipelineImpl.f11714e.f12275f;
                    if (i11 != 0) {
                        z18 = z11;
                    } else {
                        z18 = false;
                    }
                    if (i14 == 0) {
                        z11 = false;
                    }
                    C3279g.e(c3391d, null, null, new L(list5, null, z18, this, z12, z11, i13), 3);
                }
                return list5;
            case 1:
                int i22 = m10.f11834c;
                i15 = m10.f11833b;
                boolean z19 = m10.f11836e;
                j11 = m10.f11835d;
                int i23 = m10.f11832a;
                a aVar8 = m10.f11839h;
                list3 = m10.f11838g;
                CapturePipelineImpl capturePipelineImpl5 = m10.f11837f;
                kotlin.q.b(objE);
                capturePipelineImpl = capturePipelineImpl5;
                i12 = i22;
                i19 = i23;
                aVar3 = aVar8;
                z13 = z19;
                String str6 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Setting torch done");
                }
                if (z13) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A for capture");
                    }
                    CameraGraph cameraGraphA2 = this.f11718i.a();
                    m10.f11837f = capturePipelineImpl;
                    m10.f11838g = list3;
                    m10.f11839h = aVar3;
                    m10.f11832a = i19;
                    m10.f11835d = j11;
                    m10.f11836e = z13;
                    m10.f11833b = i15;
                    m10.f11834c = i12;
                    m10.f11843l = 2;
                    objX0 = cameraGraphA2.X0(m10);
                    if (objX0 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    int i24 = i12;
                    i18 = i19;
                    i14 = i24;
                    a aVar9 = aVar3;
                    capturePipelineImpl3 = capturePipelineImpl;
                    objE = objX0;
                    z15 = z13;
                    aVar5 = aVar9;
                    autoCloseable = (AutoCloseable) objE;
                    CameraGraph.e eVar2 = (CameraGraph.e) autoCloseable;
                    if (i18 == 0) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (i18 == 0) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    m10.f11837f = capturePipelineImpl3;
                    m10.f11838g = list3;
                    m10.f11839h = aVar5;
                    m10.f11840i = autoCloseable;
                    m10.f11832a = i18;
                    m10.f11836e = z15;
                    m10.f11833b = i15;
                    m10.f11834c = i14;
                    m10.f11843l = 3;
                    c3304tE0 = eVar2.E0(z16, z17, 60, j11);
                    if (c3304tE0 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    autoCloseable3 = autoCloseable;
                    objE = c3304tE0;
                    list4 = list3;
                    m10.f11837f = capturePipelineImpl3;
                    m10.f11838g = list4;
                    m10.f11839h = aVar5;
                    m10.f11840i = autoCloseable3;
                    m10.f11832a = i18;
                    m10.f11836e = z15;
                    m10.f11833b = i15;
                    m10.f11834c = i14;
                    m10.f11843l = 4;
                    objE = ((p316te.M) objE).E(m10);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    z14 = z15;
                    i17 = i18;
                    capturePipelineImpl4 = capturePipelineImpl3;
                    autoCloseable2 = autoCloseable3;
                    aVar6 = aVar5;
                    o10 = (E.O) objE;
                    p172kd.a.a(autoCloseable2, null);
                    String str7 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + o10);
                    }
                    capturePipelineImpl = capturePipelineImpl4;
                    aVar4 = aVar6;
                    list2 = list4;
                    z11 = true;
                    i16 = 3;
                } else if (i12 != 0) {
                    z11 = true;
                    i16 = 3;
                    i17 = i19;
                    i14 = i12;
                    aVar4 = aVar3;
                    z14 = z13;
                    list2 = list3;
                } else if (i19 == 0) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A");
                    }
                    m10.f11837f = capturePipelineImpl;
                    m10.f11838g = list3;
                    m10.f11839h = aVar3;
                    m10.f11832a = i19;
                    m10.f11836e = z13;
                    m10.f11833b = i15;
                    m10.f11834c = i12;
                    m10.f11843l = 5;
                    z11 = true;
                    if (d(this, j11, true, m10) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i17 = i19;
                    capturePipelineImpl2 = capturePipelineImpl;
                    i14 = i12;
                    aVar4 = aVar3;
                    z14 = z13;
                    list2 = list3;
                    String str8 = C1306c.f12063a;
                    i16 = 3;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A done");
                    }
                    capturePipelineImpl = capturePipelineImpl2;
                } else {
                    z11 = true;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Awaiting 3A convergence");
                    }
                    n10 = new N(this);
                    m10.f11837f = capturePipelineImpl;
                    m10.f11838g = list3;
                    m10.f11839h = aVar3;
                    m10.f11832a = i19;
                    m10.f11836e = z13;
                    m10.f11833b = i15;
                    m10.f11834c = i12;
                    m10.f11843l = 6;
                    if (r(j11, n10, m10) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i17 = i19;
                    capturePipelineImpl2 = capturePipelineImpl;
                    i14 = i12;
                    aVar4 = aVar3;
                    z14 = z13;
                    list2 = list3;
                    String str9 = C1306c.f12063a;
                    i16 = 3;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: 3A convergence waiting done");
                    }
                    capturePipelineImpl = capturePipelineImpl2;
                }
                if (androidx.camera.core.h0.e(i16, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                }
                i13 = i17;
                aVar2 = aVar4;
                i11 = i15;
                z12 = z14;
                if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                    }
                    if (aVar2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    listC = capturePipelineImpl.o(aVar2);
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                    }
                } else {
                    listC = C2979o.c(C3279g.a(null));
                }
                list5 = listC;
                if (list2.contains(PipelineTask.POST_CAPTURE)) {
                    C3391d c3391d2 = capturePipelineImpl.f11714e.f12275f;
                    if (i11 != 0) {
                        z18 = z11;
                    } else {
                        z18 = false;
                    }
                    if (i14 == 0) {
                        z11 = false;
                    }
                    C3279g.e(c3391d2, null, null, new L(list5, null, z18, this, z12, z11, i13), 3);
                }
                return list5;
            case 2:
                i14 = m10.f11834c;
                i15 = m10.f11833b;
                z15 = m10.f11836e;
                j11 = m10.f11835d;
                i18 = m10.f11832a;
                aVar5 = m10.f11839h;
                list3 = m10.f11838g;
                capturePipelineImpl3 = m10.f11837f;
                kotlin.q.b(objE);
                autoCloseable = (AutoCloseable) objE;
                CameraGraph.e eVar3 = (CameraGraph.e) autoCloseable;
                if (i18 == 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (i18 == 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                m10.f11837f = capturePipelineImpl3;
                m10.f11838g = list3;
                m10.f11839h = aVar5;
                m10.f11840i = autoCloseable;
                m10.f11832a = i18;
                m10.f11836e = z15;
                m10.f11833b = i15;
                m10.f11834c = i14;
                m10.f11843l = 3;
                c3304tE0 = eVar3.E0(z16, z17, 60, j11);
                if (c3304tE0 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                autoCloseable3 = autoCloseable;
                objE = c3304tE0;
                list4 = list3;
                m10.f11837f = capturePipelineImpl3;
                m10.f11838g = list4;
                m10.f11839h = aVar5;
                m10.f11840i = autoCloseable3;
                m10.f11832a = i18;
                m10.f11836e = z15;
                m10.f11833b = i15;
                m10.f11834c = i14;
                m10.f11843l = 4;
                objE = ((p316te.M) objE).E(m10);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                z14 = z15;
                i17 = i18;
                capturePipelineImpl4 = capturePipelineImpl3;
                autoCloseable2 = autoCloseable3;
                aVar6 = aVar5;
                o10 = (E.O) objE;
                p172kd.a.a(autoCloseable2, null);
                String str10 = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + o10);
                }
                capturePipelineImpl = capturePipelineImpl4;
                aVar4 = aVar6;
                list2 = list4;
                z11 = true;
                i16 = 3;
                if (androidx.camera.core.h0.e(i16, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                }
                i13 = i17;
                aVar2 = aVar4;
                i11 = i15;
                z12 = z14;
                if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                    }
                    if (aVar2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    listC = capturePipelineImpl.o(aVar2);
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                    }
                } else {
                    listC = C2979o.c(C3279g.a(null));
                }
                list5 = listC;
                if (list2.contains(PipelineTask.POST_CAPTURE)) {
                    C3391d c3391d3 = capturePipelineImpl.f11714e.f12275f;
                    if (i11 != 0) {
                        z18 = z11;
                    } else {
                        z18 = false;
                    }
                    if (i14 == 0) {
                        z11 = false;
                    }
                    C3279g.e(c3391d3, null, null, new L(list5, null, z18, this, z12, z11, i13), 3);
                }
                return list5;
            case 3:
                i14 = m10.f11834c;
                i15 = m10.f11833b;
                z15 = m10.f11836e;
                i18 = m10.f11832a;
                autoCloseable3 = m10.f11840i;
                a aVar10 = m10.f11839h;
                list3 = m10.f11838g;
                CapturePipelineImpl capturePipelineImpl6 = m10.f11837f;
                try {
                    kotlin.q.b(objE);
                    capturePipelineImpl3 = capturePipelineImpl6;
                    aVar5 = aVar10;
                    list4 = list3;
                    m10.f11837f = capturePipelineImpl3;
                    m10.f11838g = list4;
                    m10.f11839h = aVar5;
                    m10.f11840i = autoCloseable3;
                    m10.f11832a = i18;
                    m10.f11836e = z15;
                    m10.f11833b = i15;
                    m10.f11834c = i14;
                    m10.f11843l = 4;
                    objE = ((p316te.M) objE).E(m10);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    z14 = z15;
                    i17 = i18;
                    capturePipelineImpl4 = capturePipelineImpl3;
                    autoCloseable2 = autoCloseable3;
                    aVar6 = aVar5;
                    o10 = (E.O) objE;
                    p172kd.a.a(autoCloseable2, null);
                    String str11 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + o10);
                    }
                    capturePipelineImpl = capturePipelineImpl4;
                    aVar4 = aVar6;
                    list2 = list4;
                    z11 = true;
                    i16 = 3;
                    if (androidx.camera.core.h0.e(i16, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    i13 = i17;
                    aVar2 = aVar4;
                    i11 = i15;
                    z12 = z14;
                    if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (aVar2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        listC = capturePipelineImpl.o(aVar2);
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                    } else {
                        listC = C2979o.c(C3279g.a(null));
                    }
                    list5 = listC;
                    if (list2.contains(PipelineTask.POST_CAPTURE)) {
                        C3391d c3391d4 = capturePipelineImpl.f11714e.f12275f;
                        if (i11 != 0) {
                            z18 = z11;
                        } else {
                            z18 = false;
                        }
                        if (i14 == 0) {
                            z11 = false;
                        }
                        C3279g.e(c3391d4, null, null, new L(list5, null, z18, this, z12, z11, i13), 3);
                    }
                    return list5;
                } catch (Throwable th4) {
                    th = th4;
                    autoCloseable2 = autoCloseable3;
                    throw th;
                }
            case 4:
                i14 = m10.f11834c;
                i15 = m10.f11833b;
                z14 = m10.f11836e;
                i17 = m10.f11832a;
                autoCloseable2 = m10.f11840i;
                aVar6 = m10.f11839h;
                list4 = m10.f11838g;
                capturePipelineImpl4 = m10.f11837f;
                try {
                    kotlin.q.b(objE);
                    o10 = (E.O) objE;
                    p172kd.a.a(autoCloseable2, null);
                    String str12 = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + o10);
                    }
                    capturePipelineImpl = capturePipelineImpl4;
                    aVar4 = aVar6;
                    list2 = list4;
                    z11 = true;
                    i16 = 3;
                    if (androidx.camera.core.h0.e(i16, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    i13 = i17;
                    aVar2 = aVar4;
                    i11 = i15;
                    z12 = z14;
                    if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (aVar2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        listC = capturePipelineImpl.o(aVar2);
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                    } else {
                        listC = C2979o.c(C3279g.a(null));
                    }
                    list5 = listC;
                    if (list2.contains(PipelineTask.POST_CAPTURE)) {
                        C3391d c3391d5 = capturePipelineImpl.f11714e.f12275f;
                        if (i11 != 0) {
                            z18 = z11;
                        } else {
                            z18 = false;
                        }
                        if (i14 == 0) {
                            z11 = false;
                        }
                        C3279g.e(c3391d5, null, null, new L(list5, null, z18, this, z12, z11, i13), 3);
                    }
                    return list5;
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            case 5:
                i14 = m10.f11834c;
                i15 = m10.f11833b;
                z14 = m10.f11836e;
                i17 = m10.f11832a;
                aVar4 = m10.f11839h;
                list2 = m10.f11838g;
                capturePipelineImpl2 = m10.f11837f;
                kotlin.q.b(objE);
                z11 = true;
                String str13 = C1306c.f12063a;
                i16 = 3;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: Locking 3A done");
                }
                capturePipelineImpl = capturePipelineImpl2;
                if (androidx.camera.core.h0.e(i16, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                }
                i13 = i17;
                aVar2 = aVar4;
                i11 = i15;
                z12 = z14;
                if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                    }
                    if (aVar2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    listC = capturePipelineImpl.o(aVar2);
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                    }
                } else {
                    listC = C2979o.c(C3279g.a(null));
                }
                list5 = listC;
                if (list2.contains(PipelineTask.POST_CAPTURE)) {
                    C3391d c3391d6 = capturePipelineImpl.f11714e.f12275f;
                    if (i11 != 0) {
                        z18 = z11;
                    } else {
                        z18 = false;
                    }
                    if (i14 == 0) {
                        z11 = false;
                    }
                    C3279g.e(c3391d6, null, null, new L(list5, null, z18, this, z12, z11, i13), 3);
                }
                return list5;
            case 6:
                i14 = m10.f11834c;
                i15 = m10.f11833b;
                z14 = m10.f11836e;
                i17 = m10.f11832a;
                aVar4 = m10.f11839h;
                list2 = m10.f11838g;
                capturePipelineImpl2 = m10.f11837f;
                kotlin.q.b(objE);
                z11 = true;
                String str14 = C1306c.f12063a;
                i16 = 3;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#torchApplyCapture: 3A convergence waiting done");
                }
                capturePipelineImpl = capturePipelineImpl2;
                if (androidx.camera.core.h0.e(i16, "CXCP")) {
                    Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                }
                i13 = i17;
                aVar2 = aVar4;
                i11 = i15;
                z12 = z14;
                if (list2.contains(PipelineTask.MAIN_CAPTURE)) {
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                    }
                    if (aVar2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    listC = capturePipelineImpl.o(aVar2);
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                    }
                } else {
                    listC = C2979o.c(C3279g.a(null));
                }
                list5 = listC;
                if (list2.contains(PipelineTask.POST_CAPTURE)) {
                    C3391d c3391d7 = capturePipelineImpl.f11714e.f12275f;
                    if (i11 != 0) {
                        z18 = z11;
                    } else {
                        z18 = false;
                    }
                    if (i14 == 0) {
                        z11 = false;
                    }
                    C3279g.e(c3391d7, null, null, new L(list5, null, z18, this, z12, z11, i13), 3);
                }
                return list5;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f6 A[PHI: r0
      0x00f6: PHI (r0v27 java.lang.Object) = (r0v13 java.lang.Object), (r0v1 java.lang.Object) binds: [B:46:0x00f3, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object q(a aVar, int i10, int i11, List list, p077ed.c cVar) throws Exception {
        O o10;
        a aVar2;
        List list2;
        int i12;
        a aVar3;
        boolean z10;
        if (cVar instanceof O) {
            o10 = (O) cVar;
            int i13 = o10.f11861f;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                o10.f11861f = i13 - Integer.MIN_VALUE;
            } else {
                o10 = new O(this, cVar);
            }
        } else {
            o10 = new O(this, cVar);
        }
        O o11 = o10;
        Object objH = o11.f11859d;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = o11.f11861f;
        if (i14 == 0) {
            kotlin.q.b(objH);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "CapturePipeline#torchAsFlashCapture");
            }
            if (((Boolean) this.f11719j.getValue()).booleanValue()) {
                o11.f11856a = aVar;
                o11.f11857b = list;
                o11.f11858c = i10;
                o11.f11861f = 1;
                Object objM = m(i11, o11);
                if (objM == obj) {
                    return obj;
                }
                list2 = list;
                aVar3 = aVar;
                objH = objM;
                i12 = i10;
            } else {
                aVar2 = aVar;
                list2 = list;
                i12 = i10;
            }
            o11.f11856a = null;
            o11.f11857b = null;
            o11.f11861f = 3;
            objH = h(aVar2, i12, list2, o11);
            if (objH == obj) {
                return obj;
            }
            return objH;
        }
        if (i14 != 1) {
            if (i14 == 2) {
                kotlin.q.b(objH);
            }
            if (i14 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(objH);
            return objH;
        }
        int i15 = o11.f11858c;
        List list3 = o11.f11857b;
        a aVar4 = o11.f11856a;
        kotlin.q.b(objH);
        i12 = i15;
        aVar3 = aVar4;
        list2 = list3;
        if (!((Boolean) objH).booleanValue()) {
            aVar2 = aVar3;
            o11.f11856a = null;
            o11.f11857b = null;
            o11.f11861f = 3;
            objH = h(aVar2, i12, list2, o11);
            if (objH == obj) {
                return obj;
            }
            return objH;
        }
        long j10 = U.f11912c;
        if (this.f11716g.b()) {
            z10 = false;
        } else {
            int i16 = this.f11713d.f12288b.value;
            String str2 = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "isInVideoUsage: videoUsage = " + i16);
            }
            if (i16 > 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        o11.f11856a = null;
        o11.f11857b = null;
        o11.f11861f = 2;
        objH = p(aVar3, i12, j10, list2, z10, o11);
        return objH == obj ? obj : objH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(long j10, Function1 function1, p077ed.c cVar) {
        Q q10;
        D0 d10;
        if (cVar instanceof Q) {
            q10 = (Q) cVar;
            int i10 = q10.f11886d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                q10.f11886d = i10 - Integer.MIN_VALUE;
            } else {
                q10 = new Q(this, cVar);
            }
        } else {
            q10 = new Q(this, cVar);
        }
        Object obj = q10.f11884b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = q10.f11886d;
        C1303a0 c1303a0 = this.f11715f;
        if (i11 == 0) {
            kotlin.q.b(obj);
            D0 d11 = new D0(j10, function1);
            m1 m1Var = this.f11714e;
            c1303a0.a(d11, m1Var.f12274e);
            C3279g.e(m1Var.f12275f, null, null, new T(d11, this, null), 3);
            long millis = TimeUnit.NANOSECONDS.toMillis(j10);
            S s10 = new S(d11, null);
            q10.f11883a = d11;
            q10.f11886d = 1;
            Object objC = p316te.V0.c(millis, s10, q10);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objC;
            d10 = d11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d10 = q10.f11883a;
            kotlin.q.b(obj);
        }
        if (((E.x) obj) == null) {
            c1303a0.c(d10);
        }
        return obj;
    }
}
