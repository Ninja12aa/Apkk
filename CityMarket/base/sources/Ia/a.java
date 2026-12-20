package Ia;

import F6.m;
import android.content.Context;
import android.content.Intent;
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
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationOpenedActivityBase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.activities.NotificationOpenedActivityBase$processIntent$1", f = "NotificationOpenedActivityBase.kt", l = {62, 67}, m = "invokeSuspend")
public final class a extends i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f3144b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, p045cd.b<? super a> bVar2) {
        super(1, bVar2);
        this.f3144b = bVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new a(this.f3144b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f3143a;
        b bVar = this.f3144b;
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
                bVar.runOnUiThread(new m(bVar, 2));
                return Unit.f31176a;
            }
            q.b(obj);
            Context applicationContext = bVar.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.f3143a = 1;
            obj = f.f(applicationContext, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (!((Boolean) obj).booleanValue()) {
                Unit unit = Unit.f31176a;
                bVar.runOnUiThread(new m(bVar, 2));
                return unit;
            }
            f.f16367a.getClass();
            p170kb.a aVar = (p170kb.a) f.d().g(p170kb.a.class);
            Intent intent = bVar.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            this.f3143a = 2;
            if (aVar.a(bVar, intent, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar.runOnUiThread(new m(bVar, 2));
            return Unit.f31176a;
        } catch (Throwable th) {
            bVar.runOnUiThread(new m(bVar, 2));
            throw th;
        }
    }
}
