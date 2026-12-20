package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "LP0/B0;", "", "<anonymous>", "(LP0/B0;)V"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
public final class G extends p077ed.i implements Function2<B0<Object>, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p174kotlin.jvm.internal.G f5602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p174kotlin.jvm.internal.G f5605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f5608g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(p174kotlin.jvm.internal.G g10, C0994n<Object> c0994n, Object obj, boolean z10, p045cd.b<? super G> bVar) {
        super(2, bVar);
        this.f5605d = g10;
        this.f5606e = c0994n;
        this.f5607f = obj;
        this.f5608g = z10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        G g10 = new G(this.f5605d, this.f5606e, this.f5607f, this.f5608g, bVar);
        g10.f5604c = obj;
        return g10;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(B0<Object> b10, p045cd.b<? super Unit> bVar) {
        return ((G) create(b10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        B0 b10;
        p174kotlin.jvm.internal.G g10;
        int iHashCode;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5603b;
        Object obj2 = this.f5607f;
        C0994n<Object> c0994n = this.f5606e;
        p174kotlin.jvm.internal.G g11 = this.f5605d;
        if (i10 != 0) {
            if (i10 == 1) {
                g10 = this.f5602a;
                b10 = (B0) this.f5604c;
                kotlin.q.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            if (this.f5608g) {
                H<Object> h10 = c0994n.f5745h;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                h10.b(new C0986f(obj2, iHashCode, g11.f31218a));
            }
            return Unit.f31176a;
        }
        kotlin.q.b(obj);
        B0 b11 = (B0) this.f5604c;
        int i11 = C0994n.f5737m;
        V vG = c0994n.g();
        this.f5604c = b11;
        this.f5602a = g11;
        this.f5603b = 1;
        Object objB = vG.b(this);
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        b10 = b11;
        obj = objB;
        g10 = g11;
        g10.f31218a = ((Number) obj).intValue();
        this.f5604c = null;
        this.f5602a = null;
        this.f5603b = 2;
        if (b10.a(obj2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        if (this.f5608g) {
            H<Object> h11 = c0994n.f5745h;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            h11.b(new C0986f(obj2, iHashCode, g11.f31218a));
        }
        return Unit.f31176a;
    }
}
