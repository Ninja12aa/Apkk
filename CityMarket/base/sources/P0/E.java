package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008a@"}, d2 = {"<anonymous>", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
public final class E extends p077ed.i implements Function1<p045cd.b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CoroutineContext f5593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2<Object, p045cd.b<Object>, Object> f5594e;

    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function2<Object, p045cd.b<Object>, Object> f5596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C0986f<Object> f5597c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<Object, ? super p045cd.b<Object>, ? extends Object> function2, C0986f<Object> c0986f, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f5596b = function2;
            this.f5597c = c0986f;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new a(this.f5596b, this.f5597c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<Object> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f5595a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                Object obj2 = this.f5597c.f5694b;
                this.f5595a = 1;
                obj = this.f5596b.invoke(obj2, this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public E(C0994n<Object> c0994n, CoroutineContext coroutineContext, Function2<Object, ? super p045cd.b<Object>, ? extends Object> function2, p045cd.b<? super E> bVar) {
        super(1, bVar);
        this.f5592c = c0994n;
        this.f5593d = coroutineContext;
        this.f5594e = function2;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new E(this.f5592c, this.f5593d, this.f5594e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<Object> bVar) {
        return ((E) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws C0984d {
        C0986f c0986f;
        T t10;
        int iHashCode;
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5591b;
        C0994n<Object> c0994n = this.f5592c;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.q.b(obj);
            } else if (i10 == 2) {
                c0986f = (C0986f) this.f5590a;
                kotlin.q.b(obj);
                t10 = c0986f.f5694b;
                if (t10 != 0) {
                    iHashCode = t10.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode == c0986f.f5695c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                if (!Intrinsics.a(c0986f.f5694b, obj)) {
                    return obj;
                }
                this.f5590a = obj;
                this.f5591b = 3;
                if (c0994n.j(obj, true, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj2 = obj;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f5590a;
                kotlin.q.b(obj);
            }
            return obj2;
        }
        kotlin.q.b(obj);
        this.f5591b = 1;
        obj = C0994n.f(c0994n, true, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        c0986f = (C0986f) obj;
        a aVar = new a(this.f5594e, c0986f, null);
        this.f5590a = c0986f;
        this.f5591b = 2;
        obj = C3279g.h(this.f5593d, aVar, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        t10 = c0986f.f5694b;
        if (t10 != 0) {
            iHashCode = t10.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == c0986f.f5695c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
        if (!Intrinsics.a(c0986f.f5694b, obj)) {
            return obj;
        }
        this.f5590a = obj;
        this.f5591b = 3;
        if (c0994n.j(obj, true, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        obj2 = obj;
        return obj2;
    }
}
