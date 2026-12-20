package H;

import android.util.Log;
import java.io.Closeable;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C;
import p316te.C3279g;
import p316te.F;
import p316te.G;
import p316te.H;
import p395ye.C3391d;

/* JADX INFO: compiled from: GraphLoop.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0013\u0014Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"LH/m;", "Ljava/io/Closeable;", "Landroidx/camera/camera2/pipe/e;", "cameraGraphId", "", "", "defaultParameters", "requiredParameters", "", "Landroidx/camera/camera2/pipe/t$a;", "requiredListeners", "LH/m$b;", "listeners", "Lte/G;", "shutdownScope", "Lte/C;", "dispatcher", "<init>", "(Landroidx/camera/camera2/pipe/e;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lte/G;Lte/C;)V", "b", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m implements Closeable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f2600v = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.e f2601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<?, Object> f2602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<?, Object> f2603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<androidx.camera.camera2.pipe.t.a> f2604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<b> f2605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final G f2606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C3391d f2607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final G.p<k> f2608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Object f2609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f2610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public q f2611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public androidx.camera.camera2.pipe.t f2612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final Object f2613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public Object f2614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final p300se.a f2615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public androidx.camera.camera2.pipe.t f2616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public Map<?, ? extends Object> f2617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public Map<?, ? extends Object> f2618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public Map<?, ? extends Object> f2619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public List<? extends androidx.camera.camera2.pipe.t.a> f2620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public q f2621u;

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH/m$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    public interface b {
        void a();

        void c();

        void g();
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.graph.GraphLoop$close$1$1$1", f = "GraphLoop.kt", l = {193}, m = "invokeSuspend", v = 1)
    public static final class c extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f2623b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(q qVar, p045cd.b<? super c> bVar) {
            super(2, bVar);
            this.f2623b = qVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new c(this.f2623b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2622a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f2622a = 1;
                if (this.f2623b.c(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.graph.GraphLoop", f = "GraphLoop.kt", l = {479, 480, 488}, m = "processRequestProcessor", v = 1)
    public static final class d extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f2624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k.g f2625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p174kotlin.jvm.internal.G f2626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f2627d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public k.g f2628e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2629f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2630g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public /* synthetic */ Object f2631h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2633j;

        public d(p045cd.b<? super d> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f2631h = obj;
            this.f2633j |= Integer.MIN_VALUE;
            int i10 = m.f2600v;
            return m.this.j(null, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.graph.GraphLoop", f = "GraphLoop.kt", l = {566, 572, 573}, m = "processShutdown", v = 1)
    public static final class e extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f2634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k.g f2635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2637d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f2638e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2640g;

        public e(p045cd.b<? super e> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f2638e = obj;
            this.f2640g |= Integer.MIN_VALUE;
            int i10 = m.f2600v;
            return m.this.k(null, this);
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class f extends C2986p implements Function1<List<? extends k>, Unit> {
        public f(Object obj) {
            super(1, obj, m.class, "finalizeUnprocessedCommands", "finalizeUnprocessedCommands(Ljava/util/List;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends k> list) {
            List<? extends k> p10 = list;
            Intrinsics.checkNotNullParameter(p10, "p0");
            m mVar = (m) this.receiver;
            int i10 = m.f2600v;
            mVar.getClass();
            for (k kVar : p10) {
                if (kVar instanceof k.b) {
                    mVar.a(((k.b) kVar).f2589a);
                } else if (kVar instanceof k.g) {
                    C3279g.e(mVar.f2606f, null, CoroutineStart.UNDISPATCHED, new n(kVar, null), 1);
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class g extends C2986p implements Function2<List<k>, p045cd.b<? super Unit>, Object> {
        public g(Object obj) {
            super(2, obj, m.class, "process", "process(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX WARN: Code duplicated, block: B:4:0x0016  */
        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(List<k> list, p045cd.b<? super Unit> bVar) {
            int size;
            List<k> list2 = list;
            p045cd.b<? super Unit> bVar2 = bVar;
            m mVar = (m) this.receiver;
            int i10 = m.f2600v;
            mVar.getClass();
            int i11 = 0;
            if (list2.size() == 1) {
                size = 0;
            } else {
                List<k> list3 = list2;
                size = list3.size() - 1;
                if (size >= 0) {
                    int i12 = -1;
                    while (true) {
                        int i13 = size - 1;
                        k kVar = list2.get(size);
                        if (!Intrinsics.a(kVar, k.a.f2588a) && !Intrinsics.a(kVar, k.c.f2590a) && !Intrinsics.a(kVar, k.i.f2598a) && !Intrinsics.a(kVar, k.h.f2597a)) {
                            if ((kVar instanceof k.g) && i12 < 0) {
                                i12 = size;
                            }
                            if (i13 < 0) {
                                size = i12;
                            } else {
                                size = i13;
                            }
                        }
                    }
                } else {
                    size = -1;
                }
                if (size < 0) {
                    int size2 = list3.size();
                    int i14 = -1;
                    int i15 = -1;
                    for (int i16 = 0; i16 < size2; i16++) {
                        k kVar2 = list2.get(i16);
                        if (!(kVar2 instanceof k.e)) {
                            if (!(kVar2 instanceof k.d)) {
                                if (!(kVar2 instanceof k.f)) {
                                    break;
                                }
                            } else {
                                i15 = i16;
                            }
                        } else {
                            i14 = i16;
                        }
                    }
                    if (i14 >= 0) {
                        size = i14;
                    } else if (i15 >= 0) {
                        size = i15;
                    } else {
                        if (mVar.f2616p != null && mVar.f2615o.b()) {
                            int size3 = list3.size();
                            i14 = 0;
                            while (true) {
                                if (i14 < size3) {
                                    k kVar3 = list2.get(i14);
                                    if ((kVar3 instanceof k.b) || (kVar3 instanceof k.j)) {
                                        size = i14;
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                        }
                        int size4 = list3.size();
                        size = -1;
                        int i17 = 0;
                        while (i17 < size4 && (list2.get(i17) instanceof k.f)) {
                            int i18 = i17;
                            i17++;
                            size = i18;
                        }
                        if (size < 0) {
                            size = 0;
                        }
                    }
                }
            }
            k kVar4 = list2.get(size);
            if (Intrinsics.a(kVar4, k.c.f2590a)) {
                list2.remove(size);
            } else {
                if (Intrinsics.a(kVar4, k.h.f2597a)) {
                    Object objK = mVar.k(list2, bVar2);
                    return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f31176a;
                }
                if (Intrinsics.a(kVar4, k.a.f2588a)) {
                    q qVar = mVar.f2621u;
                    if (qVar != null) {
                        qVar.a();
                    }
                    mVar.f2616p = null;
                    list2.remove(size);
                    while (i11 < size) {
                        k kVar5 = list2.get(i11);
                        if (!Intrinsics.a(kVar5, k.i.f2598a) && !Intrinsics.a(kVar5, k.a.f2588a) && !(kVar5 instanceof k.f) && !(kVar5 instanceof k.j)) {
                            if (kVar5 instanceof k.b) {
                                mVar.a(((k.b) kVar5).f2589a);
                            } else {
                                i11++;
                            }
                        }
                        list2.remove(i11);
                        size--;
                    }
                } else if (Intrinsics.a(kVar4, k.i.f2598a)) {
                    q qVar2 = mVar.f2621u;
                    if (qVar2 != null) {
                        qVar2.f2651a.stopRepeating();
                    }
                    mVar.f2616p = null;
                    list2.remove(size);
                    while (i11 < size) {
                        k kVar6 = list2.get(i11);
                        if (Intrinsics.a(kVar6, k.i.f2598a) || (kVar6 instanceof k.f)) {
                            list2.remove(i11);
                            size--;
                        } else {
                            i11++;
                        }
                    }
                } else {
                    if (kVar4 instanceof k.g) {
                        Object objJ = mVar.j(list2, size, (k.g) kVar4, bVar2);
                        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f31176a;
                    }
                    if (kVar4 instanceof k.b) {
                        mVar.c(list2, size, (k.b) kVar4, true);
                    } else if (kVar4 instanceof k.j) {
                        mVar.l(list2, size, (k.j) kVar4);
                    } else if (kVar4 instanceof k.e) {
                        k.e eVar = (k.e) kVar4;
                        mVar.f2617q = eVar.f2592a;
                        Map<?, ? extends Object> map = eVar.f2593b;
                        mVar.f2618r = map;
                        boolean zIsEmpty = map.isEmpty();
                        Map<?, ? extends Object> mapC = mVar.f2603c;
                        if (!zIsEmpty) {
                            p013ad.d builder = new p013ad.d();
                            androidx.camera.camera2.pipe.u.a(builder, map);
                            androidx.camera.camera2.pipe.u.a(builder, mapC);
                            Intrinsics.checkNotNullParameter(builder, "builder");
                            mapC = builder.c();
                        }
                        mVar.f2619s = mapC;
                        list2.remove(size);
                        while (i11 < size) {
                            if (list2.get(i11) instanceof k.e) {
                                list2.remove(i11);
                                size--;
                            } else {
                                i11++;
                            }
                        }
                        mVar.m();
                    } else if (kVar4 instanceof k.d) {
                        mVar.f2620t = CollectionsKt.C(CollectionsKt.V(mVar.f2604d, ((k.d) kVar4).f2591a));
                        list2.remove(size);
                        while (i11 < size) {
                            if (list2.get(i11) instanceof k.d) {
                                list2.remove(i11);
                                size--;
                            } else {
                                i11++;
                            }
                        }
                        mVar.m();
                    } else {
                        if (!(kVar4 instanceof k.f)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        mVar.e(size, list2, true);
                    }
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: GraphLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.graph.GraphLoop$requestProcessor$2$1", f = "GraphLoop.kt", l = {83}, m = "invokeSuspend", v = 1)
    public static final class h extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f2642b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(q qVar, p045cd.b<? super h> bVar) {
            super(2, bVar);
            this.f2642b = qVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new h(this.f2642b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2641a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f2641a = 1;
                if (this.f2642b.c(this) == coroutineSingletons) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public m(@NotNull androidx.camera.camera2.pipe.e cameraGraphId, @NotNull Map<?, ? extends Object> defaultParameters, @NotNull Map<?, ? extends Object> requiredParameters, @NotNull List<? extends androidx.camera.camera2.pipe.t.a> requiredListeners, @NotNull List<? extends b> listeners, @NotNull G shutdownScope, @NotNull C dispatcher) throws Throwable {
        Intrinsics.checkNotNullParameter(cameraGraphId, "cameraGraphId");
        Intrinsics.checkNotNullParameter(defaultParameters, "defaultParameters");
        Intrinsics.checkNotNullParameter(requiredParameters, "requiredParameters");
        Intrinsics.checkNotNullParameter(requiredListeners, "requiredListeners");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(shutdownScope, "shutdownScope");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.f2601a = cameraGraphId;
        this.f2602b = defaultParameters;
        this.f2603c = requiredParameters;
        this.f2604d = requiredListeners;
        this.f2605e = listeners;
        this.f2606f = shutdownScope;
        F f10 = new F("CXCP-GraphLoop");
        dispatcher.getClass();
        C3391d scope = H.a(CoroutineContext.Element.a.c(f10, dispatcher));
        this.f2607g = scope;
        G.p.a aVar = G.p.f2356f;
        G.p<k> pVar = new G.p<>(0, new f(this), new g(this), 1, null);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (!pVar.f2359c.a()) {
            throw new IllegalStateException("ProcessingQueue cannot be re-started!");
        }
        if (C3279g.e(scope, null, null, new G.o(pVar, null), 3).isCancelled()) {
            pVar.b(null);
        }
        this.f2608h = pVar;
        this.f2609i = new Object();
        this.f2613m = I.f();
        I.f();
        EmptyList emptyList = EmptyList.f31207a;
        this.f2615o = p300se.b.a(true);
        this.f2617q = I.f();
        this.f2618r = I.f();
        this.f2619s = requiredParameters;
        this.f2620t = requiredListeners;
    }

    public final void a(List<androidx.camera.camera2.pipe.t> list) {
        List<androidx.camera.camera2.pipe.t> list2 = list;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.camera.camera2.pipe.t tVar = list.get(i10);
            int size2 = this.f2620t.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f2620t.get(i11).M(tVar);
            }
        }
        int size3 = list2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            androidx.camera.camera2.pipe.t tVar2 = list.get(i12);
            int size4 = tVar2.f13405d.size();
            for (int i13 = 0; i13 < size4; i13++) {
                tVar2.f13405d.get(i13).M(tVar2);
            }
        }
    }

    public final boolean b(Map map, boolean z10, List list) throws Exception {
        Map<?, ? extends Object> mapC;
        q qVar = this.f2621u;
        if (qVar == null) {
            return false;
        }
        Map<?, ? extends Object> map2 = this.f2617q;
        if (map.isEmpty()) {
            mapC = this.f2619s;
        } else {
            p013ad.d builder = new p013ad.d();
            androidx.camera.camera2.pipe.u.a(builder, this.f2618r);
            androidx.camera.camera2.pipe.u.a(builder, map);
            androidx.camera.camera2.pipe.u.a(builder, this.f2603c);
            Unit unit = Unit.f31176a;
            Intrinsics.checkNotNullParameter(builder, "builder");
            mapC = builder.c();
        }
        boolean zD = qVar.d(z10, list, this.f2602b, map2, mapC, this.f2620t);
        if (!zD) {
            if (z10) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to repeat with " + CollectionsKt.Z(list));
                }
            } else if (map.isEmpty()) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to submit capture with " + list);
                }
            } else {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to trigger with " + CollectionsKt.Z(list) + " and " + map);
                }
            }
        }
        return zD;
    }

    public final void c(List<k> list, int i10, k.b bVar, boolean z10) {
        if (this.f2615o.b()) {
            if (b(I.f(), false, bVar.f2589a)) {
                list.remove(i10);
                return;
            }
        }
        if (!z10 || i10 <= 0) {
            return;
        }
        int i11 = i10 - 1;
        if (!(list.get(i11) instanceof k.f)) {
            throw new IllegalStateException("Check failed.");
        }
        e(i11, list, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f2609i) {
            try {
                if (this.f2610j) {
                    return;
                }
                this.f2610j = true;
                q qVar = this.f2611k;
                if (qVar != null) {
                    C3279g.e(this.f2606f, null, null, new c(qVar, null), 3);
                }
                this.f2611k = null;
                this.f2608h.c(k.h.f2597a);
                int size = this.f2605e.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f2605e.get(i10).c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i10, List list, boolean z10) {
        int i11;
        int i12 = i10;
        while (true) {
            int i13 = 0;
            if (-1 >= i12) {
                if (!z10 || (i11 = i10 + 1) >= list.size()) {
                    return;
                }
                k kVar = (k) list.get(i11);
                if (kVar instanceof k.b) {
                    c(list, i11, (k.b) kVar, false);
                    return;
                } else {
                    if (kVar instanceof k.j) {
                        l(list, i11, (k.j) kVar);
                        return;
                    }
                    return;
                }
            }
            k kVar2 = (k) list.get(i12);
            if (kVar2 instanceof k.f) {
                k.f fVar = (k.f) kVar2;
                if (b(I.f(), true, C2979o.c(fVar.f2594a))) {
                    this.f2616p = fVar.f2594a;
                    list.remove(i12);
                    while (i13 < i12) {
                        if (((k) list.get(i13)) instanceof k.f) {
                            list.remove(i13);
                            i12--;
                        } else {
                            i13++;
                        }
                    }
                    return;
                }
            }
            i12--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00f2 -> B:36:0x00f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f7 -> B:37:0x00f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0104 -> B:41:0x0105). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:32:0x00d5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(java.util.List<H.k> r18, int r19, H.k.g r20, p045cd.b<? super p174kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H.m.j(java.util.List, int, H.k$g, cd.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0 A[PHI: r4 r8 r11
      0x00f0: PHI (r4v5 int) = (r4v3 int), (r4v8 int) binds: [B:32:0x00ad, B:47:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r8v10 java.util.List<H.k>) = (r8v9 java.util.List<H.k>), (r8v11 java.util.List<H.k>) binds: [B:32:0x00ad, B:47:0x00ee] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r11v8 int) = (r11v5 int), (r11v9 int) binds: [B:32:0x00ad, B:47:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00ad -> B:48:0x00f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00d8 -> B:47:0x00ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00eb -> B:47:0x00ee). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.util.List<H.k> r11, p045cd.b<? super p174kotlin.Unit> r12) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H.m.k(java.util.List, cd.b):java.lang.Object");
    }

    public final void l(List<k> list, int i10, k.j jVar) {
        androidx.camera.camera2.pipe.t tVar = this.f2616p;
        if (tVar == null && i10 == 0) {
            list.remove(i10);
            return;
        }
        if (this.f2615o.b() && tVar != null) {
            if (b(jVar.f2599a, false, C2979o.c(tVar))) {
                list.remove(i10);
                return;
            }
        }
        if (i10 > 0) {
            int i11 = i10 - 1;
            if (!(list.get(i11) instanceof k.f)) {
                throw new IllegalStateException("Check failed.");
            }
            e(i11, list, false);
        }
    }

    public final boolean m() {
        Boolean boolValueOf;
        q qVar = this.f2621u;
        if (qVar == null) {
            return false;
        }
        androidx.camera.camera2.pipe.t tVar = this.f2616p;
        if (tVar != null) {
            boolValueOf = Boolean.valueOf(qVar.d(true, C2979o.c(tVar), this.f2602b, this.f2617q, this.f2619s, this.f2620t));
        } else {
            boolValueOf = null;
        }
        return Intrinsics.a(boolValueOf, Boolean.TRUE);
    }

    public final void n(boolean z10) {
        p300se.a aVar = this.f2615o;
        aVar._value = z10 ? 1 : 0;
        p300se.f fVar = aVar.f35963a;
        if (fVar != se.f.a.f35974a) {
            fVar.getClass();
            p300se.f.a("set(" + z10 + ')');
        }
        if (z10) {
            this.f2608h.c(k.c.f2590a);
        }
    }

    public final void o(@Nullable q qVar) {
        synchronized (this.f2609i) {
            q qVar2 = this.f2611k;
            this.f2611k = qVar;
            if (this.f2610j) {
                this.f2611k = null;
                if (qVar != null) {
                    C3279g.e(this.f2606f, null, null, new h(qVar, null), 3);
                }
                return;
            }
            if (qVar2 != qVar) {
                this.f2608h.c(new k.g(qVar2, qVar));
            }
            Unit unit = Unit.f31176a;
            if (qVar == null) {
                int size = this.f2605e.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f2605e.get(i10).a();
                }
            }
        }
    }

    @NotNull
    public final String toString() {
        return "GraphLoop(" + this.f2601a + ')';
    }
}
