package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LW9/b;", "it", "", "<anonymous>", "(LW9/b;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$firePublicClickHandler$2", f = "InAppMessagesManager.kt", l = {}, m = "invokeSuspend")
public final class r extends p077ed.i implements Function2<W9.b, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f9704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1278b f9705b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1278b c1278b, p045cd.b<? super r> bVar) {
        super(2, bVar);
        this.f9705b = c1278b;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        r rVar = new r(this.f9705b, bVar);
        rVar.f9704a = obj;
        return rVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(W9.b bVar, p045cd.b<? super Unit> bVar2) {
        return ((r) create(bVar, bVar2)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        ((W9.b) this.f9704a).f(this.f9705b);
        return Unit.f31176a;
    }
}
