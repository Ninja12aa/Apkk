package Db;

import com.onesignal.session.internal.influence.InfluenceType;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.G;

/* JADX INFO: compiled from: OutcomeEventsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsRepository$getAllEventsToSend$2", f = "OutcomeEventsRepository.kt", l = {}, m = "invokeSuspend")
public final class u extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<f> f1277b;

    /* JADX INFO: compiled from: OutcomeEventsRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "cursor", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f1278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<f> f1279b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(q qVar, List<f> list) {
            super(1);
            this.f1278a = qVar;
            this.f1279b = list;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) {
            z zVar;
            p343v9.a cursor = aVar;
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            if (cursor.moveToFirst()) {
                do {
                    String strA = cursor.a("notification_influence_type");
                    InfluenceType.INSTANCE.getClass();
                    InfluenceType influenceTypeA = InfluenceType.Companion.a(strA);
                    InfluenceType influenceTypeA2 = InfluenceType.Companion.a(cursor.a("iam_influence_type"));
                    String strB = cursor.b("notification_ids");
                    if (strB == null) {
                        strB = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                    }
                    String strB2 = cursor.b("iam_ids");
                    String str = strB2 == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : strB2;
                    String strA2 = cursor.a(Constants.NAME);
                    float fD = cursor.d();
                    long jC = cursor.c(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP);
                    long jC2 = cursor.c("session_time");
                    try {
                        A a10 = new A(null, null, 3, null);
                        A a11 = new A(null, null, 3, null);
                        this.f1278a.getClass();
                        int i10 = q.a.f1266a[influenceTypeA.ordinal()];
                        if (i10 == 1) {
                            a10.f1200a = new JSONArray(strB);
                            zVar = new z(a10, null);
                        } else if (i10 != 2) {
                            zVar = null;
                        } else {
                            a11.f1200a = new JSONArray(strB);
                            zVar = new z(null, a11);
                        }
                        q.g(this.f1278a, influenceTypeA2, a10, a11, str, zVar);
                        if (zVar == null) {
                            zVar = new z(null, null);
                        }
                        this.f1279b.add(new f(strA2, zVar, fD, jC2, jC));
                    } catch (JSONException e10) {
                        S9.a.c("Generating JSONArray from notifications ids outcome:JSON Failed.", e10);
                    }
                } while (cursor.moveToNext());
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(q qVar, List<f> list, p045cd.b<? super u> bVar) {
        super(2, bVar);
        this.f1276a = qVar;
        this.f1277b = list;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new u(this.f1276a, this.f1277b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((u) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        Eb.a aVar = Eb.a.f1737a;
        q qVar = this.f1276a;
        p343v9.c databaseProvider = qVar.f1265a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(databaseProvider, "databaseProvider");
        databaseProvider.a().b("outcome", "name = \"os__session_duration\" AND (session_time = 0 OR session_time IS NULL)", null);
        qVar.f1265a.a().a("outcome", (240 & 2) != 0 ? null : null, (240 & 4) != 0 ? null : null, (240 & 8) != 0 ? null : null, null, null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null, new a(qVar, this.f1277b));
        return Unit.f31176a;
    }
}
