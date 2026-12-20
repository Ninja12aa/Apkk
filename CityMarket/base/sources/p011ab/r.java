package p011ab;

import android.text.TextUtils;
import java.util.List;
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
import p359w9.c;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$listNotificationsForOutstanding$2", f = "NotificationRepository.kt", l = {}, m = "invokeSuspend")
public final class r extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f10731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Integer> f10732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<Za.b.a> f10733c;

    /* JADX INFO: compiled from: NotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Za.b.a> f10734a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Za.b.a> list) {
            super(1);
            this.f10734a = list;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            while (it.moveToNext()) {
                String strB = it.b("title");
                String strB2 = it.b("message");
                this.f10734a.add(new Za.b.a(it.e("android_notification_id"), it.a("notification_id"), it.a("full_data"), it.c("created_time"), strB, strB2));
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(b bVar, List<Integer> list, List<Za.b.a> list2, b<? super r> bVar2) {
        super(2, bVar2);
        this.f10731a = bVar;
        this.f10732b = list;
        this.f10733c = list2;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new r(this.f10731a, this.f10732b, this.f10733c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((r) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        b bVar = this.f10731a;
        StringBuilder sbA = bVar.f10659b.a();
        List<Integer> list = this.f10732b;
        if (list != null) {
            sbA.append(" AND android_notification_id NOT IN (");
            sbA.append(TextUtils.join(",", list));
            sbA.append(")");
        }
        c cVarA = bVar.f10660c.a();
        b.f10656f.getClass();
        String[] strArr = b.f10657g;
        String string = sbA.toString();
        p122hb.a.C0337a.f28709a.getClass();
        cVarA.a("notification", (240 & 2) != 0 ? null : strArr, (240 & 4) != 0 ? null : string, (240 & 8) != 0 ? null : null, null, null, (240 & 64) != 0 ? null : "_id DESC", (240 & 128) != 0 ? null : String.valueOf(p122hb.a.C0337a.f28710b), new a(this.f10733c));
        return Unit.f31176a;
    }
}
