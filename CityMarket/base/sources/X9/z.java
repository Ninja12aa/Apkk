package X9;

import com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePrompt;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$showAlertDialogMessage$1$1", f = "InAppMessagesManager.kt", l = {1116}, m = "invokeSuspend")
public final class z extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f9815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1277a f9816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<InAppMessagePrompt> f9817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z(u uVar, C1277a c1277a, List<? extends InAppMessagePrompt> list, p045cd.b<? super z> bVar) {
        super(1, bVar);
        this.f9815b = uVar;
        this.f9816c = c1277a;
        this.f9817d = list;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new z(this.f9815b, this.f9816c, this.f9817d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((z) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f9814a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f9814a = 1;
            if (this.f9815b.U(this.f9816c, this.f9817d, this) == coroutineSingletons) {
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
