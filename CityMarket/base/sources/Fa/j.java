package Fa;

import androidx.datastore.preferences.protobuf.C1443e;
import com.onesignal.logger.internal.ExportAttempt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.SynchronizedLazyImpl;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.I;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p316te.C3304t;
import p316te.G;
import p316te.H;
import p316te.V0;
import p316te.X;

/* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LFa/j;", "LCa/i;", "LCa/k;", "platformProvider", "LCa/f;", "httpSender", "LDa/d;", "topLevelFields", "LDa/b;", "perEventFields", "Lte/G;", "scope", "LFa/a;", "retrier", "<init>", "(LCa/k;LCa/f;LDa/d;LDa/b;Lte/G;LFa/a;)V", "a", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class j implements Ca.i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2241m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ca.k f2242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ca.f f2243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Da.d f2244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Da.b f2245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final G f2246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Fa.a f2247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f2249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Ce.d f2250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public Map<String, String> f2251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C3304t f2252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Fa.d<Ga.a> f2253l;

    /* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"LFa/j$a;", "", "<init>", "()V", "", "MAX_BATCH_SIZE", "I", "MAX_QUEUE_SIZE", "", "SCHEDULE_DELAY_MILLIS", "J", "SHUTDOWN_FLUSH_TIMEOUT_MILLIS", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class b extends C2986p implements Function2<List<? extends Ga.a>, p045cd.b<? super Unit>, Object> {
        public b(Object obj) {
            super(2, obj, j.class, "exportBatch", "exportBatch(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(List<? extends Ga.a> list, p045cd.b<? super Unit> bVar) {
            return j.e((j) this.receiver, list, bVar);
        }
    }

    /* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final String invoke() {
            CharSequence charSequenceSubSequence;
            g gVar = g.f2231a;
            j jVar = j.this;
            String apiBaseUrl = jVar.f2242a.getF8025y();
            String appId = jVar.f2242a.c();
            gVar.getClass();
            Intrinsics.checkNotNullParameter(apiBaseUrl, "apiBaseUrl");
            Intrinsics.checkNotNullParameter(appId, "appId");
            char[] chars = {'/'};
            Intrinsics.checkNotNullParameter(apiBaseUrl, "<this>");
            Intrinsics.checkNotNullParameter(chars, "chars");
            int length = apiBaseUrl.length() - 1;
            if (length < 0) {
                charSequenceSubSequence = "";
                break;
            }
            while (true) {
                int i10 = length - 1;
                if (!C2978n.n(chars, apiBaseUrl.charAt(length))) {
                    charSequenceSubSequence = apiBaseUrl.subSequence(0, length + 1);
                    break;
                }
                if (i10 < 0) {
                    charSequenceSubSequence = "";
                    break;
                }
                length = i10;
            }
            return Dc.a.l(charSequenceSubSequence.toString(), "/sdk/log?app_id=", appId);
        }
    }

    /* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class d extends Lambda implements Function0<Map<String, ? extends String>> {
        public d() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Map<String, ? extends String> invoke() {
            StringBuilder sb2 = new StringBuilder("onesignal/");
            j jVar = j.this;
            sb2.append(jVar.f2242a.getF8007g());
            sb2.append('/');
            sb2.append(jVar.f2242a.getF8008h());
            return C1443e.r("SDK-Version", sb2.toString());
        }
    }

    /* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl$shutdown$1", f = "LogTelemetryRemoteImpl.kt", l = {161}, m = "invokeSuspend")
    public static final class e extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2256a;

        /* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
        @p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl$shutdown$1$1", f = "LogTelemetryRemoteImpl.kt", l = {161}, m = "invokeSuspend")
        public static final class a extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2258a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f2259b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(j jVar, p045cd.b<? super a> bVar) {
                super(2, bVar);
                this.f2259b = jVar;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                return new a(this.f2259b, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
                return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f2258a;
                if (i10 == 0) {
                    q.b(obj);
                    Fa.d<Ga.a> dVar = this.f2259b.f2253l;
                    this.f2258a = 1;
                    Object objA = dVar.a(this);
                    if (objA != obj2) {
                        objA = Unit.f31176a;
                    }
                    if (objA == obj2) {
                        return obj2;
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

        public e(p045cd.b<? super e> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return j.this.new e(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2256a;
            if (i10 == 0) {
                q.b(obj);
                a aVar = new a(j.this, null);
                this.f2256a = 1;
                obj = V0.c(5000L, aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    static {
        new a(null);
    }

    public j(@NotNull Ca.k platformProvider, @NotNull Ca.f httpSender, @NotNull Da.d topLevelFields, @NotNull Da.b perEventFields, @NotNull G scope, @NotNull Fa.a retrier) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(httpSender, "httpSender");
        Intrinsics.checkNotNullParameter(topLevelFields, "topLevelFields");
        Intrinsics.checkNotNullParameter(perEventFields, "perEventFields");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(retrier, "retrier");
        this.f2242a = platformProvider;
        this.f2243b = httpSender;
        this.f2244c = topLevelFields;
        this.f2245d = perEventFields;
        this.f2246e = scope;
        this.f2247f = retrier;
        this.f2248g = kotlin.m.b(new c());
        this.f2249h = kotlin.m.b(new d());
        this.f2250i = Ce.e.a();
        this.f2252k = C3279g.b();
        this.f2253l = new Fa.d<>(scope, 100, 100, 1000L, new b(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(Ca.k kVar, Ca.f fVar, Da.d dVar, Da.b bVar, G g10, Fa.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 16) != 0) {
            g10 = H.a(CoroutineContext.Element.a.c(X.f36277a, C3279g.c()));
        }
        G g11 = g10;
        if ((i10 & 32) != 0) {
            aVar = new Fa.a(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
        this(kVar, fVar, dVar, bVar, g11, aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Enum d(j jVar, byte[] bArr, p077ed.c cVar) {
        k kVar;
        ExportAttempt exportAttemptA;
        jVar.getClass();
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f2262c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f2262c = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(jVar, cVar);
            }
        } else {
            kVar = new k(jVar, cVar);
        }
        Object objA = kVar.f2260a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = kVar.f2262c;
        try {
            if (i11 == 0) {
                q.b(objA);
                Ca.f fVar = jVar.f2243b;
                Ca.m mVar = new Ca.m((String) jVar.f2248g.getValue(), (Map) jVar.f2249h.getValue(), "application/x-protobuf", bArr);
                kVar.f2262c = 1;
                objA = fVar.a(mVar, kVar);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objA);
            }
            Ca.n nVar = (Ca.n) objA;
            exportAttemptA = h.a(nVar.f1015b, nVar.f1014a);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            exportAttemptA = ExportAttempt.RETRYABLE;
        }
        return exportAttemptA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(j jVar, List list, p045cd.b bVar) throws Throwable {
        l lVar;
        j jVar2;
        Ga.d dVar;
        jVar.getClass();
        if (bVar instanceof l) {
            lVar = (l) bVar;
            int i10 = lVar.f2268f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f2268f = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(jVar, bVar);
            }
        } else {
            lVar = new l(jVar, bVar);
        }
        Object obj = lVar.f2266d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = lVar.f2268f;
        if (i11 != 0) {
            if (i11 == 1) {
                dVar = lVar.f2265c;
                list = lVar.f2264b;
                jVar2 = lVar.f2263a;
                q.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
        q.b(obj);
        Ga.d dVar2 = Ga.d.f2435a;
        lVar.f2263a = jVar;
        lVar.f2264b = list;
        lVar.f2265c = dVar2;
        lVar.f2268f = 1;
        Object objF = jVar.f(lVar);
        if (objF == coroutineSingletons) {
            return coroutineSingletons;
        }
        jVar2 = jVar;
        dVar = dVar2;
        obj = objF;
        dVar.getClass();
        byte[] bArrA = Ga.d.a((Map) obj, list);
        Fa.a aVar = jVar2.f2247f;
        m mVar = new m(jVar2, bArrA, null);
        lVar.f2263a = null;
        lVar.f2264b = null;
        lVar.f2265c = null;
        lVar.f2268f = 2;
        if (aVar.a(jVar2.f2252k, mVar, lVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }

    @Override // Ca.i
    @Nullable
    public final Object a(@NotNull byte[] bArr, @NotNull Ea.h hVar) {
        return g(bArr, hVar);
    }

    @Override // Ca.g
    @Nullable
    public final Object c(@NotNull Ca.o oVar, @NotNull p045cd.b<? super Unit> bVar) {
        LinkedHashMap linkedHashMapJ = I.j(this.f2245d.a(), oVar.f1019c);
        Long l9 = oVar.f1021e;
        Object objB = this.f2253l.b(new Ga.a(oVar.f1017a, oVar.f1018b, linkedHashMapJ, l9 != null ? l9.longValue() : System.currentTimeMillis() * 1000000, oVar.f1020d), (p077ed.c) bVar);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(p077ed.c cVar) throws Throwable {
        n nVar;
        Ce.a aVar;
        j jVar;
        Ce.a aVar2;
        Throwable th;
        Map<String, String> map;
        j jVar2;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f2276e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f2276e = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object obj = nVar.f2274c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = nVar.f2276e;
        try {
            if (i11 == 0) {
                q.b(obj);
                aVar = this.f2250i;
                nVar.f2272a = this;
                nVar.f2273b = aVar;
                nVar.f2276e = 1;
                if (aVar.a(nVar, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jVar = this;
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = nVar.f2273b;
                    jVar2 = nVar.f2272a;
                    try {
                        q.b(obj);
                        jVar2.f2251j = (Map) obj;
                        map = (Map) obj;
                        aVar = aVar2;
                        aVar.b(null);
                        return map;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.b(null);
                        throw th;
                    }
                }
                Ce.a aVar3 = nVar.f2273b;
                jVar = nVar.f2272a;
                q.b(obj);
                aVar = aVar3;
            }
            map = jVar.f2251j;
            if (map == null) {
                Da.d dVar = jVar.f2244c;
                nVar.f2272a = jVar;
                nVar.f2273b = aVar;
                nVar.f2276e = 2;
                Object objA = dVar.a(nVar);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar2 = aVar;
                obj = objA;
                jVar2 = jVar;
                jVar2.f2251j = (Map) obj;
                map = (Map) obj;
                aVar = aVar2;
            }
            aVar.b(null);
            return map;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            aVar2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(byte[] bArr, p077ed.c cVar) {
        o oVar;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f2279c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f2279c = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object objA = oVar.f2277a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = oVar.f2279c;
        if (i11 == 0) {
            q.b(objA);
            Ca.m mVar = new Ca.m((String) this.f2248g.getValue(), (Map) this.f2249h.getValue(), "application/x-protobuf", bArr);
            oVar.f2279c = 1;
            objA = this.f2243b.a(mVar, oVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objA);
        }
        return Boolean.valueOf(((Ca.n) objA).f1014a);
    }

    @Override // Ca.g
    public final void shutdown() {
        this.f2252k.W(Unit.f31176a);
        try {
            C3279g.f(new e(null));
        } catch (Exception unused) {
        }
        H.b(this.f2246e);
    }
}
