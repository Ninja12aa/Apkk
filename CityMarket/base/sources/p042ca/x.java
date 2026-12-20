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
@e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager$evaluatePageMetaDataForHeight$1", f = "WebViewManager.kt", l = {318}, m = "invokeSuspend")
public final class x extends i implements Function1<b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16639c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(WebViewManager webViewManager, int i10, b<? super x> bVar) {
        super(1, bVar);
        this.f16638b = webViewManager;
        this.f16639c = i10;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@NotNull b<?> bVar) {
        return new x(this.f16638b, this.f16639c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(b<? super Unit> bVar) {
        return ((x) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f16637a;
        if (i10 == 0) {
            q.b(obj);
            Integer num = new Integer(this.f16639c);
            this.f16637a = 1;
            int i11 = WebViewManager.f25819r;
            if (this.f16638b.j(num, this) == coroutineSingletons) {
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
