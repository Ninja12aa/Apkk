package G;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessingQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000fBW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012(\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"LG/p;", "T", "", "", "capacity", "Lkotlin/Function1;", "", "", "onUnprocessedElements", "Lkotlin/Function2;", "", "Lcd/b;", "process", "<init>", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f2356f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<List<? extends T>, Unit> f2357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function2<List<T>, p045cd.b<? super Unit>, Object> f2358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p300se.a f2359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p348ve.c f2360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<T> f2361e;

    /* JADX INFO: compiled from: ProcessingQueue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LG/p$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(int i10, @NotNull Function1<? super List<? extends T>, Unit> onUnprocessedElements, @NotNull Function2<? super List<T>, ? super p045cd.b<? super Unit>, ? extends Object> process) {
        Intrinsics.checkNotNullParameter(onUnprocessedElements, "onUnprocessedElements");
        Intrinsics.checkNotNullParameter(process, "process");
        this.f2357a = onUnprocessedElements;
        this.f2358b = process;
        this.f2359c = p300se.b.a(false);
        this.f2360d = p348ve.k.a(i10, null, new D7.a(this, 2), 2);
        this.f2361e = new ArrayDeque<>();
    }

    public /* synthetic */ p(int i10, Function1 function1, Function2 function2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Integer.MAX_VALUE : i10, (i11 & 2) != 0 ? new A3.a(2) : function1, function2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060 A[Catch: all -> 0x0033, LOOP:0: B:29:0x005a->B:31:0x0060, LOOP_END, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:35:0x007a, B:26:0x0050, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:32:0x006b, B:22:0x0044, B:25:0x004d, B:19:0x003d), top: B:40:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x006b A[EDGE_INSN: B:43:0x006b->B:32:0x006b BREAK  A[LOOP:0: B:29:0x005a->B:31:0x0060], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0077 -> B:35:0x007a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x005a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final p174kotlin.coroutines.intrinsics.CoroutineSingletons a(G.p r7, p077ed.c r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof G.q
            if (r0 == 0) goto L16
            r0 = r8
            G.q r0 = (G.q) r0
            int r1 = r0.f2365d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f2365d = r1
            goto L1b
        L16:
            G.q r0 = new G.q
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f2363b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f2365d
            ve.c r3 = r7.f2360d
            r4 = 2
            r5 = 1
            kotlin.collections.h<T> r6 = r7.f2361e
            if (r2 == 0) goto L41
            if (r2 == r5) goto L3d
            if (r2 != r4) goto L35
            int r2 = r0.f2362a
            kotlin.q.b(r8)     // Catch: java.lang.Throwable -> L33
            goto L7a
        L33:
            r8 = move-exception
            goto L7f
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.q.b(r8)     // Catch: java.lang.Throwable -> L33
            goto L4d
        L41:
            kotlin.q.b(r8)
        L44:
            r0.f2365d = r5     // Catch: java.lang.Throwable -> L33
            java.lang.Object r8 = r3.B(r0)     // Catch: java.lang.Throwable -> L33
            if (r8 != r1) goto L4d
            goto L79
        L4d:
            r6.addLast(r8)     // Catch: java.lang.Throwable -> L33
        L50:
            boolean r8 = r6.isEmpty()     // Catch: java.lang.Throwable -> L33
            if (r8 != 0) goto L44
            java.lang.Object r8 = r3.D()     // Catch: java.lang.Throwable -> L33
        L5a:
            ve.l$b r2 = p348ve.l.f36764b     // Catch: java.lang.Throwable -> L33
            boolean r2 = r8 instanceof ve.l.c     // Catch: java.lang.Throwable -> L33
            if (r2 != 0) goto L6b
            p348ve.l.c(r8)     // Catch: java.lang.Throwable -> L33
            r6.addLast(r8)     // Catch: java.lang.Throwable -> L33
            java.lang.Object r8 = r3.D()     // Catch: java.lang.Throwable -> L33
            goto L5a
        L6b:
            int r2 = r6.f31201c     // Catch: java.lang.Throwable -> L33
            kotlin.jvm.functions.Function2<java.util.List<T>, cd.b<? super kotlin.Unit>, java.lang.Object> r8 = r7.f2358b     // Catch: java.lang.Throwable -> L33
            r0.f2362a = r2     // Catch: java.lang.Throwable -> L33
            r0.f2365d = r4     // Catch: java.lang.Throwable -> L33
            java.lang.Object r8 = r8.invoke(r6, r0)     // Catch: java.lang.Throwable -> L33
            if (r8 != r1) goto L7a
        L79:
            return r1
        L7a:
            int r8 = r6.f31201c     // Catch: java.lang.Throwable -> L33
            if (r2 != r8) goto L50
            goto L44
        L7f:
            r7.b(r8)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: G.p.a(G.p, ed.c):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    public final void b(Throwable th) throws Throwable {
        ArrayDeque<T> arrayDeque;
        p348ve.c cVar = this.f2360d;
        if (cVar.j(th, false)) {
            Object objD = cVar.D();
            while (true) {
                ve.l.b bVar = p348ve.l.f36764b;
                boolean z10 = objD instanceof ve.l.c;
                arrayDeque = this.f2361e;
                if (z10) {
                    break;
                }
                p348ve.l.c(objD);
                arrayDeque.addLast((T) objD);
                objD = cVar.D();
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
            this.f2357a.invoke(CollectionsKt.j0(arrayDeque));
            arrayDeque.clear();
        }
    }

    public final boolean c(H.k kVar) {
        Object objG = this.f2360d.g(kVar);
        ve.l.b bVar = p348ve.l.f36764b;
        return !(objG instanceof ve.l.c);
    }
}
