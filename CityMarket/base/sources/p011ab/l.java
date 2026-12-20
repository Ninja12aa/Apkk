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
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.G;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$getAndroidIdFromCollapseKey$2", f = "NotificationRepository.kt", l = {}, m = "invokeSuspend")
public final class l extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f10706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I<Integer> f10708c;

    /* JADX INFO: compiled from: NotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I<Integer> f10709a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(I<Integer> i10) {
            super(1);
            this.f10709a = i10;
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Integer] */
        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.moveToFirst()) {
                this.f10709a.f31220a = Integer.valueOf(it.e("android_notification_id"));
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b bVar, String str, I<Integer> i10, b<? super l> bVar2) {
        super(2, bVar2);
        this.f10706a = bVar;
        this.f10707b = str;
        this.f10708c = i10;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new l(this.f10706a, this.f10707b, this.f10708c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((l) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        String[] strArr = {this.f10707b};
        this.f10706a.f10660c.a().a("notification", (240 & 2) != 0 ? null : new String[]{"android_notification_id"}, (240 & 4) != 0 ? null : "collapse_id = ? AND dismissed = 0 AND opened = 0 ", (240 & 8) != 0 ? null : strArr, null, null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null, new a(this.f10708c));
        return Unit.f31176a;
    }
}
