package Db;

import android.content.ContentValues;
import com.onesignal.session.internal.influence.InfluenceChannel;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: OutcomeEventsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsRepository$saveUniqueOutcomeEventParams$2", f = "OutcomeEventsRepository.kt", l = {}, m = "invokeSuspend")
public final class y extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f1292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f1293b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(f fVar, q qVar, p045cd.b<? super y> bVar) {
        super(2, bVar);
        this.f1292a = fVar;
        this.f1293b = qVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new y(this.f1292a, this.f1293b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((y) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        f fVar = this.f1292a;
        String str = fVar.f1211a;
        ArrayList<C0558a> arrayList = new ArrayList();
        z zVar = fVar.f1212b;
        A a10 = zVar != null ? zVar.f1294a : null;
        A a11 = zVar != null ? zVar.f1295b : null;
        q qVar = this.f1293b;
        qVar.getClass();
        if (a10 != null) {
            JSONArray jSONArray = a10.f1201b;
            JSONArray jSONArray2 = a10.f1200a;
            q.h(arrayList, jSONArray, InfluenceChannel.IAM);
            q.h(arrayList, jSONArray2, InfluenceChannel.NOTIFICATION);
        }
        if (a11 != null) {
            JSONArray jSONArray3 = a11.f1201b;
            JSONArray jSONArray4 = a11.f1200a;
            q.h(arrayList, jSONArray3, InfluenceChannel.IAM);
            q.h(arrayList, jSONArray4, InfluenceChannel.NOTIFICATION);
        }
        for (C0558a c0558a : arrayList) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("channel_influence_id", c0558a.f1202a);
            contentValues.put("channel_type", c0558a.f1203b.getNameValue());
            contentValues.put(Constants.NAME, str);
            qVar.f1265a.a().j("cached_unique_outcome", contentValues);
        }
        return Unit.f31176a;
    }
}
