package p376xb;

import android.content.BroadcastReceiver;
import com.huawei.hms.api.ConnectionResult;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p203md.n;

/* JADX INFO: compiled from: BroadcastCompletion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "Landroid/content/BroadcastReceiver$PendingResult;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.receivers.BroadcastCompletionKt$runIngressHandoff$1", f = "BroadcastCompletion.kt", l = {ConnectionResult.SERVICE_MISSING_PERMISSION}, m = "invokeSuspend")
public final class b extends i implements n<Boolean, BroadcastReceiver.PendingResult, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1<p045cd.b<? super Unit>, Object> f37408b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Function1<? super p045cd.b<? super Unit>, ? extends Object> function1, p045cd.b<? super b> bVar) {
        super(3, bVar);
        this.f37408b = function1;
    }

    @Override // p203md.n
    public final Object a(Boolean bool, BroadcastReceiver.PendingResult pendingResult, p045cd.b<? super Unit> bVar) {
        bool.booleanValue();
        return new b(this.f37408b, bVar).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f37407a;
        if (i10 == 0) {
            q.b(obj);
            this.f37407a = 1;
            if (this.f37408b.invoke(this) == coroutineSingletons) {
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
