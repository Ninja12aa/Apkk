package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.I;

/* JADX INFO: renamed from: we.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class C3336p<T> implements InterfaceC3326f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3326f<T> f37075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I<Throwable> f37076b;

    /* JADX INFO: renamed from: we.p$a */
    /* JADX INFO: compiled from: Errors.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {154}, m = "emit", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C3336p<T> f37078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37079c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C3336p<? super T> c3336p, b<? super a> bVar) {
            super(bVar);
            this.f37078b = c3336p;
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37077a = obj;
            this.f37079c |= Integer.MIN_VALUE;
            return this.f37078b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3336p(InterfaceC3326f<? super T> interfaceC3326f, I<Throwable> i10) {
        this.f37075a = interfaceC3326f;
        this.f37076b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Throwable] */
    @Override // p363we.InterfaceC3326f
    public final Object emit(T t10, b<? super Unit> bVar) {
        a aVar;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f37079c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f37079c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, bVar);
            }
        } else {
            aVar = new a(this, bVar);
        }
        Object obj = aVar.f37077a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f37079c;
        try {
            if (i11 == 0) {
                q.b(obj);
                InterfaceC3326f<T> interfaceC3326f = this.f37075a;
                aVar.f37079c = 1;
                if (interfaceC3326f.emit(t10, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        } catch (Throwable 
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
            	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            this = this;
            boolean r0 = r6 instanceof p363we.C3336p.a
            if (r0 == 0) goto L13
            r0 = r6
            we.p$a r0 = (p363we.C3336p.a) r0
            int r1 = r0.f37079c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37079c = r1
            goto L18
        L13:
            we.p$a r0 = new we.p$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f37077a
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f37079c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.q.b(r6)     // Catch: java.lang.Throwable -> L27
            goto L3f
        L27:
            r5 = move-exception
            goto L42
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.q.b(r6)
            we.f<T> r6 = r4.f37075a     // Catch: java.lang.Throwable -> L27
            r0.f37079c = r3     // Catch: java.lang.Throwable -> L27
            java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L27
            if (r5 != r1) goto L3f
            return r1
        L3f:
            kotlin.Unit r5 = p174kotlin.Unit.f31176a
            return r5
        L42:
            kotlin.jvm.internal.I<java.lang.Throwable> r6 = r4.f37076b
            r6.f31220a = r5
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p363we.C3336p.emit(java.lang.Object, cd.b):java.lang.Object");
    }
}
