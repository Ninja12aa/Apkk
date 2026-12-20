package p379xe;

import io.flutter.Build;
import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.q;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p203md.n;
import p316te.C3279g;
import p316te.G;
import p316te.H;
import p316te.InterfaceC3301r0;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003Bw\u0012B\u0010\u0004\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0002\b\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u001c\u0010\u001b\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0094@¢\u0006\u0002\u0010\u001dRL\u0010\u0004\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0002\b\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlowTransformLatest;", "T", "R", "Lkotlinx/coroutines/flow/internal/ChannelFlowOperator;", "transform", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/ParameterName;", Constants.NAME, "value", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "flow", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "Lkotlin/jvm/functions/Function3;", "create", "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "flowCollect", "collector", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l<T, R> extends j<T, R> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final n<InterfaceC3326f<? super R>, T, b<? super Unit>, Object> f37552e;

    /* JADX INFO: compiled from: Merge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {Build.API_LEVELS.API_23}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<G, b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<T, R> f37555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3326f<R> f37556d;

        /* JADX INFO: renamed from: xe.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Merge.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class C0495a<T> implements InterfaceC3326f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ I<InterfaceC3301r0> f37557a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ G f37558b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ l<T, R> f37559c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ InterfaceC3326f<R> f37560d;

            /* JADX INFO: renamed from: xe.l$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Merge.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
            @e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {30}, m = "invokeSuspend", v = 1)
            public static final class C0496a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f37561a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l<T, R> f37562b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ InterfaceC3326f<R> f37563c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ T f37564d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0496a(l<T, R> lVar, InterfaceC3326f<? super R> interfaceC3326f, T t10, p045cd.b<? super C0496a> bVar) {
                    super(2, bVar);
                    this.f37562b = lVar;
                    this.f37563c = interfaceC3326f;
                    this.f37564d = t10;
                }

                @Override // p077ed.a
                public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                    return new C0496a(this.f37562b, this.f37563c, this.f37564d, bVar);
                }

                @Override // p174kotlin.jvm.functions.Function2
                public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
                    return ((C0496a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to xe.l$a$a$a for r3v1 'this'  java.lang.Object
                    	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                    	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                    	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                    	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                    	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                    */
                @Override // p077ed.a
                public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    /*
                        r3 = this;
                        kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                        int r1 = r3.f37561a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        kotlin.q.b(r4)
                        goto L29
                    Ld:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r0)
                        throw r4
                    L15:
                        kotlin.q.b(r4)
                        xe.l<T, R> r4 = r3.f37562b
                        md.n<we.f<? super R>, T, cd.b<? super kotlin.Unit>, java.lang.Object> r4 = r4.f37552e
                        r3.f37561a = r2
                        we.f<R> r1 = r3.f37563c
                        T r2 = r3.f37564d
                        java.lang.Object r4 = r4.a(r1, r2, r3)
                        if (r4 != r0) goto L29
                        return r0
                    L29:
                        kotlin.Unit r4 = p174kotlin.Unit.f31176a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: xe.l.a.C0495a.C0496a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: xe.l$a$a$b */
            /* JADX INFO: compiled from: Merge.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @e(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", l = {26}, m = "emit", v = 1)
            public static final class b extends c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public Object f37565a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public InterfaceC3301r0 f37566b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public /* synthetic */ Object f37567c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C0495a<T> f37568d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public int f37569e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C0495a<? super T> c0495a, p045cd.b<? super b> bVar) {
                    super(bVar);
                    this.f37568d = c0495a;
                }

                @Override // p077ed.a
                public final Object invokeSuspend(Object obj) {
                    this.f37567c = obj;
                    this.f37569e |= Integer.MIN_VALUE;
                    return this.f37568d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0495a(I<InterfaceC3301r0> i10, G g10, l<T, R> lVar, InterfaceC3326f<? super R> interfaceC3326f) {
                this.f37557a = i10;
                this.f37558b = g10;
                this.f37559c = lVar;
                this.f37560d = interfaceC3326f;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p363we.InterfaceC3326f
            public final Object emit(T t10, p045cd.b<? super Unit> bVar) {
                b bVar2;
                if (bVar instanceof b) {
                    bVar2 = (b) bVar;
                    int i10 = bVar2.f37569e;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar2.f37569e = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar2 = new b(this, bVar);
                    }
                } else {
                    bVar2 = new b(this, bVar);
                }
                Object obj = bVar2.f37567c;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = bVar2.f37569e;
                I<InterfaceC3301r0> i12 = this.f37557a;
                if (i11 == 0) {
                    q.b(obj);
                    InterfaceC3301r0 interfaceC3301r0 = i12.f31220a;
                    if (interfaceC3301r0 != null) {
                        interfaceC3301r0.b(new m());
                        bVar2.f37565a = t10;
                        bVar2.f37566b = interfaceC3301r0;
                        bVar2.f37569e = 1;
                        if (interfaceC3301r0.n(bVar2) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t10 = (T) bVar2.f37565a;
                    q.b(obj);
                }
                i12.f31220a = (T) C3279g.e(this.f37558b, null, CoroutineStart.UNDISPATCHED, new C0496a(this.f37559c, this.f37560d, t10, null), 1);
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(l<T, R> lVar, InterfaceC3326f<? super R> interfaceC3326f, b<? super a> bVar) {
            super(2, bVar);
            this.f37555c = lVar;
            this.f37556d = interfaceC3326f;
        }

        @Override // p077ed.a
        public final b<Unit> create(Object obj, b<?> bVar) {
            a aVar = new a(this.f37555c, this.f37556d, bVar);
            aVar.f37554b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type cd.b to xe.l$a for r7v1 'this'  cd.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p077ed.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.f37554b
                te.G r0 = (p316te.G) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r7.f37553a
                r3 = 1
                if (r2 == 0) goto L19
                if (r2 != r3) goto L11
                kotlin.q.b(r8)
                goto L38
            L11:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L19:
                kotlin.q.b(r8)
                kotlin.jvm.internal.I r8 = new kotlin.jvm.internal.I
                r8.<init>()
                xe.l<T, R> r2 = r7.f37555c
                we.e<S> r4 = r2.f37551d
                xe.l$a$a r5 = new xe.l$a$a
                we.f<R> r6 = r7.f37556d
                r5.<init>(r8, r0, r2, r6)
                r8 = 0
                r7.f37554b = r8
                r7.f37553a = r3
                java.lang.Object r8 = r4.collect(r5, r7)
                if (r8 != r1) goto L38
                return r1
            L38:
                kotlin.Unit r8 = p174kotlin.Unit.f31176a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: xe.l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(@NotNull n<? super InterfaceC3326f<? super R>, ? super T, ? super b<? super Unit>, ? extends Object> nVar, @NotNull InterfaceC3325e<? extends T> interfaceC3325e, @NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC3325e, coroutineContext, i10, bufferOverflow);
        this.f37552e = nVar;
    }

    public /* synthetic */ l(n nVar, InterfaceC3325e interfaceC3325e, CoroutineContext coroutineContext, int i10, BufferOverflow bufferOverflow, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, interfaceC3325e, (i11 & 4) != 0 ? EmptyCoroutineContext.f31215a : coroutineContext, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // p379xe.g
    @NotNull
    public final g<R> d(@NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        return new l(this.f37552e, this.f37551d, coroutineContext, i10, bufferOverflow);
    }

    @Override // p379xe.j
    @Nullable
    public final Object h(@NotNull InterfaceC3326f<? super R> interfaceC3326f, @NotNull b<? super Unit> bVar) throws Throwable {
        Object objC = H.c(new a(this, interfaceC3326f, null), bVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f31176a;
    }
}
