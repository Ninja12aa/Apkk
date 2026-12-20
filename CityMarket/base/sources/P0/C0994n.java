package P0;

import com.google.mlkit.common.MlKitException;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p316te.C3304t;
import p316te.InterfaceC3301r0;
import p316te.InterfaceC3302s;
import p316te.L0;
import p316te.N0;
import p363we.C3332l;
import p363we.C3333m;
import p363we.C3337q;
import p363we.C3338s;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: renamed from: P0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0012\u0013Ba\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00120\b\u0002\u0010\u000b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00060\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"LP0/n;", "T", "LP0/l;", "LP0/v0;", "storage", "", "Lkotlin/Function2;", "LP0/U;", "Lcd/b;", "", "", "initTasksList", "LP0/e;", "corruptionHandler", "Lte/G;", "scope", "<init>", "(LP0/v0;Ljava/util/List;LP0/e;Lte/G;)V", "a", "b", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0994n<T> implements InterfaceC0992l<T> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5737m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final v0<T> f5738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC0985e<T> f5739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p316te.G f5740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p363we.I f5741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Ce.d f5742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public L0 f5744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final H<T> f5745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final C0994n<T>.b f5746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f5747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f5748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p0<W.a<T>> f5749l;

    /* JADX INFO: renamed from: P0.n$a */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LP0/n$a;", "", "<init>", "()V", "", "BUG_MESSAGE", "Ljava/lang/String;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: P0.n$b */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B7\u0012.\u0010\b\u001a*\u0012&\u0012$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00030\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LP0/n$b;", "LP0/m0;", "", "Lkotlin/Function2;", "LP0/U;", "Lcd/b;", "", "", "initTasksList", "<init>", "(LP0/n;Ljava/util/List;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class b extends m0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public List<? extends Function2<? super U<T>, ? super p045cd.b<? super Unit>, ? extends Object>> f5750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5751d;

        public b(@NotNull C0994n c0994n, List<? extends Function2<? super U<T>, ? super p045cd.b<? super Unit>, ? extends Object>> initTasksList) {
            Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
            this.f5751d = c0994n;
            this.f5750c = CollectionsKt.i0(initTasksList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // P0.m0
        @Nullable
        public final Object a(@NotNull p077ed.c cVar) throws C0984d {
            C0995o c0995o;
            b bVar;
            C0986f c0986f;
            if (cVar instanceof C0995o) {
                c0995o = (C0995o) cVar;
                int i10 = c0995o.f5782d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0995o.f5782d = i10 - Integer.MIN_VALUE;
                } else {
                    c0995o = new C0995o(this, cVar);
                }
            } else {
                c0995o = new C0995o(this, cVar);
            }
            Object objF = c0995o.f5780b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0995o.f5782d;
            if (i11 == 0) {
                kotlin.q.b(objF);
                List<? extends Function2<? super U<T>, ? super p045cd.b<? super Unit>, ? extends Object>> list = this.f5750c;
                C0994n<T> c0994n = this.f5751d;
                if (list == null || list.isEmpty()) {
                    c0995o.f5779a = this;
                    c0995o.f5782d = 1;
                    objF = C0994n.f(c0994n, false, c0995o);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    bVar = this;
                    c0986f = (C0986f) objF;
                } else {
                    int i12 = C0994n.f5737m;
                    V vG = c0994n.g();
                    C0997q c0997q = new C0997q(c0994n, this, null);
                    c0995o.f5779a = this;
                    c0995o.f5782d = 2;
                    objF = vG.c(c0997q, c0995o);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    bVar = this;
                    c0986f = (C0986f) objF;
                }
            } else if (i11 == 1) {
                bVar = c0995o.f5779a;
                kotlin.q.b(objF);
                c0986f = (C0986f) objF;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = c0995o.f5779a;
                kotlin.q.b(objF);
                c0986f = (C0986f) objF;
            }
            bVar.f5751d.f5745h.b(c0986f);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: P0.n$c */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "LP0/V;", "invoke", "()LP0/V;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function0<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5752a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C0994n<T> c0994n) {
            super(0);
            this.f5752a = c0994n;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final V invoke() {
            return ((w0) this.f5752a.f5747j.getValue()).getF5641c();
        }
    }

    /* JADX INFO: renamed from: P0.n$d */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lwe/f;", "", "<anonymous>", "(Lwe/f;)V"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
    public static final class d extends p077ed.i implements Function2<InterfaceC3326f<? super T>, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C0986f f5753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f5755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5756d;

        /* JADX INFO: renamed from: P0.n$d$a */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lwe/f;", "LP0/u0;", "", "<anonymous>", "(Lwe/f;)V"}, k = 3, mv = {1, 8, 0})
        @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {MlKitException.MODEL_HASH_MISMATCH}, m = "invokeSuspend")
        public static final class a extends p077ed.i implements Function2<InterfaceC3326f<? super u0<T>>, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f5757a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0994n<T> f5758b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0994n<T> c0994n, p045cd.b<? super a> bVar) {
                super(2, bVar);
                this.f5758b = c0994n;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                return new a(this.f5758b, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, p045cd.b<? super Unit> bVar) {
                return ((a) create((InterfaceC3326f) obj, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f5757a;
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    this.f5757a = 1;
                    if (C0994n.d(this.f5758b, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
        }

        /* JADX INFO: renamed from: P0.n$d$b */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LP0/u0;", "it", "", "<anonymous>", "(LP0/u0;)Z"}, k = 3, mv = {1, 8, 0})
        @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        public static final class b extends p077ed.i implements Function2<u0<T>, p045cd.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f5759a;

            public b(p045cd.b<? super b> bVar) {
                super(2, bVar);
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                b bVar2 = new b(bVar);
                bVar2.f5759a = obj;
                return bVar2;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, p045cd.b<? super Boolean> bVar) {
                return ((b) create((u0) obj, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.q.b(obj);
                return Boolean.valueOf(!(((u0) this.f5759a) instanceof T));
            }
        }

        /* JADX INFO: renamed from: P0.n$d$c */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LP0/u0;", "it", "", "<anonymous>", "(LP0/u0;)Z"}, k = 3, mv = {1, 8, 0})
        @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
        public static final class c extends p077ed.i implements Function2<u0<T>, p045cd.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f5760a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ u0<T> f5761b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(u0<T> u0Var, p045cd.b<? super c> bVar) {
                super(2, bVar);
                this.f5761b = u0Var;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                c cVar = new c(this.f5761b, bVar);
                cVar.f5760a = obj;
                return cVar;
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, p045cd.b<? super Boolean> bVar) {
                return ((c) create((u0) obj, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.q.b(obj);
                u0 u0Var = (u0) this.f5760a;
                return Boolean.valueOf((u0Var instanceof C0986f) && u0Var.f5848a <= this.f5761b.f5848a);
            }
        }

        /* JADX INFO: renamed from: P0.n$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataStoreImpl.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lwe/f;", "", "it", "", "<anonymous>", "(Lwe/f;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
        @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {116}, m = "invokeSuspend")
        public static final class C0077d extends p077ed.i implements p203md.n<InterfaceC3326f<? super T>, Throwable, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f5762a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ C0994n<T> f5763b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0077d(C0994n<T> c0994n, p045cd.b<? super C0077d> bVar) {
                super(3, bVar);
                this.f5763b = c0994n;
            }

            @Override // p203md.n
            public final Object a(Object obj, Throwable th, p045cd.b<? super Unit> bVar) {
                return new C0077d(this.f5763b, bVar).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f5762a;
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    this.f5762a = 1;
                    if (C0994n.b(this.f5763b, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
        }

        /* JADX INFO: renamed from: P0.n$d$e */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lwe/e;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class e implements InterfaceC3325e<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC3325e f5764a;

            /* JADX INFO: renamed from: P0.n$d$e$a */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lcd/b;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            public static final class a<T> implements InterfaceC3326f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC3326f f5765a;

                /* JADX INFO: renamed from: P0.n$d$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
                public static final class C0078a extends p077ed.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f5766a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f5767b;

                    public C0078a(p045cd.b bVar) {
                        super(bVar);
                    }

                    @Override // p077ed.a
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.f5766a = obj;
                        this.f5767b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC3326f interfaceC3326f) {
                    this.f5765a = interfaceC3326f;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p363we.InterfaceC3326f
                @Nullable
                public final Object emit(Object obj, @NotNull p045cd.b bVar) throws Throwable {
                    C0078a c0078a;
                    if (bVar instanceof C0078a) {
                        c0078a = (C0078a) bVar;
                        int i10 = c0078a.f5767b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0078a.f5767b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0078a = new C0078a(bVar);
                        }
                    } else {
                        c0078a = new C0078a(bVar);
                    }
                    Object obj2 = c0078a.f5766a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c0078a.f5767b;
                    if (i11 == 0) {
                        kotlin.q.b(obj2);
                        u0 u0Var = (u0) obj;
                        if (u0Var instanceof j0) {
                            throw ((j0) u0Var).f5727b;
                        }
                        if (!(u0Var instanceof C0986f)) {
                            if (u0Var instanceof T ? true : u0Var instanceof y0) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        T t10 = ((C0986f) u0Var).f5694b;
                        c0078a.f5767b = 1;
                        if (this.f5765a.emit(t10, c0078a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.q.b(obj2);
                    }
                    return Unit.f31176a;
                }
            }

            public e(InterfaceC3325e interfaceC3325e) {
                this.f5764a = interfaceC3325e;
            }

            @Override // p363we.InterfaceC3325e
            @Nullable
            public final Object collect(@NotNull InterfaceC3326f interfaceC3326f, @NotNull p045cd.b bVar) {
                Object objCollect = this.f5764a.collect(new a(interfaceC3326f), bVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C0994n<T> c0994n, p045cd.b<? super d> bVar) {
            super(2, bVar);
            this.f5756d = c0994n;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            d dVar = new d(this.f5756d, bVar);
            dVar.f5755c = obj;
            return dVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, p045cd.b<? super Unit> bVar) {
            return ((d) create((InterfaceC3326f) obj, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            InterfaceC3326f<? super Object> interfaceC3326f;
            u0 u0Var;
            InterfaceC3326f<? super Object> interfaceC3326f2;
            u0 u0Var2;
            C3332l c3332l;
            Object objCollect;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f5754b;
            C0994n<T> c0994n = this.f5756d;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC3326f = (InterfaceC3326f) this.f5755c;
                    kotlin.q.b(obj);
                } else if (i10 == 2) {
                    u0Var2 = this.f5753a;
                    interfaceC3326f2 = (InterfaceC3326f) this.f5755c;
                    kotlin.q.b(obj);
                    u0Var = u0Var2;
                    interfaceC3326f = interfaceC3326f2;
                    c3332l = new C3332l(new e(new C3337q(new C3338s(new C3333m(new a(c0994n, null), c0994n.f5745h.f5609a), new b(null)), new c(u0Var, null))), new C0077d(c0994n, null));
                    this.f5755c = null;
                    this.f5753a = null;
                    this.f5754b = 3;
                    if (!(interfaceC3326f instanceof p363we.a0)) {
                        throw ((p363we.a0) interfaceC3326f).f37019a;
                    }
                    objCollect = c3332l.collect(interfaceC3326f, this);
                    if (objCollect != coroutineSingletons) {
                        objCollect = Unit.f31176a;
                    }
                    if (objCollect == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            InterfaceC3326f<? super Object> interfaceC3326f3 = (InterfaceC3326f) this.f5755c;
            this.f5755c = interfaceC3326f3;
            this.f5754b = 1;
            Object objH = C3279g.h(c0994n.f5740c.getF15310b(), new D(c0994n, false, null), this);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            interfaceC3326f = interfaceC3326f3;
            obj = objH;
            u0Var = (u0) obj;
            if (u0Var instanceof C0986f) {
                T t10 = ((C0986f) u0Var).f5694b;
                this.f5755c = interfaceC3326f;
                this.f5753a = (C0986f) u0Var;
                this.f5754b = 2;
                if (interfaceC3326f.emit(t10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                interfaceC3326f2 = interfaceC3326f;
                u0Var2 = u0Var;
                u0Var = u0Var2;
                interfaceC3326f = interfaceC3326f2;
            } else {
                if (u0Var instanceof y0) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (u0Var instanceof j0) {
                    throw ((j0) u0Var).f5727b;
                }
                if (u0Var instanceof T) {
                    return Unit.f31176a;
                }
            }
            c3332l = new C3332l(new e(new C3337q(new C3338s(new C3333m(new a(c0994n, null), c0994n.f5745h.f5609a), new b(null)), new c(u0Var, null))), new C0077d(c0994n, null));
            this.f5755c = null;
            this.f5753a = null;
            this.f5754b = 3;
            if (!(interfaceC3326f instanceof p363we.a0)) {
                throw ((p363we.a0) interfaceC3326f).f37019a;
            }
            objCollect = c3332l.collect(interfaceC3326f, this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f31176a;
            }
            if (objCollect == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: P0.n$e */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "LP0/w0;", "invoke", "()LP0/w0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class e extends Lambda implements Function0<w0<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5769a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C0994n<T> c0994n) {
            super(0);
            this.f5769a = c0994n;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.f5769a.f5738a.a();
        }
    }

    /* JADX INFO: renamed from: P0.n$f */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {169}, m = "invokeSuspend")
    public static final class f extends p077ed.i implements Function2<p316te.G, p045cd.b<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f5771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function2<T, p045cd.b<? super T>, Object> f5773d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(C0994n<T> c0994n, Function2<? super T, ? super p045cd.b<? super T>, ? extends Object> function2, p045cd.b<? super f> bVar) {
            super(2, bVar);
            this.f5772c = c0994n;
            this.f5773d = function2;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            f fVar = new f(this.f5772c, this.f5773d, bVar);
            fVar.f5771b = obj;
            return fVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, Object obj) {
            return ((f) create(g10, (p045cd.b) obj)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f5770a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.G g10 = (p316te.G) this.f5771b;
                C3304t c3304tB = C3279g.b();
                C0994n<T> c0994n = this.f5772c;
                W.a aVar = new W.a(this.f5773d, c3304tB, c0994n.f5745h.a(), g10.getF15310b());
                p0<W.a<T>> p0Var = c0994n.f5749l;
                Object objG = p0Var.f5796c.g(aVar);
                if (objG instanceof ve.l.a) {
                    Throwable thB = p348ve.l.b(objG);
                    if (thB == null) {
                        throw new p348ve.q("Channel was closed normally");
                    }
                    throw thB;
                }
                ve.l.b bVar = p348ve.l.f36764b;
                if (objG instanceof ve.l.c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (p0Var.f5797d.f5678a.getAndIncrement() == 0) {
                    C3279g.e(p0Var.f5794a, null, null, new q0(p0Var, null), 3);
                }
                this.f5770a = 1;
                obj = c3304tB.y(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: P0.n$g */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class g extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5774a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C0994n<T> c0994n) {
            super(1);
            this.f5774a = c0994n;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th) {
            Throwable th2 = th;
            C0994n<T> c0994n = this.f5774a;
            if (th2 != null) {
                c0994n.f5745h.b(new T(th2));
            }
            if (c0994n.f5747j.a()) {
                ((w0) c0994n.f5747j.getValue()).close();
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: P0.n$h */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "LP0/W$a;", "msg", "", "ex", "", "invoke", "(LP0/W$a;Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class h extends Lambda implements Function2<W.a<T>, Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f5775a = new h();

        public h() {
            super(2);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Unit invoke(Object obj, Throwable th) {
            W.a msg = (W.a) obj;
            Throwable cancellationException = th;
            Intrinsics.checkNotNullParameter(msg, "msg");
            InterfaceC3302s<T> interfaceC3302s = msg.f5652b;
            if (cancellationException == null) {
                cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            interfaceC3302s.S(cancellationException);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: P0.n$i */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LP0/W$a;", "msg", "", "<anonymous>", "(LP0/W$a;)V"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", l = {MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD}, m = "invokeSuspend")
    public static final class i extends p077ed.i implements Function2<W.a<T>, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f5777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C0994n<T> f5778c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C0994n<T> c0994n, p045cd.b<? super i> bVar) {
            super(2, bVar);
            this.f5778c = c0994n;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            i iVar = new i(this.f5778c, bVar);
            iVar.f5777b = obj;
            return iVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, p045cd.b<? super Unit> bVar) {
            return ((i) create((W.a) obj, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f5776a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                W.a aVar = (W.a) this.f5777b;
                this.f5776a = 1;
                if (C0994n.c(this.f5778c, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    public C0994n(@NotNull v0<T> storage, @NotNull List<? extends Function2<? super U<T>, ? super p045cd.b<? super Unit>, ? extends Object>> initTasksList, @NotNull InterfaceC0985e<T> corruptionHandler, @NotNull p316te.G scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f5738a = storage;
        this.f5739b = corruptionHandler;
        this.f5740c = scope;
        this.f5741d = new p363we.I(new d(this, null));
        this.f5742e = Ce.e.a();
        this.f5745h = new H<>();
        this.f5746i = new b(this, initTasksList);
        this.f5747j = kotlin.m.b(new e(this));
        this.f5748k = kotlin.m.b(new c(this));
        this.f5749l = new p0<>(scope, new g(this), h.f5775a, new i(this, null));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0994n(v0 v0Var, List list, InterfaceC0985e interfaceC0985e, p316te.G g10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i10 & 2) != 0 ? EmptyList.f31207a : list;
        interfaceC0985e = (i10 & 4) != 0 ? new Q0.a() : interfaceC0985e;
        if ((i10 & 8) != 0) {
            Ae.b bVar = p316te.X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            N0 n0C = C3279g.c();
            aVar.getClass();
            g10 = p316te.H.a(CoroutineContext.Element.a.c(n0C, aVar));
        }
        this(v0Var, list, interfaceC0985e, g10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(C0994n c0994n, p077ed.c cVar) {
        r rVar;
        Ce.d dVar;
        c0994n.getClass();
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i10 = rVar.f5821e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f5821e = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(c0994n, cVar);
            }
        } else {
            rVar = new r(c0994n, cVar);
        }
        Object obj = rVar.f5819c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = rVar.f5821e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            dVar = c0994n.f5742e;
            rVar.f5817a = c0994n;
            rVar.f5818b = dVar;
            rVar.f5821e = 1;
            if (dVar.a(rVar, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ce.d dVar2 = rVar.f5818b;
            C0994n c0994n2 = rVar.f5817a;
            kotlin.q.b(obj);
            dVar = dVar2;
            c0994n = c0994n2;
        }
        try {
            int i12 = c0994n.f5743f - 1;
            c0994n.f5743f = i12;
            if (i12 == 0) {
                L0 l9 = c0994n.f5744g;
                if (l9 != null) {
                    InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                    l9.b(null);
                }
                c0994n.f5744g = null;
            }
            Unit unit = Unit.f31176a;
            return Unit.f31176a;
        } finally {
            dVar.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [P0.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [P0.n] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [te.s] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public static final Object c(C0994n c0994n, W.a aVar, p077ed.c cVar) {
        C0999t c0999t;
        ?? r10;
        Throwable thB;
        InterfaceC3302s<T> interfaceC3302s;
        Object objC;
        ?? r11;
        Function2<T, p045cd.b<? super T>, Object> function2;
        CoroutineContext coroutineContext;
        InterfaceC3302s interfaceC3302s2;
        c0994n.getClass();
        if (cVar instanceof C0999t) {
            c0999t = (C0999t) cVar;
            int i10 = c0999t.f5839f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0999t.f5839f = i10 - Integer.MIN_VALUE;
            } else {
                c0999t = new C0999t(c0994n, cVar);
            }
        } else {
            c0999t = new C0999t(c0994n, cVar);
        }
        Object objA = c0999t.f5837d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c0999t.f5839f;
        boolean z10 = true;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        interfaceC3302s2 = (InterfaceC3302s) c0999t.f5834a;
                    } else if (i11 == 2) {
                        InterfaceC3302s<T> interfaceC3302s3 = c0999t.f5836c;
                        C0994n c0994n2 = c0999t.f5835b;
                        W.a aVar2 = (W.a) c0999t.f5834a;
                        kotlin.q.b(objA);
                        interfaceC3302s = interfaceC3302s3;
                        r11 = c0994n2;
                        aVar = aVar2;
                    } else {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC3302s2 = (InterfaceC3302s) c0999t.f5834a;
                    }
                    kotlin.q.b(objA);
                    c0994n = interfaceC3302s2;
                    Result.a aVar3 = Result.f10350b;
                    r10 = c0994n;
                    thB = Result.b(objA);
                    if (thB == null) {
                        r10.f0(objA);
                    } else {
                        r10.S(thB);
                    }
                    return Unit.f31176a;
                }
                kotlin.q.b(objA);
                interfaceC3302s = aVar.f5652b;
                try {
                    Result.a aVar4 = Result.f10350b;
                    u0<T> u0VarA = c0994n.f5745h.a();
                    if (u0VarA instanceof C0986f) {
                        Function2<T, p045cd.b<? super T>, Object> function3 = aVar.f5651a;
                        CoroutineContext coroutineContext2 = aVar.f5654d;
                        c0999t.f5834a = interfaceC3302s;
                        c0999t.f5839f = 1;
                        try {
                            objC = c0994n.g().c(new E(c0994n, coroutineContext2, function3, null), c0999t);
                            if (objC == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            InterfaceC3302s<T> interfaceC3302s4 = interfaceC3302s;
                            objA = objC;
                            c0994n = interfaceC3302s4;
                            Result.a aVar5 = Result.f10350b;
                            r10 = c0994n;
                        } catch (Throwable th) {
                            th = th;
                            th = th;
                            c0994n = interfaceC3302s;
                            Result.a aVar6 = Result.f10350b;
                            objA = kotlin.q.a(th);
                            r10 = c0994n;
                        }
                        thB = Result.b(objA);
                        if (thB == null) {
                            r10.f0(objA);
                        } else {
                            r10.S(thB);
                        }
                        return Unit.f31176a;
                    }
                    if (!(u0VarA instanceof j0)) {
                        z10 = u0VarA instanceof y0;
                    }
                    if (!z10) {
                        if (u0VarA instanceof T) {
                            throw ((T) u0VarA).f5650b;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (u0VarA != aVar.f5653c) {
                        Intrinsics.d(u0VarA, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                        throw ((j0) u0VarA).f5727b;
                    }
                    c0999t.f5834a = aVar;
                    c0999t.f5835b = c0994n;
                    c0999t.f5836c = interfaceC3302s;
                    c0999t.f5839f = 2;
                    if (c0994n.h(c0999t) == coroutineSingletons) {
                        r11 = c0994n;
                        return coroutineSingletons;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c0994n = interfaceC3302s;
                    Result.a aVar7 = Result.f10350b;
                    objA = kotlin.q.a(th);
                    r10 = c0994n;
                }
                objC = r11.g().c(new E(r11, coroutineContext, function2, null), c0999t);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                InterfaceC3302s<T> interfaceC3302s5 = interfaceC3302s;
                objA = objC;
                c0994n = interfaceC3302s5;
                Result.a aVar8 = Result.f10350b;
                r10 = c0994n;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                c0994n = interfaceC3302s;
                Result.a aVar9 = Result.f10350b;
                objA = kotlin.q.a(th);
                r10 = c0994n;
            }
            r11 = c0994n;
            function2 = aVar.f5651a;
            coroutineContext = aVar.f5654d;
            c0999t.f5834a = interfaceC3302s;
            c0999t.f5835b = null;
            c0999t.f5836c = null;
            c0999t.f5839f = 3;
        } catch (Throwable th4) {
            th = th4;
        }
        thB = Result.b(objA);
        if (thB == null) {
            r10.f0(objA);
        } else {
            r10.S(thB);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(C0994n c0994n, p077ed.c cVar) {
        C1000u c1000u;
        Ce.d dVar;
        c0994n.getClass();
        if (cVar instanceof C1000u) {
            c1000u = (C1000u) cVar;
            int i10 = c1000u.f5847e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1000u.f5847e = i10 - Integer.MIN_VALUE;
            } else {
                c1000u = new C1000u(c0994n, cVar);
            }
        } else {
            c1000u = new C1000u(c0994n, cVar);
        }
        Object obj = c1000u.f5845c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1000u.f5847e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            dVar = c0994n.f5742e;
            c1000u.f5843a = c0994n;
            c1000u.f5844b = dVar;
            c1000u.f5847e = 1;
            if (dVar.a(c1000u, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ce.d dVar2 = c1000u.f5844b;
            C0994n c0994n2 = c1000u.f5843a;
            kotlin.q.b(obj);
            dVar = dVar2;
            c0994n = c0994n2;
        }
        try {
            int i12 = c0994n.f5743f + 1;
            c0994n.f5743f = i12;
            if (i12 == 1) {
                c0994n.f5744g = C3279g.e(c0994n.f5740c, null, null, new C1001v(c0994n, null), 3);
            }
            Unit unit = Unit.f31176a;
            return Unit.f31176a;
        } finally {
            dVar.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object e(C0994n c0994n, boolean z10, p045cd.b bVar) {
        C1003x c1003x;
        C0994n c0994n2;
        u0<T> u0Var;
        C0994n c0994n3;
        Pair pair;
        u0 u0Var2;
        c0994n.getClass();
        if (bVar instanceof C1003x) {
            c1003x = (C1003x) bVar;
            int i10 = c1003x.f5862f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1003x.f5862f = i10 - Integer.MIN_VALUE;
            } else {
                c1003x = new C1003x(c0994n, bVar);
            }
        } else {
            c1003x = new C1003x(c0994n, bVar);
        }
        Object objA = c1003x.f5860d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1003x.f5862f;
        if (i11 == 0) {
            kotlin.q.b(objA);
            u0<T> u0VarA = c0994n.f5745h.a();
            if (u0VarA instanceof y0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            V vG = c0994n.g();
            c1003x.f5857a = c0994n;
            c1003x.f5858b = u0VarA;
            c1003x.f5859c = z10;
            c1003x.f5862f = 1;
            Object objE = vG.e(c1003x);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            c0994n2 = c0994n;
            u0Var = u0VarA;
            objA = objE;
        } else {
            if (i11 != 1) {
                if (i11 == 2) {
                    c0994n3 = c1003x.f5857a;
                    kotlin.q.b(objA);
                    pair = (Pair) objA;
                    u0Var2 = (u0) pair.f31174a;
                    if (((Boolean) pair.f31175b).booleanValue()) {
                        return u0Var2;
                    }
                    c0994n3.f5745h.b(u0Var2);
                    return u0Var2;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0994n3 = c1003x.f5857a;
                kotlin.q.b(objA);
                pair = (Pair) objA;
                u0Var2 = (u0) pair.f31174a;
                if (((Boolean) pair.f31175b).booleanValue()) {
                    return u0Var2;
                }
                c0994n3.f5745h.b(u0Var2);
                return u0Var2;
            }
            z10 = c1003x.f5859c;
            u0Var = c1003x.f5858b;
            c0994n2 = c1003x.f5857a;
            kotlin.q.b(objA);
        }
        int iIntValue = ((Number) objA).intValue();
        boolean z11 = u0Var instanceof C0986f;
        int i12 = z11 ? u0Var.f5848a : -1;
        if (z11 && iIntValue == i12) {
            return u0Var;
        }
        if (z10) {
            V vG2 = c0994n2.g();
            C1004y c1004y = new C1004y(c0994n2, null);
            c1003x.f5857a = c0994n2;
            c1003x.f5858b = null;
            c1003x.f5862f = 2;
            objA = vG2.c(c1004y, c1003x);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            c0994n3 = c0994n2;
            pair = (Pair) objA;
            u0Var2 = (u0) pair.f31174a;
            if (((Boolean) pair.f31175b).booleanValue()) {
                return u0Var2;
            }
            c0994n3.f5745h.b(u0Var2);
            return u0Var2;
        }
        V vG3 = c0994n2.g();
        C1005z c1005z = new C1005z(c0994n2, i12, null);
        c1003x.f5857a = c0994n2;
        c1003x.f5858b = null;
        c1003x.f5862f = 3;
        objA = vG3.a(c1005z, c1003x);
        if (objA == coroutineSingletons) {
            return coroutineSingletons;
        }
        c0994n3 = c0994n2;
        pair = (Pair) objA;
        u0Var2 = (u0) pair.f31174a;
        if (((Boolean) pair.f31175b).booleanValue()) {
            return u0Var2;
        }
        c0994n3.f5745h.b(u0Var2);
        return u0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[Catch: d -> 0x0062, TryCatch #0 {d -> 0x0062, blocks: (B:19:0x005d, B:54:0x0103, B:24:0x006b, B:51:0x00e5, B:32:0x0088, B:40:0x00a2, B:42:0x00a8, B:36:0x0091, B:48:0x00d2), top: B:78:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:63:0x0142 A[Catch: all -> 0x016e, TryCatch #2 {all -> 0x016e, blocks: (B:61:0x0130, B:63:0x0142, B:64:0x014a), top: B:81:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x014a A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #2 {all -> 0x016e, blocks: (B:61:0x0130, B:63:0x0142, B:64:0x014a), top: B:81:0x0130 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final Object f(C0994n c0994n, boolean z10, p077ed.c cVar) throws C0984d {
        A a10;
        p174kotlin.jvm.internal.I i10;
        C0994n c0994n2;
        boolean z11;
        p174kotlin.jvm.internal.I i11;
        C0984d c0984d;
        p174kotlin.jvm.internal.G g10;
        C0984d c0984d2;
        C c10;
        Object objC;
        p174kotlin.jvm.internal.G g11;
        p174kotlin.jvm.internal.I i12;
        int iHashCode;
        Object objE;
        C0994n c0994n3;
        int i13;
        Object obj;
        c0994n.getClass();
        if (cVar instanceof A) {
            a10 = (A) cVar;
            int i14 = a10.f5572i;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                a10.f5572i = i14 - Integer.MIN_VALUE;
            } else {
                a10 = new A(c0994n, cVar);
            }
        } else {
            a10 = new A(c0994n, cVar);
        }
        Object obj2 = (T) a10.f5570g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (a10.f5572i) {
                case 0:
                    kotlin.q.b(obj2);
                    if (!z10) {
                        V vG = c0994n.g();
                        a10.f5564a = c0994n;
                        a10.f5568e = z10;
                        a10.f5572i = 3;
                        obj2 = (T) vG.e(a10);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        int iIntValue = ((Number) obj2).intValue();
                        V vG2 = c0994n.g();
                        B b10 = new B(c0994n, iIntValue, null);
                        a10.f5564a = c0994n;
                        a10.f5568e = z10;
                        a10.f5572i = 4;
                        obj2 = (T) vG2.a(b10, a10);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return (C0986f) obj2;
                    }
                    a10.f5564a = c0994n;
                    a10.f5568e = z10;
                    a10.f5572i = 1;
                    obj2 = (T) c0994n.i(a10);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    V vG3 = c0994n.g();
                    a10.f5564a = c0994n;
                    a10.f5565b = obj2;
                    a10.f5568e = z10;
                    a10.f5569f = iHashCode;
                    a10.f5572i = 2;
                    objE = vG3.e(a10);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    c0994n3 = c0994n;
                    i13 = iHashCode;
                    obj = obj2;
                    obj2 = (T) objE;
                    return new C0986f(obj, i13, ((Number) obj2).intValue());
                case 1:
                    z10 = a10.f5568e;
                    c0994n = (C0994n) a10.f5564a;
                    kotlin.q.b(obj2);
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    V vG4 = c0994n.g();
                    a10.f5564a = c0994n;
                    a10.f5565b = obj2;
                    a10.f5568e = z10;
                    a10.f5569f = iHashCode;
                    a10.f5572i = 2;
                    objE = vG4.e(a10);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    c0994n3 = c0994n;
                    i13 = iHashCode;
                    obj = obj2;
                    obj2 = (T) objE;
                    return new C0986f(obj, i13, ((Number) obj2).intValue());
                case 2:
                    i13 = a10.f5569f;
                    z10 = a10.f5568e;
                    obj = a10.f5565b;
                    c0994n3 = (C0994n) a10.f5564a;
                    try {
                        kotlin.q.b(obj2);
                        return new C0986f(obj, i13, ((Number) obj2).intValue());
                    } catch (C0984d e10) {
                        e = e10;
                        c0994n = c0994n3;
                        i10 = new p174kotlin.jvm.internal.I();
                        InterfaceC0985e<T> interfaceC0985e = c0994n.f5739b;
                        a10.f5564a = c0994n;
                        a10.f5565b = e;
                        a10.f5566c = i10;
                        a10.f5567d = i10;
                        a10.f5568e = z10;
                        a10.f5572i = 5;
                        Object objA = interfaceC0985e.a(e);
                        if (objA == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        c0994n2 = c0994n;
                        z11 = z10;
                        i11 = i10;
                        c0984d = e;
                        obj2 = (T) objA;
                        i11.f31220a = (T) obj2;
                        g10 = new p174kotlin.jvm.internal.G();
                        try {
                            c10 = new C(i10, c0994n2, g10, null);
                            a10.f5564a = c0984d;
                            a10.f5565b = i10;
                            a10.f5566c = g10;
                            a10.f5567d = null;
                            a10.f5572i = 6;
                            if (z11) {
                                c0994n2.getClass();
                                objC = c10.invoke(a10);
                            } else {
                                objC = c0994n2.g().c(new C0998s(c10, null), a10);
                            }
                            if (objC == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            g11 = g10;
                            i12 = i10;
                            T t10 = i12.f31220a;
                            return new C0986f(t10, t10 != null ? t10.hashCode() : 0, g11.f31218a);
                        } catch (Throwable th) {
                            th = th;
                            c0984d2 = c0984d;
                            kotlin.e.a(c0984d2, th);
                            throw c0984d2;
                        }
                    }
                case 3:
                    z10 = a10.f5568e;
                    c0994n = (C0994n) a10.f5564a;
                    kotlin.q.b(obj2);
                    int iIntValue2 = ((Number) obj2).intValue();
                    V vG5 = c0994n.g();
                    B b11 = new B(c0994n, iIntValue2, null);
                    a10.f5564a = c0994n;
                    a10.f5568e = z10;
                    a10.f5572i = 4;
                    obj2 = (T) vG5.a(b11, a10);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return (C0986f) obj2;
                case 4:
                    boolean z12 = a10.f5568e;
                    kotlin.q.b(obj2);
                    return (C0986f) obj2;
                case 5:
                    z11 = a10.f5568e;
                    i11 = a10.f5567d;
                    i10 = (p174kotlin.jvm.internal.I) a10.f5566c;
                    c0984d = (C0984d) a10.f5565b;
                    c0994n2 = (C0994n) a10.f5564a;
                    kotlin.q.b(obj2);
                    i11.f31220a = (T) obj2;
                    g10 = new p174kotlin.jvm.internal.G();
                    c10 = new C(i10, c0994n2, g10, null);
                    a10.f5564a = c0984d;
                    a10.f5565b = i10;
                    a10.f5566c = g10;
                    a10.f5567d = null;
                    a10.f5572i = 6;
                    if (z11) {
                        c0994n2.getClass();
                        objC = c10.invoke(a10);
                    } else {
                        objC = c0994n2.g().c(new C0998s(c10, null), a10);
                    }
                    if (objC == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    g11 = g10;
                    i12 = i10;
                    T t11 = i12.f31220a;
                    return new C0986f(t11, t11 != null ? t11.hashCode() : 0, g11.f31218a);
                case 6:
                    g11 = (p174kotlin.jvm.internal.G) a10.f5566c;
                    i12 = (p174kotlin.jvm.internal.I) a10.f5565b;
                    c0984d2 = (C0984d) a10.f5564a;
                    try {
                        kotlin.q.b(obj2);
                        T t12 = i12.f31220a;
                        return new C0986f(t12, t12 != null ? t12.hashCode() : 0, g11.f31218a);
                    } catch (Throwable th2) {
                        th = th2;
                        kotlin.e.a(c0984d2, th);
                        throw c0984d2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C0984d e11) {
            e = e11;
        }
    }

    @Override // P0.InterfaceC0992l
    @Nullable
    public final Object a(@NotNull Function2<? super T, ? super p045cd.b<? super T>, ? extends Object> function2, @NotNull p045cd.b<? super T> bVar) {
        A0 a10 = (A0) bVar.getF37585b().j(A0.a.C0076a.f5576a);
        if (a10 != null) {
            a10.c(this);
        }
        return C3279g.h(new A0(a10, this), new f(this, function2, null), bVar);
    }

    public final V g() {
        return (V) this.f5748k.getValue();
    }

    @Override // P0.InterfaceC0992l
    @NotNull
    public final InterfaceC3325e<T> getData() {
        return this.f5741d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(p077ed.c cVar) throws Throwable {
        C1002w c1002w;
        C0994n<T> c0994n;
        int iIntValue;
        int i10;
        Throwable th;
        C0994n<T> c0994n2;
        if (cVar instanceof C1002w) {
            c1002w = (C1002w) cVar;
            int i11 = c1002w.f5856e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1002w.f5856e = i11 - Integer.MIN_VALUE;
            } else {
                c1002w = new C1002w(this, cVar);
            }
        } else {
            c1002w = new C1002w(this, cVar);
        }
        Object objE = c1002w.f5854c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c1002w.f5856e;
        try {
            if (i12 == 0) {
                kotlin.q.b(objE);
                V vG = g();
                c1002w.f5852a = this;
                c1002w.f5856e = 1;
                objE = vG.e(c1002w);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                c0994n = this;
            } else {
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c1002w.f5853b;
                    c0994n2 = c1002w.f5852a;
                    try {
                        kotlin.q.b(objE);
                        return Unit.f31176a;
                    } catch (Throwable th2) {
                        th = th2;
                        c0994n2.f5745h.b(new j0(th, i10));
                        throw th;
                    }
                }
                c0994n = c1002w.f5852a;
                kotlin.q.b(objE);
            }
            C0994n<T>.b bVar = c0994n.f5746i;
            c1002w.f5852a = c0994n;
            c1002w.f5853b = iIntValue;
            c1002w.f5856e = 2;
            if (bVar.b(c1002w) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        } catch (Throwable th3) {
            i10 = iIntValue;
            th = th3;
            c0994n2 = c0994n;
            c0994n2.f5745h.b(new j0(th, i10));
            throw th;
        }
        iIntValue = ((Number) objE).intValue();
    }

    public final Object i(p077ed.c cVar) {
        return ((w0) this.f5747j.getValue()).e(new x0(null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object j(Object obj, boolean z10, @NotNull p077ed.c cVar) {
        F f10;
        p174kotlin.jvm.internal.G g10;
        if (cVar instanceof F) {
            f10 = (F) cVar;
            int i10 = f10.f5601d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                f10.f5601d = i10 - Integer.MIN_VALUE;
            } else {
                f10 = new F(this, cVar);
            }
        } else {
            f10 = new F(this, cVar);
        }
        Object obj2 = f10.f5599b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = f10.f5601d;
        if (i11 == 0) {
            kotlin.q.b(obj2);
            p174kotlin.jvm.internal.G g11 = new p174kotlin.jvm.internal.G();
            w0 w0Var = (w0) this.f5747j.getValue();
            G g12 = new G(g11, this, obj, z10, null);
            f10.f5598a = g11;
            f10.f5601d = 1;
            if (w0Var.c(g12, f10) == coroutineSingletons) {
                return coroutineSingletons;
            }
            g10 = g11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = f10.f5598a;
            kotlin.q.b(obj2);
        }
        return new Integer(g10.f31218a);
    }
}
