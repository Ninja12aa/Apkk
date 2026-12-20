package P0;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: P0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LP0/k;", "T", "", "<init>", "()V", "a", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0991k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f5728a = new a(null);

    /* JADX INFO: renamed from: P0.k$a */
    /* JADX INFO: compiled from: DataMigrationInitializer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LP0/k$a;", "", "<init>", "()V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0071  */
        /* JADX WARN: Code duplicated, block: B:37:0x0097  */
        /* JADX WARN: Code duplicated, block: B:39:0x009a  */
        /* JADX WARN: Code duplicated, block: B:43:0x0099 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006b->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0016  */
        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Throwable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0088 -> B:25:0x006b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008b -> B:25:0x006b). Please report as a decompilation issue!!! */
        public static final Object a(a aVar, List list, U u10, p077ed.c cVar) throws Throwable {
            C0989i c0989i;
            List list2;
            Iterator<T> it;
            p174kotlin.jvm.internal.I i10;
            Throwable th;
            Function1 function1;
            aVar.getClass();
            if (cVar instanceof C0989i) {
                c0989i = (C0989i) cVar;
                int i11 = c0989i.f5713e;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0989i.f5713e = i11 - Integer.MIN_VALUE;
                } else {
                    c0989i = new C0989i(aVar, cVar);
                }
            } else {
                c0989i = new C0989i(aVar, cVar);
            }
            Object obj = c0989i.f5711c;
            Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i12 = c0989i.f5713e;
            if (i12 != 0) {
                if (i12 == 1) {
                    list2 = (List) c0989i.f5709a;
                    kotlin.q.b(obj);
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = c0989i.f5710b;
                    i10 = (p174kotlin.jvm.internal.I) c0989i.f5709a;
                    try {
                        kotlin.q.b(obj);
                    } catch (Throwable 
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                        	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                        r5.getClass()
                        boolean r0 = r8 instanceof P0.C0989i
                        if (r0 == 0) goto L16
                        r0 = r8
                        P0.i r0 = (P0.C0989i) r0
                        int r1 = r0.f5713e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L16
                        int r1 = r1 - r2
                        r0.f5713e = r1
                        goto L1b
                    L16:
                        P0.i r0 = new P0.i
                        r0.<init>(r5, r8)
                    L1b:
                        java.lang.Object r5 = r0.f5711c
                        kotlin.coroutines.intrinsics.CoroutineSingletons r8 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                        int r1 = r0.f5713e
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L45
                        if (r1 == r3) goto L3d
                        if (r1 != r2) goto L35
                        java.util.Iterator r6 = r0.f5710b
                        java.io.Serializable r7 = r0.f5709a
                        kotlin.jvm.internal.I r7 = (p174kotlin.jvm.internal.I) r7
                        kotlin.q.b(r5)     // Catch: java.lang.Throwable -> L33
                        goto L6b
                    L33:
                        r5 = move-exception
                        goto L84
                    L35:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L3d:
                        java.io.Serializable r6 = r0.f5709a
                        java.util.List r6 = (java.util.List) r6
                        kotlin.q.b(r5)
                        goto L5f
                    L45:
                        kotlin.q.b(r5)
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r5.<init>()
                        P0.j r1 = new P0.j
                        r4 = 0
                        r1.<init>(r6, r5, r4)
                        r0.f5709a = r5
                        r0.f5713e = r3
                        java.lang.Object r6 = r7.a(r1, r0)
                        if (r6 != r8) goto L5e
                        goto L99
                    L5e:
                        r6 = r5
                    L5f:
                        kotlin.jvm.internal.I r5 = new kotlin.jvm.internal.I
                        r5.<init>()
                        java.lang.Iterable r6 = (java.lang.Iterable) r6
                        java.util.Iterator r6 = r6.iterator()
                        r7 = r5
                    L6b:
                        boolean r5 = r6.hasNext()
                        if (r5 == 0) goto L91
                        java.lang.Object r5 = r6.next()
                        kotlin.jvm.functions.Function1 r5 = (p174kotlin.jvm.functions.Function1) r5
                        r0.f5709a = r7     // Catch: java.lang.Throwable -> L33
                        r0.f5710b = r6     // Catch: java.lang.Throwable -> L33
                        r0.f5713e = r2     // Catch: java.lang.Throwable -> L33
                        java.lang.Object r5 = r5.invoke(r0)     // Catch: java.lang.Throwable -> L33
                        if (r5 != r8) goto L6b
                        goto L99
                    L84:
                        T r1 = r7.f31220a
                        if (r1 != 0) goto L8b
                        r7.f31220a = r5
                        goto L6b
                    L8b:
                        java.lang.Throwable r1 = (java.lang.Throwable) r1
                        kotlin.e.a(r1, r5)
                        goto L6b
                    L91:
                        T r5 = r7.f31220a
                        java.lang.Throwable r5 = (java.lang.Throwable) r5
                        if (r5 != 0) goto L9a
                        kotlin.Unit r8 = p174kotlin.Unit.f31176a
                    L99:
                        return r8
                    L9a:
                        throw r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: P0.C0991k.a.a(P0.k$a, java.util.List, P0.U, ed.c):java.lang.Object");
                }
            }
        }
