package H;

import E.C0560a;
import E.C0561b;
import E.C0562c;
import E.G;
import E.O;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p316te.C3311w0;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: Controller3A.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\fB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"LH/h;", "", "LH/o;", "graphProcessor", "Landroidx/camera/camera2/pipe/g;", "metadata", "LH/s;", "graphState3A", "LH/t;", "graphListener3A", "<init>", "(LH/o;Landroidx/camera/camera2/pipe/g;LH/s;LH/t;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @NotNull
    public static final A3.g f2550A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final Map<CaptureRequest.Key<?>, Object> f2559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final Map<CaptureRequest.Key<?>, Object> f2560o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final Map<CaptureRequest.Key<?>, Object> f2561p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final Object f2562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final C3304t f2563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f2566u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final Map<CaptureRequest.Key<Boolean>, Boolean> f2567v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public static final Object f2568w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public static final Map<CaptureRequest.Key<?>, Object> f2569x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public static final Map<CaptureRequest.Key<?>, Object> f2570y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public static final Object f2571z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f2572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f2573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final s f2574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final t f2575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public InterfaceC3302s f2576e;

    /* JADX INFO: compiled from: Controller3A.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R$\u0010\u0011\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0007R3\u0010\u001e\u001a!\u0012\u0017\u0012\u0015\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u0010¢\u0006\u0002\b\u001d\u0012\u0004\u0012\u00020\u001b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012R2\u0010\u001f\u001a \u0012\u0016\b\u0001\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u001c*\u0004\u0018\u00010\u00010\u00010\u0010\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0012R$\u0010 \u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0012R$\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0012R$\u0010\"\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0012R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"LH/h$a;", "", "<init>", "()V", "", "", "aeConvergedStateList", "Ljava/util/List;", "awbConvergedStateList", "afConvergedStateList", "aeLockedStateList", "awbLockedStateList", "afLockedStateList", "aePostPrecaptureStateList", "awbPostPrecaptureStateList", "", "Landroid/hardware/camera2/CaptureRequest$Key;", "parametersForAePrecapture", "Ljava/util/Map;", "parametersForAePrecaptureAndAfTrigger", "Lte/s;", "LE/O;", "deferredResult3ASubmitFailed", "Lte/s;", "aeUnlockedStateList", "afUnlockedStateList", "awbUnlockedStateList", "", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "unlock3APostCaptureLockAeParams", "unlock3APostCaptureLockAeAndCancelAfParams", "unlock3APostCaptureUnlockAeParams", "aePrecaptureCancelParams", "aePrecaptureAndAfCancelParams", "Lkotlin/Function1;", "LE/y;", "unlock3APostCaptureAfUnlockedCondition", "Lkotlin/jvm/functions/Function1;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
        f2551f = p174kotlin.collections.p.g(2, 4, 3);
        f2552g = p174kotlin.collections.p.g(2, 3);
        f2553h = p174kotlin.collections.p.g(2, 6, 4, 5);
        f2554i = C2979o.c(3);
        f2555j = C2979o.c(3);
        f2556k = p174kotlin.collections.p.g(4, 5);
        f2557l = p174kotlin.collections.p.g(2, 4, 3);
        f2558m = p174kotlin.collections.p.g(2, 3);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
        f2559n = H.d(new Pair(key, 1));
        f2560o = H.d(new Pair(key, 2));
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER;
        f2561p = H.d(new Pair(key2, 1));
        f2562q = I.h(new Pair(key, 1), new Pair(key2, 1));
        O.a.f1351b.getClass();
        f2563r = C3279g.a(new O(O.a.f1355f, null, 2, null));
        f2564s = p174kotlin.collections.p.g(0, 1, 2, 4);
        List<Integer> listG = p174kotlin.collections.p.g(0, 3, 1, 2, 6);
        f2565t = listG;
        f2566u = p174kotlin.collections.p.g(0, 1, 2);
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_LOCK;
        Boolean bool = Boolean.TRUE;
        f2567v = H.d(new Pair(key3, bool));
        f2568w = I.h(new Pair(key, 2), new Pair(key3, bool));
        f2569x = H.d(new Pair(key3, Boolean.FALSE));
        f2570y = H.d(new Pair(key2, 2));
        f2571z = I.h(new Pair(key, 2), new Pair(key2, 2));
        f2550A = w.a(H.d(new Pair(CaptureResult.CONTROL_AF_STATE, listG)));
    }

    public h(@NotNull o graphProcessor, @NotNull androidx.camera.camera2.pipe.g metadata, @NotNull s graphState3A, @NotNull t graphListener3A) {
        Intrinsics.checkNotNullParameter(graphProcessor, "graphProcessor");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(graphState3A, "graphState3A");
        Intrinsics.checkNotNullParameter(graphListener3A, "graphListener3A");
        this.f2572a = graphProcessor;
        this.f2573b = metadata;
        this.f2574c = graphState3A;
        this.f2575d = graphListener3A;
    }

    public static C3304t b(h hVar, C0560a c0560a, C0561b c0561b, C0562c c0562c, E.v vVar, List list, List list2, List list3, int i10) {
        C0561b c0561b2 = (i10 & 2) != 0 ? null : c0561b;
        C0562c c0562c2 = (i10 & 4) != 0 ? null : c0562c;
        E.v vVar2 = (i10 & 8) != 0 ? null : vVar;
        List list4 = (i10 & 16) != 0 ? null : list;
        List list5 = (i10 & 32) != 0 ? null : list2;
        List list6 = (i10 & 64) != 0 ? null : list3;
        if (hVar.f2572a.s() == null) {
            s.b(hVar.f2574c, c0560a, c0561b2, c0562c2, vVar2, list4, list5, list6, null, null, null, 896);
            hVar.f2572a.t(hVar.f2574c.a());
            return f2563r;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c0560a != null) {
            CaptureResult.Key CONTROL_AE_MODE = CaptureResult.CONTROL_AE_MODE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AE_MODE, "CONTROL_AE_MODE");
        }
        if (c0561b2 != null) {
            CaptureResult.Key CONTROL_AF_MODE = CaptureResult.CONTROL_AF_MODE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AF_MODE, "CONTROL_AF_MODE");
        }
        if (c0562c2 != null) {
            CaptureResult.Key CONTROL_AWB_MODE = CaptureResult.CONTROL_AWB_MODE;
            Intrinsics.checkNotNullExpressionValue(CONTROL_AWB_MODE, "CONTROL_AWB_MODE");
        }
        if (vVar2 != null) {
            CaptureResult.Key FLASH_MODE = CaptureResult.FLASH_MODE;
            Intrinsics.checkNotNullExpressionValue(FLASH_MODE, "FLASH_MODE");
        }
        v vVar3 = new v(I.o(linkedHashMap), (Integer) null, (Long) null, 6, (DefaultConstructorMarker) null);
        hVar.f2575d.h(vVar3);
        s.b(hVar.f2574c, c0560a, c0561b2, c0562c2, vVar2, list4, list5, list6, null, null, null, 896);
        hVar.f2572a.t(hVar.f2574c.a());
        C3304t c3304t = vVar3.f2663d;
        synchronized (hVar) {
            try {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Controller3A#update3A: cancelling previous request " + hVar.f2576e);
                }
                CoroutineContext.Element element = hVar.f2576e;
                if (element != null) {
                    CancellationException cancellationException = new CancellationException("A newer call for 3A state update initiated.");
                    cancellationException.initCause(null);
                    ((C3311w0) element).b(cancellationException);
                }
                hVar.f2576e = c3304t;
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3304t;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:130:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:135:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:139:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:152:0x0339  */
    /* JADX WARN: Code duplicated, block: B:155:0x035d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0363 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0365  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:162:0x03af  */
    /* JADX WARN: Code duplicated, block: B:165:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:166:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:168:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x0339, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object a(@Nullable List list, @Nullable List list2, @Nullable List list3, @Nullable G g10, @Nullable G g11, @Nullable G g12, @Nullable C0560a c0560a, @Nullable Function1 function1, @Nullable Function1 function2, int i10, @Nullable Long l9, @Nullable Long l10, @NotNull p077ed.c cVar) throws Throwable {
        i iVar;
        p174kotlin.jvm.internal.I i11;
        Function1 function1A;
        v vVar;
        C0560a c0560a2;
        Function1 function1A2;
        Long l11;
        Object obj;
        G g13;
        Map mapF;
        G g14;
        Integer num;
        Boolean bool;
        Boolean bool2;
        boolean z10;
        boolean z11;
        boolean z12;
        LinkedHashMap linkedHashMap;
        Map mapF2;
        C3304t c3304t;
        C0560a c0560a3;
        G g15 = g12;
        int i12 = i10;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i13 = iVar.f2587k;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                iVar.f2587k = i13 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object obj2 = iVar.f2585i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = iVar.f2587k;
        t tVar = this.f2575d;
        C3304t c3304t2 = f2563r;
        s sVar = this.f2574c;
        o oVar = this.f2572a;
        if (i14 == 0) {
            kotlin.q.b(obj2);
            i11 = new p174kotlin.jvm.internal.I();
            i11.f31220a = g11;
            androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
            androidx.camera.camera2.pipe.g gVar = this.f2573b;
            aVar.getClass();
            if (!androidx.camera.camera2.pipe.g.a.a(gVar)) {
                i11.f31220a = null;
            }
            if (g10 == null && i11.f31220a == 0 && g15 == null) {
                O.a.f1351b.getClass();
                return C3279g.a(new O(0, null, null));
            }
            s.b(this.f2574c, null, null, null, null, list, list2, list3, null, null, null, 911);
            oVar.t(sVar.a());
            if (oVar.s() == null) {
                return c3304t2;
            }
            G g16 = (G) i11.f31220a;
            G.f1333b.getClass();
            int i15 = G.f1336e;
            if (g16 == null ? false : G.b(g16.f1337a, i15)) {
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "lock3A - sending a request to unlock af first.");
                }
                if (!oVar.u(f2560o)) {
                    return c3304t2;
                }
            }
            if (j.a(g10) || j.b((G) i11.f31220a) || j.c(g12)) {
                if (function1 == null) {
                    boolean zA = j.a(g10);
                    boolean zB = j.b((G) i11.f31220a);
                    boolean zC = j.c(g12);
                    if (zA || zB || zC) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (zA) {
                            linkedHashMap2.put(CaptureResult.CONTROL_AE_STATE, f2551f);
                        }
                        if (zC) {
                            linkedHashMap2.put(CaptureResult.CONTROL_AWB_STATE, f2552g);
                        }
                        if (zB) {
                            linkedHashMap2.put(CaptureResult.CONTROL_AF_STATE, f2553h);
                        }
                        mapF = linkedHashMap2;
                    } else {
                        mapF = I.f();
                        c3304t2 = c3304t2;
                    }
                    function1A = w.a(mapF);
                } else {
                    c3304t2 = c3304t2;
                    function1A = function1;
                }
                vVar = new v((Function1<? super E.y, Boolean>) function1A, new Integer(i12), l9);
                tVar.h(vVar);
                Boolean bool3 = g10 == null ? false : G.b(g10.f1337a, i15) ? Boolean.FALSE : null;
                Boolean bool4 = g15 == null ? false : G.b(g15.f1337a, i15) ? Boolean.FALSE : null;
                if (bool3 != null || bool4 != null) {
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", "lock3A - setting aeLock=" + bool3 + ", awbLock=" + bool4);
                    }
                    s.b(this.f2574c, null, null, null, null, null, null, null, bool3, null, bool4, 383);
                }
                oVar.t(sVar.a());
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    StringBuilder sb2 = new StringBuilder("lock3A - waiting for");
                    sb2.append(j.a(g10) ? " ae" : "");
                    sb2.append(j.b((G) i11.f31220a) ? " af" : "");
                    sb2.append(j.c(g12) ? " awb" : "");
                    sb2.append(" to converge before locking them.");
                    Log.d("CXCP", sb2.toString());
                }
                C3304t c3304t3 = vVar.f2663d;
                iVar.f2577a = g10;
                iVar.f2578b = g15;
                c0560a2 = c0560a;
                iVar.f2579c = c0560a2;
                iVar.f2580d = function2;
                iVar.f2581e = l10;
                iVar.f2582f = i11;
                iVar.f2583g = vVar;
                iVar.f2584h = i12;
                iVar.f2587k = 1;
                Object objY = c3304t3.y(iVar);
                if (objY == coroutineSingletons) {
                    return coroutineSingletons;
                }
                function1A2 = function2;
                l11 = l10;
                obj = objY;
                g13 = g10;
            } else {
                c0560a2 = c0560a;
                function1A2 = function2;
                l11 = l10;
                g13 = g10;
                c3304t2 = c3304t2;
            }
            g14 = (G) i11.f31220a;
            num = new Integer(i12);
            if (g13 == null) {
                bool = null;
            } else {
                bool = Boolean.TRUE;
            }
            if (g15 == null) {
                bool2 = null;
            } else {
                bool2 = Boolean.TRUE;
            }
            if (bool != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (g14 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (bool2 != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z10 || z11 || z12) {
                linkedHashMap = new LinkedHashMap();
                if (z10) {
                    linkedHashMap.put(CaptureResult.CONTROL_AE_STATE, f2554i);
                }
                if (z11) {
                    linkedHashMap.put(CaptureResult.CONTROL_AF_STATE, f2556k);
                }
                if (z12) {
                    linkedHashMap.put(CaptureResult.CONTROL_AWB_STATE, f2555j);
                }
                mapF2 = linkedHashMap;
            } else {
                mapF2 = I.f();
            }
            if (function1A2 == null || !mapF2.isEmpty()) {
                if (function1A2 == null) {
                    function1A2 = w.a(mapF2);
                }
                v vVar2 = new v((Function1<? super E.y, Boolean>) function1A2, num, l11);
                tVar.h(vVar2);
                s.b(this.f2574c, null, null, null, null, null, null, null, bool, null, bool2, 383);
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "lock3A - submitting request with aeLock=" + bool + " , awbLock=" + bool2);
                }
                oVar.t(sVar.a());
                c3304t = vVar2.f2663d;
            } else {
                c3304t = null;
            }
            if (g14 == null) {
                Intrinsics.c(c3304t);
            } else {
                if (c0560a2 != null) {
                    c0560a3 = sVar.f2658a.value.f2667a;
                    s.b(this.f2574c, C0560a.a(c0560a2.f1390a), null, null, null, null, null, null, null, null, null, 1022);
                    oVar.t(sVar.a());
                } else {
                    c0560a3 = null;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "lock3A - submitting a request to lock af.");
                }
                if (!oVar.u(f2559n)) {
                    return c3304t2;
                }
                s.b(this.f2574c, null, null, null, null, null, null, null, null, Boolean.TRUE, null, 767);
                if (c0560a3 != null) {
                    s.b(this.f2574c, C0560a.a(c0560a3.f1390a), null, null, null, null, null, null, null, null, null, 1022);
                    oVar.t(sVar.a());
                }
                Intrinsics.c(c3304t);
            }
            return c3304t;
        }
        if (i14 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i16 = iVar.f2584h;
        v vVar3 = iVar.f2583g;
        p174kotlin.jvm.internal.I i17 = iVar.f2582f;
        l11 = iVar.f2581e;
        function1A2 = iVar.f2580d;
        C0560a c0560a4 = iVar.f2579c;
        G g17 = iVar.f2578b;
        g13 = iVar.f2577a;
        kotlin.q.b(obj2);
        c3304t2 = c3304t2;
        vVar = vVar3;
        g15 = g17;
        c0560a2 = c0560a4;
        obj = obj2;
        i11 = i17;
        i12 = i16;
        O o10 = (O) obj;
        G.i.f2339a.getClass();
        if (G.i.f2340b) {
            StringBuilder sb3 = new StringBuilder("lock3A - converged at frame number=");
            E.y yVar = o10.f1350b;
            sb3.append(yVar != null ? new Long(yVar.M0()) : null);
            sb3.append(", status=");
            sb3.append((Object) O.a.a(o10.f1349a));
            Log.d("CXCP", sb3.toString());
        } else {
            i12 = i12;
        }
        int i18 = o10.f1349a;
        O.a.f1351b.getClass();
        if (!(i18 == 0)) {
            return vVar.f2663d;
        }
        g15 = g15;
        i12 = i12;
        g14 = (G) i11.f31220a;
        num = new Integer(i12);
        if (g13 == null) {
            bool = null;
        } else {
            bool = Boolean.TRUE;
        }
        if (g15 == null) {
            bool2 = null;
        } else {
            bool2 = Boolean.TRUE;
        }
        if (bool != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (g14 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (bool2 != null) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z10) {
            linkedHashMap = new LinkedHashMap();
            if (z10) {
                linkedHashMap.put(CaptureResult.CONTROL_AE_STATE, f2554i);
            }
            if (z11) {
                linkedHashMap.put(CaptureResult.CONTROL_AF_STATE, f2556k);
            }
            if (z12) {
                linkedHashMap.put(CaptureResult.CONTROL_AWB_STATE, f2555j);
            }
            mapF2 = linkedHashMap;
        } else {
            linkedHashMap = new LinkedHashMap();
            if (z10) {
                linkedHashMap.put(CaptureResult.CONTROL_AE_STATE, f2554i);
            }
            if (z11) {
                linkedHashMap.put(CaptureResult.CONTROL_AF_STATE, f2556k);
            }
            if (z12) {
                linkedHashMap.put(CaptureResult.CONTROL_AWB_STATE, f2555j);
            }
            mapF2 = linkedHashMap;
        }
        if (function1A2 == null) {
            if (function1A2 == null) {
                function1A2 = w.a(mapF2);
            }
            v vVar4 = new v((Function1<? super E.y, Boolean>) function1A2, num, l11);
            tVar.h(vVar4);
            s.b(this.f2574c, null, null, null, null, null, null, null, bool, null, bool2, 383);
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "lock3A - submitting request with aeLock=" + bool + " , awbLock=" + bool2);
            }
            oVar.t(sVar.a());
            c3304t = vVar4.f2663d;
        } else {
            if (function1A2 == null) {
                function1A2 = w.a(mapF2);
            }
            v vVar5 = new v((Function1<? super E.y, Boolean>) function1A2, num, l11);
            tVar.h(vVar5);
            s.b(this.f2574c, null, null, null, null, null, null, null, bool, null, bool2, 383);
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "lock3A - submitting request with aeLock=" + bool + " , awbLock=" + bool2);
            }
            oVar.t(sVar.a());
            c3304t = vVar5.f2663d;
        }
        if (g14 == null) {
            Intrinsics.c(c3304t);
        } else {
            if (c0560a2 != null) {
                c0560a3 = sVar.f2658a.value.f2667a;
                s.b(this.f2574c, C0560a.a(c0560a2.f1390a), null, null, null, null, null, null, null, null, null, 1022);
                oVar.t(sVar.a());
            } else {
                c0560a3 = null;
            }
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "lock3A - submitting a request to lock af.");
            }
            if (!oVar.u(f2559n)) {
                return c3304t2;
            }
            s.b(this.f2574c, null, null, null, null, null, null, null, null, Boolean.TRUE, null, 767);
            if (c0560a3 != null) {
                s.b(this.f2574c, C0560a.a(c0560a3.f1390a), null, null, null, null, null, null, null, null, null, 1022);
                oVar.t(sVar.a());
            }
            Intrinsics.c(c3304t);
        }
        return c3304t;
    }
}
