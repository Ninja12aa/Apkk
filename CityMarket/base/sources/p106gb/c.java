package p106gb;

import android.app.Activity;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p090fb.a;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.F;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lfb/a;", "it", "", "<anonymous>", "(Lfb/a;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService$canOpenNotification$2", f = "NotificationLifecycleService.kt", l = {127}, m = "invokeSuspend")
public final class c extends i implements Function2<a, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f27573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f27574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f27575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(F f10, Activity activity, JSONObject jSONObject, b<? super c> bVar) {
        super(2, bVar);
        this.f27573c = f10;
        this.f27574d = activity;
        this.f27575e = jSONObject;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        c cVar = new c(this.f27573c, this.f27574d, this.f27575e, bVar);
        cVar.f27572b = obj;
        return cVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(a aVar, b<? super Unit> bVar) {
        return ((c) create(aVar, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        F f10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f27571a;
        if (i10 == 0) {
            q.b(obj);
            a aVar = (a) this.f27572b;
            F f11 = this.f27573c;
            this.f27572b = f11;
            this.f27571a = 1;
            obj = aVar.a(this.f27574d, this.f27575e, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = (F) this.f27572b;
            q.b(obj);
        }
        f10.f31217a = ((Boolean) obj).booleanValue();
        return Unit.f31176a;
    }
}
