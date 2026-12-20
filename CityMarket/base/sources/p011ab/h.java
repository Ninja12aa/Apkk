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
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.G;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$doesNotificationExist$2", f = "NotificationRepository.kt", l = {}, m = "invokeSuspend")
public final class h extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f10689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f10690c;

    /* JADX INFO: compiled from: NotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f10691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F f10692b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, F f10) {
            super(1);
            this.f10691a = str;
            this.f10692b = f10;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.moveToFirst()) {
                S9.a.b("Notification notValidOrDuplicated with id duplicated, duplicate FCM message received, skip processing of " + this.f10691a);
                this.f10692b.f31217a = true;
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, b bVar, F f10, b<? super h> bVar2) {
        super(2, bVar2);
        this.f10688a = str;
        this.f10689b = bVar;
        this.f10690c = f10;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new h(this.f10688a, this.f10689b, this.f10690c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        String str = this.f10688a;
        Intrinsics.c(str);
        this.f10689b.f10660c.a().a("notification", (240 & 2) != 0 ? null : new String[]{"notification_id"}, (240 & 4) != 0 ? null : "notification_id = ?", (240 & 8) != 0 ? null : new String[]{str}, null, null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null, new a(str, this.f10690c));
        return Unit.f31176a;
    }
}
