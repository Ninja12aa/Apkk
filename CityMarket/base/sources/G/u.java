package G;

import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p316te.G;
import p316te.M;

/* JADX INFO: compiled from: PruningProcessingQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.core.PruningProcessingQueue$processingLoop$2", f = "PruningProcessingQueue.kt", l = {218}, m = "invokeSuspend", v = 1)
public final class u extends p077ed.i implements Function2<G, p045cd.b, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f2376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t<Object> f2379d;

    /* JADX INFO: compiled from: PruningProcessingQueue.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.core.PruningProcessingQueue$processingLoop$2$1$1", f = "PruningProcessingQueue.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<Object, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f2380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ t<Object> f2381b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t<Object> tVar, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f2381b = tVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = new a(this.f2381b, bVar);
            aVar.f2380a = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, p045cd.b<? super Unit> bVar) {
            return ((a) create(obj, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ArrayDeque<Object> arrayDeque;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            Object obj2 = this.f2380a;
            t<Object> tVar = this.f2381b;
            tVar.f2375f.addLast(obj2);
            p348ve.c cVar = tVar.f2374e;
            Object objD = cVar.D();
            while (true) {
                ve.l.b bVar = p348ve.l.f36764b;
                boolean z10 = objD instanceof ve.l.c;
                arrayDeque = tVar.f2375f;
                if (z10) {
                    break;
                }
                p348ve.l.c(objD);
                arrayDeque.addLast(objD);
                objD = cVar.D();
            }
            i.f2339a.getClass();
            if (i.f2340b) {
                Log.d("CXCP", "PruningProcessingQueue: Pruning " + arrayDeque);
            }
            tVar.f2370a.invoke(arrayDeque);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: PruningProcessingQueue.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.core.PruningProcessingQueue$processingLoop$2$1$2", f = "PruningProcessingQueue.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<Unit, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I<M<Unit>> f2382a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(I<M<Unit>> i10, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f2382a = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(this.f2382a, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, p045cd.b<? super Unit> bVar) {
            return ((b) create(unit, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            this.f2382a.f31220a = null;
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: PruningProcessingQueue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.core.PruningProcessingQueue$processingLoop$2$deferred$1", f = "PruningProcessingQueue.kt", l = {152}, m = "invokeSuspend", v = 1)
    public static final class c extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ t<Object> f2384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f2385c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(t<Object> tVar, Object obj, p045cd.b<? super c> bVar) {
            super(2, bVar);
            this.f2384b = tVar;
            this.f2385c = obj;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new c(this.f2384b, this.f2385c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2383a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                i.f2339a.getClass();
                boolean z10 = i.f2340b;
                Object obj2 = this.f2385c;
                if (z10) {
                    Log.d("CXCP", "PruningProcessingQueue: Processing " + obj2);
                }
                Function2<Object, p045cd.b<? super Unit>, Object> function2 = this.f2384b.f2372c;
                this.f2383a = 1;
                if (function2.invoke(obj2, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(t<Object> tVar, p045cd.b<? super u> bVar) {
        super(2, bVar);
        this.f2379d = tVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        u uVar = new u(this.f2379d, bVar);
        uVar.f2378c = obj;
        return uVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b bVar) {
        return ((u) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[Catch: all -> 0x0018, CancellationException -> 0x00d5, TRY_ENTER, TryCatch #2 {CancellationException -> 0x00d5, all -> 0x0018, blocks: (B:6:0x0014, B:15:0x0036, B:17:0x0053, B:18:0x005f, B:20:0x006f, B:21:0x0074), top: B:46:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[Catch: all -> 0x0018, CancellationException -> 0x00d5, TryCatch #2 {CancellationException -> 0x00d5, all -> 0x0018, blocks: (B:6:0x0014, B:15:0x0036, B:17:0x0053, B:18:0x005f, B:20:0x006f, B:21:0x0074), top: B:46:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x006f A[Catch: all -> 0x0018, CancellationException -> 0x00d5, TryCatch #2 {CancellationException -> 0x00d5, all -> 0x0018, blocks: (B:6:0x0014, B:15:0x0036, B:17:0x0053, B:18:0x005f, B:20:0x006f, B:21:0x0074), top: B:46:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[Catch: all -> 0x0018, CancellationException -> 0x00d5, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00d5, all -> 0x0018, blocks: (B:6:0x0014, B:15:0x0036, B:17:0x0053, B:18:0x005f, B:20:0x006f, B:21:0x0074), top: B:46:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, te.N, te.w0] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p077ed.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
