package F9;

import com.onesignal.common.threading.F;
import com.onesignal.common.threading.O;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.GroupComparisonType;
import com.onesignal.debug.LogLevel;
import com.onesignal.user.internal.jwt.JwtRequirement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.SynchronizedLazyImpl;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p316te.C3284i0;
import p316te.C3304t;
import p316te.G;
import p316te.H;
import p316te.P;
import p316te.Q0;
import p316te.V0;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0014\u0015\u0016BE\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"LF9/b;", "LE9/c;", "LM9/b;", "", "LE9/b;", "executors", "LF9/a;", "_operationModelStore", "Lt9/b;", "_configModelStore", "LN9/a;", "_time", "LVb/a;", "_newRecordState", "LQb/c;", "_jwtTokenStore", "Lu9/d;", "_identityVerificationService", "<init>", "(Ljava/util/List;LF9/a;Lt9/b;LN9/a;LVb/a;LQb/c;Lu9/d;)V", "a", "b", "c", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements E9.c, M9.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f2109q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final F9.a f2110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f2111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final N9.a f2112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Vb.a f2113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Qb.c f2114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p327u9.d f2115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final ArrayList f2118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f2119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final O<C0027b> f2120k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2121l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2122m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final f f2123n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final C3304t f2124o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2125p;

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LF9/b$a;", "", "<init>", "()V", "", "MAX_BACKOFF_DOUBLINGS", "I", "", "MIN_JITTER", "D", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: F9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LF9/b$b;", "", "", "force", "", "previousWaitedTime", "<init>", "(ZJ)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0027b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2127b;

        public C0027b(boolean z10, long j10) {
            this.f2126a = z10;
            this.f2127b = j10;
        }

        public /* synthetic */ C0027b(boolean z10, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, (i10 & 2) != 0 ? 0L : j10);
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LF9/b$c;", "", "LE9/e;", "operation", "Lcom/onesignal/common/threading/O;", "LE9/g;", "waiter", "", "bucket", "retries", "<init>", "(LE9/e;Lcom/onesignal/common/threading/O;II)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final E9.e f2128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f2131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final ArrayList f2132e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public volatile E9.g f2133f;

        public c(@NotNull E9.e operation, @Nullable O<E9.g> o10, int i10, int i11) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.f2128a = operation;
            this.f2129b = i10;
            this.f2130c = i11;
            ArrayList arrayList = new ArrayList();
            this.f2132e = arrayList;
            if (o10 != null) {
                arrayList.add(o10);
            }
        }

        public /* synthetic */ c(E9.e eVar, O o10, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, (i12 & 2) != 0 ? null : o10, i10, (i12 & 8) != 0 ? 0 : i11);
        }

        public final void a(@NotNull ArrayList incoming) {
            Intrinsics.checkNotNullParameter(incoming, "incoming");
            synchronized (this) {
                E9.g gVar = this.f2133f;
                if (gVar == null) {
                    this.f2132e.addAll(incoming);
                    return;
                }
                Iterator it = incoming.iterator();
                while (it.hasNext()) {
                    ((O) it.next()).b(gVar);
                }
            }
        }

        public final void b(@NotNull E9.g result) {
            List listI0;
            Intrinsics.checkNotNullParameter(result, "result");
            synchronized (this) {
                this.f2133f = result;
                listI0 = CollectionsKt.i0(this.f2132e);
                this.f2132e.clear();
                Unit unit = Unit.f31176a;
            }
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                ((O) it.next()).b(result);
            }
        }

        @NotNull
        public final String toString() {
            return "bucket:" + this.f2129b + ", retries:" + this.f2130c + ", retryAt:" + this.f2131d + ", operation:" + this.f2128a + '\n';
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2134a;

        static {
            int[] iArr = new int[ExecutionResult.values().length];
            try {
                iArr[ExecutionResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExecutionResult.FAIL_UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExecutionResult.FAIL_NORETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExecutionResult.FAIL_CONFLICT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExecutionResult.SUCCESS_STARTING_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ExecutionResult.FAIL_RETRY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ExecutionResult.FAIL_PAUSE_OPREPO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f2134a = iArr;
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo$enqueue$1", f = "OperationRepo.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E9.e f2136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f2137c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(E9.e eVar, boolean z10, p045cd.b<? super e> bVar) {
            super(2, bVar);
            this.f2136b = eVar;
            this.f2137c = z10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return b.this.new e(this.f2136b, this.f2137c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            b bVar = b.this;
            E9.e eVar = this.f2136b;
            bVar.k(new c(eVar, null, bVar.f2125p, 0, 10, null), this.f2137c, true, null);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Double;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class f extends Lambda implements Function0<Double> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f2138a = new f();

        public f() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Double invoke() {
            p267qd.c.f35413a.getClass();
            return Double.valueOf(p267qd.c.f35414b.c(0.5d));
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function0<G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f2139a = new g();

        public g() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final G invoke() {
            return H.a(new C3284i0(Executors.unconfigurableExecutorService(Executors.newScheduledThreadPool(1, new Q0(new AtomicInteger())))));
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "ivRequired", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class h extends Lambda implements Function1<Boolean, Unit> {
        public h() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            b bVar = b.this;
            bVar.getClass();
            F.g(new F9.h(bVar, zBooleanValue, null));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo$start$2", f = "OperationRepo.kt", l = {169}, m = "invokeSuspend")
    public static final class i extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2141a;

        public i(p045cd.b<? super i> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return b.this.new i(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((i) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2141a;
            if (i10 == 0) {
                q.b(obj);
                b bVar = b.this;
                F9.a aVar = bVar.f2110a;
                aVar.v();
                Iterator it = CollectionsKt.X(aVar.u()).iterator();
                while (it.hasNext()) {
                    bVar.k(new c((E9.e) it.next(), null, bVar.f2125p, 0, 10, null), false, false, 0);
                }
                bVar.f2124o.W(Unit.f31176a);
                this.f2141a = 1;
                if (b.f(bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    public b(@NotNull List<? extends E9.b> executors, @NotNull F9.a _operationModelStore, @NotNull p311t9.b _configModelStore, @NotNull N9.a _time, @NotNull Vb.a _newRecordState, @NotNull Qb.c _jwtTokenStore, @NotNull p327u9.d _identityVerificationService) {
        Intrinsics.checkNotNullParameter(executors, "executors");
        Intrinsics.checkNotNullParameter(_operationModelStore, "_operationModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        Intrinsics.checkNotNullParameter(_jwtTokenStore, "_jwtTokenStore");
        Intrinsics.checkNotNullParameter(_identityVerificationService, "_identityVerificationService");
        this.f2110a = _operationModelStore;
        this.f2111b = _configModelStore;
        this.f2112c = _time;
        this.f2113d = _newRecordState;
        this.f2114e = _jwtTokenStore;
        this.f2115f = _identityVerificationService;
        this.f2116g = kotlin.m.b(g.f2139a);
        this.f2118i = new ArrayList();
        this.f2119j = new LinkedHashMap();
        this.f2120k = new O<>();
        this.f2123n = f.f2138a;
        this.f2124o = C3279g.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (E9.b bVar : executors) {
            Iterator<String> it = bVar.b().iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), bVar);
            }
        }
        this.f2117h = linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0129 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00ca, B:44:0x00d7, B:46:0x00e3, B:48:0x00eb, B:50:0x00f9, B:53:0x00ff, B:55:0x0114, B:58:0x011b, B:61:0x0122, B:66:0x012f, B:68:0x0135, B:69:0x0144, B:71:0x014a, B:73:0x0156, B:77:0x015d), top: B:108:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00ca, B:44:0x00d7, B:46:0x00e3, B:48:0x00eb, B:50:0x00f9, B:53:0x00ff, B:55:0x0114, B:58:0x011b, B:61:0x0122, B:66:0x012f, B:68:0x0135, B:69:0x0144, B:71:0x014a, B:73:0x0156, B:77:0x015d), top: B:108:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00ca, B:44:0x00d7, B:46:0x00e3, B:48:0x00eb, B:50:0x00f9, B:53:0x00ff, B:55:0x0114, B:58:0x011b, B:61:0x0122, B:66:0x012f, B:68:0x0135, B:69:0x0144, B:71:0x014a, B:73:0x0156, B:77:0x015d), top: B:108:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3 A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00ca, B:44:0x00d7, B:46:0x00e3, B:48:0x00eb, B:50:0x00f9, B:53:0x00ff, B:55:0x0114, B:58:0x011b, B:61:0x0122, B:66:0x012f, B:68:0x0135, B:69:0x0144, B:71:0x014a, B:73:0x0156, B:77:0x015d), top: B:108:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0135 A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00ca, B:44:0x00d7, B:46:0x00e3, B:48:0x00eb, B:50:0x00f9, B:53:0x00ff, B:55:0x0114, B:58:0x011b, B:61:0x0122, B:66:0x012f, B:68:0x0135, B:69:0x0144, B:71:0x014a, B:73:0x0156, B:77:0x015d), top: B:108:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:71:0x014a A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00ca, B:44:0x00d7, B:46:0x00e3, B:48:0x00eb, B:50:0x00f9, B:53:0x00ff, B:55:0x0114, B:58:0x011b, B:61:0x0122, B:66:0x012f, B:68:0x0135, B:69:0x0144, B:71:0x014a, B:73:0x0156, B:77:0x015d), top: B:108:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0156 A[Catch: all -> 0x00d4, TryCatch #1 {all -> 0x00d4, blocks: (B:36:0x00ab, B:37:0x00b6, B:39:0x00bc, B:41:0x00ca, B:44:0x00d7, B:46:0x00e3, B:48:0x00eb, B:50:0x00f9, B:53:0x00ff, B:55:0x0114, B:58:0x011b, B:61:0x0122, B:66:0x012f, B:68:0x0135, B:69:0x0144, B:71:0x014a, B:73:0x0156, B:77:0x015d), top: B:108:0x00ab }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0169  */
    /* JADX WARN: Code duplicated, block: B:84:0x0173  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x01da -> B:103:0x01dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object f(F9.b r17, p077ed.c r18) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F9.b.f(F9.b, ed.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E9.c
    @Nullable
    public final Object a(@NotNull Sb.f fVar, boolean z10, @NotNull p077ed.c cVar) {
        F9.d dVar;
        E9.e eVar;
        long j10;
        if (cVar instanceof F9.d) {
            dVar = (F9.d) cVar;
            int i10 = dVar.f2152e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f2152e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new F9.d(this, cVar);
            }
        } else {
            dVar = new F9.d(this, cVar);
        }
        Object objC = dVar.f2150c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f2152e;
        if (i11 == 0) {
            q.b(objC);
            if (l(fVar)) {
                return new E9.g(false, null, null, null, 14, null);
            }
            S9.a.f(LogLevel.DEBUG, "OperationRepo.enqueueAndWait(operation: " + fVar + ", force: " + z10 + ')');
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            fVar.W(string);
            O o10 = new O();
            C3279g.e((G) this.f2116g.getValue(), null, null, new F9.e(this, fVar, o10, z10, null), 3);
            long opRepoAwaitTimeout = this.f2111b.f().getOpRepoAwaitTimeout();
            F9.f fVar2 = new F9.f(o10, null);
            dVar.f2148a = fVar;
            dVar.f2149b = opRepoAwaitTimeout;
            dVar.f2152e = 1;
            objC = V0.c(opRepoAwaitTimeout, fVar2, dVar);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            eVar = fVar;
            j10 = opRepoAwaitTimeout;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = dVar.f2149b;
            eVar = dVar.f2148a;
            q.b(objC);
        }
        E9.g gVar = (E9.g) objC;
        if (gVar != null) {
            return gVar;
        }
        S9.a.i("OperationRepo.enqueueAndWait timed out after " + j10 + " ms: " + eVar, null);
        return new E9.g(false, null, null, null, 14, null);
    }

    @Override // E9.c
    public final void b(@NotNull E9.e operation, boolean z10) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (l(operation)) {
            return;
        }
        S9.a.f(LogLevel.DEBUG, "OperationRepo.enqueue(operation: " + operation + ", flush: " + z10 + ')');
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        operation.W(string);
        C3279g.e((G) this.f2116g.getValue(), null, null, new e(operation, z10, null), 3);
    }

    @Override // E9.c
    public final void c() {
        boolean z10;
        long jA = this.f2112c.a();
        synchronized (this.f2118i) {
            try {
                this.f2122m = true;
                ArrayList arrayList = this.f2118i;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((c) obj).f2131d > jA) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).f2131d = 0L;
                }
                z10 = !arrayList2.isEmpty();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2120k.b(new C0027b(z10, 0L, 2, null));
    }

    @Override // E9.c
    public final <T extends E9.e> boolean d(@NotNull p174kotlin.reflect.c<T> type) {
        boolean z10;
        Intrinsics.checkNotNullParameter(type, "type");
        synchronized (this.f2118i) {
            try {
                ArrayList arrayList = this.f2118i;
                z10 = false;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (type.r(((c) it.next()).f2128a)) {
                            z10 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Override // E9.c
    @Nullable
    public final Object e(@NotNull p077ed.i iVar) throws Throwable {
        Object objY = this.f2124o.y(iVar);
        return objY == CoroutineSingletons.COROUTINE_SUSPENDED ? objY : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object g(long j10, @NotNull p077ed.c cVar) {
        F9.c cVar2;
        b bVar;
        if (cVar instanceof F9.c) {
            cVar2 = (F9.c) cVar;
            int i10 = cVar2.f2147e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f2147e = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new F9.c(this, cVar);
            }
        } else {
            cVar2 = new F9.c(this, cVar);
        }
        Object obj = cVar2.f2145c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f2147e;
        if (i11 == 0) {
            q.b(obj);
            cVar2.f2143a = this;
            cVar2.f2144b = j10;
            cVar2.f2147e = 1;
            if (P.a(j10, cVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = cVar2.f2144b;
            bVar = cVar2.f2143a;
            q.b(obj);
        }
        synchronized (bVar.f2118i) {
            if (!bVar.f2118i.isEmpty()) {
                bVar.f2120k.b(new C0027b(false, j10));
            }
        }
        return Unit.f31176a;
    }

    public final void h(List<c> list, E9.a aVar) {
        List<c> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            this.f2110a.x(((c) it.next()).f2128a.getId(), "NORMAL");
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            ((c) it2.next()).b(o.a(aVar, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0268  */
    /* JADX WARN: Code duplicated, block: B:103:0x026b A[Catch: all -> 0x02d3, TryCatch #9 {all -> 0x02d3, blocks: (B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b), top: B:287:0x0262, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02bb A[Catch: all -> 0x02d3, TryCatch #9 {all -> 0x02d3, blocks: (B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b), top: B:287:0x0262, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c5 A[Catch: all -> 0x02d3, TryCatch #9 {all -> 0x02d3, blocks: (B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b), top: B:287:0x0262, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02dd A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02e3 A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x030e A[Catch: all -> 0x031f, TryCatch #15 {all -> 0x031f, blocks: (B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:298:0x02fc, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0331 A[Catch: all -> 0x031f, LOOP:13: B:132:0x032b->B:134:0x0331, LOOP_END, TryCatch #15 {all -> 0x031f, blocks: (B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:298:0x02fc, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0344 A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x036f A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x03c8 A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03ce A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x03db A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ed A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0406 A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0418 A[Catch: all -> 0x00e5, LOOP:16: B:171:0x0412->B:173:0x0418, LOOP_END, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0437 A[Catch: all -> 0x00e5, LOOP:17: B:175:0x0431->B:177:0x0437, LOOP_END, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0449 A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x045e A[Catch: all -> 0x048e, LOOP:6: B:183:0x0458->B:185:0x045e, LOOP_END, TryCatch #7 {all -> 0x048e, blocks: (B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490), top: B:283:0x044c, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x049a A[Catch: all -> 0x00e5, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x04bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:199:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d1 A[Catch: all -> 0x04e1, TryCatch #0 {all -> 0x04e1, blocks: (B:203:0x04c5, B:204:0x04cb, B:206:0x04d1, B:208:0x04dd, B:214:0x04e7, B:215:0x04f1), top: B:270:0x04c5 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x04dd A[Catch: all -> 0x04e1, TryCatch #0 {all -> 0x04e1, blocks: (B:203:0x04c5, B:204:0x04cb, B:206:0x04d1, B:208:0x04dd, B:214:0x04e7, B:215:0x04f1), top: B:270:0x04c5 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:232:0x053c A[Catch: all -> 0x054b, TryCatch #6 {all -> 0x054b, blocks: (B:229:0x0530, B:230:0x0536, B:232:0x053c, B:234:0x0548, B:240:0x0551, B:241:0x055b), top: B:281:0x0530 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0548 A[Catch: all -> 0x054b, TryCatch #6 {all -> 0x054b, blocks: (B:229:0x0530, B:230:0x0536, B:232:0x053c, B:234:0x0548, B:240:0x0551, B:241:0x055b), top: B:281:0x0530 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x054d  */
    /* JADX WARN: Code duplicated, block: B:270:0x04c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0530 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x044c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x0262 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x02fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x04e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x04e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0551 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x0550 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x037c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0369 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7 A[Catch: all -> 0x00e5, LOOP:3: B:41:0x00d1->B:43:0x00d7, LOOP_END, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8 A[Catch: all -> 0x0106, LOOP:4: B:49:0x00f2->B:51:0x00f8, LOOP_END, TryCatch #5 {all -> 0x0106, blocks: (B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108), top: B:279:0x00ec, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x011d A[Catch: all -> 0x00e5, LOOP:5: B:57:0x0117->B:59:0x011d, LOOP_END, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x014d A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:65:0x0154 A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0177 A[Catch: all -> 0x00e5, LOOP:7: B:66:0x0171->B:68:0x0177, LOOP_END, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x019b A[Catch: all -> 0x01b2, LOOP:8: B:72:0x0195->B:74:0x019b, LOOP_END, TryCatch #8 {all -> 0x01b2, blocks: (B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4), top: B:285:0x0188, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ba A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e2 A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0202 A[Catch: all -> 0x00e5, LOOP:9: B:87:0x01fc->B:89:0x0202, LOOP_END, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x021c A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x022a A[Catch: all -> 0x00e5, TryCatch #2 {all -> 0x00e5, blocks: (B:38:0x00ae, B:40:0x00ca, B:41:0x00d1, B:43:0x00d7, B:46:0x00e9, B:47:0x00eb, B:55:0x010a, B:56:0x010b, B:57:0x0117, B:59:0x011d, B:60:0x013d, B:61:0x013e, B:62:0x013f, B:63:0x014a, B:178:0x0445, B:180:0x0449, B:181:0x044b, B:189:0x0492, B:191:0x0494, B:192:0x0495, B:193:0x0496, B:195:0x049a, B:65:0x0154, B:66:0x0171, B:68:0x0177, B:69:0x0185, B:70:0x0187, B:78:0x01b6, B:80:0x01b8, B:81:0x01b9, B:82:0x01ba, B:84:0x01e2, B:86:0x01e8, B:87:0x01fc, B:89:0x0202, B:90:0x020f, B:92:0x021c, B:93:0x0224, B:95:0x022a, B:98:0x0236, B:99:0x0261, B:115:0x02d7, B:117:0x02db, B:118:0x02dc, B:119:0x02dd, B:120:0x02e2, B:121:0x02e3, B:122:0x02fb, B:136:0x0340, B:138:0x0342, B:139:0x0343, B:140:0x0344, B:141:0x0369, B:143:0x036f, B:145:0x037c, B:146:0x0380, B:148:0x0386, B:150:0x038c, B:151:0x0399, B:159:0x03bb, B:160:0x03bc, B:161:0x03c6, B:162:0x03c7, B:163:0x03c8, B:164:0x03ce, B:166:0x03db, B:169:0x03ed, B:170:0x0406, B:171:0x0412, B:173:0x0418, B:174:0x042a, B:175:0x0431, B:177:0x0437, B:48:0x00ec, B:49:0x00f2, B:51:0x00f8, B:54:0x0108, B:182:0x044c, B:183:0x0458, B:185:0x045e, B:188:0x0490, B:71:0x0188, B:72:0x0195, B:74:0x019b, B:77:0x01b4, B:100:0x0262, B:104:0x026f, B:105:0x02b5, B:107:0x02bb, B:109:0x02c5, B:111:0x02ca, B:114:0x02d5, B:103:0x026b, B:152:0x039a, B:153:0x03a4, B:155:0x03aa, B:158:0x03b9, B:123:0x02fc, B:124:0x0308, B:126:0x030e, B:128:0x031b, B:131:0x0321, B:132:0x032b, B:134:0x0331, B:135:0x033e), top: B:274:0x00ae, inners: #5, #7, #8, #9, #12, #15 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x0344, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:169:0x03ed, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0154, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x01ba, please report this as an issue */
    @Nullable
    public final Object i(@NotNull ArrayList arrayList, @NotNull p077ed.c cVar) throws Throwable {
        F9.g gVar;
        b bVar;
        ArrayList arrayList2;
        c cVar2;
        b bVar2;
        E9.a aVar;
        int i10;
        Iterator<T> it;
        Iterator<T> it2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it3;
        long jA;
        p311t9.a aVarF;
        Integer num;
        int iIntValue;
        long jMin;
        Iterator<T> it4;
        Iterator<T> it5;
        int i11;
        long jMin2;
        long jMax;
        long j10;
        int i12;
        Iterator<T> it6;
        long opRepoPostCreateDelay;
        F9.g gVar2;
        CoroutineSingletons coroutineSingletons;
        Iterator<T> it7;
        Iterator it8;
        Sb.f fVar;
        Iterator<T> it9;
        E9.e eVar;
        Sb.f fVar2;
        Iterator<T> it10;
        E9.e eVar2;
        Sb.f fVar3;
        List<c> list = arrayList;
        if (cVar instanceof F9.g) {
            gVar = (F9.g) cVar;
            int i13 = gVar.f2165g;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                gVar.f2165g = i13 - Integer.MIN_VALUE;
            } else {
                gVar = new F9.g(this, cVar);
            }
        } else {
            gVar = new F9.g(this, cVar);
        }
        Object obj = gVar.f2163e;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = gVar.f2165g;
        if (i14 != 0) {
            if (i14 == 1) {
                ArrayList arrayList5 = gVar.f2162d;
                c cVar3 = gVar.f2161c;
                List<c> list2 = gVar.f2160b;
                b bVar3 = gVar.f2159a;
                try {
                    q.b(obj);
                    cVar2 = cVar3;
                    arrayList2 = arrayList5;
                    list = list2;
                    bVar2 = bVar3;
                    try {
                        aVar = (E9.a) obj;
                        S9.a.b("OperationRepo: execute response = " + aVar.f1674a);
                        if (aVar.f1675b != null) {
                            it7 = list.iterator();
                            while (it7.hasNext()) {
                                ((c) it7.next()).f2128a.i0(aVar.f1675b);
                            }
                            synchronized (bVar2.f2118i) {
                                try {
                                    it8 = bVar2.f2118i.iterator();
                                    while (it8.hasNext()) {
                                        ((c) it8.next()).f2128a.i0(aVar.f1675b);
                                    }
                                    Unit unit = Unit.f31176a;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            for (String key : aVar.f1675b.values()) {
                                Vb.a aVar2 = bVar2.f2113d;
                                aVar2.getClass();
                                Intrinsics.checkNotNullParameter(key, "key");
                                aVar2.f8609c.put(key, Long.valueOf(aVar2.f8607a.b()));
                            }
                        }
                        switch (d.f2134a[aVar.f1674a.ordinal()]) {
                            case 1:
                                gVar = gVar;
                                coroutineSingletons2 = coroutineSingletons2;
                                i10 = 0;
                                it = list.iterator();
                                while (it.hasNext()) {
                                    bVar2.f2110a.x(((c) it.next()).f2128a.getId(), "NORMAL");
                                }
                                it2 = list.iterator();
                                while (it2.hasNext()) {
                                    ((c) it2.next()).b(o.a(aVar, true));
                                }
                                if (aVar.f1676c != null) {
                                    synchronized (bVar2.f2118i) {
                                        try {
                                            for (E9.e eVar3 : CollectionsKt.X(aVar.f1676c)) {
                                                String string = UUID.randomUUID().toString();
                                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                eVar3.W(string);
                                                c cVar4 = new c(eVar3, null, 0, 0, 10, null);
                                                bVar2.f2118i.add(i10, cVar4);
                                                i9.b.a.a(bVar2.f2110a, cVar4.f2128a);
                                            }
                                            Unit unit2 = Unit.f31176a;
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                                if (aVar.f1675b != null) {
                                    opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                    gVar2 = gVar;
                                    gVar2.f2159a = bVar2;
                                    gVar2.f2160b = list;
                                    gVar2.f2161c = null;
                                    gVar2.f2162d = null;
                                    gVar2.f2165g = 2;
                                    coroutineSingletons = coroutineSingletons2;
                                    if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    bVar = bVar2;
                                    bVar2 = bVar;
                                }
                                synchronized (bVar2.f2118i) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        eVar2 = ((c) it10.next()).f2128a;
                                        if (eVar2 instanceof Sb.f) {
                                            fVar3 = (Sb.f) eVar2;
                                        } else {
                                            fVar3 = null;
                                        }
                                        if (fVar3 == null) {
                                            bVar2.f2119j.remove(fVar3.getOnesignalId());
                                        }
                                    }
                                    Unit unit3 = Unit.f31176a;
                                    break;
                                }
                                break;
                            case 2:
                                gVar = gVar;
                                coroutineSingletons2 = coroutineSingletons2;
                                i10 = 0;
                                if (bVar2.f2115f.c()) {
                                    S9.a.i("Operation execution failed without retry: " + arrayList2, null);
                                    bVar2.h(list, aVar);
                                } else if (m.a(bVar2, cVar2, list, bVar2.f2114e, bVar2.f2115f.b(), aVar)) {
                                    S9.a.i("Operation execution failed without retry: " + arrayList2, null);
                                    bVar2.h(list, aVar);
                                }
                                if (aVar.f1676c != null) {
                                    synchronized (bVar2.f2118i) {
                                        while (r4.hasNext()) {
                                            String string2 = UUID.randomUUID().toString();
                                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                            eVar3.W(string2);
                                            c cVar5 = new c(eVar3, null, 0, 0, 10, null);
                                            bVar2.f2118i.add(i10, cVar5);
                                            i9.b.a.a(bVar2.f2110a, cVar5.f2128a);
                                        }
                                        Unit unit4 = Unit.f31176a;
                                    }
                                }
                                if (aVar.f1675b != null) {
                                    opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                    gVar2 = gVar;
                                    gVar2.f2159a = bVar2;
                                    gVar2.f2160b = list;
                                    gVar2.f2161c = null;
                                    gVar2.f2162d = null;
                                    gVar2.f2165g = 2;
                                    coroutineSingletons = coroutineSingletons2;
                                    if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    bVar = bVar2;
                                    bVar2 = bVar;
                                }
                                synchronized (bVar2.f2118i) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        eVar2 = ((c) it10.next()).f2128a;
                                        if (eVar2 instanceof Sb.f) {
                                            fVar3 = (Sb.f) eVar2;
                                        } else {
                                            fVar3 = null;
                                        }
                                        if (fVar3 == null) {
                                            bVar2.f2119j.remove(fVar3.getOnesignalId());
                                        }
                                    }
                                    Unit unit5 = Unit.f31176a;
                                    break;
                                }
                                break;
                            case 3:
                            case 4:
                                gVar = gVar;
                                coroutineSingletons2 = coroutineSingletons2;
                                S9.a.i("Operation execution failed without retry: " + arrayList2, null);
                                arrayList3 = new ArrayList();
                                for (Object obj2 : list) {
                                    if (!Intrinsics.a((c) obj2, cVar2)) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                if ((cVar2.f2128a instanceof Sb.f) || arrayList3.isEmpty()) {
                                    i10 = 0;
                                    bVar2.h(list, aVar);
                                } else {
                                    bVar2.f2110a.x(cVar2.f2128a.getId(), "NORMAL");
                                    synchronized (bVar2.f2118i) {
                                        try {
                                            Iterator it11 = CollectionsKt.X(arrayList3).iterator();
                                            while (it11.hasNext()) {
                                                bVar2.f2118i.add(0, (c) it11.next());
                                            }
                                            Unit unit6 = Unit.f31176a;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    i10 = 0;
                                    cVar2.b(o.a(aVar, false));
                                }
                                if (aVar.f1676c != null) {
                                    synchronized (bVar2.f2118i) {
                                        while (r4.hasNext()) {
                                            String string3 = UUID.randomUUID().toString();
                                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                            eVar3.W(string3);
                                            c cVar6 = new c(eVar3, null, 0, 0, 10, null);
                                            bVar2.f2118i.add(i10, cVar6);
                                            i9.b.a.a(bVar2.f2110a, cVar6.f2128a);
                                        }
                                        Unit unit7 = Unit.f31176a;
                                    }
                                }
                                if (aVar.f1675b != null) {
                                    opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                    gVar2 = gVar;
                                    gVar2.f2159a = bVar2;
                                    gVar2.f2160b = list;
                                    gVar2.f2161c = null;
                                    gVar2.f2162d = null;
                                    gVar2.f2165g = 2;
                                    coroutineSingletons = coroutineSingletons2;
                                    if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    bVar = bVar2;
                                    bVar2 = bVar;
                                }
                                synchronized (bVar2.f2118i) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        eVar2 = ((c) it10.next()).f2128a;
                                        if (eVar2 instanceof Sb.f) {
                                            fVar3 = (Sb.f) eVar2;
                                        } else {
                                            fVar3 = null;
                                        }
                                        if (fVar3 == null) {
                                            bVar2.f2119j.remove(fVar3.getOnesignalId());
                                        }
                                    }
                                    Unit unit8 = Unit.f31176a;
                                    break;
                                }
                                break;
                            case 5:
                                bVar2.f2110a.x(cVar2.f2128a.getId(), "NORMAL");
                                cVar2.b(o.a(aVar, true));
                                synchronized (bVar2.f2118i) {
                                    try {
                                        arrayList4 = new ArrayList();
                                        for (Object obj3 : list) {
                                            if (!Intrinsics.a((c) obj3, cVar2)) {
                                                arrayList4.add(obj3);
                                            }
                                        }
                                        it3 = CollectionsKt.X(arrayList4).iterator();
                                        while (it3.hasNext()) {
                                            bVar2.f2118i.add(0, (c) it3.next());
                                        }
                                        Unit unit9 = Unit.f31176a;
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                i10 = 0;
                                if (aVar.f1676c != null) {
                                    synchronized (bVar2.f2118i) {
                                        while (r4.hasNext()) {
                                            String string4 = UUID.randomUUID().toString();
                                            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                                            eVar3.W(string4);
                                            c cVar7 = new c(eVar3, null, 0, 0, 10, null);
                                            bVar2.f2118i.add(i10, cVar7);
                                            i9.b.a.a(bVar2.f2110a, cVar7.f2128a);
                                        }
                                        Unit unit10 = Unit.f31176a;
                                    }
                                }
                                if (aVar.f1675b != null) {
                                    opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                    gVar2 = gVar;
                                    gVar2.f2159a = bVar2;
                                    gVar2.f2160b = list;
                                    gVar2.f2161c = null;
                                    gVar2.f2162d = null;
                                    gVar2.f2165g = 2;
                                    coroutineSingletons = coroutineSingletons2;
                                    if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    bVar = bVar2;
                                    bVar2 = bVar;
                                }
                                synchronized (bVar2.f2118i) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        eVar2 = ((c) it10.next()).f2128a;
                                        if (eVar2 instanceof Sb.f) {
                                            fVar3 = (Sb.f) eVar2;
                                        } else {
                                            fVar3 = null;
                                        }
                                        if (fVar3 == null) {
                                            bVar2.f2119j.remove(fVar3.getOnesignalId());
                                        }
                                    }
                                    Unit unit11 = Unit.f31176a;
                                    break;
                                }
                                break;
                            case 6:
                                S9.a.d("Operation execution failed, retrying: " + arrayList2, null);
                                jA = bVar2.f2112c.a();
                                aVarF = bVar2.f2111b.f();
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                num = aVar.f1677d;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                jMin = Math.min(timeUnit.toMillis(iIntValue), aVarF.getMaxRetryAfter());
                                it4 = list.iterator();
                                while (it4.hasNext()) {
                                    ((c) it4.next()).f2130c++;
                                }
                                it5 = list.iterator();
                                if (it5.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                i11 = ((c) it5.next()).f2130c;
                                while (it5.hasNext()) {
                                    i12 = ((c) it5.next()).f2130c;
                                    if (i11 < i12) {
                                        i11 = i12;
                                    }
                                }
                                jMin2 = (long) (Math.min(aVarF.getOpRepoBaseFailRetryBackoff() << Math.min(i11 - 1, 20), aVarF.getOpRepoMaxFailRetryBackoff()) * ((Number) bVar2.f2123n.invoke()).doubleValue());
                                synchronized (bVar2.f2118i) {
                                    try {
                                        if (bVar2.f2122m) {
                                            jMax = 0;
                                        } else {
                                            jMax = Math.max(jMin2, jMin);
                                        }
                                        S9.a.b("OperationRepo: retry #" + i11 + " of " + arrayList2 + " in " + jMax + " ms (backoff: " + jMin2 + " ms, Retry-After: " + jMin + " ms)");
                                        for (c cVar8 : CollectionsKt.X(list)) {
                                            if (jMax > 0) {
                                                j10 = jA + jMax;
                                            } else {
                                                j10 = 0;
                                            }
                                            cVar8.f2131d = j10;
                                            bVar2.f2118i.add(0, cVar8);
                                        }
                                        Unit unit12 = Unit.f31176a;
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                i10 = 0;
                                if (aVar.f1676c != null) {
                                    synchronized (bVar2.f2118i) {
                                        while (r4.hasNext()) {
                                            String string5 = UUID.randomUUID().toString();
                                            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                                            eVar3.W(string5);
                                            c cVar9 = new c(eVar3, null, 0, 0, 10, null);
                                            bVar2.f2118i.add(i10, cVar9);
                                            i9.b.a.a(bVar2.f2110a, cVar9.f2128a);
                                        }
                                        Unit unit13 = Unit.f31176a;
                                    }
                                }
                                if (aVar.f1675b != null) {
                                    opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                    gVar2 = gVar;
                                    gVar2.f2159a = bVar2;
                                    gVar2.f2160b = list;
                                    gVar2.f2161c = null;
                                    gVar2.f2162d = null;
                                    gVar2.f2165g = 2;
                                    coroutineSingletons = coroutineSingletons2;
                                    if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    bVar = bVar2;
                                    bVar2 = bVar;
                                }
                                synchronized (bVar2.f2118i) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        eVar2 = ((c) it10.next()).f2128a;
                                        if (eVar2 instanceof Sb.f) {
                                            fVar3 = (Sb.f) eVar2;
                                        } else {
                                            fVar3 = null;
                                        }
                                        if (fVar3 == null) {
                                            bVar2.f2119j.remove(fVar3.getOnesignalId());
                                        }
                                    }
                                    Unit unit14 = Unit.f31176a;
                                    break;
                                }
                                break;
                            case 7:
                                S9.a.c("Operation execution failed with eventual retry, pausing the operation repo: " + arrayList2, null);
                                bVar2.f2121l = true;
                                it6 = list.iterator();
                                while (it6.hasNext()) {
                                    ((c) it6.next()).b(o.a(aVar, false));
                                }
                                synchronized (bVar2.f2118i) {
                                    try {
                                        for (c cVar10 : CollectionsKt.X(list)) {
                                            bVar2.f2118i.add(0, new c(cVar10.f2128a, null, cVar10.f2129b, cVar10.f2130c));
                                        }
                                        Unit unit15 = Unit.f31176a;
                                    } catch (Throwable th6) {
                                        throw th6;
                                    }
                                }
                            default:
                                gVar = gVar;
                                coroutineSingletons2 = coroutineSingletons2;
                                i10 = 0;
                                if (aVar.f1676c != null) {
                                    synchronized (bVar2.f2118i) {
                                        while (r4.hasNext()) {
                                            String string6 = UUID.randomUUID().toString();
                                            Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                                            eVar3.W(string6);
                                            c cVar11 = new c(eVar3, null, 0, 0, 10, null);
                                            bVar2.f2118i.add(i10, cVar11);
                                            i9.b.a.a(bVar2.f2110a, cVar11.f2128a);
                                        }
                                        Unit unit16 = Unit.f31176a;
                                    }
                                }
                                if (aVar.f1675b != null) {
                                    opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                    gVar2 = gVar;
                                    gVar2.f2159a = bVar2;
                                    gVar2.f2160b = list;
                                    gVar2.f2161c = null;
                                    gVar2.f2162d = null;
                                    gVar2.f2165g = 2;
                                    coroutineSingletons = coroutineSingletons2;
                                    if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    bVar = bVar2;
                                    bVar2 = bVar;
                                }
                                synchronized (bVar2.f2118i) {
                                    it10 = list.iterator();
                                    while (it10.hasNext()) {
                                        eVar2 = ((c) it10.next()).f2128a;
                                        if (eVar2 instanceof Sb.f) {
                                            fVar3 = (Sb.f) eVar2;
                                        } else {
                                            fVar3 = null;
                                        }
                                        if (fVar3 == null) {
                                            bVar2.f2119j.remove(fVar3.getOnesignalId());
                                        }
                                    }
                                    Unit unit17 = Unit.f31176a;
                                    break;
                                }
                                break;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        bVar = bVar2;
                        S9.a.g(LogLevel.ERROR, "Error attempting to execute operation: " + list, th);
                        fVar = null;
                        bVar.h(list, null);
                        synchronized (bVar.f2118i) {
                            it9 = list.iterator();
                            while (it9.hasNext()) {
                                eVar = ((c) it9.next()).f2128a;
                                if (eVar instanceof Sb.f) {
                                    fVar2 = (Sb.f) eVar;
                                } else {
                                    fVar2 = null;
                                }
                                if (fVar2 != null) {
                                    bVar.f2119j.remove(fVar2.getOnesignalId());
                                }
                            }
                            Unit unit18 = Unit.f31176a;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    list = list2;
                    bVar = bVar3;
                }
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = gVar.f2160b;
                bVar = gVar.f2159a;
                try {
                    q.b(obj);
                    bVar2 = bVar;
                    synchronized (bVar2.f2118i) {
                        try {
                            it10 = list.iterator();
                            while (it10.hasNext()) {
                                eVar2 = ((c) it10.next()).f2128a;
                                if (eVar2 instanceof Sb.f) {
                                    fVar3 = (Sb.f) eVar2;
                                } else {
                                    fVar3 = null;
                                }
                                if (fVar3 == null) {
                                    bVar2.f2119j.remove(fVar3.getOnesignalId());
                                }
                            }
                            Unit unit19 = Unit.f31176a;
                        } catch (Throwable th9) {
                            throw th9;
                        }
                    }
                } catch (Throwable th10) {
                    th = th10;
                    S9.a.g(LogLevel.ERROR, "Error attempting to execute operation: " + list, th);
                    fVar = null;
                    try {
                        bVar.h(list, null);
                        synchronized (bVar.f2118i) {
                            try {
                                it9 = list.iterator();
                                while (it9.hasNext()) {
                                    eVar = ((c) it9.next()).f2128a;
                                    if (eVar instanceof Sb.f) {
                                        fVar2 = (Sb.f) eVar;
                                    } else {
                                        fVar2 = null;
                                    }
                                    if (fVar2 != null) {
                                        bVar.f2119j.remove(fVar2.getOnesignalId());
                                    }
                                }
                                Unit unit110 = Unit.f31176a;
                            } catch (Throwable th11) {
                                throw th11;
                            }
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        synchronized (bVar.f2118i) {
                            try {
                                Iterator<T> it12 = list.iterator();
                                while (it12.hasNext()) {
                                    E9.e eVar4 = ((c) it12.next()).f2128a;
                                    Sb.f fVar4 = eVar4 instanceof Sb.f ? (Sb.f) eVar4 : fVar;
                                    if (fVar4 != null) {
                                        bVar.f2119j.remove(fVar4.getOnesignalId());
                                    }
                                }
                                Unit unit20 = Unit.f31176a;
                            } catch (Throwable th13) {
                                throw th13;
                            }
                        }
                        throw th;
                    }
                }
            }
            try {
                S9.a.g(LogLevel.ERROR, "Error attempting to execute operation: " + list, th);
                fVar = null;
                bVar.h(list, null);
                synchronized (bVar.f2118i) {
                    it9 = list.iterator();
                    while (it9.hasNext()) {
                        eVar = ((c) it9.next()).f2128a;
                        if (eVar instanceof Sb.f) {
                            fVar2 = (Sb.f) eVar;
                        } else {
                            fVar2 = null;
                        }
                        if (fVar2 != null) {
                            bVar.f2119j.remove(fVar2.getOnesignalId());
                        }
                    }
                    Unit unit111 = Unit.f31176a;
                }
            } catch (Throwable th14) {
                th = th14;
                fVar = null;
            }
        } else {
            q.b(obj);
            try {
                c cVar12 = (c) CollectionsKt.I(arrayList);
                E9.b bVar4 = (E9.b) this.f2117h.get(cVar12.f2128a.getName());
                if (bVar4 == null) {
                    throw new Exception("Could not find executor for operation " + cVar12.f2128a.getName());
                }
                arrayList2 = new ArrayList(p174kotlin.collections.q.m(list, 10));
                Iterator it13 = arrayList.iterator();
                while (it13.hasNext()) {
                    try {
                        arrayList2.add(((c) it13.next()).f2128a);
                    } catch (Throwable th15) {
                        th = th15;
                        bVar = this;
                    }
                }
                gVar.f2159a = this;
                gVar.f2160b = list;
                gVar.f2161c = cVar12;
                gVar.f2162d = arrayList2;
                gVar.f2165g = 1;
                Object objA = bVar4.a(arrayList2, gVar);
                if (objA == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
                cVar2 = cVar12;
                obj = objA;
                bVar2 = this;
                aVar = (E9.a) obj;
                S9.a.b("OperationRepo: execute response = " + aVar.f1674a);
                if (aVar.f1675b != null) {
                    it7 = list.iterator();
                    while (it7.hasNext()) {
                        ((c) it7.next()).f2128a.i0(aVar.f1675b);
                    }
                    synchronized (bVar2.f2118i) {
                        it8 = bVar2.f2118i.iterator();
                        while (it8.hasNext()) {
                            ((c) it8.next()).f2128a.i0(aVar.f1675b);
                        }
                        Unit unit21 = Unit.f31176a;
                        while (r10.hasNext()) {
                            Vb.a aVar3 = bVar2.f2113d;
                            aVar3.getClass();
                            Intrinsics.checkNotNullParameter(key, "key");
                            aVar3.f8609c.put(key, Long.valueOf(aVar3.f8607a.b()));
                        }
                    }
                }
                switch (d.f2134a[aVar.f1674a.ordinal()]) {
                    case 1:
                        gVar = gVar;
                        coroutineSingletons2 = coroutineSingletons2;
                        i10 = 0;
                        it = list.iterator();
                        while (it.hasNext()) {
                            bVar2.f2110a.x(((c) it.next()).f2128a.getId(), "NORMAL");
                        }
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((c) it2.next()).b(o.a(aVar, true));
                        }
                        if (aVar.f1676c != null) {
                            synchronized (bVar2.f2118i) {
                                while (r4.hasNext()) {
                                    String string7 = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                                    eVar3.W(string7);
                                    c cVar13 = new c(eVar3, null, 0, 0, 10, null);
                                    bVar2.f2118i.add(i10, cVar13);
                                    i9.b.a.a(bVar2.f2110a, cVar13.f2128a);
                                }
                                Unit unit112 = Unit.f31176a;
                            }
                        }
                        if (aVar.f1675b != null) {
                            opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                            gVar2 = gVar;
                            gVar2.f2159a = bVar2;
                            gVar2.f2160b = list;
                            gVar2.f2161c = null;
                            gVar2.f2162d = null;
                            gVar2.f2165g = 2;
                            coroutineSingletons = coroutineSingletons2;
                            if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            bVar = bVar2;
                            bVar2 = bVar;
                        }
                        synchronized (bVar2.f2118i) {
                            it10 = list.iterator();
                            while (it10.hasNext()) {
                                eVar2 = ((c) it10.next()).f2128a;
                                if (eVar2 instanceof Sb.f) {
                                    fVar3 = (Sb.f) eVar2;
                                } else {
                                    fVar3 = null;
                                }
                                if (fVar3 == null) {
                                    bVar2.f2119j.remove(fVar3.getOnesignalId());
                                }
                            }
                            Unit unit113 = Unit.f31176a;
                            break;
                        }
                        break;
                    case 2:
                        gVar = gVar;
                        coroutineSingletons2 = coroutineSingletons2;
                        i10 = 0;
                        if (bVar2.f2115f.c()) {
                            S9.a.i("Operation execution failed without retry: " + arrayList2, null);
                            bVar2.h(list, aVar);
                        } else if (m.a(bVar2, cVar2, list, bVar2.f2114e, bVar2.f2115f.b(), aVar)) {
                            S9.a.i("Operation execution failed without retry: " + arrayList2, null);
                            bVar2.h(list, aVar);
                        }
                        if (aVar.f1676c != null) {
                            synchronized (bVar2.f2118i) {
                                while (r4.hasNext()) {
                                    String string8 = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                                    eVar3.W(string8);
                                    c cVar14 = new c(eVar3, null, 0, 0, 10, null);
                                    bVar2.f2118i.add(i10, cVar14);
                                    i9.b.a.a(bVar2.f2110a, cVar14.f2128a);
                                }
                                Unit unit114 = Unit.f31176a;
                            }
                        }
                        if (aVar.f1675b != null) {
                            opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                            gVar2 = gVar;
                            gVar2.f2159a = bVar2;
                            gVar2.f2160b = list;
                            gVar2.f2161c = null;
                            gVar2.f2162d = null;
                            gVar2.f2165g = 2;
                            coroutineSingletons = coroutineSingletons2;
                            if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            bVar = bVar2;
                            bVar2 = bVar;
                        }
                        synchronized (bVar2.f2118i) {
                            it10 = list.iterator();
                            while (it10.hasNext()) {
                                eVar2 = ((c) it10.next()).f2128a;
                                if (eVar2 instanceof Sb.f) {
                                    fVar3 = (Sb.f) eVar2;
                                } else {
                                    fVar3 = null;
                                }
                                if (fVar3 == null) {
                                    bVar2.f2119j.remove(fVar3.getOnesignalId());
                                }
                            }
                            Unit unit115 = Unit.f31176a;
                            break;
                        }
                        break;
                    case 3:
                    case 4:
                        gVar = gVar;
                        coroutineSingletons2 = coroutineSingletons2;
                        S9.a.i("Operation execution failed without retry: " + arrayList2, null);
                        arrayList3 = new ArrayList();
                        while (r1.hasNext()) {
                            if (!Intrinsics.a((c) obj2, cVar2)) {
                                arrayList3.add(obj2);
                            }
                        }
                        if (cVar2.f2128a instanceof Sb.f) {
                            i10 = 0;
                            bVar2.h(list, aVar);
                            if (aVar.f1676c != null) {
                                synchronized (bVar2.f2118i) {
                                    while (r4.hasNext()) {
                                        String string9 = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string9, "toString(...)");
                                        eVar3.W(string9);
                                        c cVar15 = new c(eVar3, null, 0, 0, 10, null);
                                        bVar2.f2118i.add(i10, cVar15);
                                        i9.b.a.a(bVar2.f2110a, cVar15.f2128a);
                                    }
                                    Unit unit116 = Unit.f31176a;
                                }
                            }
                            if (aVar.f1675b != null) {
                                opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                gVar2 = gVar;
                                gVar2.f2159a = bVar2;
                                gVar2.f2160b = list;
                                gVar2.f2161c = null;
                                gVar2.f2162d = null;
                                gVar2.f2165g = 2;
                                coroutineSingletons = coroutineSingletons2;
                                if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                bVar = bVar2;
                                bVar2 = bVar;
                            }
                            synchronized (bVar2.f2118i) {
                                it10 = list.iterator();
                                while (it10.hasNext()) {
                                    eVar2 = ((c) it10.next()).f2128a;
                                    if (eVar2 instanceof Sb.f) {
                                        fVar3 = (Sb.f) eVar2;
                                    } else {
                                        fVar3 = null;
                                    }
                                    if (fVar3 == null) {
                                        bVar2.f2119j.remove(fVar3.getOnesignalId());
                                    }
                                }
                                Unit unit117 = Unit.f31176a;
                            }
                        } else {
                            i10 = 0;
                            bVar2.h(list, aVar);
                            if (aVar.f1676c != null) {
                                synchronized (bVar2.f2118i) {
                                    while (r4.hasNext()) {
                                        String string10 = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string10, "toString(...)");
                                        eVar3.W(string10);
                                        c cVar16 = new c(eVar3, null, 0, 0, 10, null);
                                        bVar2.f2118i.add(i10, cVar16);
                                        i9.b.a.a(bVar2.f2110a, cVar16.f2128a);
                                    }
                                    Unit unit118 = Unit.f31176a;
                                }
                            }
                            if (aVar.f1675b != null) {
                                opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                gVar2 = gVar;
                                gVar2.f2159a = bVar2;
                                gVar2.f2160b = list;
                                gVar2.f2161c = null;
                                gVar2.f2162d = null;
                                gVar2.f2165g = 2;
                                coroutineSingletons = coroutineSingletons2;
                                if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                bVar = bVar2;
                                bVar2 = bVar;
                            }
                            synchronized (bVar2.f2118i) {
                                it10 = list.iterator();
                                while (it10.hasNext()) {
                                    eVar2 = ((c) it10.next()).f2128a;
                                    if (eVar2 instanceof Sb.f) {
                                        fVar3 = (Sb.f) eVar2;
                                    } else {
                                        fVar3 = null;
                                    }
                                    if (fVar3 == null) {
                                        bVar2.f2119j.remove(fVar3.getOnesignalId());
                                    }
                                }
                                Unit unit119 = Unit.f31176a;
                            }
                        }
                        break;
                    case 5:
                        bVar2.f2110a.x(cVar2.f2128a.getId(), "NORMAL");
                        cVar2.b(o.a(aVar, true));
                        synchronized (bVar2.f2118i) {
                            arrayList4 = new ArrayList();
                            while (r3.hasNext()) {
                                if (!Intrinsics.a((c) obj3, cVar2)) {
                                    arrayList4.add(obj3);
                                }
                            }
                            it3 = CollectionsKt.X(arrayList4).iterator();
                            while (it3.hasNext()) {
                                bVar2.f2118i.add(0, (c) it3.next());
                            }
                            Unit unit22 = Unit.f31176a;
                            i10 = 0;
                            if (aVar.f1676c != null) {
                                synchronized (bVar2.f2118i) {
                                    while (r4.hasNext()) {
                                        String string11 = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string11, "toString(...)");
                                        eVar3.W(string11);
                                        c cVar17 = new c(eVar3, null, 0, 0, 10, null);
                                        bVar2.f2118i.add(i10, cVar17);
                                        i9.b.a.a(bVar2.f2110a, cVar17.f2128a);
                                    }
                                    Unit unit1110 = Unit.f31176a;
                                }
                            }
                            if (aVar.f1675b != null) {
                                opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                gVar2 = gVar;
                                gVar2.f2159a = bVar2;
                                gVar2.f2160b = list;
                                gVar2.f2161c = null;
                                gVar2.f2162d = null;
                                gVar2.f2165g = 2;
                                coroutineSingletons = coroutineSingletons2;
                                if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                bVar = bVar2;
                                bVar2 = bVar;
                            }
                            synchronized (bVar2.f2118i) {
                                it10 = list.iterator();
                                while (it10.hasNext()) {
                                    eVar2 = ((c) it10.next()).f2128a;
                                    if (eVar2 instanceof Sb.f) {
                                        fVar3 = (Sb.f) eVar2;
                                    } else {
                                        fVar3 = null;
                                    }
                                    if (fVar3 == null) {
                                        bVar2.f2119j.remove(fVar3.getOnesignalId());
                                    }
                                }
                                Unit unit1111 = Unit.f31176a;
                                break;
                            }
                        }
                        break;
                    case 6:
                        S9.a.d("Operation execution failed, retrying: " + arrayList2, null);
                        jA = bVar2.f2112c.a();
                        aVarF = bVar2.f2111b.f();
                        TimeUnit timeUnit2 = TimeUnit.SECONDS;
                        num = aVar.f1677d;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        jMin = Math.min(timeUnit2.toMillis(iIntValue), aVarF.getMaxRetryAfter());
                        it4 = list.iterator();
                        while (it4.hasNext()) {
                            ((c) it4.next()).f2130c++;
                        }
                        it5 = list.iterator();
                        if (it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        i11 = ((c) it5.next()).f2130c;
                        while (it5.hasNext()) {
                            i12 = ((c) it5.next()).f2130c;
                            if (i11 < i12) {
                                i11 = i12;
                            }
                        }
                        jMin2 = (long) (Math.min(aVarF.getOpRepoBaseFailRetryBackoff() << Math.min(i11 - 1, 20), aVarF.getOpRepoMaxFailRetryBackoff()) * ((Number) bVar2.f2123n.invoke()).doubleValue());
                        synchronized (bVar2.f2118i) {
                            if (bVar2.f2122m) {
                                jMax = 0;
                            } else {
                                jMax = Math.max(jMin2, jMin);
                            }
                            S9.a.b("OperationRepo: retry #" + i11 + " of " + arrayList2 + " in " + jMax + " ms (backoff: " + jMin2 + " ms, Retry-After: " + jMin + " ms)");
                            while (r1.hasNext()) {
                                if (jMax > 0) {
                                    j10 = jA + jMax;
                                } else {
                                    j10 = 0;
                                }
                                cVar8.f2131d = j10;
                                bVar2.f2118i.add(0, cVar8);
                            }
                            Unit unit120 = Unit.f31176a;
                            i10 = 0;
                            if (aVar.f1676c != null) {
                                synchronized (bVar2.f2118i) {
                                    while (r4.hasNext()) {
                                        String string12 = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string12, "toString(...)");
                                        eVar3.W(string12);
                                        c cVar18 = new c(eVar3, null, 0, 0, 10, null);
                                        bVar2.f2118i.add(i10, cVar18);
                                        i9.b.a.a(bVar2.f2110a, cVar18.f2128a);
                                    }
                                    Unit unit1112 = Unit.f31176a;
                                }
                            }
                            if (aVar.f1675b != null) {
                                opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                                gVar2 = gVar;
                                gVar2.f2159a = bVar2;
                                gVar2.f2160b = list;
                                gVar2.f2161c = null;
                                gVar2.f2162d = null;
                                gVar2.f2165g = 2;
                                coroutineSingletons = coroutineSingletons2;
                                if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                bVar = bVar2;
                                bVar2 = bVar;
                            }
                            synchronized (bVar2.f2118i) {
                                it10 = list.iterator();
                                while (it10.hasNext()) {
                                    eVar2 = ((c) it10.next()).f2128a;
                                    if (eVar2 instanceof Sb.f) {
                                        fVar3 = (Sb.f) eVar2;
                                    } else {
                                        fVar3 = null;
                                    }
                                    if (fVar3 == null) {
                                        bVar2.f2119j.remove(fVar3.getOnesignalId());
                                    }
                                }
                                Unit unit1113 = Unit.f31176a;
                                break;
                            }
                        }
                        break;
                    case 7:
                        S9.a.c("Operation execution failed with eventual retry, pausing the operation repo: " + arrayList2, null);
                        bVar2.f2121l = true;
                        it6 = list.iterator();
                        while (it6.hasNext()) {
                            ((c) it6.next()).b(o.a(aVar, false));
                        }
                        synchronized (bVar2.f2118i) {
                            while (r4.hasNext()) {
                                bVar2.f2118i.add(0, new c(cVar10.f2128a, null, cVar10.f2129b, cVar10.f2130c));
                            }
                            Unit unit121 = Unit.f31176a;
                            break;
                        }
                    default:
                        gVar = gVar;
                        coroutineSingletons2 = coroutineSingletons2;
                        i10 = 0;
                        if (aVar.f1676c != null) {
                            synchronized (bVar2.f2118i) {
                                while (r4.hasNext()) {
                                    String string13 = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(string13, "toString(...)");
                                    eVar3.W(string13);
                                    c cVar19 = new c(eVar3, null, 0, 0, 10, null);
                                    bVar2.f2118i.add(i10, cVar19);
                                    i9.b.a.a(bVar2.f2110a, cVar19.f2128a);
                                }
                                Unit unit1114 = Unit.f31176a;
                            }
                        }
                        if (aVar.f1675b != null) {
                            opRepoPostCreateDelay = bVar2.f2111b.f().getOpRepoPostCreateDelay();
                            gVar2 = gVar;
                            gVar2.f2159a = bVar2;
                            gVar2.f2160b = list;
                            gVar2.f2161c = null;
                            gVar2.f2162d = null;
                            gVar2.f2165g = 2;
                            coroutineSingletons = coroutineSingletons2;
                            if (bVar2.g(opRepoPostCreateDelay, gVar2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            bVar = bVar2;
                            bVar2 = bVar;
                        }
                        synchronized (bVar2.f2118i) {
                            it10 = list.iterator();
                            while (it10.hasNext()) {
                                eVar2 = ((c) it10.next()).f2128a;
                                if (eVar2 instanceof Sb.f) {
                                    fVar3 = (Sb.f) eVar2;
                                } else {
                                    fVar3 = null;
                                }
                                if (fVar3 == null) {
                                    bVar2.f2119j.remove(fVar3.getOnesignalId());
                                }
                            }
                            Unit unit1115 = Unit.f31176a;
                            break;
                        }
                        break;
                }
            } catch (Throwable th16) {
                th = th16;
                bVar = this;
            }
        }
        return Unit.f31176a;
    }

    public final ArrayList j(c cVar, long j10) throws Exception {
        ArrayList arrayListI = p.i(cVar);
        E9.e eVar = cVar.f2128a;
        if (eVar.getGroupComparisonType() == GroupComparisonType.NONE) {
            return arrayListI;
        }
        String createComparisonKey = eVar.getGroupComparisonType() == GroupComparisonType.CREATE ? eVar.getCreateComparisonKey() : eVar.getModifyComparisonKey();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = this.f2118i;
        for (c cVar2 : CollectionsKt.i0(arrayList)) {
            long j11 = cVar2.f2131d;
            E9.e eVar2 = cVar2.f2128a;
            if (j11 > j10) {
                linkedHashSet.add(eVar2.getApplyToRecordId());
            } else {
                String createComparisonKey2 = eVar.getGroupComparisonType() == GroupComparisonType.CREATE ? eVar2.getCreateComparisonKey() : eVar2.getModifyComparisonKey();
                if (Intrinsics.a(createComparisonKey2, "") && Intrinsics.a(createComparisonKey, "")) {
                    throw new Exception("Both comparison keys can not be blank!");
                }
                if (Intrinsics.a(createComparisonKey2, createComparisonKey)) {
                    if (this.f2113d.a(eVar2.getApplyToRecordId()) && !linkedHashSet.contains(eVar2.getApplyToRecordId())) {
                        arrayList.remove(cVar2);
                        arrayListI.add(cVar2);
                    }
                }
            }
        }
        return arrayListI;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x012b A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:4:0x0003, B:6:0x0007, B:19:0x0054, B:21:0x005a, B:22:0x0060, B:24:0x0067, B:26:0x0074, B:30:0x0089, B:32:0x008d, B:35:0x00a0, B:37:0x00a4, B:38:0x00aa, B:40:0x00b0, B:42:0x00c9, B:46:0x00d8, B:48:0x00ea, B:50:0x00f5, B:52:0x00fb, B:54:0x014b, B:53:0x012b, B:55:0x0150, B:57:0x0157, B:61:0x0166, B:64:0x0177, B:65:0x0180, B:62:0x0170, B:11:0x0011, B:12:0x0015, B:14:0x001b, B:16:0x0033), top: B:71:0x0003 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x012b, please report this as an issue */
    public final void k(c cVar, boolean z10, boolean z11, Integer num) {
        Object next;
        synchronized (this.f2118i) {
            try {
                ArrayList arrayList = this.f2118i;
                if (arrayList == null || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.a(((c) it.next()).f2128a.getId(), cVar.f2128a.getId())) {
                            S9.a.b("OperationRepo: internalEnqueue - operation.id: " + cVar.f2128a.getId() + " already exists in the queue.");
                            return;
                        }
                    }
                }
                E9.e eVar = cVar.f2128a;
                if (eVar instanceof Sb.f) {
                    Iterator it2 = this.f2118i.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        E9.e eVar2 = ((c) next).f2128a;
                        if ((eVar2 instanceof Sb.f) && Intrinsics.a(((Sb.f) eVar2).getOnesignalId(), ((Sb.f) eVar).getOnesignalId())) {
                            break;
                        }
                    }
                    c cVar2 = (c) next;
                    c cVar3 = cVar2 == null ? (c) this.f2119j.get(((Sb.f) eVar).getOnesignalId()) : cVar2;
                    if (cVar3 != null) {
                        if (this.f2121l) {
                            Iterator it3 = cVar.f2132e.iterator();
                            while (it3.hasNext()) {
                                ((O) it3.next()).b(new E9.g(false, null, null, null, 14, null));
                            }
                            if (!z11) {
                                this.f2110a.x(cVar.f2128a.getId(), "NORMAL");
                            }
                            return;
                        }
                        if (cVar2 != null) {
                            E9.e eVar3 = cVar3.f2128a;
                            Intrinsics.d(eVar3, "null cannot be cast to non-null type com.onesignal.user.internal.operations.LoginUserOperation");
                            Sb.f fVar = (Sb.f) eVar3;
                            String existingOnesignalId = ((Sb.f) eVar).getExistingOnesignalId();
                            if (existingOnesignalId != null) {
                                p041c9.d.f16542a.getClass();
                                if (p041c9.d.b(existingOnesignalId) || fVar.getExistingOnesignalId() != null) {
                                    S9.a.b("OperationRepo: internalEnqueue - LoginUserOperation for onesignalId: " + ((Sb.f) eVar).getOnesignalId() + " already exists in the queue.");
                                } else {
                                    S9.a.b("OperationRepo: internalEnqueue - merging existingOnesignalId=" + existingOnesignalId + " into queued LoginUserOperation for onesignalId: " + ((Sb.f) eVar).getOnesignalId() + '.');
                                    p136i9.g.e0(fVar, "existingOnesignalId", existingOnesignalId, null, 12);
                                }
                            } else {
                                S9.a.b("OperationRepo: internalEnqueue - LoginUserOperation for onesignalId: " + ((Sb.f) eVar).getOnesignalId() + " already exists in the queue.");
                            }
                            fVar.k0((Sb.f) eVar);
                        }
                        cVar3.a(cVar.f2132e);
                        if (!z11) {
                            this.f2110a.x(cVar.f2128a.getId(), "NORMAL");
                        }
                        return;
                    }
                }
                if (num != null) {
                    this.f2118i.add(num.intValue(), cVar);
                } else {
                    this.f2118i.add(cVar);
                }
                if (z11) {
                    this.f2110a.F(cVar.f2128a, "NORMAL");
                }
                Unit unit = Unit.f31176a;
                this.f2120k.b(new C0027b(z10, 0L));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean l(E9.e eVar) {
        boolean z10 = false;
        if (!this.f2115f.c() || (eVar instanceof Sb.f)) {
            return false;
        }
        if (this.f2111b.f().getUseIdentityVerification$com_onesignal_core() == JwtRequirement.REQUIRED && eVar.getExternalId() == null) {
            z10 = true;
        }
        if (z10) {
            S9.a.b("OperationRepo: suppressing anonymous op under IV-required: " + eVar);
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0139 -> B:58:0x013c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(p077ed.c r14) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F9.b.m(ed.c):java.lang.Object");
    }

    @Override // M9.b
    public final void start() {
        this.f2121l = false;
        p327u9.d dVar = this.f2115f;
        h hVar = new h();
        synchronized (dVar.f36557c) {
            dVar.f36558d = hVar;
            Unit unit = Unit.f31176a;
        }
        C3279g.e((G) this.f2116g.getValue(), null, null, new i(null), 3);
    }
}
