package Ja;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025b9.f;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p297sb.l;

/* JADX INFO: compiled from: OneSignalHmsEventBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.bridges.OneSignalHmsEventBridge$onNewToken$1", f = "OneSignalHmsEventBridge.kt", l = {47}, m = "invokeSuspend")
public final class b extends i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3853b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, p045cd.b<? super b> bVar) {
        super(1, bVar);
        this.f3853b = str;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new b(this.f3853b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f3852a;
        if (i10 == 0) {
            q.b(obj);
            f.f16367a.getClass();
            l lVar = (l) f.d().g(l.class);
            this.f3852a = 1;
            if (lVar.a(this.f3853b) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Unit.f31176a;
    }
}
