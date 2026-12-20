package p042ca;

import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager$backgroundDismissAndAwaitNextMessage$1", f = "WebViewManager.kt", l = {583}, m = "invokeSuspend")
public final class s extends i implements Function1<b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16624b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WebViewManager webViewManager, b<? super s> bVar) {
        super(1, bVar);
        this.f16624b = webViewManager;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@NotNull b<?> bVar) {
        return new s(this.f16624b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(b<? super Unit> bVar) {
        return ((s) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f16623a;
        if (i10 == 0) {
            q.b(obj);
            this.f16623a = 1;
            if (this.f16624b.d(this) == coroutineSingletons) {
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
