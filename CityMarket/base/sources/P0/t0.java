package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: SingleProcessCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LP0/t0;", "LP0/V;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class t0 implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ce.d f5840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C0981b f5841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p363we.I f5842c;

    /* JADX INFO: compiled from: SingleProcessCoordinator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lwe/f;", "", "<anonymous>", "(Lwe/f;)V"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function2<InterfaceC3326f<? super Unit>, p045cd.b<? super Unit>, Object> {
        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC3326f<? super Unit> interfaceC3326f, p045cd.b<? super Unit> bVar) {
            return new a(bVar).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            return Unit.f31176a;
        }
    }

    public t0(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.f5840a = Ce.e.a();
        this.f5841b = new C0981b(0);
        this.f5842c = new p363we.I(new a(null));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // P0.V
    @Nullable
    public final Object a(@NotNull Function2 function2, @NotNull p077ed.c cVar) throws Throwable {
        s0 s0Var;
        Ce.d dVar;
        Throwable th;
        boolean z10;
        if (cVar instanceof s0) {
            s0Var = (s0) cVar;
            int i10 = s0Var.f5833e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s0Var.f5833e = i10 - Integer.MIN_VALUE;
            } else {
                s0Var = new s0(this, cVar);
            }
        } else {
            s0Var = new s0(this, cVar);
        }
        Object obj = s0Var.f5831c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = s0Var.f5833e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = s0Var.f5830b;
            dVar = s0Var.f5829a;
            try {
                kotlin.q.b(obj);
                if (z10) {
                    dVar.b(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z10) {
                    dVar.b(null);
                }
                throw th;
            }
        }
        kotlin.q.b(obj);
        Ce.d dVar2 = this.f5840a;
        boolean zF = dVar2.f(null);
        try {
            Boolean boolValueOf = Boolean.valueOf(zF);
            s0Var.f5829a = dVar2;
            s0Var.f5830b = zF;
            s0Var.f5833e = 1;
            Object objInvoke = function2.invoke(boolValueOf, s0Var);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            dVar = dVar2;
            obj = objInvoke;
            z10 = zF;
            if (z10) {
                dVar.b(null);
            }
            return obj;
        } catch (Throwable th3) {
            dVar = dVar2;
            th = th3;
            z10 = zF;
            if (z10) {
                dVar.b(null);
            }
            throw th;
        }
    }

    @Override // P0.V
    @Nullable
    public final Object b(@NotNull G g10) {
        return new Integer(this.f5841b.f5678a.incrementAndGet());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // P0.V
    @Nullable
    public final Object c(@NotNull Function1 function1, @NotNull p077ed.c cVar) throws Throwable {
        r0 r0Var;
        Ce.d dVar;
        Throwable th;
        Ce.a aVar;
        if (cVar instanceof r0) {
            r0Var = (r0) cVar;
            int i10 = r0Var.f5826e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                r0Var.f5826e = i10 - Integer.MIN_VALUE;
            } else {
                r0Var = new r0(this, cVar);
            }
        } else {
            r0Var = new r0(this, cVar);
        }
        Object obj = r0Var.f5824c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = r0Var.f5826e;
        try {
            if (i11 == 0) {
                kotlin.q.b(obj);
                dVar = this.f5840a;
                r0Var.f5822a = function1;
                r0Var.f5823b = dVar;
                r0Var.f5826e = 1;
                if (dVar.a(r0Var, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (Ce.a) r0Var.f5822a;
                    try {
                        kotlin.q.b(obj);
                        aVar.b(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar.b(null);
                        throw th;
                    }
                }
                Ce.d dVar2 = r0Var.f5823b;
                Function1 function2 = (Function1) r0Var.f5822a;
                kotlin.q.b(obj);
                dVar = dVar2;
                function1 = function2;
            }
            r0Var.f5822a = dVar;
            r0Var.f5823b = null;
            r0Var.f5826e = 2;
            Object objInvoke = function1.invoke(r0Var);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            Ce.d dVar3 = dVar;
            obj = objInvoke;
            aVar = dVar3;
            aVar.b(null);
            return obj;
        } catch (Throwable th3) {
            Ce.d dVar4 = dVar;
            th = th3;
            aVar = dVar4;
            aVar.b(null);
            throw th;
        }
    }

    @Override // P0.V
    @NotNull
    public final InterfaceC3325e<Unit> d() {
        return this.f5842c;
    }

    @Override // P0.V
    @Nullable
    public final Object e(@NotNull p077ed.c cVar) {
        return new Integer(this.f5841b.f5678a.get());
    }
}
