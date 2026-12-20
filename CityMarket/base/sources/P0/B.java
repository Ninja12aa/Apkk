package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "locked", "LP0/f;", "<anonymous>", "(Z)LP0/f;"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
public final class B extends p077ed.i implements Function2<Boolean, p045cd.b<? super C0986f<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f5579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5581e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C0994n<Object> c0994n, int i10, p045cd.b<? super B> bVar) {
        super(2, bVar);
        this.f5580d = c0994n;
        this.f5581e = i10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        B b10 = new B(this.f5580d, this.f5581e, bVar);
        b10.f5579c = ((Boolean) obj).booleanValue();
        return b10;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Boolean bool, p045cd.b<? super C0986f<Object>> bVar) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((B) create(bool2, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z10;
        Object obj2;
        int iIntValue;
        int iHashCode;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5578b;
        C0994n<Object> c0994n = this.f5580d;
        if (i10 != 0) {
            if (i10 == 1) {
                z10 = this.f5579c;
                kotlin.q.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f5577a;
                kotlin.q.b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C0986f(obj2, iHashCode, iIntValue);
        }
        kotlin.q.b(obj);
        z10 = this.f5579c;
        this.f5579c = z10;
        this.f5578b = 1;
        int i11 = C0994n.f5737m;
        obj = c0994n.i(this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        if (z10) {
            int i12 = C0994n.f5737m;
            V vG = c0994n.g();
            this.f5577a = obj;
            this.f5578b = 2;
            Object objE = vG.e(this);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj2 = obj;
            obj = objE;
            iIntValue = ((Number) obj).intValue();
        } else {
            obj2 = obj;
            iIntValue = this.f5581e;
        }
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        } else {
            iHashCode = 0;
        }
        return new C0986f(obj2, iHashCode, iIntValue);
    }
}
