package p379xe;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p363we.InterfaceC3326f;
import p395ye.E;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/flow/internal/UndispatchedContextCollector;", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "downstream", "emitContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;)V", "countOrElement", "", "emitRef", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x<T> implements InterfaceC3326f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f37586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f37587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f37588c;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "T", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {208}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<T, b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3326f<T> f37591c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3326f<? super T> interfaceC3326f, b<? super a> bVar) {
            super(2, bVar);
            this.f37591c = interfaceC3326f;
        }

        @Override // p077ed.a
        public final b<Unit> create(Object obj, b<?> bVar) {
            a aVar = new a(this.f37591c, bVar);
            aVar.f37590b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, b<? super Unit> bVar) {
            return ((a) create(obj, bVar)).invokeSuspend(Unit.f31176a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type cd.b to xe.x$a for r4v1 'this'  cd.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p077ed.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = r4.f37590b
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r4.f37589a
                r3 = 1
                if (r2 == 0) goto L17
                if (r2 != r3) goto Lf
                kotlin.q.b(r5)
                goto L28
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.q.b(r5)
                r5 = 0
                r4.f37590b = r5
                r4.f37589a = r3
                we.f<T> r5 = r4.f37591c
                java.lang.Object r5 = r5.emit(r0, r4)
                if (r5 != r1) goto L28
                return r1
            L28:
                kotlin.Unit r5 = p174kotlin.Unit.f31176a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: xe.x.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public x(@NotNull InterfaceC3326f<? super T> interfaceC3326f, @NotNull CoroutineContext coroutineContext) {
        this.f37586a = coroutineContext;
        this.f37587b = E.b(coroutineContext);
        this.f37588c = new a(interfaceC3326f, null);
    }

    @Override // p363we.InterfaceC3326f
    @Nullable
    public final Object emit(T t10, @NotNull b<? super Unit> bVar) throws Throwable {
        Object objA = h.a(this.f37586a, t10, this.f37587b, this.f37588c, bVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f31176a;
    }
}
