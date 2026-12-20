package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SimpleActor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
public final class q0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function2 f5814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0<Object> f5816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(p0<Object> p0Var, p045cd.b<? super q0> bVar) {
        super(2, bVar);
        this.f5816c = p0Var;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new q0(this.f5816c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((q0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p077ed.a
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.f5815b
            r2 = 2
            r3 = 1
            P0.p0<java.lang.Object> r4 = r6.f5816c
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.q.b(r7)
            goto L51
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.jvm.functions.Function2 r1 = r6.f5814a
            kotlin.q.b(r7)
            goto L45
        L20:
            kotlin.q.b(r7)
            P0.b r7 = r4.f5797d
            java.util.concurrent.atomic.AtomicInteger r7 = r7.f5678a
            int r7 = r7.get()
            if (r7 <= 0) goto L5e
        L2d:
            te.G r7 = r4.f5794a
            kotlin.coroutines.CoroutineContext r7 = r7.getF15310b()
            p316te.J.c(r7)
            kotlin.jvm.functions.Function2<T, cd.b<? super kotlin.Unit>, java.lang.Object> r1 = r4.f5795b
            r6.f5814a = r1
            r6.f5815b = r3
            ve.c r7 = r4.f5796c
            java.lang.Object r7 = r7.B(r6)
            if (r7 != r0) goto L45
            return r0
        L45:
            r5 = 0
            r6.f5814a = r5
            r6.f5815b = r2
            java.lang.Object r7 = r1.invoke(r7, r6)
            if (r7 != r0) goto L51
            return r0
        L51:
            P0.b r7 = r4.f5797d
            java.util.concurrent.atomic.AtomicInteger r7 = r7.f5678a
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L2d
            kotlin.Unit r7 = p174kotlin.Unit.f31176a
            return r7
        L5e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
