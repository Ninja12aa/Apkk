package P0;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
public final class C extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f5582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p174kotlin.jvm.internal.I<Object> f5584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p174kotlin.jvm.internal.G f5586e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(p174kotlin.jvm.internal.I<Object> i10, C0994n<Object> c0994n, p174kotlin.jvm.internal.G g10, p045cd.b<? super C> bVar) {
        super(1, bVar);
        this.f5584c = i10;
        this.f5585d = c0994n;
        this.f5586e = g10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new C(this.f5584c, this.f5585d, this.f5586e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((C) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        p174kotlin.jvm.internal.I<Object> i10;
        T t10;
        p174kotlin.jvm.internal.G g10;
        Object obj3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.f5583b;
        p174kotlin.jvm.internal.G g11 = this.f5586e;
        p174kotlin.jvm.internal.I<Object> i12 = this.f5584c;
        C0994n<Object> c0994n = this.f5585d;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    i10 = (p174kotlin.jvm.internal.I) this.f5582a;
                    kotlin.q.b(obj);
                    t10 = obj;
                } else {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g11 = (p174kotlin.jvm.internal.G) this.f5582a;
                        kotlin.q.b(obj);
                        obj2 = obj;
                        g11.f31218a = ((Number) obj2).intValue();
                        return Unit.f31176a;
                    }
                    g10 = (p174kotlin.jvm.internal.G) this.f5582a;
                    kotlin.q.b(obj);
                    obj3 = obj;
                }
                g10.f31218a = ((Number) obj3).intValue();
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            this.f5582a = i12;
            this.f5583b = 1;
            int i13 = C0994n.f5737m;
            Object objI = c0994n.i(this);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
            i10 = i12;
            t10 = objI;
            i10.f31220a = t10;
            int i14 = C0994n.f5737m;
            V vG = c0994n.g();
            this.f5582a = g11;
            this.f5583b = 2;
            Object objE = vG.e(this);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            g10 = g11;
            obj3 = objE;
            g10.f31218a = ((Number) obj3).intValue();
            return Unit.f31176a;
        } catch (C0984d unused) {
            Object obj4 = i12.f31220a;
            this.f5582a = g11;
            this.f5583b = 3;
            Object objJ = c0994n.j(obj4, true, this);
            obj2 = objJ;
            if (objJ == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
    }
}
