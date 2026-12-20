package B9;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "LA9/a;", "<anonymous>", "(Lte/G;)LA9/a;"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.core.internal.http.impl.HttpClient$makeRequest$2", f = "HttpClient.kt", l = {100}, m = "invokeSuspend")
public final class c extends p077ed.i implements Function2<G, p045cd.b<? super A9.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f583g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, String str, String str2, JSONObject jSONObject, int i10, i iVar, p045cd.b<? super c> bVar) {
        super(2, bVar);
        this.f578b = aVar;
        this.f579c = str;
        this.f580d = str2;
        this.f581e = jSONObject;
        this.f582f = i10;
        this.f583g = iVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new c(this.f578b, this.f579c, this.f580d, this.f581e, this.f582f, this.f583g, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super A9.a> bVar) {
        return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f577a;
        if (i10 == 0) {
            q.b(obj);
            this.f577a = 1;
            obj = a.g(this.f578b, this.f579c, this.f580d, this.f581e, this.f582f, this.f583g, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return obj;
    }
}
