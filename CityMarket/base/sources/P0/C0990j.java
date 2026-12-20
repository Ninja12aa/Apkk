package P0;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, d2 = {"<anonymous>", "T", "startingData"}, k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
public final class C0990j extends p077ed.i implements Function2<Object, p045cd.b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f5718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0987g f5719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<InterfaceC0987g<Object>> f5723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List<Function1<p045cd.b<? super Unit>, Object>> f5724g;

    /* JADX INFO: renamed from: P0.j$a */
    /* JADX INFO: compiled from: DataMigrationInitializer.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @p077ed.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0987g<Object> f5726b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0987g<Object> interfaceC0987g, p045cd.b<? super a> bVar) {
            super(1, bVar);
            this.f5726b = interfaceC0987g;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new a(this.f5726b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f5725a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f5725a = 1;
                if (this.f5726b.h() == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0990j(List<? extends InterfaceC0987g<Object>> list, List<Function1<p045cd.b<? super Unit>, Object>> list2, p045cd.b<? super C0990j> bVar) {
        super(2, bVar);
        this.f5723f = list;
        this.f5724g = list2;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        C0990j c0990j = new C0990j(this.f5723f, this.f5724g, bVar);
        c0990j.f5722e = obj;
        return c0990j;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, p045cd.b<Object> bVar) {
        return ((C0990j) create(obj, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p077ed.a
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.f5721d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.util.Iterator r1 = r9.f5718a
            java.lang.Object r4 = r9.f5722e
            java.util.List r4 = (java.util.List) r4
            kotlin.q.b(r10)
            goto L3e
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            java.lang.Object r1 = r9.f5720c
            P0.g r4 = r9.f5719b
            java.util.Iterator r5 = r9.f5718a
            java.lang.Object r6 = r9.f5722e
            java.util.List r6 = (java.util.List) r6
            kotlin.q.b(r10)
            r8 = r6
            r6 = r4
            r4 = r8
            goto L60
        L2f:
            kotlin.q.b(r10)
            java.lang.Object r10 = r9.f5722e
            java.util.List<P0.g<java.lang.Object>> r1 = r9.f5723f
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            java.util.List<kotlin.jvm.functions.Function1<cd.b<? super kotlin.Unit>, java.lang.Object>> r4 = r9.f5724g
        L3e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L86
            java.lang.Object r5 = r1.next()
            P0.g r5 = (P0.InterfaceC0987g) r5
            r9.f5722e = r4
            r9.f5718a = r1
            r9.f5719b = r5
            r9.f5720c = r10
            r9.f5721d = r3
            java.lang.Object r6 = r5.j(r10, r9)
            if (r6 != r0) goto L5b
            return r0
        L5b:
            r8 = r1
            r1 = r10
            r10 = r6
            r6 = r5
            r5 = r8
        L60:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L84
            P0.j$a r10 = new P0.j$a
            r7 = 0
            r10.<init>(r6, r7)
            r4.add(r10)
            r9.f5722e = r4
            r9.f5718a = r5
            r9.f5719b = r7
            r9.f5720c = r7
            r9.f5721d = r2
            java.lang.Object r10 = r6.i(r1, r9)
            if (r10 != r0) goto L82
            return r0
        L82:
            r1 = r5
            goto L3e
        L84:
            r10 = r1
            goto L82
        L86:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.C0990j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
