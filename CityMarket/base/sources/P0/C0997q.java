package P0;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "LP0/f;", "<anonymous>", "()LP0/f;"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
public final class C0997q extends p077ed.i implements Function1<p045cd.b<? super C0986f<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f5802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f5805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object>.b f5809i;

    /* JADX INFO: renamed from: P0.q$a */
    /* JADX INFO: compiled from: DataStoreImpl.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"P0/q$a", "LP0/U;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements U<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ce.a f5810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.F f5811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.I<Object> f5812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C0994n<Object> f5813d;

        public a(Ce.a aVar, p174kotlin.jvm.internal.F f10, p174kotlin.jvm.internal.I<Object> i10, C0994n<Object> c0994n) {
            this.f5810a = aVar;
            this.f5811b = f10;
            this.f5812c = i10;
            this.f5813d = c0994n;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00b4 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:36:0x00ac, B:38:0x00b4), top: B:54:0x0050 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // P0.U
        @Nullable
        public final Object a(@NotNull C0990j c0990j, @NotNull p077ed.c cVar) throws Throwable {
            C0996p c0996p;
            Ce.a aVar;
            C0994n<Object> c0994n;
            p174kotlin.jvm.internal.F f10;
            p174kotlin.jvm.internal.I<Object> i10;
            Function2 function2;
            Ce.a aVar2;
            Ce.a aVar3;
            C0994n<Object> c0994n2;
            T t10;
            p174kotlin.jvm.internal.I<Object> i11;
            if (cVar instanceof C0996p) {
                c0996p = (C0996p) cVar;
                int i12 = c0996p.f5793h;
                if ((i12 & Integer.MIN_VALUE) != 0) {
                    c0996p.f5793h = i12 - Integer.MIN_VALUE;
                } else {
                    c0996p = new C0996p(this, cVar);
                }
            } else {
                c0996p = new C0996p(this, cVar);
            }
            Object obj = c0996p.f5791f;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i13 = c0996p.f5793h;
            try {
                if (i13 == 0) {
                    kotlin.q.b(obj);
                    c0996p.f5786a = c0990j;
                    aVar = this.f5810a;
                    c0996p.f5787b = aVar;
                    p174kotlin.jvm.internal.F f11 = this.f5811b;
                    c0996p.f5788c = f11;
                    p174kotlin.jvm.internal.I<Object> i14 = this.f5812c;
                    c0996p.f5789d = i14;
                    c0994n = this.f5813d;
                    c0996p.f5790e = c0994n;
                    c0996p.f5793h = 1;
                    if (aVar.a(c0996p, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    f10 = f11;
                    i10 = i14;
                    function2 = c0990j;
                } else {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj2 = c0996p.f5788c;
                            i11 = (p174kotlin.jvm.internal.I) c0996p.f5787b;
                            aVar2 = (Ce.a) c0996p.f5786a;
                            try {
                                kotlin.q.b(obj);
                                t10 = obj2;
                                i11.f31220a = t10;
                                i10 = i11;
                                Object obj3 = i10.f31220a;
                                aVar2.b(null);
                                return obj3;
                            } catch (Throwable th) {
                                th = th;
                                aVar2.b(null);
                                throw th;
                            }
                        }
                        c0994n2 = (C0994n) c0996p.f5788c;
                        i10 = (p174kotlin.jvm.internal.I) c0996p.f5787b;
                        aVar3 = (Ce.a) c0996p.f5786a;
                        try {
                            kotlin.q.b(obj);
                            if (Intrinsics.a(obj, i10.f31220a)) {
                                aVar2 = aVar3;
                            } else {
                                c0996p.f5786a = aVar3;
                                c0996p.f5787b = i10;
                                c0996p.f5788c = obj;
                                c0996p.f5793h = 3;
                                if (c0994n2.j(obj, false, c0996p) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                t10 = obj;
                                i11 = i10;
                                aVar2 = aVar3;
                                i11.f31220a = t10;
                                i10 = i11;
                            }
                            Object obj4 = i10.f31220a;
                            aVar2.b(null);
                            return obj4;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar2 = aVar3;
                            aVar2.b(null);
                            throw th;
                        }
                    }
                    C0994n<Object> c0994n3 = c0996p.f5790e;
                    i10 = c0996p.f5789d;
                    f10 = (p174kotlin.jvm.internal.F) c0996p.f5788c;
                    Ce.a aVar4 = (Ce.a) c0996p.f5787b;
                    Function2 function3 = (Function2) c0996p.f5786a;
                    kotlin.q.b(obj);
                    aVar = aVar4;
                    c0994n = c0994n3;
                    function2 = function3;
                }
                if (f10.f31217a) {
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
                Object obj5 = i10.f31220a;
                c0996p.f5786a = aVar;
                c0996p.f5787b = i10;
                c0996p.f5788c = c0994n;
                c0996p.f5789d = null;
                c0996p.f5790e = null;
                c0996p.f5793h = 2;
                Object objInvoke = function2.invoke(obj5, c0996p);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar3 = aVar;
                obj = objInvoke;
                c0994n2 = c0994n;
                if (Intrinsics.a(obj, i10.f31220a)) {
                    c0996p.f5786a = aVar3;
                    c0996p.f5787b = i10;
                    c0996p.f5788c = obj;
                    c0996p.f5793h = 3;
                    if (c0994n2.j(obj, false, c0996p) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    t10 = obj;
                    i11 = i10;
                    aVar2 = aVar3;
                    i11.f31220a = t10;
                    i10 = i11;
                } else {
                    aVar2 = aVar3;
                }
                Object obj6 = i10.f31220a;
                aVar2.b(null);
                return obj6;
            } catch (Throwable th3) {
                th = th3;
                aVar2 = aVar;
                aVar2.b(null);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0997q(C0994n<Object> c0994n, C0994n<Object>.b bVar, p045cd.b<? super C0997q> bVar2) {
        super(1, bVar2);
        this.f5808h = c0994n;
        this.f5809i = bVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new C0997q(this.f5808h, this.f5809i, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super C0986f<Object>> bVar) {
        return ((C0997q) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:39:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x009f->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws C0984d {
        Ce.a aVarA;
        p174kotlin.jvm.internal.F f10;
        p174kotlin.jvm.internal.I i10;
        p174kotlin.jvm.internal.I i11;
        Ce.a aVar;
        Iterator it;
        Ce.a aVar2;
        p174kotlin.jvm.internal.F f11;
        p174kotlin.jvm.internal.I i12;
        a aVar3;
        p174kotlin.jvm.internal.I i13;
        p174kotlin.jvm.internal.F f12;
        Function2 function2;
        Object obj2;
        int iHashCode;
        Object objE;
        int i14;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = this.f5807g;
        C0994n<Object>.b bVar = this.f5809i;
        C0994n<Object> c0994n = this.f5808h;
        if (i15 != 0) {
            if (i15 == 1) {
                i10 = (p174kotlin.jvm.internal.I) this.f5804d;
                i11 = (p174kotlin.jvm.internal.I) this.f5803c;
                f10 = (p174kotlin.jvm.internal.F) this.f5802b;
                aVarA = (Ce.a) this.f5801a;
                kotlin.q.b(obj);
            } else if (i15 == 2) {
                it = this.f5805e;
                aVar3 = (a) this.f5804d;
                i12 = (p174kotlin.jvm.internal.I) this.f5803c;
                f11 = (p174kotlin.jvm.internal.F) this.f5802b;
                aVar2 = (Ce.a) this.f5801a;
                kotlin.q.b(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.f5801a = aVar2;
                    this.f5802b = f11;
                    this.f5803c = i12;
                    this.f5804d = aVar3;
                    this.f5805e = it;
                    this.f5807g = 2;
                    if (function2.invoke(aVar3, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                i11 = i12;
                f10 = f11;
                aVar = aVar2;
                bVar.f5750c = null;
                this.f5801a = f10;
                this.f5802b = i11;
                this.f5803c = aVar;
                this.f5804d = null;
                this.f5805e = null;
                this.f5807g = 3;
                if (aVar.a(this, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i13 = i11;
                f12 = f10;
                f12.f31217a = true;
                Unit unit = Unit.f31176a;
                aVar.b(null);
                obj2 = i13.f31220a;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                int i16 = C0994n.f5737m;
                V vG = c0994n.g();
                this.f5801a = obj2;
                this.f5802b = null;
                this.f5803c = null;
                this.f5806f = iHashCode;
                this.f5807g = 4;
                objE = vG.e(this);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i14 = iHashCode;
                obj = objE;
            } else if (i15 == 3) {
                aVar = (Ce.a) this.f5803c;
                i13 = (p174kotlin.jvm.internal.I) this.f5802b;
                f12 = (p174kotlin.jvm.internal.F) this.f5801a;
                kotlin.q.b(obj);
                try {
                    f12.f31217a = true;
                    Unit unit2 = Unit.f31176a;
                    aVar.b(null);
                    obj2 = i13.f31220a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    int i17 = C0994n.f5737m;
                    V vG2 = c0994n.g();
                    this.f5801a = obj2;
                    this.f5802b = null;
                    this.f5803c = null;
                    this.f5806f = iHashCode;
                    this.f5807g = 4;
                    objE = vG2.e(this);
                    if (objE == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i14 = iHashCode;
                    obj = objE;
                } catch (Throwable th) {
                    aVar.b(null);
                    throw th;
                }
            } else {
                if (i15 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i14 = this.f5806f;
                obj2 = this.f5801a;
                kotlin.q.b(obj);
            }
            return new C0986f(obj2, i14, ((Number) obj).intValue());
        }
        kotlin.q.b(obj);
        aVarA = Ce.e.a();
        f10 = new p174kotlin.jvm.internal.F();
        i10 = new p174kotlin.jvm.internal.I();
        this.f5801a = aVarA;
        this.f5802b = f10;
        this.f5803c = i10;
        this.f5804d = i10;
        this.f5807g = 1;
        obj = C0994n.f(c0994n, true, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        i11 = i10;
        i10.f31220a = ((C0986f) obj).f5694b;
        a aVar4 = new a(aVarA, f10, i11, c0994n);
        List<? extends Function2<? super U<Object>, ? super p045cd.b<? super Unit>, ? extends Object>> list = bVar.f5750c;
        if (list != null) {
            it = list.iterator();
            aVar2 = aVarA;
            f11 = f10;
            i12 = i11;
            aVar3 = aVar4;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.f5801a = aVar2;
                this.f5802b = f11;
                this.f5803c = i12;
                this.f5804d = aVar3;
                this.f5805e = it;
                this.f5807g = 2;
                if (function2.invoke(aVar3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            i11 = i12;
            f10 = f11;
            aVar = aVar2;
        } else {
            aVar = aVarA;
        }
        bVar.f5750c = null;
        this.f5801a = f10;
        this.f5802b = i11;
        this.f5803c = aVar;
        this.f5804d = null;
        this.f5805e = null;
        this.f5807g = 3;
        if (aVar.a(this, null) == coroutineSingletons) {
            return coroutineSingletons;
        }
        i13 = i11;
        f12 = f10;
        f12.f31217a = true;
        Unit unit3 = Unit.f31176a;
        aVar.b(null);
        obj2 = i13.f31220a;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        int i18 = C0994n.f5737m;
        V vG3 = c0994n.g();
        this.f5801a = obj2;
        this.f5802b = null;
        this.f5803c = null;
        this.f5806f = iHashCode;
        this.f5807g = 4;
        objE = vG3.e(this);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        i14 = iHashCode;
        obj = objE;
        return new C0986f(obj2, i14, ((Number) obj).intValue());
    }
}
