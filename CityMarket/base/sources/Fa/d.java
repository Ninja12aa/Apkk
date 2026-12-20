package Fa;

import java.util.ArrayList;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;

/* JADX INFO: compiled from: LogBatchProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012(\u0010\u000e\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LFa/d;", "T", "", "Lte/G;", "scope", "", "maxQueueSize", "maxBatchSize", "", "scheduleDelayMillis", "Lkotlin/Function2;", "", "Lcd/b;", "", "onExport", "<init>", "(Lte/G;IIJLkotlin/jvm/functions/Function2;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G f2205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Function2<List<? extends T>, p045cd.b<? super Unit>, Object> f2209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Ce.d f2210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList<T> f2211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Ce.d f2212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p348ve.c f2213i;

    /* JADX INFO: compiled from: LogBatchProcessor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.logger.internal.LogBatchProcessor$1", f = "LogBatchProcessor.kt", l = {44, 46}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f2215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d<T> f2216c;

        /* JADX INFO: renamed from: Fa.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LogBatchProcessor.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
        @p077ed.e(c = "com.onesignal.logger.internal.LogBatchProcessor$1$1", f = "LogBatchProcessor.kt", l = {44}, m = "invokeSuspend")
        public static final class C0029a extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f2217a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d<T> f2218b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0029a(d<T> dVar, p045cd.b<? super C0029a> bVar) {
                super(2, bVar);
                this.f2218b = dVar;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                return new C0029a(this.f2218b, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
                return ((C0029a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f2217a;
                if (i10 == 0) {
                    q.b(obj);
                    p348ve.c cVar = this.f2218b.f2213i;
                    this.f2217a = 1;
                    if (cVar.B(this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d<T> dVar, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f2216c = dVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            a aVar = new a(this.f2216c, bVar);
            aVar.f2215b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0036  */
        /* JADX WARN: Code duplicated, block: B:19:0x0048 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0049  */
        /* JADX WARN: Code duplicated, block: B:23:0x0054 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0052 -> B:8:0x0015). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p077ed.a
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r8.f2214a
                Fa.d<T> r2 = r8.f2216c
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L29
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                java.lang.Object r1 = r8.f2215b
                te.G r1 = (p316te.G) r1
                kotlin.q.b(r9)     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
            L15:
                r9 = r1
                goto L30
            L17:
                r9 = move-exception
                goto L55
            L19:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L21:
                java.lang.Object r1 = r8.f2215b
                te.G r1 = (p316te.G) r1
                kotlin.q.b(r9)
                goto L4a
            L29:
                kotlin.q.b(r9)
                java.lang.Object r9 = r8.f2215b
                te.G r9 = (p316te.G) r9
            L30:
                boolean r1 = p316te.H.d(r9)
                if (r1 == 0) goto L56
                long r5 = r2.f2208d
                Fa.d$a$a r1 = new Fa.d$a$a
                r7 = 0
                r1.<init>(r2, r7)
                r8.f2215b = r9
                r8.f2214a = r4
                java.lang.Object r1 = p316te.V0.c(r5, r1, r8)
                if (r1 != r0) goto L49
                return r0
            L49:
                r1 = r9
            L4a:
                r8.f2215b = r1     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
                r8.f2214a = r3     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
                java.lang.Object r9 = r2.a(r8)     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
                if (r9 != r0) goto L15
                return r0
            L55:
                throw r9
            L56:
                kotlin.Unit r9 = p174kotlin.Unit.f31176a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: Fa.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull G scope, int i10, int i11, long j10, @NotNull Function2<? super List<? extends T>, ? super p045cd.b<? super Unit>, ? extends Object> onExport) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onExport, "onExport");
        this.f2205a = scope;
        this.f2206b = i10;
        this.f2207c = i11;
        this.f2208d = j10;
        this.f2209e = onExport;
        this.f2210f = Ce.e.a();
        this.f2211g = new ArrayList<>();
        this.f2212h = Ce.e.a();
        this.f2213i = p348ve.k.a(-1, null, null, 6);
        C3279g.e(scope, null, null, new a(this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #1 {all -> 0x00bb, blocks: (B:33:0x007e, B:35:0x0086, B:38:0x008b), top: B:58:0x007e, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #3 {all -> 0x00ad, blocks: (B:40:0x0093, B:42:0x009c, B:52:0x00bc, B:53:0x00bf, B:30:0x006d, B:33:0x007e, B:35:0x0086, B:38:0x008b), top: B:61:0x006d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(p077ed.c cVar) throws Throwable {
        e eVar;
        Ce.a aVar;
        d<T> dVar;
        Ce.a aVar2;
        Ce.a aVar3;
        Throwable th;
        List<? extends T> list;
        Function2<List<? extends T>, p045cd.b<? super Unit>, Object> function2;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f2224f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f2224f = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object obj = eVar.f2222d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f2224f;
        try {
            try {
                if (i11 == 0) {
                    q.b(obj);
                    aVar = this.f2212h;
                    eVar.f2219a = this;
                    eVar.f2220b = aVar;
                    eVar.f2224f = 1;
                    if (aVar.a(eVar, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    dVar = this;
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar3 = (Ce.a) eVar.f2219a;
                            try {
                                q.b(obj);
                                Unit unit = Unit.f31176a;
                                aVar3.b(null);
                                return Unit.f31176a;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar3.b(null);
                                throw th;
                            }
                        }
                        aVar2 = eVar.f2221c;
                        Ce.a aVar4 = eVar.f2220b;
                        dVar = (d) eVar.f2219a;
                        try {
                            q.b(obj);
                            aVar = aVar4;
                            if (dVar.f2211g.isEmpty()) {
                                list = EmptyList.f31207a;
                            } else {
                                ArrayList<T> arrayList = dVar.f2211g;
                                List<? extends T> listI0 = CollectionsKt.i0(arrayList);
                                arrayList.clear();
                                list = listI0;
                            }
                            aVar2.b(null);
                            if (!list.isEmpty()) {
                                function2 = dVar.f2209e;
                                eVar.f2219a = aVar;
                                eVar.f2220b = null;
                                eVar.f2221c = null;
                                eVar.f2224f = 3;
                                if (function2.invoke(list, eVar) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                            aVar3 = aVar;
                            Unit unit2 = Unit.f31176a;
                            aVar3.b(null);
                            return Unit.f31176a;
                        } catch (Throwable th3) {
                            th = th3;
                            aVar3 = aVar4;
                            aVar3.b(null);
                            throw th;
                        }
                    }
                    Ce.a aVar5 = eVar.f2220b;
                    dVar = (d) eVar.f2219a;
                    q.b(obj);
                    aVar = aVar5;
                }
                if (dVar.f2211g.isEmpty()) {
                    list = EmptyList.f31207a;
                } else {
                    ArrayList<T> arrayList2 = dVar.f2211g;
                    List<? extends T> listI1 = CollectionsKt.i0(arrayList2);
                    arrayList2.clear();
                    list = listI1;
                }
                aVar2.b(null);
                if (!list.isEmpty()) {
                    function2 = dVar.f2209e;
                    eVar.f2219a = aVar;
                    eVar.f2220b = null;
                    eVar.f2221c = null;
                    eVar.f2224f = 3;
                    if (function2.invoke(list, eVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                aVar3 = aVar;
                Unit unit3 = Unit.f31176a;
                aVar3.b(null);
                return Unit.f31176a;
            } catch (Throwable th4) {
                aVar2.b(null);
                throw th4;
            }
            aVar2 = dVar.f2210f;
            eVar.f2219a = dVar;
            eVar.f2220b = aVar;
            eVar.f2221c = aVar2;
            eVar.f2224f = 2;
            if (aVar2.a(eVar, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } catch (Throwable th5) {
            aVar3 = aVar;
            th = th5;
            aVar3.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(Ga.a aVar, @NotNull p077ed.c cVar) {
        f fVar;
        Ce.d dVar;
        d<T> dVar2;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f2230f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f2230f = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object obj = fVar.f2228d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f2230f;
        if (i11 == 0) {
            q.b(obj);
            dVar = this.f2210f;
            fVar.f2225a = this;
            fVar.f2226b = aVar;
            fVar.f2227c = dVar;
            fVar.f2230f = 1;
            if (dVar.a(fVar, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            dVar2 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ce.d dVar3 = fVar.f2227c;
            Ga.a aVar2 = fVar.f2226b;
            dVar2 = fVar.f2225a;
            q.b(obj);
            dVar = dVar3;
            aVar = aVar2;
        }
        try {
            if (dVar2.f2211g.size() >= dVar2.f2206b) {
                Unit unit = Unit.f31176a;
                dVar.b(null);
                return unit;
            }
            ArrayList<T> arrayList = dVar2.f2211g;
            arrayList.add(aVar);
            boolean z10 = arrayList.size() >= dVar2.f2207c;
            dVar.b(null);
            if (z10) {
                dVar2.f2213i.g(Unit.f31176a);
            }
            return Unit.f31176a;
        } catch (Throwable th) {
            dVar.b(null);
            throw th;
        }
    }
}
