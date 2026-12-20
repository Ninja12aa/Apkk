package p025b9;

import F.E;
import android.content.Context;
import android.content.Intent;
import com.onesignal.NotificationOpenedActivityHMS;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationOpenedActivityHMS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.NotificationOpenedActivityHMS$processIntent$1", f = "NotificationOpenedActivityHMS.kt", l = {84, 89}, m = "invokeSuspend")
public final class e extends i implements Function1<b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NotificationOpenedActivityHMS f16366b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(NotificationOpenedActivityHMS notificationOpenedActivityHMS, b<? super e> bVar) {
        super(1, bVar);
        this.f16366b = notificationOpenedActivityHMS;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@NotNull b<?> bVar) {
        return new e(this.f16366b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(b<? super Unit> bVar) {
        return ((e) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f16365a;
        NotificationOpenedActivityHMS notificationOpenedActivityHMS = this.f16366b;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                notificationOpenedActivityHMS.runOnUiThread(new E(notificationOpenedActivityHMS, 15));
                return Unit.f31176a;
            }
            q.b(obj);
            Context applicationContext = notificationOpenedActivityHMS.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.f16365a = 1;
            obj = f.f(applicationContext, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (!((Boolean) obj).booleanValue()) {
                Unit unit = Unit.f31176a;
                notificationOpenedActivityHMS.runOnUiThread(new E(notificationOpenedActivityHMS, 15));
                return unit;
            }
            f.f16367a.getClass();
            p170kb.b bVar = (p170kb.b) f.d().g(p170kb.b.class);
            Intent intent = notificationOpenedActivityHMS.getIntent();
            this.f16365a = 2;
            if (bVar.a(notificationOpenedActivityHMS, intent, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            notificationOpenedActivityHMS.runOnUiThread(new E(notificationOpenedActivityHMS, 15));
            return Unit.f31176a;
        } catch (Throwable th) {
            notificationOpenedActivityHMS.runOnUiThread(new E(notificationOpenedActivityHMS, 15));
            throw th;
        }
    }
}
