package p106gb;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p045cd.b;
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
@p077ed.e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService$canReceiveNotification$2", f = "NotificationLifecycleService.kt", l = {99}, m = "invokeSuspend")
public final class e extends i implements Function2<a, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f27582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f27583d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(F f10, JSONObject jSONObject, b<? super e> bVar) {
        super(2, bVar);
        this.f27582c = f10;
        this.f27583d = jSONObject;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        e eVar = new e(this.f27582c, this.f27583d, bVar);
        eVar.f27581b = obj;
        return eVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(a aVar, b<? super Unit> bVar) {
        return ((e) create(aVar, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        F f10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f27580a;
        if (i10 == 0) {
            q.b(obj);
            a aVar = (a) this.f27581b;
            F f11 = this.f27582c;
            this.f27581b = f11;
            this.f27580a = 1;
            obj = aVar.b(this.f27583d, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = (F) this.f27581b;
            q.b(obj);
        }
        f10.f31217a = ((Boolean) obj).booleanValue();
        return Unit.f31176a;
    }
}
