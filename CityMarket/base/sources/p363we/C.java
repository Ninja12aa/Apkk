package p363we;

import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import kotlinx.coroutines.flow.SharingCommand;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {210, 214, 215, 221}, m = "invokeSuspend", v = 1)
public final class C extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f36925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e<Object> f36926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E<Object> f36927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36928e;

    /* JADX INFO: compiled from: Share.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<Integer, p045cd.b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f36929a;

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = new a(bVar);
            aVar.f36929a = ((Number) obj).intValue();
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(Integer num, p045cd.b<? super Boolean> bVar) {
            return ((a) create(Integer.valueOf(num.intValue()), bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            int i10 = this.f36929a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            return Boolean.valueOf(i10 > 0);
        }
    }

    /* JADX INFO: compiled from: Share.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlinx/coroutines/flow/SharingCommand;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {223}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements Function2<SharingCommand, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f36931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3325e<Object> f36932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ E<Object> f36933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f36934e;

        /* JADX INFO: compiled from: Share.kt */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f36935a;

            static {
                int[] iArr = new int[SharingCommand.values().length];
                try {
                    iArr[SharingCommand.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SharingCommand.STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f36935a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3325e<Object> interfaceC3325e, E<Object> e10, Object obj, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f36932c = interfaceC3325e;
            this.f36933d = e10;
            this.f36934e = obj;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            b bVar2 = new b(this.f36932c, this.f36933d, this.f36934e, bVar);
            bVar2.f36931b = obj;
            return bVar2;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(SharingCommand sharingCommand, p045cd.b<? super Unit> bVar) {
            return ((b) create(sharingCommand, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            SharingCommand sharingCommand = (SharingCommand) this.f36931b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f36930a;
            if (i10 == 0) {
                q.b(obj);
                int i11 = a.f36935a[sharingCommand.ordinal()];
                E<Object> e10 = this.f36933d;
                if (i11 == 1) {
                    this.f36931b = null;
                    this.f36930a = 1;
                    if (this.f36932c.collect(e10, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i11 != 2) {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    p395ye.C c10 = M.f36969a;
                    Object obj2 = this.f36934e;
                    if (obj2 == c10) {
                        e10.e();
                    } else {
                        e10.f(obj2);
                    }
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
    public C(P p10, InterfaceC3325e<Object> interfaceC3325e, E<Object> e10, Object obj, p045cd.b<? super C> bVar) {
        super(2, bVar);
        this.f36925b = p10;
        this.f36926c = interfaceC3325e;
        this.f36927d = e10;
        this.f36928e = obj;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C(this.f36925b, this.f36926c, this.f36927d, this.f36928e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((C) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type cd.b to we.C for r17v2 'this'  cd.b
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // p077ed.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f36924a
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            we.e<java.lang.Object> r7 = r0.f36926c
            we.E<java.lang.Object> r8 = r0.f36927d
            if (r2 == 0) goto L2a
            if (r2 == r6) goto L25
            if (r2 == r5) goto L21
            if (r2 == r4) goto L25
            if (r2 != r3) goto L19
            goto L25
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L21:
            kotlin.q.b(r18)
            goto L58
        L25:
            kotlin.q.b(r18)
            goto La2
        L2a:
            kotlin.q.b(r18)
            we.P$a r2 = p363we.P.f36976a
            r2.getClass()
            we.Q r2 = we.P.a.f36978b
            we.P r9 = r0.f36925b
            if (r9 != r2) goto L41
            r0.f36924a = r6
            java.lang.Object r2 = r7.collect(r8, r0)
            if (r2 != r1) goto La2
            return r1
        L41:
            we.S r2 = we.P.a.f36979c
            r6 = 0
            if (r9 != r2) goto L61
            xe.w r2 = r8.i()
            we.C$a r3 = new we.C$a
            r3.<init>(r6)
            r0.f36924a = r5
            java.lang.Object r2 = p363we.C3327g.e(r2, r3, r0)
            if (r2 != r1) goto L58
            return r1
        L58:
            r0.f36924a = r4
            java.lang.Object r2 = r7.collect(r8, r0)
            if (r2 != r1) goto La2
            return r1
        L61:
            xe.w r2 = r8.i()
            we.e r2 = r9.a(r2)
            we.e r11 = p363we.C3327g.c(r2)
            we.C$b r2 = new we.C$b
            java.lang.Object r4 = r0.f36928e
            r2.<init>(r7, r8, r4, r6)
            r0.f36924a = r3
            int r3 = p363we.C3341v.f37107a
            we.u r10 = new we.u
            r10.<init>(r2, r6)
            xe.l r2 = new xe.l
            r15 = 28
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r9 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r3 = 0
            we.e r2 = p363we.C3327g.a(r2, r3)
            xe.q r3 = p379xe.q.f37574a
            java.lang.Object r2 = r2.collect(r3, r0)
            if (r2 != r1) goto L98
            goto L9a
        L98:
            kotlin.Unit r2 = p174kotlin.Unit.f31176a
        L9a:
            if (r2 != r1) goto L9d
            goto L9f
        L9d:
            kotlin.Unit r2 = p174kotlin.Unit.f31176a
        L9f:
            if (r2 != r1) goto La2
            return r1
        La2:
            kotlin.Unit r1 = p174kotlin.Unit.f31176a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p363we.C.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
