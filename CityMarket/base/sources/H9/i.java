package H9;

import kotlin.SynchronizedLazyImpl;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.P;

/* JADX INFO: compiled from: PermissionsViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.core.internal.permissions.PermissionsViewModel$onRequestPermissionsResult$1", f = "PermissionsViewModel.kt", l = {92}, m = "invokeSuspend")
public final class i extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f2861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f2862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f2863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f2864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int[] iArr, g gVar, String[] strArr, boolean z10, p045cd.b<? super i> bVar) {
        super(2, bVar);
        this.f2861b = iArr;
        this.f2862c = gVar;
        this.f2863d = strArr;
        this.f2864e = z10;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new i(this.f2861b, this.f2862c, this.f2863d, this.f2864e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((i) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2860a;
        if (i10 == 0) {
            q.b(obj);
            this.f2860a = 1;
            if (P.a(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        int[] iArr = this.f2861b;
        boolean z10 = false;
        if (iArr.length != 0 && iArr[0] == 0) {
            z10 = true;
        }
        g gVar = this.f2862c;
        I9.f fVar = (I9.f) gVar.f2847c.getValue();
        String str = gVar.f2851g;
        String str2 = (String) C2978n.v(this.f2863d);
        SynchronizedLazyImpl synchronizedLazyImpl = gVar.f2846b;
        fVar.a(new I9.e(str, str2, ((I9.g) synchronizedLazyImpl.getValue()).f3122c, ((I9.g) synchronizedLazyImpl.getValue()).f3123d), z10, Boolean.valueOf(this.f2864e), true);
        gVar.f2848d.k(null, Boolean.TRUE);
        return Unit.f31176a;
    }
}
