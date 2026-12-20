package p376xb;

import android.content.BroadcastReceiver;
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
import p203md.n;

/* JADX INFO: compiled from: BroadcastCompletion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.receivers.BroadcastCompletionKt$runOrderedIngressHandoff$1", f = "BroadcastCompletion.kt", l = {35}, m = "invokeSuspend")
public final class c extends i implements Function1<b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n<Boolean, BroadcastReceiver.PendingResult, b<? super Unit>, Object> f37410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f37411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f37412d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(n<? super Boolean, ? super BroadcastReceiver.PendingResult, ? super b<? super Unit>, ? extends Object> nVar, boolean z10, BroadcastReceiver.PendingResult pendingResult, b<? super c> bVar) {
        super(1, bVar);
        this.f37410b = nVar;
        this.f37411c = z10;
        this.f37412d = pendingResult;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@NotNull b<?> bVar) {
        return new c(this.f37410b, this.f37411c, this.f37412d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(b<? super Unit> bVar) {
        return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f37409a;
        if (i10 == 0) {
            q.b(obj);
            Boolean boolValueOf = Boolean.valueOf(this.f37411c);
            this.f37409a = 1;
            if (this.f37410b.a(boolValueOf, this.f37412d, this) == coroutineSingletons) {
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
