package Db;

import com.onesignal.session.internal.influence.InfluenceChannel;
import java.util.List;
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
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsRepository$getNotCachedUniqueInfluencesForOutcome$2", f = "OutcomeEventsRepository.kt", l = {}, m = "invokeSuspend")
public final class w extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<com.onesignal.session.internal.influence.a> f1284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f1286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<com.onesignal.session.internal.influence.a> f1287d;

    /* JADX INFO: compiled from: OutcomeEventsRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JSONArray f1288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1289b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JSONArray jSONArray, String str) {
            super(1);
            this.f1288a = jSONArray;
            this.f1289b = str;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.getCount() == 0) {
                this.f1288a.put(this.f1289b);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(List<com.onesignal.session.internal.influence.a> list, String str, q qVar, List<com.onesignal.session.internal.influence.a> list2, p045cd.b<? super w> bVar) {
        super(2, bVar);
        this.f1284a = list;
        this.f1285b = str;
        this.f1286c = qVar;
        this.f1287d = list2;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new w(this.f1284a, this.f1285b, this.f1286c, this.f1287d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((w) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        InfluenceChannel influenceChannel;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        try {
            for (com.onesignal.session.internal.influence.a aVar : this.f1284a) {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = aVar.f26014c;
                if (jSONArray2 != null) {
                    int length = jSONArray2.length();
                    int i10 = 0;
                    while (true) {
                        influenceChannel = aVar.f26013b;
                        if (i10 >= length) {
                            break;
                        }
                        String string = jSONArray2.getString(i10);
                        this.f1286c.f1265a.a().a("cached_unique_outcome", (240 & 2) != 0 ? null : new String[0], (240 & 4) != 0 ? null : "channel_influence_id = ? AND channel_type = ? AND name = ?", (240 & 8) != 0 ? null : new String[]{string, influenceChannel.getNameValue(), this.f1285b}, null, null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : "1", new a(jSONArray, string));
                        i10++;
                    }
                    if (jSONArray.length() > 0) {
                        com.onesignal.session.internal.influence.a aVar2 = new com.onesignal.session.internal.influence.a(influenceChannel, aVar.f26012a, aVar.f26014c);
                        aVar2.f26014c = jSONArray;
                        this.f1287d.add(aVar2);
                    }
                }
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return Unit.f31176a;
    }
}
