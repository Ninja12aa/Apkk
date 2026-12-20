package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P0.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "locked", "Lkotlin/Pair;", "LP0/u0;", "<anonymous>", "(Z)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
public final class C1005z extends p077ed.i implements Function2<Boolean, p045cd.b<? super Pair<? extends u0<Object>, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f5869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f5871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1005z(C0994n<Object> c0994n, int i10, p045cd.b<? super C1005z> bVar) {
        super(2, bVar);
        this.f5872d = c0994n;
        this.f5873e = i10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        C1005z c1005z = new C1005z(this.f5872d, this.f5873e, bVar);
        c1005z.f5871c = ((Boolean) obj).booleanValue();
        return c1005z;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Boolean bool, p045cd.b<? super Pair<? extends u0<Object>, ? extends Boolean>> bVar) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C1005z) create(bool2, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v0 */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        int iIntValue;
        ?? r10;
        ?? r11;
        u0 u0Var;
        ?? r12;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r13 = this.f5870b;
        C0994n<Object> c0994n = this.f5872d;
        try {
            if (r13 == 0) {
                kotlin.q.b(obj);
                boolean z10 = this.f5871c;
                this.f5871c = z10;
                this.f5870b = 1;
                obj = C0994n.f(c0994n, z10, this);
                r13 = z10;
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (r13 != 1) {
                    if (r13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z11 = this.f5871c;
                    th = this.f5869a;
                    kotlin.q.b(obj);
                    r11 = z11;
                    iIntValue = ((Number) obj).intValue();
                    r10 = r11;
                    j0 j0Var = new j0(th, iIntValue);
                    r12 = r10;
                    u0Var = j0Var;
                    return new Pair(u0Var, Boolean.valueOf((boolean) r12));
                }
                boolean z12 = this.f5871c;
                kotlin.q.b(obj);
                r13 = z12;
            }
            u0Var = (u0) obj;
            r12 = r13;
        } catch (Throwable th2) {
            if (r13 != 0) {
                int i10 = C0994n.f5737m;
                V vG = c0994n.g();
                this.f5869a = th2;
                this.f5871c = r13;
                this.f5870b = 2;
                Object objE = vG.e(this);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r11 = r13;
                th = th2;
                obj = objE;
            } else {
                ?? r14 = r13;
                th = th2;
                iIntValue = this.f5873e;
                r10 = r14 == true ? 1 : 0;
            }
            j0 j0Var2 = new j0(th, iIntValue);
            r12 = r10;
            u0Var = j0Var2;
            return new Pair(u0Var, Boolean.valueOf((boolean) r12));
        }
        return new Pair(u0Var, Boolean.valueOf((boolean) r12));
    }
}
