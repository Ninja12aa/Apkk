package p011ab;

import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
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
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$listNotificationsForGroup$2", f = "NotificationRepository.kt", l = {}, m = "invokeSuspend")
public final class p extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f10723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<Za.b.a> f10724c;

    /* JADX INFO: compiled from: NotificationRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Za.b.a> f10725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f10726b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Za.b.a> list, String str) {
            super(1);
            this.f10725a = list;
            this.f10726b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.moveToFirst()) {
                do {
                    try {
                        String strB = it.b("title");
                        String strB2 = it.b("message");
                        this.f10725a.add(new Za.b.a(it.e("android_notification_id"), it.a("notification_id"), it.a("full_data"), it.c("created_time"), strB, strB2));
                    } catch (JSONException unused) {
                        S9.a.c("Could not parse JSON of sub notification in group: " + this.f10726b, null);
                    }
                } while (it.moveToNext());
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, b bVar, List<Za.b.a> list, b<? super p> bVar2) {
        super(2, bVar2);
        this.f10722a = str;
        this.f10723b = bVar;
        this.f10724c = list;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new p(this.f10722a, this.f10723b, this.f10724c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((p) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        String str = this.f10722a;
        c cVarA = this.f10723b.f10660c.a();
        b.f10656f.getClass();
        String[] strArr = b.f10657g;
        cVarA.a("notification", (240 & 2) != 0 ? null : strArr, (240 & 4) != 0 ? null : "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", (240 & 8) != 0 ? null : new String[]{str}, null, null, (240 & 64) != 0 ? null : "_id DESC", (240 & 128) != 0 ? null : null, new a(this.f10724c, str));
        return Unit.f31176a;
    }
}
