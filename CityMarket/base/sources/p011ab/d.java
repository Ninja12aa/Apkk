package p011ab;

import S9.a;
import android.content.ContentValues;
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
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: NotificationRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$createNotification$2", f = "NotificationRepository.kt", l = {}, m = "invokeSuspend")
public final class d extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f10672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f10673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f10674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f10675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f10676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f10677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f10678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f10679k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, boolean z10, int i10, b bVar, String str2, String str3, boolean z11, String str4, String str5, long j10, String str6, b<? super d> bVar2) {
        super(2, bVar2);
        this.f10669a = str;
        this.f10670b = z10;
        this.f10671c = i10;
        this.f10672d = bVar;
        this.f10673e = str2;
        this.f10674f = str3;
        this.f10675g = z11;
        this.f10676h = str4;
        this.f10677i = str5;
        this.f10678j = j10;
        this.f10679k = str6;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new d(this.f10669a, this.f10670b, this.f10671c, this.f10672d, this.f10673e, this.f10674f, this.f10675g, this.f10676h, this.f10677i, this.f10678j, this.f10679k, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((d) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        StringBuilder sb2 = new StringBuilder("Saving Notification id=");
        String str = this.f10669a;
        sb2.append(str);
        a.b(sb2.toString());
        try {
            boolean z10 = this.f10670b;
            int i10 = this.f10671c;
            b bVar = this.f10672d;
            if (z10) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("dismissed", new Integer(1));
                bVar.f10660c.a().n("notification", contentValues, "android_notification_id = " + i10, null);
                bVar.f10662e.b();
            }
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("notification_id", str);
            String str2 = this.f10673e;
            if (str2 != null) {
                contentValues2.put("group_id", str2);
            }
            String str3 = this.f10674f;
            if (str3 != null) {
                contentValues2.put("collapse_id", str3);
            }
            boolean z11 = this.f10675g;
            contentValues2.put("opened", new Integer(z11 ? 1 : 0));
            if (!z11) {
                contentValues2.put("android_notification_id", new Integer(i10));
            }
            String str4 = this.f10676h;
            if (str4 != null) {
                contentValues2.put("title", str4);
            }
            String str5 = this.f10677i;
            if (str5 != null) {
                contentValues2.put("message", str5);
            }
            contentValues2.put("expire_time", new Long(this.f10678j));
            contentValues2.put("full_data", this.f10679k);
            bVar.f10660c.a().k(contentValues2);
            a.b("Notification saved values: " + contentValues2);
            if (!z11) {
                bVar.f10662e.b();
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return Unit.f31176a;
    }
}
