package p011ab;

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
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.G;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$clearOldestOverLimitFallback$2", f = "NotificationRepository.kt", l = {}, m = "invokeSuspend")
public final class c extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f10664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10665c;

    /* JADX INFO: compiled from: NotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f10666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f10667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f10668c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, int i11, b bVar) {
            super(1);
            this.f10666a = i10;
            this.f10667b = i11;
            this.f10668c = bVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            int count = (it.getCount() - this.f10666a) + this.f10667b;
            if (count >= 1) {
                while (it.moveToNext()) {
                    b.p(this.f10668c, it.e("android_notification_id"), true);
                    count--;
                    if (count <= 0) {
                        break;
                    }
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i10, b bVar, int i11, b<? super c> bVar2) {
        super(2, bVar2);
        this.f10663a = i10;
        this.f10664b = bVar;
        this.f10665c = i11;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new c(this.f10663a, this.f10664b, this.f10665c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        int i10 = this.f10665c;
        b bVar = this.f10664b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        int i11 = this.f10663a;
        String strValueOf = String.valueOf(i11);
        try {
            bVar.f10660c.a().a("notification", (240 & 2) != 0 ? null : new String[]{"android_notification_id"}, (240 & 4) != 0 ? null : bVar.f10659b.a().toString(), (240 & 8) != 0 ? null : null, null, null, (240 & 64) != 0 ? null : "_id", (240 & 128) != 0 ? null : strValueOf + i10, new a(i11, i10, bVar));
        } catch (Throwable th) {
            S9.a.i("Error clearing oldest notifications over limit! ", th);
        }
        return Unit.f31176a;
    }
}
